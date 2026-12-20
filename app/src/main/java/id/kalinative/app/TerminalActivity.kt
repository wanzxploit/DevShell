package id.kalinative.app

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView
import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import com.termux.terminal.TerminalEmulator
import com.termux.terminal.TerminalSession
import com.termux.terminal.TerminalSessionClient
import com.termux.view.TerminalView
import com.termux.view.TerminalViewClient
import java.io.File

/** Shell Kali: proot -> /bin/bash di rootfs arm64, ditampilkan via TerminalView (Termux). */
class TerminalActivity : LocActivity(), TerminalSessionClient, TerminalViewClient {

    private lateinit var terminalView: TerminalView
    private var session: TerminalSession? = null

    @Volatile private var attached = false
    private var prootLog: java.io.File? = null
    @Volatile private var isDiagnostic = false
    private var ctrlActive = false
    private var altActive = false
    private lateinit var ctrlBtn: Button
    private lateinit var altBtn: Button

    // ==================== multi-sesi + drawer (ala Termux) ====================
    private val sessions get() = RootfsState.liveSessions
    private var current = -1
    private var drawer: androidx.drawerlayout.widget.DrawerLayout? = null
    // mode dari PluginActivity: "opencode" (Run) / "opencode_update" (Update) —
    // dipakai SEKALI saat sesi baru dibuat, lalu kembali null
    private var startMode: String? = null
    private var keysBar: android.view.View? = null
    private var sessionList: LinearLayout? = null
    private var sessCountView: TextView? = null
    // v1.62: baris tombol SHELL SHIZUKU di drawer — tampil bila toggle ON
    private var shizukuRow: LinearLayout? = null
    // tab drawer: 0 = SESSI (default), 1 = PLUGIN — daftar plugin menggantikan sesi
    private var drawerTab = 0
    private var pluginPane: android.widget.ScrollView? = null
    // code103: pencarian plugin (filter nama/id/deskripsi, live)
    private var pluginQuery: String = ""
    private var pluginSearchBox: android.widget.EditText? = null
    private val searchHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private var searchPending: Runnable? = null
    /** ukuran font terminal (px renderer); -1 = resolve saat onCreate (pas-otomatis) */
    private var termFontSize = -1

    // v1.63 Stability Core: gerbang anti-dobeltap + safe-mode anti crash-loop.
    // buildingSession mencegah dua sesi proot lahir bersamaan (race rootfs,
    // RAM dobel — penyebab klasik app ditutup Android).
    @Volatile private var buildingSession = false
    // safeModeNext: sesi BERIKUTNYA memakai jalur paling terbukti (toggle
    // prootCompat/perfSeccomp diabaikan) — dipicu crash-streak di onCreate.
    @Volatile private var safeModeNext = false

    private fun saveFontPref() {
        if (termFontSize > 0) getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            .edit().putInt("termFontSize2", termFontSize).apply()
    }

    /** v1.63: tandai sesi hidup — dasar deteksi crash-loop sesi berikut. */
    private fun markSessionAlive() {
        try {
            getSharedPreferences("devshell", Activity.MODE_PRIVATE).edit()
                .putBoolean("sessionAlive", true)
                .putLong("sessionStartedAt", System.currentTimeMillis())
                .apply()
        } catch (_: Throwable) {}
    }

    /** v1.63: sesi berakhir BERSIH → reset crash-streak (safe-mode tak perlu). */
    private fun markSessionCleanExit() {
        try {
            getSharedPreferences("devshell", Activity.MODE_PRIVATE).edit()
                .putBoolean("sessionAlive", false)
                .putInt("crashStreak", 0)
                .apply()
        } catch (_: Throwable) {}
        safeModeNext = false
    }
    private var barPage = 0
    private var inputEdit: EditText? = null

    /** sedang di halaman input? (keyboard ketikan mesti ke kolom input, bukan terminal) */
    private val inputMode: Boolean get() = barPage == 1

    /** flip ke halaman input (dipanggil saat geser kiri pada bar tombol) */
    private fun showInputMode() {
        try {
            inputEdit?.requestFocus()
            val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            inputEdit?.let { imm.showSoftInput(it, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT) }
        } catch (_: Throwable) {}
    }

    /** balik ke halaman tombol (geser kanan pada input) */
    private fun showKeysMode() {
        inputEdit?.setText("")
        terminalView.requestFocus()
    }

    /** kirim isi input bar ke sesi aktif (dengan newline) lalu kosongkan */
    private fun sendInput() {
        val t = inputEdit?.text?.toString() ?: return
        val s = session
        if (t.isNotEmpty() && s != null && s.isRunning) {
            val u = (t + "\n").toByteArray(Charsets.UTF_8)
            s.write(u, 0, u.size)
        }
        inputEdit?.setText("")
        keepFrame()
    }

    // ==================== extra keys ====================
    /** pill tombol keys gaya v1.4 (yang menurutmu benar): pil hitam, tekan = abu terang */
    private fun keyPill(color: Int): android.graphics.drawable.Drawable {
        fun shape(c: Int) = android.graphics.drawable.GradientDrawable().apply {
            cornerRadius = 22f
            setColor(c)
        }
        return android.graphics.drawable.RippleDrawable(
            android.content.res.ColorStateList.valueOf(0x40FFFFFF),
            shape(color),
            shape(0xFF333333.toInt()))
    }

    private fun refreshKeys() {
        try {
            // ala Termux: aktif = teks cyan + bg abu, normal = putih di hitam
            ctrlBtn.setTextColor(if (ctrlActive) 0xFF80DEEA.toInt() else Color.WHITE)
            altBtn.setTextColor(if (altActive) 0xFF80DEEA.toInt() else Color.WHITE)
            ctrlBtn.background = keyPill(if (ctrlActive) 0xFF7F7F7F.toInt() else Color.BLACK)
            altBtn.background = keyPill(if (altActive) 0xFF7F7F7F.toInt() else Color.BLACK)
        } catch (_: Throwable) {}
    }

    private fun sendSeq(seq: String) {
        val s = session ?: return
        if (ctrlActive && seq.length == 1) {
            s.write(byteArrayOf(((seq[0].lowercaseChar().code) and 0x1f).toByte()), 0, 1)
        } else if (altActive && seq.length == 1) {
            s.write(byteArrayOf(0x1b), 0, 1)
            val u = seq.toByteArray(Charsets.UTF_8)
            s.write(u, 0, u.size)
        } else {
            val u = seq.toByteArray(Charsets.UTF_8)
            s.write(u, 0, u.size)
        }
        ctrlActive = false
        altActive = false
        refreshKeys()
    }

    private fun sendPaste() {
        try {
            val cm = getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                as android.content.ClipboardManager
            val t = cm.primaryClip?.getItemAt(0)?.coerceToText(this)?.toString() ?: return
            if (t.isNotEmpty()) {
                val u = t.toByteArray(Charsets.UTF_8)
                session?.write(u, 0, u.size)
                ctrlActive = false; altActive = false; refreshKeys()
            }
        } catch (_: Throwable) {}
    }

    private fun copyScreen() {
        try {
            val em = session?.emulator ?: return
            val text = em.screen.getTranscriptText()
            if (text.isNotEmpty()) {
                val cm = getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                    as android.content.ClipboardManager
                cm.setPrimaryClip(
                    android.content.ClipData.newPlainText("DevShell", text.take(120000)))
                Toast.makeText(this, getString(R.string.toast_copied), Toast.LENGTH_SHORT).show()
            }
        } catch (e: Throwable) {
            Toast.makeText(this, getString(R.string.toast_copy_fail, e.message ?: "?"), Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        KaliPaths.init(filesDir, cacheDir, applicationInfo.nativeLibraryDir)
        // v1.63: jembatan Shizuku (socket guest → app → uid 2000)
        try { ShizukuKit.startBridge(this) } catch (_: Throwable) {}
        // gerbang tingkat-app untuk akses penyimpanan (switch di Pengaturan → Perizinan)
        RootfsState.gateStorage = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            .getBoolean("perm_storage", true)
        // mode dari plugin (Run/Update opencode) kalau activity dibuka baru
        startMode = intent?.getStringExtra("mode")
        // v1.63 Stability Core: deteksi crash-loop — sesi sebelumnya
        // masih ditandai hidup (dan tak ada sesi tertahan) = proses lama
        // mati tak bersih (crash/OOM/swipe). Dua kali beruntun → safe-mode.
        try {
            val sp0 = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            if (sp0.getBoolean("sessionAlive", false) && sessions.isEmpty()) {
                val streak = sp0.getInt("crashStreak", 0) + 1
                sp0.edit().putBoolean("sessionAlive", false)
                    .putInt("crashStreak", streak).apply()
                RootfsState.log("crash-loop detect: streak=" + streak)
                if (streak >= 2) safeModeNext = true
            }
        } catch (_: Throwable) {}
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        // log sesi terminal (MCP-readable)
        try {
            val dl = android.os.Environment.getExternalStoragePublicDirectory(
                android.os.Environment.DIRECTORY_DOWNLOADS)
            val f2 = File(dl ?: filesDir, "DevShell-terminal.log")
            if (f2.exists()) f2.delete()
            RootfsState.downloadLogFile = f2
            RootfsState.log("=== TerminalActivity start ===")
        } catch (_: Throwable) {}

        terminalView = TerminalView(this, null)
        // T-5 (audit): logcat banjir dari TerminalView hanya di build debug
        com.termux.view.TerminalView.sDrawLoggingEnabled = BuildConfig.DEBUG
        keepFrame()
        // font: tersimpan? kalau belum — pas-otomatis ~80 kolom (lebar normal neofetch)
        // di semua ukuran layar: pad tetap nyaman, HP kecil otomatis mengecil.
        // setTextSize satuannya PIXEL renderer.
        if (termFontSize <= 0) {
            val mp = android.graphics.Paint()
            mp.typeface = Typeface.MONOSPACE
            val wpx = resources.displayMetrics.widthPixels
            var fs = 40
            while (fs > 6) {
                mp.textSize = fs.toFloat()
                if (wpx / mp.measureText("X") >= 80f) break
                fs--
            }
            termFontSize = fs
        }
        terminalView.setTextSize(termFontSize)
        terminalView.setTypeface(Typeface.MONOSPACE)
        terminalView.setTerminalViewClient(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
            gravity = Gravity.CENTER
        }
        // warp terminal dalam FrameLayout supaya chip GUI bisa nempel di atasnya
        val termWrap = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
        }
        termWrap.addView(terminalView, FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        root.addView(termWrap, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 10f
        ))
            root.apply {
            // bar extra-keys Termux: cell lebar tetap (layar/7) dalam HorizontalScrollView
            // → kalau suatu saat key makin banyak, bar bisa digeser kiri/kanan
            val dm = resources.displayMetrics
            val barH = (45f * dm.density).toInt()
            val gap = (1.5f * dm.density).toInt()
            val cellW = dm.widthPixels / 7
            val grid = android.widget.GridLayout(this@TerminalActivity).apply {
                columnCount = 7
                rowCount = 2
                setBackgroundColor(Color.BLACK)
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, barH * 2)
            }
            fun cell(btn: Button, row: Int, col: Int) {
                val p = android.widget.GridLayout.LayoutParams(
                    android.widget.GridLayout.spec(row, android.widget.GridLayout.FILL, 1f),
                    android.widget.GridLayout.spec(col, android.widget.GridLayout.FILL, 1f)
                )
                p.width = cellW
                p.height = barH
                p.setMargins(0, 0, 0, 0)
                grid.addView(btn, p)
            }
            fun mkKey(label: String, act: () -> Unit): Button =
                Button(this@TerminalActivity, null, android.R.attr.buttonBarButtonStyle).apply {
                    text = label
                    textSize = 12f
                    isAllCaps = true
                    minWidth = 0
                    minimumWidth = 0
                    minHeight = 0
                    minimumHeight = 0
                    setPadding(0, 0, 0, 0)
                    setTextColor(Color.WHITE)
                    background = keyPill(Color.BLACK)
                    setOnClickListener { act() }
                }
            // panah & semua key: long-press auto-repeat delay 80ms (Termux DEFAULT_LONG_PRESS_REPEAT_DELAY)
            fun mkRepeat(label: String, act: () -> Unit): Button {
                val b = mkKey(label, act)
                var stop = true
                val rep = object : Runnable {
                    override fun run() {
                        if (stop) return
                        act()
                        b.postDelayed(this, 80)
                    }
                }
                var repStarted = false
                b.setOnTouchListener { v, ev ->
                    when (ev.actionMasked) {
                        android.view.MotionEvent.ACTION_DOWN -> {
                            v.isPressed = true
                            stop = false
                            repStarted = false
                            act()
                            b.postDelayed({
                                if (!stop && !repStarted) {
                                    repStarted = true
                                    act()
                                    b.postDelayed(rep, 80)
                                }
                            }, 400)
                            true
                        }
                        android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL -> {
                            stop = true
                            repStarted = true
                            b.removeCallbacks(rep)
                            v.isPressed = false
                            true
                        }
                        else -> false
                    }
                }
                return b
            }
            val colCount = intArrayOf(0, 0)
            fun toggleDrawer() {
                val d = drawer ?: return
                if (d.isDrawerOpen(Gravity.START)) d.closeDrawer(Gravity.START)
                else d.openDrawer(Gravity.START)
            }
            // 12 tombol per baris (lebar sel = layar/7) → bar MELUBER & bisa digeser
            // kiri/kanan ala Termux — simbol-simbol "input manual" ada di belakang
            // Baris 1: ESC ≡ / HOME ↑ END PGUP ~ | $ " `
            listOf(
                Triple("ESC", 0, { sendSeq("\u001b") as Unit }),
                Triple("≡", 0, { toggleDrawer() }),
                Triple("/", 0, { sendSeq("/") }),
                Triple("HOME", 0, { sendSeq("\u001b[H") }),
                Triple("↑", 0, { sendSeq("\u001b[A") }),
                Triple("END", 0, { sendSeq("\u001b[F") }),
                Triple("PGUP", 0, { sendSeq("\u001b[5~") }),
                // Baris 2: TAB CTRL ALT ← ↓ → PGDN
                Triple("TAB", 1, { sendSeq("\t") }),
                Triple("CTRL", 1, { ctrlActive = !ctrlActive; refreshKeys() }),
                Triple("ALT", 1, { altActive = !altActive; refreshKeys() }),
                Triple("←", 1, { sendSeq("\u001b[D") }),
                Triple("↓", 1, { sendSeq("\u001b[B") }),
                Triple("→", 1, { sendSeq("\u001b[C") }),
                Triple("PGDN", 1, { sendSeq("\u001b[6~") })
            ).forEach { trip ->
                val (lbl, row, act) = trip
                val isArrow = lbl == "↑" || lbl == "↓" || lbl == "←" || lbl == "→"
                val btn = if (isArrow) mkRepeat(lbl, act) else mkKey(lbl, act)
                if (lbl == "≡") btn.textSize = 18f   // hamburger sejajar judul lain
                if (lbl == "CTRL") ctrlBtn = btn
                if (lbl == "ALT") altBtn = btn
                cell(btn, row, colCount[row])
                colCount[row]++
            }
            // halaman 1: extra keys (grid di atas, sudah terisi)
            val pageKeys = LinearLayout(this@TerminalActivity).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(Color.BLACK)
            }
            pageKeys.addView(grid, ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            // halaman 2: text input view — kolom berboder penuh lebar; ENTER mengirim
            val pageInput = LinearLayout(this@TerminalActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setBackgroundColor(Color.BLACK)
                setPadding((6 * dm.density).toInt(), 0, (6 * dm.density).toInt(), 0)
            }
            inputEdit = EditText(this@TerminalActivity).apply {
                hint = getString(R.string.hint_type)
                setHintTextColor(Color.GRAY)
                setTextColor(Color.WHITE)
                setTypeface(Typeface.MONOSPACE)
                textSize = 15f
                inputType = android.text.InputType.TYPE_CLASS_TEXT
                imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_SEND
                setSingleLine(true)
                background = android.graphics.drawable.GradientDrawable().apply {
                    setColor(0xFF141414.toInt())
                    setStroke(gap, 0xFF3A3A3A.toInt())
                    cornerRadius = 10f
                }
                setPadding((10 * dm.density).toInt(), 0, 0, 0)
                setOnEditorActionListener { _, actionId, _ ->
                    if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEND) {
                        sendInput(); true
                    } else false
                }
                // enter dari keyboard fisik juga mengirim
                setOnKeyListener { _, keyCode, ev ->
                    if (ev.action == android.view.KeyEvent.ACTION_DOWN &&
                        keyCode == android.view.KeyEvent.KEYCODE_ENTER) {
                        sendInput(); true
                    } else false
                }
            }
            // tombol Kirim dihapus (permintaan): enter pada keyboard = kirim —
            // kolom input memakai seluruh lebar, margin kiri-kanan simetris
            pageInput.addView(inputEdit, LinearLayout.LayoutParams(
                0, (barH * 1.4f).toInt(), 1f).apply { setMargins(0, gap*2, 0, gap*2) })
            // TOOLBAR 2-HALAMAN — TwoPageBar: kendali sentuh 100% milik sendiri.
            // Geser MENGIKUTI jari 1:1; lepas → ambang murah hati (1/6 lebar) ATAU
            // lemparan kiri kecil pun = terbuka. Setiap keputusan dicatat ke log.
            val bar = object : ViewGroup(this@TerminalActivity) {
                val scroller = android.widget.Scroller(context)
                var vtr: android.view.VelocityTracker? = null
                var dX0 = 0f; var dY0 = 0f
                var dragging = false
                val slop = android.view.ViewConfiguration.get(context).scaledTouchSlop

                override fun onMeasure(wms: Int, hms: Int) {
                    val w = MeasureSpec.getSize(wms)
                    val h = MeasureSpec.getSize(hms)
                    setMeasuredDimension(w, h)
                    for (i in 0 until childCount)
                        getChildAt(i).measure(
                            MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY),
                            MeasureSpec.makeMeasureSpec(h, MeasureSpec.EXACTLY))
                }
                override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
                    val w = r - l
                    for (i in 0 until childCount) {
                        val c = getChildAt(i)
                        c.layout(i * w, 0, (i + 1) * w, b - t)
                    }
                }
                fun settle(vx: Float) {
                    val w = if (width > 0) width else 1
                    var target = if (scrollX > w / 6) 1 else 0
                    if (vx < -500f) target = 1    // lemparan kiri sedang = langsung buka
                    if (vx > 1500f) target = 0    // lemparan kanan kuat = balik tombol
                    barPage = target
                    scroller.startScroll(scrollX, 0, target * w - scrollX, 0, 250)
                    postInvalidateOnAnimation()
                    RootfsState.log("BARSETTLE scrollX=" + scrollX + " vx=" + vx.toInt() +
                        " w=" + w + " target=" + target)
                    if (target == 1) showInputMode() else showKeysMode()
                }
                override fun onInterceptTouchEvent(ev: MotionEvent): Boolean {
                    when (ev.actionMasked) {
                        MotionEvent.ACTION_DOWN -> {
                            dX0 = ev.x; dY0 = ev.y
                            dragging = false
                            vtr?.recycle(); vtr = android.view.VelocityTracker.obtain()
                            vtr?.addMovement(ev)
                            scroller.abortAnimation()
                        }
                        MotionEvent.ACTION_MOVE -> {
                            vtr?.addMovement(ev)
                            val dx = ev.x - dX0; val dy = ev.y - dY0
                            if (!dragging && Math.abs(dx) > slop &&
                                Math.abs(dx) > Math.abs(dy) * 1.2f) {
                                dragging = true
                                return true
                            }
                        }
                    }
                    return false
                }
                override fun onTouchEvent(ev: MotionEvent): Boolean {
                    when (ev.actionMasked) {
                        MotionEvent.ACTION_DOWN -> {
                            dX0 = ev.x; dY0 = ev.y
                            vtr?.recycle(); vtr = android.view.VelocityTracker.obtain()
                            vtr?.addMovement(ev)
                            scroller.abortAnimation()
                        }
                        MotionEvent.ACTION_MOVE -> {
                            vtr?.addMovement(ev)
                            if (width == 0) return true
                            val dx = ev.x - dX0
                            scrollTo((barPage * width - dx).toInt().coerceIn(0, width), 0)
                        }
                        MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                            vtr?.addMovement(ev)
                            vtr?.computeCurrentVelocity(1000, 8000f)
                            val vx = vtr?.xVelocity ?: 0f
                            vtr?.recycle(); vtr = null
                            dragging = false
                            settle(vx)
                        }
                    }
                    return true
                }
                override fun computeScroll() {
                    if (scroller.computeScrollOffset()) {
                        scrollTo(scroller.currX, 0)
                        postInvalidateOnAnimation()
                    }
                }
            }.apply {
                setBackgroundColor(Color.BLACK)
                overScrollMode = android.view.View.OVER_SCROLL_NEVER
            }
            bar.addView(pageKeys)
            bar.addView(pageInput)
            keysBar = bar
            // Termux: bar TIDAK pernah tersembunyi saat app dibuka (bug state lama).
            bar.visibility = android.view.View.VISIBLE
            // bukti runtime: ukuran & isi bar → Download/DevShell-terminal.log
            bar.post {
                RootfsState.log("BAR w=" + bar.width + " h=" + bar.height +
                    " gridCells=" + grid.childCount + " gridW=" + grid.width +
                    " vis=" + bar.visibility)
            }
            addView(bar, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, barH * 2))
            }
        // chip GUI melayang di atas terminal (kanan atas) — ke GUI / memasang GUI
        val dm2 = resources.displayMetrics
        // chip GUI dihapus — CLI murni untuk level; GUI selalu auto dari splash
        // drawer ala Termux: konten utama + panel geser dari kiri (≡ di bar / geser dari tepi)
        val drawerHost = androidx.drawerlayout.widget.DrawerLayout(this)
        drawerHost.addView(root, androidx.drawerlayout.widget.DrawerLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        drawerHost.addView(buildDrawer(), androidx.drawerlayout.widget.DrawerLayout.LayoutParams(
            (300 * dm2.density).toInt(), ViewGroup.LayoutParams.MATCH_PARENT, Gravity.START))
        // geser dari tepi kiri → drawer terbuka (ala Termux)
        drawerHost.setDrawerLockMode(androidx.drawerlayout.widget.DrawerLayout.LOCK_MODE_UNLOCKED)
        // daftar sesi selalu segar SETIAP drawer dibuka (dulu hanya digambar sekali →
        // sesi baru "tak tercatat")
        drawerHost.addDrawerListener(object : androidx.drawerlayout.widget.DrawerLayout.DrawerListener {
            override fun onDrawerOpened(d: android.view.View) {
                refreshDrawer()
                // code108: pane plugin ikut segar setiap drawer dibuka
                // (dulu hanya saat pindah tab — status install basi)
                if (drawerTab == 1) refreshPluginPane()
            }
            override fun onDrawerClosed(d: android.view.View) {}
            override fun onDrawerSlide(d: android.view.View, slideOffset: Float) {}
            override fun onDrawerStateChanged(newState: Int) {}
        })
        drawer = drawerHost
        setContentView(drawerHost)

        // keyboard & fokus
        terminalView.isFocusableInTouchMode = true
        terminalView.requestFocus()
        terminalView.post { showKeyboard() }

        if (!KaliPaths.rootfsMarker.exists() || !bashVerified()) {
            showRepairScreen()
        } else {
            terminalView.post {
                ensureAptDirs()
                makeSession()
                // code108: changelog sekali per versi + cek update harian
                try {
                    val spu = getSharedPreferences("devshell", MODE_PRIVATE)
                    // code110: changelog TIDAK auto-tampil di startup
                    // (menu-only) — dialog di detik pertama berisiko
                    // BadToken saat transisi splash; menu Changelog aman.
                    if (intent?.getBooleanExtra("checkUpdate", false) == true) {
                        checkUpdates(true)
                    } else if (intent?.getBooleanExtra("showChangelog", false) == true) {
                        showChangelog()
                    } else if (spu.getBoolean("autoUpdate", true)) {
                        val last = spu.getLong("lastUpdateCheck", 0L)
                        if (System.currentTimeMillis() - last > 24L * 3600 * 1000) {
                            spu.edit().putLong("lastUpdateCheck",
                                System.currentTimeMillis()).apply()
                            // code110: tunda 6 dtk — jangan dialog saat
                            // activity belum sepenuhnya resumed
                            android.os.Handler(android.os.Looper.getMainLooper())
                                .postDelayed({
                                    Thread {
                                        try {
                                            val rel = AppUpdate.fetchLatest()
                                            if (rel != null && AppUpdate.isNewer(
                                                    rel.tag, BuildConfig.VERSION_NAME))
                                                runOnUiThread {
                                                    try { showUpdateDialog(rel) }
                                                    catch (_: Throwable) {}
                                                }
                                        } catch (_: Throwable) {}
                                    }.start()
                                }, 6000)
                        }
                    }
                } catch (_: Throwable) {}
            }
        }
    }

    /** pastikan folder apt ada (warning "preferences.d" hilang) */
    private fun ensureAptDirs() {
        try {
            listOf(
                "etc/apt/preferences.d",
                "etc/apt/sources.list.d",
                "etc/apt/apt.conf.d",
                "var/lib/apt/lists/partial",
                "var/log/apt",
                "run/lock"
            ).forEach { File(KaliPaths.rootfsDir, it).mkdirs() }
        } catch (_: Throwable) {}
    }

    /** paksa keyboard muncul */
    private fun showKeyboard() {
        try {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showSoftInput(terminalView, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT)
        } catch (_: Throwable) {}
    }

    /** cek: rootfs memuat bash (usrmerge: bin atau usr/bin) */
    private fun bashVerified(): Boolean =
        File(KaliPaths.rootfsDir, "usr/bin/bash").exists() ||
        File(KaliPaths.rootfsDir, "bin/bash").exists()

    /** layar error + tombol install ulang (tanpa loop finish) */
    private fun showRepairScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }
        val msg = TextView(this).apply {
            text = getString(R.string.rootfs_broken)
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 30)
        }
        val btn = Button(this).apply {
            text = getString(R.string.act_reinstall)
            backgroundTintList = android.content.res.ColorStateList.valueOf(Color.BLACK)
            setTextColor(Color.WHITE)
            setOnClickListener {
                KaliPaths.rootfsMarker.delete()
                startActivity(Intent(this@TerminalActivity, SplashActivity::class.java))
                finish()
            }
        }
        root.addView(msg)
        root.addView(btn)
        setContentView(root)
    }

    /** TerminalActivity singleTask: PluginActivity → Run/Update membuka instance yang
        SUDAH ada (bukan onCreate) — sesi baru dgn mode-nya dibuat di sini. */
    // ── code108: kartu UI changelog + updater (gaya sama Settings) ──
    private fun uiCardBg(): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = 26f * resources.displayMetrics.density
        setColor(0xFF12141A.toInt())
        setStroke((1.5f * resources.displayMetrics.density).toInt(), 0xFF5C5CFF.toInt())
    }

    private fun uiCardBox(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        background = uiCardBg()
        val dm = resources.displayMetrics
        val padH = if (dm.widthPixels / dm.density < 360)
            (16 * dm.density).toInt() else (22 * dm.density).toInt()
        setPadding(padH, (20 * dm.density).toInt(), padH, (18 * dm.density).toInt())
    }

    private fun uiPill(text: String, primary: Boolean): Button = Button(this).apply {
        this.text = text
        isAllCaps = false
        textSize = 14f
        maxLines = 1
        ellipsize = android.text.TextUtils.TruncateAt.END
        minWidth = 0
        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        setTextColor(if (primary) Color.WHITE else 0xFF9AA0A6.toInt())
        background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 999f
            if (primary) setColor(0xFF5C5CFF.toInt())
            else {
                setColor(Color.TRANSPARENT)
                setStroke((1.2f * resources.displayMetrics.density).toInt(), 0xFF1E2226.toInt())
            }
        }
        val dpx = (9 * resources.displayMetrics.density).toInt()
        setPadding((18 * resources.displayMetrics.density).toInt(), dpx,
            (18 * resources.displayMetrics.density).toInt(), dpx)
    }

    private fun uiTitle(box: LinearLayout, t: String) {
        val dm = resources.displayMetrics
        box.addView(android.widget.ImageView(this).apply {
            setImageResource(R.drawable.kali_dragon)
            layoutParams = LinearLayout.LayoutParams(
                (54 * dm.density).toInt(), (54 * dm.density).toInt()).apply {
                gravity = Gravity.CENTER_HORIZONTAL
            }
        })
        box.addView(TextView(this).apply {
            text = t
            setTextColor(Color.WHITE)
            textSize = 19f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, (8 * dm.density).toInt(), 0, 0)
        })
    }

    private fun uiMsg(box: LinearLayout, m: String) {
        box.addView(TextView(this).apply {
            text = m
            setTextColor(0xFF9AA0A6.toInt())
            textSize = 13.5f
            gravity = Gravity.CENTER
            setPadding(0, (8 * resources.displayMetrics.density).toInt(), 0, 0)
        })
    }

    private fun uiBtnRow(box: LinearLayout): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.END
        setPadding(0, (16 * resources.displayMetrics.density).toInt(), 0, 0)
    }.also { box.addView(it) }

    private fun uiShow(box: LinearLayout, cancelable: Boolean = true): android.app.AlertDialog {
        val dm = resources.displayMetrics
        val maxW = (dm.widthPixels * 0.88).toInt()
        val maxH = (dm.heightPixels * 0.85).toInt()
        box.measure(
            android.view.View.MeasureSpec.makeMeasureSpec(maxW, android.view.View.MeasureSpec.EXACTLY),
            android.view.View.MeasureSpec.makeMeasureSpec(maxH, android.view.View.MeasureSpec.AT_MOST))
        val view: android.view.View = if (box.measuredHeight >= maxH) {
            android.widget.ScrollView(this).apply {
                isFillViewport = false
                addView(box)
                layoutParams = LinearLayout.LayoutParams(maxW, maxH)
            }
        } else box
        val d = android.app.AlertDialog.Builder(this).setView(view)
            .setCancelable(cancelable).create()
        d.show()
        d.window?.setBackgroundDrawable(
            android.graphics.drawable.ColorDrawable(Color.TRANSPARENT))
        d.window?.attributes = d.window?.attributes?.apply {
            width = (dm.widthPixels * 0.88).toInt()
        }
        return d
    }

    private fun uiMsgDialog(title: String, msg: String) {
        val box = uiCardBox()
        uiTitle(box, title)
        uiMsg(box, msg)
        val rb = uiBtnRow(box)
        val ok = uiPill(getString(R.string.act_done), true)
        rb.addView(ok)
        val dlg = uiShow(box)
        ok.setOnClickListener { dlg.dismiss() }
    }

    private fun showChangelog() {
        if (isFinishing || isDestroyed) return
        val dm = resources.displayMetrics
        val box = uiCardBox()
        uiTitle(box, getString(R.string.row_changelog))
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val scroll = android.widget.ScrollView(this).apply { addView(list) }
        box.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            (dm.heightPixels * 0.5).toInt()).apply { topMargin = (12 * dm.density).toInt() })
        for (e in Changelog.entries) {
            list.addView(TextView(this).apply {
                text = "v" + e.version
                setTextColor(0xFF5C5CFF.toInt())
                textSize = 15f
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                setPadding(0, (10 * dm.density).toInt(), 0, (4 * dm.density).toInt())
            })
            for (r in e.items) list.addView(TextView(this).apply {
                text = "•  " + getString(r)
                setTextColor(0xFF9AA0A6.toInt())
                textSize = 13f
                setPadding((6 * dm.density).toInt(), (3 * dm.density).toInt(), 0,
                    (3 * dm.density).toInt())
            })
        }
        val rb = uiBtnRow(box)
        val ok = uiPill(getString(R.string.act_done), true)
        rb.addView(ok)
        val dlg = uiShow(box)
        ok.setOnClickListener {
            getSharedPreferences("devshell", MODE_PRIVATE).edit()
                .putString("changelogSeen", BuildConfig.VERSION_NAME).apply()
            dlg.dismiss()
        }
    }

    private fun checkUpdates(manual: Boolean) {
        var dlg: android.app.AlertDialog? = null
        if (manual) {
            val box = uiCardBox()
            uiTitle(box, getString(R.string.row_check_update))
            val bar = android.widget.ProgressBar(this).apply {
                isIndeterminate = true
                indeterminateTintList = android.content.res.ColorStateList.valueOf(0xFF5C5CFF.toInt())
            }
            box.addView(bar, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                topMargin = (14 * resources.displayMetrics.density).toInt()
            })
            uiMsg(box, getString(R.string.update_checking))
            dlg = uiShow(box, cancelable = false)
        }
        Thread {
            try {
                val rel = AppUpdate.fetchLatest()
                runOnUiThread {
                    dlg?.dismiss()
                    if (rel != null && AppUpdate.isNewer(rel.tag, BuildConfig.VERSION_NAME)) {
                        showUpdateDialog(rel)
                    } else if (manual) {
                        uiMsgDialog(getString(R.string.row_check_update),
                            getString(R.string.update_latest, BuildConfig.VERSION_NAME))
                    }
                }
            } catch (t: Throwable) {
                runOnUiThread {
                    dlg?.dismiss()
                    if (manual) uiMsgDialog(getString(R.string.row_check_update),
                        getString(R.string.update_failed, t.message ?: "?"))
                }
            }
        }.start()
    }

    private fun showUpdateDialog(rel: AppUpdate.ReleaseInfo) {
        if (isFinishing || isDestroyed) return
        val box = uiCardBox()
        uiTitle(box, getString(R.string.row_check_update))
        var msg = getString(R.string.update_available_msg, rel.tag)
        if (rel.notes.isNotBlank()) msg += "\n\n" + rel.notes.trim().take(300)
        uiMsg(box, msg)
        val rb = uiBtnRow(box)
        val laterBtn = uiPill(getString(R.string.act_cancel), false)
        val okBtn = uiPill(getString(R.string.act_set), true)
        rb.addView(laterBtn)
        rb.addView(okBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            marginStart = (10 * resources.displayMetrics.density).toInt()
        })
        val dlg = uiShow(box)
        laterBtn.setOnClickListener { dlg.dismiss() }
        okBtn.setOnClickListener {
            dlg.dismiss()
            val url = rel.apkUrl
            if (url == null) uiMsgDialog(getString(R.string.row_check_update),
                getString(R.string.update_failed, "no apk asset"))
            else startUpdateDownload(url)
        }
    }

    private fun startUpdateDownload(url: String) {
        val box = uiCardBox()
        uiTitle(box, getString(R.string.row_check_update))
        val bar = android.widget.ProgressBar(this).apply {
            max = 100
            progress = 0
            isIndeterminate = true
            indeterminateTintList = android.content.res.ColorStateList.valueOf(0xFF5C5CFF.toInt())
            progressTintList = android.content.res.ColorStateList.valueOf(0xFF5C5CFF.toInt())
        }
        box.addView(bar, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            topMargin = (14 * resources.displayMetrics.density).toInt()
        })
        val status = TextView(this).apply {
            text = getString(R.string.update_downloading, 0)
            setTextColor(0xFF9AA0A6.toInt())
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, (10 * resources.displayMetrics.density).toInt(), 0, 0)
        }
        box.addView(status)
        val rb = uiBtnRow(box)
        val closeBtn = uiPill(getString(R.string.act_done), true).apply {
            visibility = android.view.View.GONE
        }
        rb.addView(closeBtn)
        val dlg = uiShow(box, cancelable = false)
        closeBtn.setOnClickListener { dlg.dismiss() }
        AppUpdate.startDownload(this, url)
        val handler = android.os.Handler(android.os.Looper.getMainLooper())
        lateinit var poll: Runnable
        poll = object : Runnable {
            override fun run() {
                val err = AppUpdate.dlError
                if (err != null) {
                    bar.visibility = android.view.View.GONE
                    status.text = getString(R.string.update_failed, err)
                    closeBtn.visibility = android.view.View.VISIBLE
                    return
                }
                if (AppUpdate.dlDone) {
                    dlg.dismiss()
                    try {
                        startActivity(AppUpdate.installIntent(this@TerminalActivity))
                    } catch (t: Throwable) {
                        Toast.makeText(this@TerminalActivity,
                            getString(R.string.update_failed, t.message ?: "?"),
                            Toast.LENGTH_LONG).show()
                    }
                    return
                }
                val pct = AppUpdate.dlPct
                if (pct >= 0) {
                    bar.isIndeterminate = false
                    bar.progress = pct
                    status.text = getString(R.string.update_downloading, pct)
                }
                handler.postDelayed(this, 500)
            }
        }
        handler.postDelayed(poll, 500)
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        setIntent(intent)
        val m = intent?.getStringExtra("mode")
        drawer?.closeDrawer(Gravity.START)
        try {
            if (intent?.getBooleanExtra("showChangelog", false) == true) showChangelog()
            else if (intent?.getBooleanExtra("checkUpdate", false) == true) checkUpdates(true)
            else if (m != null) { startMode = m; newSession() }
        } catch (_: Throwable) {}
    }

    companion object {
        /** Peringatan RAM (T-3 audit): opencode makan ±0,5 GB — dipanggil
            dari sini & PluginActivity sebelum mode plugin apa pun. */
        fun warnLowRam(ctx: android.content.Context) {
            try {
                val m = Regex("MemAvailable:\\s+(\\d+) kB")
                    .find(File("/proc/meminfo").readText())?.groupValues?.get(1)?.toLong() ?: 0L
                if (m in 1..999_999)
                    Toast.makeText(ctx, ctx.getString(R.string.ram_low, (m / 1024).toInt()),
                        Toast.LENGTH_LONG).show()
            } catch (_: Throwable) {}
        }
    }

    private fun makeSession() {
        val held = RootfsState.heldSession
        val heldMode = RootfsState.heldSessionTag
        // pakai ulang session yang masih hidup:
        //   • kembali dari background (tanpa mode) → sesi apa pun
        //   • Run plugin yang SAMA lagi → pakai ulang (jangan lahirkan
        //     opencode kedua — 2×±0,5 GB = RAM habis → app ditutup Android)
        if (held != null && held.isRunning &&
            (startMode == null || heldMode == startMode)) {
            if (!sessions.contains(held)) sessions.add(held)
            current = sessions.size - 1
            session = held
            attachTo(held)
            KaliSessionService.start(this)
            return
        }
        // mode plugin berbeda (mis. install → run): sesi bash lama dibiarkan
        // (bash murah), tapi hanya SATU opencode yang boleh hidup karena
        // sesi tag "opencode" selalu dipakai-ulang di atas.
        if (startMode != null) warnLowRam(this)
        RootfsState.heldSession = null
        RootfsState.heldSessionTag = null
        newSession()
        // tandai mode sesi baru — Run plugin yang sama berikutnya pakai ulang
        RootfsState.heldSessionTag = startMode ?: "bash"
        if (sessions.isNotEmpty()) RootfsState.heldSession = sessions.last()
    }

    /** buat sesi bash baru (tombol "Sesi Baru" di drawer) lalu tampilkan */
    private fun newSession() {
        // v1.63: anti-dobeltap — dua build bersamaan = race rootfs + RAM dobel
        if (buildingSession) return
        buildingSession = true
        try {
            val s = try { buildProotSession() } catch (th: Throwable) {
                RootfsState.log("newSession gagal build: " + th.message)
                try { showRepairScreen() } catch (_: Throwable) {}
                null
            } ?: return
            sessions.add(s)
            if (sessions.size == 1) RootfsState.heldSession = s
            current = sessions.size - 1
            session = s
            attached = false   // KRITIS: lepas kait dari sesi lama, kalau tidak attachTo no-op
            markSessionAlive()
            KaliSessionService.start(this)
            attachTo(s)
            refreshDrawer()
        } finally { buildingSession = false }
    }

    /** v1.62: sesi SHELL SHIZUKU — shell bionic TANPA proot, jalan via rish
     *  → uid 2000 (level ADB). Pola Termux resmi; dipanggil drawer hanya
     *  bila toggle Shizuku ON. */
    private fun newShizukuSession() {
        if (buildingSession) return
        if (!getSharedPreferences("devshell", Activity.MODE_PRIVATE)
                .getBoolean("shizukuOn", true)) { newSession(); return }
        buildingSession = true
        try {
            val s = try { buildShizukuSession() } catch (th: Throwable) {
                RootfsState.log("newShizukuSession gagal build: " + th.message)
                null
            } ?: return
            sessions.add(s)
            current = sessions.size - 1
            session = s
            attached = false
            markSessionAlive()
            KaliSessionService.start(this)
            attachTo(s)
            refreshDrawer()
        } finally { buildingSession = false }
    }

    private fun buildShizukuSession(): TerminalSession? {
        // hasil tes device 17 Nov: kalau server Shizuku belum dimulai, rish
        // pasti gagal — beri pesan yang BISA dieksekusi user, bukan error samar
        if (!ShizukuKit.ping()) {
            Toast.makeText(this, getString(R.string.shizuku_status_off),
                Toast.LENGTH_LONG).show()
            return null
        }
        // ekstrak rish + dex (dex chmod 400 — syarat Android 14+ app_process)
        ShizukuKit.extractRish(this)
        val d = File(filesDir, "shizuku")
        if (!File(d, "rish").isFile || !File(d, "rish_shizuku.dex").isFile) {
            Toast.makeText(this, "gagal menyiapkan rish", Toast.LENGTH_LONG).show()
            return null
        }
        val script =
            "export RISH_APPLICATION_ID=" + packageName + "\n" +
            "export RISH_PRESERVE_ENV=0\n" +
            "echo '>> SHELL SHIZUKU — identitas:' \$(id -u 2>/dev/null || echo '?')\n" +
            "echo '>> (2000 = level ADB/shell; keluar = balik ke app)'\n" +
            "exec sh '" + d.absolutePath + "/rish'\n"
        val env = arrayOf(
            "TERM=xterm-256color",
            "HOME=/data/local/tmp",
            "PATH=/system/bin:/system/xbin:/odm/bin:/vendor/bin",
            "LANG=C.UTF-8",
            "RISH_APPLICATION_ID=" + packageName,
            "RISH_PRESERVE_ENV=0")
        return TerminalSession(
            "/system/bin/sh", filesDir.absolutePath,
            arrayOf("/system/bin/sh", "-c", script), env, null, this
        ).also { RootfsState.sessionNames[it] = "shizuku" }
    }

    /** susun & mulai satu sesi proot-bash; null = gagal (layar perbaikan tampil) */
    /** self-heal rootfs lama yang diekstrak oleh versi lama (bug hardlink):
        /usr/bin/perl dkk hilang → semua script perl gagal "not found" saat apt.
        Dibuat ulang langsung dari sisi Android (instan, tanpa internet). */
    private fun selfHealRootfs() {
        try {
            val r = KaliPaths.rootfsDir
            val perl = File(r, "usr/bin/perl")
            if (!perl.exists()) {
                val src = File(r, "usr/bin").listFiles {
                    f -> f.isFile && f.canExecute() && f.name.matches(Regex("perl5\\..+"))
                }?.maxByOrNull { it.name }
                if (src != null) {
                    try {
                        android.system.Os.link(src.absolutePath, perl.absolutePath)
                    } catch (_: Throwable) {
                        src.copyTo(perl, overwrite = true)
                    }
                    perl.setExecutable(true, false)
                    RootfsState.log("self-heal: /usr/bin/perl dibuat ulang dari " + src.name)
                }
            }
            // hardlink klibc (reboot/poweroff/zcat/gunzip) — cosmetik, sekalian dibetulkan
            val k = File(r, "usr/lib/klibc/bin")
            if (k.isDirectory) mapOf(
                "reboot" to "halt", "poweroff" to "halt",
                "zcat" to "gzip", "gunzip" to "gzip"
            ).forEach { (nm, tg) ->
                val f = File(k, nm)
                if (!f.exists() && File(k, tg).isFile) try {
                    android.system.Os.link(File(k, tg).absolutePath, f.absolutePath)
                } catch (_: Throwable) {
                    try { File(k, tg).copyTo(f, overwrite = true) } catch (_: Throwable) {}
                }
            }
        } catch (_: Throwable) {}
    }

    private fun buildProotSession(): TerminalSession? {
        selfHealRootfs()
        val prootPath = KaliPaths.prootPath
        val rootfsDir = KaliPaths.rootfsDir
        val bash = File(rootfsDir, "bin/bash")
        val bashUsr = File(rootfsDir, "usr/bin/bash")
        val loader = KaliPaths.prootLoaderPath

        if (!File(prootPath).canExecute()) {
            Toast.makeText(this, getString(R.string.toast_proot, prootPath), Toast.LENGTH_LONG).show()
            showRepairScreen(); return null
        }
        val bashPath = when {
            bash.exists() -> "/bin/bash"
            bashUsr.exists() -> "/usr/bin/bash"
            else -> {
                showRepairScreen(); return null
            }
        }

        // log stderr: Download bila izin storage ada, kalau tidak internal
        val dl = try {
            android.os.Environment.getExternalStoragePublicDirectory(
                android.os.Environment.DIRECTORY_DOWNLOADS)
        } catch (_: Throwable) { null }
        val logFile = if (dl != null && dl.isDirectory) File(dl, "DevShell-proot.log")
                      else File(filesDir, "proot.log")
        try { if (logFile.exists()) logFile.delete() } catch (_: Throwable) {}
        prootLog = logFile

        // catat cwd terakhir bash + neofetch asli + matsuh banner Kali
        ensureHomeConfig(dl)

        // PENTING: jalankan proot LANGSUNG (tanpa redirect stderr), karena bash
        // mencetak prompt ke stderr — kalau dialihkan ke file, prompt hilang dari layar.
        val kxpwd = File(KaliPaths.rootfsDir, "root/.kxpwd").absolutePath
        // K-1/K-3 (audit v1.39): dulu auto-repair pakai marker sekali-jalan →
        // kerusakan BARU (transaksi dpkg terputus) tidak pernah diperbaiki lagi.
        // Sekarang: deteksi kondisi NYATA tiap sesi —
        //   • journal dpkg tertinggal di /var/lib/dpkg/updates/  (transaksi putus)
        //   • dpkg --audit tidak kosong (ada paket non-ii / half-configured)
        //   • marker belum ada (rootfs baru) → perbaikan sekali di awal
        // Repair dipakai SEKALI per sesi. PENTING: payload masuk ke dalam
        // bash -c "..." → WAJIB bebas tanda kutip ganda; \$ lewat ke bash dalam.
        val dpkgFix = "mkdir -p /var/lib/devshell; need=0; " +
            "[ -e /var/lib/devshell/.dpkgfix ] || need=1; " +
            "ls -A /var/lib/dpkg/updates/ 2>/dev/null | grep -q . && need=1; " +
            "dpkg --audit 2>/dev/null | grep -q . && need=1; " +
            "if [ \\\$need = 1 ]; then " +
            "echo '>> perbaikan paket (dpkg) — JANGAN tutup app sampai selesai...'; " +
            "dpkg --configure -a; dpkg --triggers-only --pending; " +
            // B12 (laporan): cache .deb bisa menumpuk 294 MB — bersihkan saat repair
            "apt-get clean; touch /var/lib/devshell/.dpkgfix; fi; " +
            // R-07 sisa (verifikasi 17 Nov): bersihkan cache warisan tiap sesi —
            // .deb lama (bisa ratusan MB) ikut lenyap; .deb baru tetap auto-clean
            "apt-get clean >/dev/null 2>&1; " +
            // v1.63 code89 (audit 18 Des BUG-3): Essentials bawaan sesi
            // pertama — sekali berhasil ditandai .essentials; gagal
            // jaringan dicoba lagi maks 3 sesi lalu berhenti (manual via
            // tab PLUGIN kapan pun). Update dibatasi 120 dtk.
            "if [ ! -e /var/lib/devshell/.essentials ] || ! python3 -c 'import ensurepip' 2>/dev/null; then _ea=\\\$(cat /var/lib/devshell/.essentials-try 2>/dev/null || echo 0); case \\\$_ea in ''|*[!0-9]*) _ea=0;; esac; if [ \\\$_ea -lt 3 ]; then _ea=\\\$((_ea+1)); echo \\\$_ea > /var/lib/devshell/.essentials-try; echo '>> sesi pertama: memasang DevShell Essentials (sekali saja, butuh internet)...'; if DEBIAN_FRONTEND=noninteractive DEBCONF_NONINTERACTIVE_SEEN=true timeout -k 10 120 apt-get update < /dev/null && (timeout -k 30 300 apt-get -y --fix-broken install </dev/null >/dev/null 2>&1 || true) && DEBIAN_FRONTEND=noninteractive DEBCONF_NONINTERACTIVE_SEEN=true timeout -k 30 900 apt-get install -y wget unzip zip htop tmux screen sqlite3 rsync ncdu bind9-dnsutils net-tools netcat-traditional 7zip man-db lsof file python3-pip python3.14-venv < /dev/null; then touch /var/lib/devshell/.essentials; apt-get clean >/dev/null 2>&1; echo '>> Essentials terpasang penuh — terminal lengkap'; else echo '>> Essentials gagal (jaringan?) — dicoba lagi sesi berikut; manual kapan pun: tab PLUGIN > DevShell Essentials'; fi; fi; fi; " +
            "if dpkg --audit 2>/dev/null | grep -q .; then " +
            "echo '>> dpkg masih kotor (lihat pesan di atas) — coba lagi atau apt-get -f install'; " +
            "else printf '\\033[2J\\033[H'; fi; " +
            // v1.59 (permintaan user): ~/storage di-setup OTOMATIS tiap sesi —
            // tanpa perintah manual. Begitu izin storage diizinkan, tautan
            // emulated/shared/downloads/dll + microSD langsung ada.
            "mkdir -p /root/storage; " +
            "if [ -d /storage/emulated/0 ]; then ln -sfn /storage/emulated/0 /root/storage/emulated; else ln -sfn /sdcard /root/storage/emulated; fi; " +
            "ln -sfn /sdcard /root/storage/shared; " +
            "for pair in downloads:Download dcim:DCIM pictures:Pictures movies:Movies music:Music documents:Documents podcasts:Podcasts recordings:Recordings; do " +
            "_n=\\\${pair%%:*}; _d=\\\${pair##*:}; " +
            "mkdir -p /sdcard/\\\$_d 2>/dev/null; ln -sfn /sdcard/\\\$_d /root/storage/\\\$_n; done; " +
            "_msd=; for d in /storage/*-*; do case \\\$d in /storage/*-*) if [ -d \\\$d ]; then _msd=\\\$d; break; fi ;; esac; done; " +
            "case \\\$_msd in '') ;; *) ln -sfn \\\$_msd /root/storage/microsd; " +
            "echo '>> microSD terdeteksi: baca ~/storage/microsd'; " +
            "_own=\\\$_msd/Android/data/id.devtools.mobile/files; " +
            "if mkdir -p \\\$_own 2>/dev/null && [ -d \\\$_own ]; then ln -sfn \\\$_own /root/storage/external-1; echo '>> tulis aman di kartu: ~/storage/external-1'; fi ;; esac; "
        // mode plugin: dipakai sekali di sini. PENTING: payload masuk ke dalam
        // bash -c "..." (tanda kutip ganda) → WAJIB bebas tanda kutip ganda;
        // \$ dibiarkan lewat ke bash dalam (dievaluasi di dalam rootfs).
        // FIX (laporan user + opencode issue #54267 & #50672): managed service
        // opencode memakai port TETAP 49374 — sisa proses lama (sesi dibunuh
        // Android, prosesnya tinggal) masih pegang port → "Managed service
        // port ... already in use". Bersihkan sisa proses (KECUALI rantai
        // proses sesi ini — pkill -f polos akan bunuh diri!) lalu service
        // baru pakai port acak.
        val ocClean =
            "_my=\\\$\$; _pids=\\\$_my; _cur=\\\$_my; " +
            "while :; do _cur=\\\$(awk '/^PPid:/{print \\\$2}' /proc/\\\$_cur/status 2>/dev/null); " +
            "case \\\$_cur in ''|1) break;; esac; _pids=\\\$_pids' '\\\$_cur; done; " +
            "for _d in /proc/[0-9]*; do _p=\\\${_d#/proc/}; " +
            "echo \\\$_pids | grep -qw \\\$_p 2>/dev/null && continue; " +
            "_c=\\\$(tr '\\000' ' ' < \\\$_d/cmdline 2>/dev/null); " +
            "case \\\$_c in *opencode*) kill -9 \\\$_p 2>/dev/null;; esac; done; sleep 0.3; "
        val mode = startMode; startMode = null
        // jalur resmi: installer opencode.ai (unduh biner ke ~/.opencode/bin).
        // RINGAN & cocok dgn pengalaman user: jalur ini lancar di distro proot
        // lain; npm + postinstall-nya justru pernah macet di sini.
        val inner = when (mode) {
            "opencode" -> dpkgFix +
                "echo '>> membersihkan sisa proses opencode lama...'; " + ocClean +
                "PATH=/root/.opencode/bin:\\\$PATH; export PATH; " +
                // FIX port 49374 (opencode #54267/#50672): service baru = port
                // acak biar tak bentrok dgn registrasi lama (service.json)
                "opencode service set port \\\$((20000 + RANDOM % 20000)) >/dev/null 2>&1; " +
                // BUG-19 (laporan user): dulu `exec opencode` — opencode
                // MENGGANTIKAN shell, jadi keluar dari TUI (termasuk Ctrl+C)
                // = tidak ada shell lagi = seluruh sesi tertutup. Sekarang
                // opencode jalan sebagai ANAK bash: keluar = balik ke prompt,
                // sesi tetap hidup (ala Termux).
                "if command -v opencode >/dev/null 2>&1; then clear; opencode; echo; echo '>> opencode ditutup — kamu balik ke shell (sesi tetap hidup)'; " +
                "else echo '>> opencode belum terpasang — buka tab PLUGIN → PASANG'; fi; " +
                "exec bash --login -i"
            "opencode_install" -> dpkgFix +
                "echo '>> memasang opencode — installer resmi (biner ±78 MB lewat GitHub).'; " +
                "echo '>> 0% lebih dari 5 menit = jalur GitHub lambat → otomatis pindah npm.'; " +
                "ok=0; " +
                "if apt-get update && apt-get install -y curl tar && " +
                // timeout keras: throttle bentuknya HANG (tidak pernah exit) —
                // tanpa ini fallback npm tidak pernah kebagian
                "if ! curl -fsSL https://opencode.ai/v2/install | timeout -k 15 300 bash; then curl -fsSL https://opencode.ai/install | timeout -k 15 300 bash; fi; " +
                "then ok=1; fi; " +
                "if [ \\\$ok = 0 ]; then " +
                "echo '>> installer resmi gagal/lambat (GitHub dibatasi ISP?) — mencoba npm...'; " +
                // nama paket resmi @opencode/cli — postinstall WAJIB diizinkan,
                // kalau diblokir opencode error 'postinstall script was not run'
                "if apt-get update && apt-get install -y nodejs npm && " +
                "npm install -g @opencode/cli --allow-scripts=@opencode/cli; then ok=1; fi; fi; " +
                "if [ \\\$ok = 1 ]; then " +
                "grep -q .opencode/bin /root/.bashrc 2>/dev/null || " +
                "echo 'export PATH=/root/.opencode/bin:\\\$PATH' >> /root/.bashrc; " +
                "PATH=/root/.opencode/bin:\\\$PATH; export PATH; " +
                "echo '>> opencode terpasang di:'; command -v opencode; " +
                "opencode --version; " +
                "echo '>> kembali ke plugin — tombolnya sekarang JALANKAN'; " +
                "else echo '>> pemasangan gagal — lihat pesan di atas'; fi; " +
                "exec bash --login -i"
            "opencode_uninstall" -> dpkgFix +
                "echo '>> membersihkan sisa proses opencode lama...'; " + ocClean +
                "echo '>> menghapus opencode...'; " +
                "npm uninstall -g @opencode/cli 2>/dev/null; " +
                "rm -f /root/.opencode/bin/opencode /usr/local/bin/opencode; " +
                "echo '>> opencode dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"
            "opencode_update" -> dpkgFix +
                "echo '>> membersihkan sisa proses opencode lama...'; " + ocClean +
                "echo '>> memperbarui opencode — installer resmi (0% > 5 menit → npm otomatis).'; " +
                "ok=0; " +
                "if command -v curl >/dev/null 2>&1 || " +
                "{ apt-get update && apt-get install -y curl tar; }; then " +
                "if if ! curl -fsSL https://opencode.ai/v2/install | timeout -k 15 300 bash; then curl -fsSL https://opencode.ai/install | timeout -k 15 300 bash; fi; then ok=1; fi; fi; " +
                "if [ \\\$ok = 0 ]; then " +
                "echo '>> installer resmi gagal/lambat — mencoba npm...'; " +
                "if apt-get update && apt-get install -y nodejs npm && " +
                "npm install -g @opencode/cli@latest --allow-scripts=@opencode/cli; then ok=1; fi; fi; " +
                "if [ \\\$ok = 1 ]; then " +
                "PATH=/root/.opencode/bin:\\\$PATH; export PATH; " +
                "echo '>> versi sekarang:'; command -v opencode; opencode --version; " +
                "else echo '>> pembaruan gagal — memakai versi yang ada'; fi; " +
                "exec bash --login -i"
            else ->
                // mode generik toko plugin: "pkg:<id>:install|uninstall|run"
                if (mode?.startsWith("pkg:") == true) pkgPluginInner(mode, dpkgFix)
                else dpkgFix + "exec bash --login -i"
        }
        // P0.1/P0.2 audit 16 Nov: toggle proot (default OFF = perilaku lama)
        val dsp = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
        // v1.63: safe-mode (crash-loop terdeteksi) — jalur paling terbukti
        if (safeModeNext) RootfsState.log("safe-mode: toggle compat/perf sesi ini diabaikan")
        // v1.62 Shizuku (opsional): siapkan rish di guest + bind /system &
        // /apex agar app_process (bionic) bisa dieksekusi dari dalam proot
        // utk shim devshell-shizuku. Tanpa toggle: perilaku lama 100%.
        if (dsp.getBoolean("shizukuOn", true)) {
            ShizukuKit.extractRish(this)
            // hasil tes device 17 Nov: app_process butuh SELAIN /system —
            // libhwui → vendor HAL (mbrain) = /vendor /odm; konfigurasi
            // namespace linker Android 11+ = /linkerconfig; /system_ext.
            // /dev/binder sudah lewat bind /dev.
            for (d in listOf("system", "apex", "vendor", "odm",
                             "linkerconfig", "system_ext"))
                File(rootfsDir, d).mkdirs()
            // v1.63 audit agent lapis 4: ART butuh dalvik-cache bisa ditulis
            try { File(rootfsDir, "data/dalvik-cache/arm64").mkdirs() } catch (_: Throwable) {}
            // hasil tes 17 Nov #2: linker gagal baca /linkerconfig/ld.config.txt
            // → libnativeloader.so (pindah ke apex art sejak Android 12) tidak
            // ketemu. Salin config ke rootfs — isi absolutnya tetap valid di
            // guest karena dir yang dirujuk ikut ter-bind.
            try {
                val src = File("/linkerconfig/ld.config.txt")
                if (src.canRead()) {
                    val dst = File(rootfsDir, "linkerconfig/ld.config.txt")
                    src.copyTo(dst, overwrite = true)
                    dst.setReadable(true, false)
                }
            } catch (_: Throwable) {}
        }
        val script = "while true; do\n" +
            "'" + prootPath + "' --link2symlink --kill-on-exit -0 " +
            // P0.2 audit: extension opsional — toggle "Kompatibilitas maks"
            (if (!safeModeNext && dsp.getBoolean("prootCompat", false))
                "--sysvipc --ashmem-memfd " else "") +
            "--rootfs='" +
            rootfsDir.absolutePath + "' --cwd=/root " +
            "--bind=/dev --bind=/proc --bind=/sys --bind=/sdcard --bind=/storage " +
            // BUG-01 (retest 17 Nov): /dev/shm tidak ada → python multiprocessing
            // mati (sem_open hardcodes /dev/shm). Dir milik app di-bind ke sana.
            "--bind='" + KaliPaths.shmDir.apply { mkdirs() }.absolutePath + ":/dev/shm' " +
            "--bind=/dev/null:/sys/fs/selinux " +
            // v1.62: bind host /system & /apex — HANYA bila toggle Shizuku ON
            (if (dsp.getBoolean("shizukuOn", true))
                "--bind=/system --bind=/apex --bind=/vendor --bind=/odm " +
                "--bind=/linkerconfig --bind=/system_ext " else "") +
            "'" + bashPath + "' -c \"" + inner + "\"\n" +
            "lw=\$(cat '" + kxpwd + "' 2>/dev/null)\n" +
            "if [ \"\$lw\" = \"/root\" ] || [ -z \"\$lw\" ]; then break; fi\n" +
            "echo '(cwd terakhir '\"\$lw\"' — kembali ke /root)'\n" +
            "done\n" +
            "rc=\$?\n" +
            "echo\n" +
            "echo \"=== shell exit code: \$rc ===\"\n" +
            "exit \$rc\n"

        val args = arrayOf("/system/bin/sh", "-c", script)

        // P0.1 audit 16 Nov: PROOT_NO_SECCOMP=1 = ptrace penuh → exec 43 ms.
        // Toggle "Mode performa" di Pengaturan menghapusnya (seccomp aktif →
        // exec bisa 5–7× lebih cepat). DEFAULT OFF: perilaku lama yang sudah
        // terbukti jalan di semua perangkat — user yang aktifkan, A/B test
        // dgn: time (for i in $(seq 300); do /bin/true; done)
        val env = mutableListOf(
            "LD_LIBRARY_PATH=" + KaliPaths.libDir.absolutePath,
            "PROOT_LOADER=" + loader,
            "PROOT_TMP_DIR=" + KaliPaths.prootTmpDir.absolutePath,
            "HOME=/root",
            "TERM=xterm-256color",
            "SHELL=/bin/bash",
            "USER=root",
            "PATH=/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin",
            "LANG=C.UTF-8",
            "COLORTERM=truecolor",
            // P0.7 audit: batasi arena malloc — RAM 4–8 GB, node/java sering
            // bikin fragmentasi besar
            "MALLOC_ARENA_MAX=2"
        )
        if (safeModeNext || !dsp.getBoolean("perfSeccomp", false)) env.add("PROOT_NO_SECCOMP=1")

        return TerminalSession(
            "/system/bin/sh", filesDir.absolutePath, args, env.toTypedArray(), null, this
        ).also {
            // sesi dari plugin diberi nama sendiri di drawer, bukan "Terminal 1"
            if (mode != null) RootfsState.sessionNames[it] =
                if (mode.startsWith("pkg:")) mode.split(":")[1] else "opencode"
        }
    }

    /** payload sesi utk mode "pkg:<id>:install|uninstall|run" — tools apt &
        tools GitHub (payload cara resmi README-nya dari PluginRegistry).
        PENTING: payload masuk ke bash -c "..." → WAJIB bebas kutip-ganda;
        \\\$ → \$ (bash dalam rootfs). */
    private fun pkgPluginInner(mode: String, dpkgFix: String): String {
        val parts = mode.split(":")
        val pl = PluginRegistry.byId(parts.getOrNull(1) ?: "")
        val pkgs = pl.pkgs.joinToString(" ")
        val cmd = pl.pkgs.firstOrNull() ?: pl.id
        return when (parts.getOrNull(2)) {
            "uninstall" -> dpkgFix + (pl.uninstallCmd
                ?: ("echo '>> menghapus " + pl.name + " (apt purge)...'; " +
                "apt-get purge -y " + pkgs + "; apt-get autoremove -y; " +
                "echo '>> selesai — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"))
            "run" -> dpkgFix + (pl.runCmd
                ?: ("if command -v " + cmd + " >/dev/null 2>&1; then clear; exec " + cmd + "; fi; " +
                "echo '>> " + pl.name + " belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"))
            else -> dpkgFix + (pl.installCmd
                ?: ((if (pl.big)
                    "echo '>> MEMASANG " + pl.name + " — PAKET BESAR (butuh ruang & waktu). JANGAN tutup app.'; "
                else
                    "echo '>> memasang " + pl.name + " (apt — cara Kali Linux asli)...'; ") +
                // code93: sembuhkan pin versi lib inti dulu (fix-broken),
                // baru pasang paket — rootfs lama vs rolling repo.
                "apt-get update; DEBIAN_FRONTEND=noninteractive apt-get -y --fix-broken install </dev/null >/dev/null 2>&1; DEBIAN_FRONTEND=noninteractive apt-get install -y " + pkgs + " </dev/null; " +
                "if command -v " + cmd + " >/dev/null 2>&1; then " +
                "echo '>> " + pl.name + " terpasang — cek versi:'; " +
                cmd + " --version 2>/dev/null | head -1 || true; " +
                "echo '>> kembali ke plugin — tombolnya sekarang JALANKAN'; " +
                "else echo '>> pemasangan gagal — lihat pesan apt di atas'; fi; " +
                "exec bash --login -i"))
        }
    }

    // ==================== drawer ala Termux ====================

    /** panel geser kiri: gear di atas → daftar sesi → EXIT → tombol keyboard & sesi baru.
     *  Termua-style: semua background HITAM, semua font PUTIH. */
    private fun buildDrawer(): LinearLayout {
        val dm = resources.displayMetrics
        val pad = (16 * dm.density).toInt()
        val v = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }
        // header: wordmark · gear (kanan) — gear kiri dihapus (v1.55, permintaan
        // user: tombol pengaturan sudah ada di kanan, dobel membingungkan)
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(pad, pad, pad, pad)
        }
        header.addView(TextView(this).apply {
            val s = android.text.SpannableString("DevShell")
            s.setSpan(android.text.style.ForegroundColorSpan(Color.WHITE), 0, 3, 0)
            s.setSpan(android.text.style.ForegroundColorSpan(0xFF5C5CFF.toInt()), 3, 8, 0)
            text = s
            textSize = 20f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        // tombol PENGATURAN (pengganti puzzle) — plugin cukup lewat tab PLUGIN
        header.addView(android.widget.ImageView(this).apply {
            setImageResource(R.drawable.ic_gear)
            imageTintList = android.content.res.ColorStateList.valueOf(0xFF5C5CFF.toInt())
            setPadding((10 * dm.density).toInt(), (4 * dm.density).toInt(),
                (4 * dm.density).toInt(), (4 * dm.density).toInt())
            setOnClickListener {
                drawer?.closeDrawer(Gravity.START)
                startActivity(Intent(this@TerminalActivity, SettingsActivity::class.java))
            }
        }, LinearLayout.LayoutParams((32 * dm.density).toInt(), (32 * dm.density).toInt()))
        v.addView(header)
        // penanda versi (dinamis) — bukti build mana yang terpasang
        val vName = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
        } catch (_: Throwable) { "?" }
        v.addView(TextView(this).apply {
            text = "v$vName"
            setTextColor(Color.GRAY)
            textSize = 11f
            typeface = Typeface.MONOSPACE
            setPadding(pad, 0, pad, 0)
        })

        // tab drawer: SESSI | PLUGIN — klik plugin membuka halaman plugin/readme
        val tabRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(pad, 0, pad, 0)
            setBackgroundColor(Color.BLACK)
        }
        fun tabBtn(label: String, idx: Int, icon: Int): android.widget.LinearLayout =
            android.widget.LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(pad, pad / 2, pad, pad / 2)
                val on = drawerTab == idx
                background = when {
                    on -> android.graphics.drawable.GradientDrawable().apply {
                        setColor(0x225C5CFF)
                        cornerRadius = 8 * dm.density
                    }
                    else -> null
                }
                addView(android.widget.ImageView(this@TerminalActivity).apply {
                    setImageResource(icon)
                    imageTintList = android.content.res.ColorStateList.valueOf(
                        if (on) 0xFF5C5CFF.toInt() else Color.GRAY)
                }, LinearLayout.LayoutParams(
                    (14 * dm.density).toInt(), (14 * dm.density).toInt()).also {
                    it.setMargins(0, 0, (5 * dm.density).toInt(), 0)
                })
                addView(TextView(this@TerminalActivity).apply {
                    text = label
                    textSize = 13f
                    typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                    setTextColor(if (on) 0xFF5C5CFF.toInt() else Color.WHITE)
                })
                setOnClickListener {
                    drawerTab = idx
                    // bangun ulang isi tab dgn tanda aktif yang benar
                    tabRow.removeAllViews(); tabRow.addView(tabBtn(
                        getString(R.string.tab_sessions), 0, R.drawable.ic_term))
                    tabRow.addView(tabBtn(
                        getString(R.string.tab_plugins), 1, R.drawable.ic_puzzle))
                    sessionList?.visibility =
                        if (idx == 0) android.view.View.VISIBLE else android.view.View.GONE
                    pluginPane?.visibility =
                        if (idx == 1) android.view.View.VISIBLE else android.view.View.GONE
                    if (idx == 1) refreshPluginPane()
                }
            }
        tabRow.addView(tabBtn(getString(R.string.tab_sessions), 0, R.drawable.ic_term))
        tabRow.addView(tabBtn(getString(R.string.tab_plugins), 1, R.drawable.ic_puzzle))
        v.addView(tabRow)

        // daftar sesi (scrollable) — tab SESSI
        sessionList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }
        val sc = android.widget.ScrollView(this)
        sc.setBackgroundColor(Color.BLACK)
        sc.addView(sessionList)
        // tab PLUGIN — daftar plugin (opencode bawaan)
        pluginPane = buildPluginPane()
        val paneWrap = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        paneWrap.addView(sc)
        paneWrap.addView(pluginPane)
        v.addView(paneWrap, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        pluginPane?.visibility =
            if (drawerTab == 1) android.view.View.VISIBLE else android.view.View.GONE

        // jumlah sesi + tombol EXIT
        sessCountView = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 13f
            typeface = Typeface.MONOSPACE
            setPadding(pad, pad / 2, pad, pad / 2)
        }
        v.addView(sessCountView)
        v.addView(Button(this).apply {
            text = getString(R.string.exit_btn)
            isAllCaps = true
            backgroundTintList = android.content.res.ColorStateList.valueOf(Color.BLACK)
            setTextColor(Color.WHITE)
            setOnClickListener { confirmExitIfRunning() }   // v1.58: konfirmasi bila ada proses jalan
        }, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).apply { setMargins(pad, 0, pad, 0) })

        // baris bawah: KEYBOARD (toggle bar tambahan) + SESI BARU
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(pad, pad / 2, pad, pad)
            setBackgroundColor(Color.BLACK)
        }
        fun dBtn(label: String, act: () -> Unit) = Button(this, null, android.R.attr.buttonBarButtonStyle).apply {
            text = label
            isAllCaps = true
            setTextColor(Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(Color.BLACK)
            setOnClickListener { act() }
        }
        row.addView(dBtn(getString(R.string.keyboard_btn)) {
            val sp = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            val nowOn = !(keysBar?.visibility == android.view.View.VISIBLE)
            keysBar?.visibility = if (nowOn) android.view.View.VISIBLE else android.view.View.GONE
            sp.edit().putBoolean("keysBarOn", nowOn).apply()
            drawer?.closeDrawer(Gravity.START)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).apply {
            setMargins(0, 0, pad / 2, 0)
        })
        row.addView(dBtn(getString(R.string.new_session_btn)) {
            drawer?.closeDrawer(Gravity.START)
            newSession()
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).apply {
            setMargins(pad / 2, 0, 0, 0)
        })
        v.addView(row)
        // v1.62: SHELL SHIZUKU — sesi bionic tanpa proot, uid 2000 (opsional)
        shizukuRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(pad, 0, pad, pad / 2)
            setBackgroundColor(Color.BLACK)
        }
        shizukuRow?.addView(dBtn(getString(R.string.shizuku_session_btn)) {
            drawer?.closeDrawer(Gravity.START)
            newShizukuSession()
        }, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT))
        shizukuRow?.visibility = if (getSharedPreferences("devshell",
                Activity.MODE_PRIVATE).getBoolean("shizukuOn", true))
            android.view.View.VISIBLE else android.view.View.GONE
        v.addView(shizukuRow)
        // kredit pembuat — kecil & tidak mengganggu (permintaan user)
        v.addView(TextView(this).apply {
            text = "DevShell · by Wanz Xploit"
            setTextColor(0xFF565B63.toInt())
            textSize = 10f
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, (10 * dm.density).toInt())
        })
        refreshDrawer()
        return v
    }

    /** tab PLUGIN di drawer: "toko plugin" ala VSCode/Acode — 2 kategori:
        TERINSTALL & BELUM TERINSTALL. Klik kartu → halaman detail;
        tombol kanan → aksi cepat (JALANKAN / PASANG). */
    private fun buildPluginPane(): android.widget.ScrollView {
        val pad = (16 * resources.displayMetrics.density).toInt()
        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(Color.BLACK)
        }
        inner.addView(pluginSearchBox())
        inner.addView(pluginCategory(true))    // terinstall
        inner.addView(pluginCategory(false))   // belum terinstall
        return android.widget.ScrollView(this).apply {
            setBackgroundColor(Color.BLACK)
            addView(inner)
        }
    }

    /** satu seksi kategori: judul + kartu-kartu plugin-nya */
    private fun pluginCategory(installed: Boolean, cache: Map<String, Boolean>? = null): LinearLayout {
        val dm = resources.displayMetrics
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        val items = PluginRegistry.all.filter {
            (cache?.get(it.id) ?: PluginRegistry.installed(it)) == installed && pluginMatches(it)
        }
        if (items.isEmpty()) return box
        box.addView(TextView(this).apply {
            text = getString(
                if (installed) R.string.plugin_installed else R.string.plugin_not_installed
            ).uppercase() + "  ·  " + items.size
            setTextColor(if (installed) 0xFF4ADE80.toInt() else 0xFF9AA0A6.toInt())
            textSize = 11f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            setPadding(0, (10 * dm.density).toInt(), 0, (6 * dm.density).toInt())
        })
        items.forEach { pl -> box.addView(pluginCard(pl, cache?.get(pl.id))) }
        return box
    }

    /** kartu satu plugin: avatar + nama + badge resmi + deskripsi singkat +
        tombol kanan (JALANKAN kalau terpasang, PASANG kalau belum —
        install penuh & uninstall tetap di halaman detail) */
    private fun pluginCard(pl: PluginRegistry.Plugin, knownInstalled: Boolean? = null): LinearLayout {
        val dm = resources.displayMetrics
        val installed = knownInstalled ?: PluginRegistry.installed(pl)
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = GradientDrawable().apply {
                setColor(0xFF0D0F0D.toInt())
                setStroke((1 * dm.density).toInt(), 0xFF1E2226.toInt())
                cornerRadius = 10 * dm.density
            }
            setPadding((14 * dm.density).toInt(), (14 * dm.density).toInt(),
                (14 * dm.density).toInt(), (14 * dm.density).toInt())
            setOnClickListener {
                drawer?.closeDrawer(Gravity.START)
                startActivity(Intent(this@TerminalActivity, PluginActivity::class.java)
                    .putExtra("pid", pl.id))
            }
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0, 0, 0, (8 * dm.density).toInt())
            }
        }
        // baris atas: avatar + nama (+ badge resmi) + tombol aksi
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(avatarView(pl),
            LinearLayout.LayoutParams((27 * dm.density).toInt(), (24 * dm.density).toInt()).apply {
                setMargins(0, 0, (12 * dm.density).toInt(), 0)
            })
        top.addView(TextView(this).apply {
            text = pl.name
            setTextColor(Color.WHITE)
            textSize = 16f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        if (pl.official) top.addView(android.widget.ImageView(this).apply {
            // badge verified — bentuk "patch" Bootstrap Icons (MIT, twbs/icons)
            setImageResource(R.drawable.ic_verified)
        }, LinearLayout.LayoutParams((16 * dm.density).toInt(), (16 * dm.density).toInt()).apply {
            setMargins(0, 0, (10 * dm.density).toInt(), 0)
        })
        if (installed) top.addView(Button(this, null, android.R.attr.buttonBarButtonStyle).apply {
            // tombol di kartu drawer = JALANKAN SAJA (permintaan user: PASANG
            // hanya di halaman detail, biar user baca fungsi & pembuatnya dulu)
            text = getString(R.string.plugin_run)
            isAllCaps = true
            setTextColor(0xFF5C5CFF.toInt())
            setOnClickListener { v ->
                v.isClickable = false   // sesi dibuat lewat onNewIntent — anti dobel-klik
                drawer?.closeDrawer(Gravity.START)
                startActivity(Intent(this@TerminalActivity, TerminalActivity::class.java)
                    .putExtra("mode",
                        if (pl.id == "opencode") "opencode" else "pkg:" + pl.id + ":run")
                    .addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT))
            }
        })
        card.addView(top)
        // baris kedua: status + deskripsi singkat fungsi tool
        card.addView(TextView(this).apply {
            text = getString(
                if (installed) R.string.plugin_installed else R.string.plugin_not_installed
            ) + "  ·  " + pl.desc
            setTextColor(0xFF9AA0A6.toInt())
            textSize = 11f
            typeface = Typeface.MONOSPACE
            setPadding(0, (8 * dm.density).toInt(), 0, 0)
        })
        return card
    }

    /** avatar plugin: logo asli opencode → ikon resmi Kali (menu-icons,
        repo kalilinux/packages/kali-menu) → avatar-huruf berwarna kalau
        tool tidak punya ikon resmi */
    private fun avatarView(pl: PluginRegistry.Plugin): android.view.View {
        if (pl.id == "opencode")
            return android.widget.ImageView(this).apply {
                setImageResource(R.drawable.opencode_logo)
            }
        if (pl.icon.isNotEmpty()) {
            val rid = resources.getIdentifier(pl.icon, "drawable", packageName)
            if (rid != 0) return android.widget.ImageView(this).apply {
                setImageResource(rid)
            }
        }
        val dm = resources.displayMetrics
        val hue = (pl.id.hashCode() and 0x7F) * 360 / 127
        val color = android.graphics.Color.HSVToColor(
            floatArrayOf(hue.toFloat(), 0.55f, 0.55f))
        return TextView(this).apply {
            text = pl.name.take(1).uppercase()
            setTextColor(Color.WHITE)
            textSize = 12f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            background = GradientDrawable().apply {
                setColor(color)
                cornerRadius = 8 * dm.density
            }
        }
    }

    /** code103: kolom cari plugin — dibuat sekali, dipertahankan antar
     *  refresh agar fokus & posisi kursor saat mengetik tidak hilang. */
    private fun pluginSearchBox(): android.widget.EditText {
        pluginSearchBox?.let { return it }
        val dm = resources.displayMetrics
        val et = android.widget.EditText(this).apply {
            hint = getString(R.string.plugin_search_hint)
            setHintTextColor(0xFF5A5A5A.toInt())
            setTextColor(Color.WHITE)
            textSize = 13f
            typeface = Typeface.MONOSPACE
            isSingleLine = true
            setPadding((14 * dm.density).toInt(), (10 * dm.density).toInt(),
                (14 * dm.density).toInt(), (10 * dm.density).toInt())
            background = GradientDrawable().apply {
                setColor(0xFF0D0F0D.toInt())
                setStroke((1 * dm.density).toInt(), 0xFF5C5CFF.toInt())
                cornerRadius = 12 * dm.density
            }
            setOnEditorActionListener { _, _, _ -> true }
        }
        et.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                pluginQuery = s?.toString()?.trim()?.lowercase() ?: ""
                // code105: debounce 160ms — daftar dibangun ulang sekali
                // setelah jeda mengetik, bukan di setiap huruf
                searchPending?.let { searchHandler.removeCallbacks(it) }
                val r = Runnable { refreshPluginPane() }
                searchPending = r
                searchHandler.postDelayed(r, 160)
            }
        })
        et.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).apply {
            setMargins(0, 0, 0, (10 * dm.density).toInt())
        }
        pluginSearchBox = et
        return et
    }

    private fun pluginMatches(pl: PluginRegistry.Plugin): Boolean {
        val q = pluginQuery
        return q.isEmpty() || pl.name.lowercase().contains(q) ||
            pl.id.lowercase().contains(q) || pl.desc.lowercase().contains(q)
    }

    /** isi tab plugin dibangun ulang (dipanggil onResume + klik tab) */
    private fun refreshPluginPane() {
        val pane = pluginPane ?: return
        (pane.getChildAt(0) as? LinearLayout)?.let { inner ->
            val search = pluginSearchBox()
            if (inner.indexOfChild(search) < 0) inner.addView(search, 0)
            else if (inner.indexOfChild(search) > 0) {
                inner.removeView(search); inner.addView(search, 0)
            }
            // searchBox tidak disentuh: fokus mengetik aman
            while (inner.childCount > 1) inner.removeViewAt(1)
            if (pluginQuery.isNotEmpty() &&
                PluginRegistry.all.none { pluginMatches(it) }) {
                inner.addView(TextView(this).apply {
                    text = getString(R.string.plugin_search_empty)
                    setTextColor(0xFF9AA0A6.toInt())
                    textSize = 13f
                    typeface = Typeface.MONOSPACE
                    setPadding(0, (16 * resources.displayMetrics.density).toInt(), 0, 0)
                })
            } else {
                val cache = PluginRegistry.all.associate {
                    it.id to PluginRegistry.installed(it)
                }
                inner.addView(pluginCategory(true, cache))
                inner.addView(pluginCategory(false, cache))
            }
        }
    }

    /** perbarui daftar sesi + hitungan di drawer */
    private fun refreshDrawer() {
        val list = sessionList ?: return
        list.removeAllViews()
        val pad = (16 * resources.displayMetrics.density).toInt()
        if (sessions.isEmpty()) {
            list.addView(TextView(this).apply {
                text = getString(R.string.no_sessions)
                setTextColor(Color.WHITE)
                setPadding(pad, pad / 2, pad, pad / 2)
            })
        } else {
            sessions.forEachIndexed { i, s ->
                val active = i == current
                list.addView(TextView(this).apply {
                    text = (if (active) "● " else "○ ") +
                        (RootfsState.sessionNames[s]
                            ?: getString(R.string.terminal_n, i + 1)) +
                        if (s.isRunning) "" else getString(R.string.suffix_exited)
                    setTextColor(Color.WHITE)
                    typeface = if (active) Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                               else Typeface.MONOSPACE
                    setPadding(pad, pad / 2, pad, pad / 2)
                    setOnClickListener { switchTo(i) }
                    // tekan-lama = ganti nama sesi
                    setOnLongClickListener { renameDialog(i); true }
                })
            }
        }
        sessCountView?.text = getString(R.string.active_sessions, sessions.size)
        // v1.62: bar SHELL SHIZUKU ikut status toggle terbaru
        shizukuRow?.visibility = if (getSharedPreferences("devshell",
                Activity.MODE_PRIVATE).getBoolean("shizukuOn", true))
            android.view.View.VISIBLE else android.view.View.GONE
    }

    /** tampilkan sesi ke-i di terminal */
    private fun switchTo(i: Int) {
        if (i < 0 || i >= sessions.size) return
        current = i
        session = sessions[i]
        attached = false
        attachTo(sessions[i])
        refreshDrawer()
        drawer?.closeDrawer(Gravity.START)
    }

    /** pengaturan = layar penuh bertab (Pengaturan/Perizinan/Lisensi/Tentang) */
    /** pasang session ke terminalView (tunggu ukuran kalau perlu) */


    /** leluhur: banner kali-motd off + neofetch asli diinstal lalu tampil di login */
    private fun ensureHomeConfig(dl: java.io.File?) {
        try {
            val home = File(KaliPaths.rootfsDir, "root")
            // 1) matikan banner "Message from Kali developers" (kali-motd cek ~/.hushlogin)
            File(home, ".hushlogin").createNewFile()
            File(home, ".local/share/kali-motd/disable-all").let { f ->
                f.parentFile?.mkdirs()
                f.createNewFile()
            }
            // v1.63: stempel versi app di rootfs — dibaca devshell-doctor
            // (diagnosa satu pandangan: app versi berapa yang menulis shim).
            try {
                File(KaliPaths.rootfsDir, "etc/devshell-version").writeText(
                    BuildConfig.VERSION_NAME + " (" + BuildConfig.VERSION_CODE + ")\n")
            } catch (_: Throwable) {}
            // 1b) tala jaringan — berlaku juga utk rootfs lama (dijalankan tiap sesi):
            //   • DNS single-request: lookup A/AAAA tidak paralel — router yang
            //     membuang paket AAAA membuat tiap lookup nyangkut berkali-kali
            //     (penyebab klasik "apt/curl lambat padahal browser cepat").
            //   • apt paksa IPv4 (route IPv6 setengah jalan) + retry + conffile tak
            //     pernah berhenti minta jawaban.
            // T-4 (audit): resolv.conf TIDAK ditimpa lagi kalau sudah ada —
            // config user (DNS lokal/VPN/Private DNS) dihormati.
            try {
                val dns = File(KaliPaths.rootfsDir, "etc/resolv.conf")
                dns.parentFile?.mkdirs()
                if (!dns.exists()) dns.writeText(
                    "nameserver 8.8.8.8\nnameserver 1.1.1.1\nnameserver 9.9.9.9\n" +
                    "options timeout:2 attempts:3 single-request\n")
            } catch (_: Throwable) {}
            try {
                // gai.conf: SEMUA app di rootfs (curl/wget/gh dst.) preferensi IPv4 —
                // bukan cuma apt. Route IPv6 setengah jalan membuat koneksi nyangkut.
                File(KaliPaths.rootfsDir, "etc/gai.conf").writeText(
                    "label  ::1/128       0\n" +
                    "label  ::/0          1\n" +
                    "label  2002::/16     2\n" +
                    "label  ::/96         3\n" +
                    "label  ::ffff:0:0/96 4\n" +
                    "precedence ::1/128       50\n" +
                    "precedence ::/0          40\n" +
                    "precedence 2002::/16     30\n" +
                    "precedence ::/96         20\n" +
                    "precedence ::ffff:0:0/96 100\n")
            } catch (_: Throwable) {}
            // T-1/T-2/R-1 (audit): profil bash bawaan tar rootfs (warisan NetHunter):
            //  • "stty columns 80" memaksa SEMUA shell 80 kolom → TUI (vim/htop/
            //    opencode) rusak di layar lebar. Dibuang; ukuran pty dari app.
            //  • .profile me-source .bashrc lagi (dobel dgn .bash_profile). Dinetralkan.
            //  • PATH :/system/xbin:/system/bin tidak ada di dalam rootfs. Dibuang.
            try {
                val bp = File(KaliPaths.rootfsDir, "root/.bash_profile")
                if (bp.exists()) {
                    val t = bp.readText()
                    if (t.contains("stty columns 80")) bp.writeText(
                        t.replace(Regex("(?m)^stty columns 80\\r?\\n?"), ""))
                }
                val pf = File(KaliPaths.rootfsDir, "root/.profile")
                if (pf.exists()) {
                    var t = pf.readText()
                    if (t.contains(". ~/.bashrc")) t = t.replace(
                        ". ~/.bashrc",
                        ": # devshell: .bashrc sudah di-source oleh .bash_profile (anti dobel)")
                    if (t.contains(":/system/xbin:/system/bin")) t = t.replace(
                        ":/system/xbin:/system/bin", "")
                    pf.writeText(t)
                }
            } catch (_: Throwable) {}
            // T-2 (audit): rootfs Android tidak punya /boot — trigger initramfs
            // hanya memakan waktu dpkg. Matikan pembuatan initramfs.
            try {
                val uf = File(KaliPaths.rootfsDir, "etc/initramfs-tools/update-initramfs.conf")
                if (uf.exists()) {
                    val t = uf.readText()
                    if (t.contains("update_initramfs=yes")) uf.writeText(
                        t.replace("update_initramfs=yes", "update_initramfs=no"))
                }
            } catch (_: Throwable) {}
            // (permintaan user, ala Termux): cd /storage/emulated/0 harus jalan.
            // proot hanya bind /sdcard — path /storage/emulated/0 tidak ada di
            // dalam rootfs → buat symlink rootfs: 0 → /sdcard.
            try {
                val st = File(KaliPaths.rootfsDir, "storage/emulated")
                st.mkdirs()
                val l0 = File(st, "0")
                if (!l0.exists()) android.system.Os.symlink("/sdcard", l0.absolutePath)
            } catch (_: Throwable) {}
            // B7 (laporan 16 Nov): shell UTC vs device WIB — samakan dgn zona
            // waktu perangkat (ditulis sekali; /etc/timezone dibaca login shell)
            try {
                val tz = java.util.TimeZone.getDefault().id
                val tf = File(KaliPaths.rootfsDir, "etc/timezone")
                if (!tf.exists() || tf.readText().trim() != tz) tf.writeText(tz + "\n")
                // P1.1 audit (teman user): /etc/timezone SAJA tidak cukup —
                // libc membaca /etc/localtime, yang masih menunjuk Etc/UTC →
                // `date` meleset berjam-jam. Sinkronkan juga symlink-nya.
                val zi = File(KaliPaths.rootfsDir, "usr/share/zoneinfo/" + tz)
                val lt = File(KaliPaths.rootfsDir, "etc/localtime")
                if (zi.exists()) {
                    val cur = try { lt.canonicalPath } catch (_: Throwable) { "" }
                    if (cur != zi.canonicalPath) {
                        lt.delete()
                        android.system.Os.symlink(zi.absolutePath, lt.absolutePath)
                    }
                }
            } catch (_: Throwable) {}
            // B8 (laporan): git di /sdcard gagal "dubious ownership" (uid FUSE
            // ≠ uid proses) — whitelist global sekali saja
            try {
                val gc = File(KaliPaths.rootfsDir, "root/.gitconfig")
                if (!gc.exists() || !gc.readText().contains("[safe]"))
                    gc.appendText("\n[safe]\n\tdirectory = *\n")
            } catch (_: Throwable) {}
            // B2/B4 (laporan): service start = sukses palsu (tidak ada systemd,
            // port <1024 dilarang). Shim policy-rc.d menolak auto-start saat apt
            // (invoke-rc.d selesai) — manual tetap bisa: sshd -p 8022 dll.
            try {
                val prc = File(KaliPaths.rootfsDir, "usr/sbin/policy-rc.d")
                if (!prc.exists()) {
                    prc.writeText("#!/bin/sh\n# DevShell: rootless — service jangan di-start otomatis\nexit 101\n")
                    prc.setExecutable(true, false)
                }
                File(KaliPaths.rootfsDir, "run/sshd").mkdirs()
            } catch (_: Throwable) {}
            // shim sudo — banyak installer tool GitHub resmi memakai "sudo apt"
            // (mis. seeker install.sh). Di proot kita SUDAH root (uid 0), jadi
            // sudo cukup meneruskan perintah apa adanya.
            try {
                val sudo = File(KaliPaths.rootfsDir, "usr/bin/sudo")
                if (!sudo.exists()) {
                    sudo.writeText("#!/bin/sh\n# DevShell: proot sudah root — sudo = pass-through\nexec \"\$@\"\n")
                    sudo.setExecutable(true, false)
                }
            } catch (_: Throwable) {}
            // BUG-10 (laporan 17 Nov R-06): /etc/hostname = kali + entri hosts.
            // CATATAN JUJUR: `hostname` (kernel) tetap localhost — sethostname
            // butuh CAP_SYS_ADMIN, tidak mungkin di proot (sama di Termux).
            // Entri ini membantu program yang membaca /etc/hostname & hosts.
            try {
                File(KaliPaths.rootfsDir, "etc/hostname").writeText("kali\n")
                val hosts = File(KaliPaths.rootfsDir, "etc/hosts")
                val ht = if (hosts.exists()) hosts.readText()
                else "127.0.0.1\tlocalhost\n::1\tlocalhost ip6-localhost ip6-loopback\n"
                if (!ht.contains("127.0.1.1\tkali"))
                    hosts.writeText(ht.trimEnd() + "\n127.0.1.1\tkali\n")
            // AGENTS utk agen AI (permintaan user v1.55 + v1.60): TIDAK lagi
            // di /root supaya user tidak melihatnya — ditulis ke config GLOBAL
            // agen yang TERSEMBUNYI: ~/.config/opencode/AGENTS.md (dimuat di
            // SEMUA sesi opencode — docs.opencode.ai/rules), ~/.codex/AGENTS.md
            // (codex global), ~/.claude/CLAUDE.md (claude global). Isi
            // ditulis ulang tiap sesi agar selalu akurat dgn versi app.
            try {
            // v1.58/v1.59: /root/storage selalu ada sejak sesi mulai —
            // tautan lengkapnya dibuat otomatis lewat payload sesi (di bawah)
            try {
                File(KaliPaths.rootfsDir, "root/storage").mkdirs()
            } catch (_: Throwable) {}
            // v1.59b (laporan user): kartu portable TIDAK muncul di readdir
            // /storage (FUSE Android 11+ menyembunyikan volume sekunder dari
            // listing — lookup langsung tetap jalan), jadi glob di payload
            // selalu kosong. Deteksi ala Termux: getExternalFilesDirs()
            // selalu tahu semua volume; kartu = entri bukan emulated yang
            // berstatus MOUNTED. Symlink dibuat langsung via Os.symlink ke
            // rootfs (target = path di dalam guest, /storage sudah di-bind).
            try {
                val stoDir = File(KaliPaths.rootfsDir, "root/storage")
                stoDir.mkdirs()
                val marker = "/Android/data/" + packageName + "/files"
                var slot = 0
                for (f in getExternalFilesDirs(null) ?: emptyArray()) {
                    val abs = f.absolutePath
                    if (!abs.endsWith(marker)) continue
                    val cardRoot = abs.substring(0, abs.length - marker.length)
                    if (cardRoot == "/storage/emulated/0" ||
                        android.os.Environment.getExternalStorageState(File(cardRoot)) !=
                        android.os.Environment.MEDIA_MOUNTED) continue
                    slot++
                    val nm = if (slot == 1) "microsd" else "microsd-" + slot
                    try {
                        val lnk = File(stoDir, nm)
                        lnk.delete()
                        android.system.Os.symlink(cardRoot, lnk.absolutePath)
                        // tulis aman di kartu = dir app milik sendiri
                        // (Android 11+ melarang tulis bebas di kartu — sama
                        // seperti Termux)
                        if (f.isDirectory || f.mkdirs()) {
                            val ex = File(stoDir, if (slot == 1) "external-1" else "external-" + slot)
                            ex.delete()
                            android.system.Os.symlink(abs, ex.absolutePath)
                        }
                    } catch (_: Throwable) {}
                }
            } catch (_: Throwable) {}
                // v1.60: /root/AGENTS.md lama DIHAPUS (user tidak boleh
                // melihat) — isi lengkap ditulis ke config global agen:
                try { File(KaliPaths.rootfsDir, "root/AGENTS.md").delete() } catch (_: Throwable) {}
                val agentsBody = 
                    "# AGENTS.md — DevShell environment (baca dulu sebelum bertindak)\n" +
                    "\n" +
                    "Apa ini: Kali GNU/Linux Rolling (arm64) di dalam PRoot di Android — ROOTLESS (CapEff=0).\n" +
                    "App: DevShell (id.devtools.mobile) by Wanz Xploit. Bukan Linux desktop biasa.\n" +
                    "\n" +
                    "## Yang JALAN\n" +
                    "- shell: bash --login -i; cwd dijaga tetap /root (loop luar memulangkan cwd yang lari)\n" +
                    "- apt non-interaktif (retry 3x, cache .deb auto-clean), python3, git\n" +
                    "- tool harian sekali jalan: devshell-essentials = 18 paket (wget unzip zip htop tmux\n" +
                    "  screen sqlite3 rsync ncdu bind9-dnsutils net-tools netcat-traditional 7zip man-db lsof file)\n" +
                    "- SSH: service ssh start -> port 8022 (hostkey dibuat otomatis via ssh-keygen -A)\n" +
                    "- tmux & screen jalan; python multiprocessing jalan (/dev/shm = bind dir app)\n" +
                    "- opencode jalan sebagai ANAK bash: keluar TUI = balik ke prompt — JANGAN bunuh sesi\n" +
                    "- devshell-doctor: cek kesehatan (shim v3, hostkeys, /dev/shm, 16 tool, disk, cache apt)\n" +
                    "- devshell-ports: dari /proc/net; bila diblok, probe connect port umum berlabel TERBUKA(probe) — bukan inventaris lengkap (ssh = 8022)\n" +
                    "- devshell-storage sync push|pull: /root/storage <-> /sdcard/Download/devshell-storage\n" +
                    "  (rsync --no-links; tanpa rsync: cp -a yang melompati symlink)\n" +
                    "- ~/storage otomatis tiap sesi: emulated shared downloads dcim movies music documents\n" +
                    "  podcasts recordings + microsd/external-1 jika kartu terpasang (deteksi sisi app ala\n" +
                    "  Termux; kartu dicolok saat sesi jalan baru terdeteksi di sesi berikutnya)\n" +
                    "- /root & /root/storage = filesystem nyata (boleh exec); /sdcard = FUSE noexec\n" +
                    "\n" +
                    "## Plugin (tab PLUGIN di app)\n" +
                    "- 97 plugin urut popularitas: 7 agent AI (opencode, claude-code, codex, gemini-cli,\n" +
                    "  qwen-code, crush, aider — kunci OpenRouter dipakai di opencode/crush/aider,\n" +
                    "  DevShell Essentials, dan 89 tool Kali/GitHub/Wanz/Topic (web recon, exploit, bruteforce,\n" +
                    "  OSINT, SMB/AD, DNS, password, util) — pasang ON-DEMAND: storage baru\n" +
                    "  terpakai hanya saat PASANG; HAPUS membebaskan\n" +
                    "- devshell-shizuku: shell level ADB (uid 2000) via Shizuku — OPSIONAL\n" +
                    "  (toggle Shizuku di Pengaturan); butuh app Shizuku hidup; jalan via\n" +
                    "  app_process langsung (script rish DILEWATI: cek [ -w ] bocor di\n" +
                    "  proot -0); bind /system /apex /vendor /odm /linkerconfig /system_ext;\n" +
                    "  auto-grant izin runtime ada di tab PERIZINAN aplikasi\n" +                    "- devshell-data: akses /sdcard/Android/data via Shizuku (uid 2000 —\n" +
                    "  app uid TIDAK PERNAH bisa, itu kunci FUSE kernel untuk semua app);\n" +
                    "  pakai: devshell-data ls /sdcard/Android/data; jalan di host (toybox)\n" +
                    "- devshell-api: Android API dari guest via bridge app — clipboard-get/set,\n" +
                    "  notification, toast, battery-status, vibrate, share, open-url, wifi-info\n" +
                    "- devshell-backup: arsipkan rootfs utuh (plugin ikut) ke Download/devshell-backup/*.tar.gz\n" +
                    "- devshell-restore <arsip>: jadwalkan restore saat app dibuka berikutnya (tutup app total dulu)\n" +
                    "- backup/restore juga dari UI app: Pengaturan > Cadangkan/Pulihkan Rootfs (dialog kartu)\n" +
                    "- PASANG/HAPUS = apt install/uninstall; tombol JALANKAN = launcher/panduan pakai tool\n" +
                    "- halaman detail = readme resmi tool (ikut bahasa app: EN + ID; bahasa lain fallback EN)\n" +
                    "\n" +
                    "## Yang DIPALSUKAN proot (shim jujur — jangan percaya hasilnya)\n" +
                    "- mount (exit 32), mknod / chroot / unshare (exit 1): NO-OP, TIDAK ada efek kernel\n" +
                    "- systemd OFFLINE — pakai: service <nama> <start|stop|restart|status>\n" +
                    "- sudo = pass-through (proot sudah root)\n" +
                    "\n" +
                    "## Batasan keras (sama dgn Termux/UserLAnd)\n" +
                    "- CapEff=0: raw socket, AF_PACKET, netlink, bind port <1024, sebagian /proc/net DIBLOK\n" +
                    "- ss buta; netstat & lsof -i otomatis dialihkan shim ke devshell-ports\n" +
                    "- /dev tidak bisa di-list; hostname level kernel = localhost (read-only; /etc/hostname = kali)\n" +
                    "- 2 WARN doctor yang BY-DESIGN (bukan bug): (1) /proc/net + netlink diblok kernel — devshell-ports fallback probe berlabel TERBUKA(probe); (2) hostname kernel localhost read-only — /etc/hostname=kali\n" +
                    "- Disk rootfs: doctor memperingatkan bila bebas <10GB — proyek besar di ~/storage + sync push; cache: apt-get clean\n" +
                    "- /sdcard: tidak bisa exec/symlink/hardlink/flock — proyek di /root atau /root/storage\n" +
                    "- nmap: hanya connect scan (shim otomatis konversi -sS -> -sT -Pn); raw scan mustahil rootless\n" +
                    "\n" +
                    "## Mode app (Pengaturan — berlaku untuk SESI BARU)\n" +
                    "- Mode performa: proot seccomp (spawn 5-7x lebih cepat; ada risiko kernel) — default OFF\n" +
                    "- Kompatibilitas maks: --sysvipc --ashmem-memfd (SysV IPC/memfd: PostgreSQL dll.) — default OFF\n" +
                    "- doctor menampilkan status keduanya\n" +
                    "\n" +
                    "## Aturan kerja\n" +
                    "- Jawab user dalam BAHASA INDONESIA\n" +
                    "- Proyek di /root atau /root/storage; hasil ke sdcard: devshell-storage sync push\n" +
                    "- Tool kurang: devshell-essentials dulu; sebelum melapor selesai: devshell-doctor\n" +
                    "- Etika: tool keamanan HANYA untuk sistem sendiri / izin tertulis pemilik — bukan target orang lain\n" +
                    "- File ini hidup di config global agen (tersembunyi dari ls): ~/.config/opencode/AGENTS.md,\n" +
                    "  ~/.codex/AGENTS.md, ~/.claude/CLAUDE.md — app menulis ulang tiap sesi\n"
                for (ag in arrayOf("root/.config/opencode/AGENTS.md",
                    "root/.codex/AGENTS.md", "root/.claude/CLAUDE.md")) {
                    try {
                        val f = File(KaliPaths.rootfsDir, ag)
                        f.parentFile?.mkdirs()
                        f.writeText(agentsBody)
                    } catch (_: Throwable) {}
                }
            } catch (_: Throwable) {}
            } catch (_: Throwable) {}
            // P1.4 audit 16 Nov + LAPORAN 17 Nov (BUG-01/BUG-02): proot
            // MEMPALSUKAN mount/mknod/chroot/unshare (rc=0 tanpa efek) &
            // 'service ssh start' sukses palsu. Fungsi bashrc v1.51 TIDAK
            // cukup — friend masih menemukan sukses palsu (fungsi hanya
            // hidup di shell interaktif yang membaca .bashrc). Solusi kokoh:
            // SHIM di /usr/local/bin (PATH paling depan → menghalau binari
            // asli /usr/bin di SEMUA shell: interaktif, script, postinst apt)
            // TANPA menimpa file milik dpkg. Semua rc non-zero (BUG-03 retest
            // 17 Nov): mount=32, lainnya=1 — dulu rc=0 bikin installer mengira
            // mount sukses lalu gagal misterius belakangan.
            try {
                fun shim(name: String, bodyIn: String) {
                    // v1.63 Stability Core: penjaga integritas shim — cegah
                    // "bad interpreter" (escape \n literal di shebang, bug
                    // code 69) dan tulis parsial (tulis ke .tmp → rename).
                    var body = bodyIn
                    val nl = body.indexOf('\n')
                    val first = if (nl >= 0) body.substring(0, nl) else body
                    if (first.contains("\\n") || first.contains("\\$")) {
                        val fixed = first.replace("\\n", "\n").replace("\\$", "$")
                        body = fixed + if (nl >= 0) body.substring(nl) else ""
                    }
                    if (!body.startsWith("#!/bin/sh\n")) {
                        body = "#!/bin/sh\n" + body.removePrefix("#!/bin/sh\\n").removePrefix("#!/bin/sh")
                    }
                    val f = File(KaliPaths.rootfsDir, "usr/local/bin/" + name)
                    f.parentFile?.mkdirs()
                    if (f.exists() && f.readText() == body) return
                    val tmp = File(f.parentFile, name + ".tmp")
                    try {
                        tmp.writeText(body)
                        tmp.setExecutable(true, false)
                        if (!tmp.renameTo(f)) {
                            f.writeText(body)
                            f.setExecutable(true, false)
                            tmp.delete()
                        }
                    } catch (_: Throwable) {
                        try { f.writeText(body); f.setExecutable(true, false) } catch (_: Throwable) {}
                    }
                }
                fun honest(name: String): String =
                    "#!/bin/sh\n# DevShell shim-v5 (rootless): proot memalsukan '" + name +
                    "' — TIDAK ada efek di kernel (butuh CAP_SYS_ADMIN) — exit SELALU non-zero.\n" +
                    "echo '" + name + ": NO-OP di rootless (dipalsukan proot) — butuh kernel/root asli' >&2\n" +
                    // BUG-03 (retest 17 Nov): rc=0 palsu (meski "biar postinst tak rusak")
                    // membuat installer mengira mount sukses → gagal misterius
                    // belakangan. Kini SELALU non-zero: mount=32, lainnya=1.
                    "exit " + (if (name == "mount") 32 else 1) + "\n"
                shim("mount", honest("mount"))
                // v1.62: SHELL SHIZUKU di dalam guest — jalan bila toggle ON
                // (bind /system & /apex ada) + aplikasi Shizuku hidup. Dex
                // chmod 400 sudah dilakukan sisi Android (ShizukuKit).
                shim("devshell-shizuku",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (v1.62): devshell-shizuku — shell level ADB\n" +
                    "# (uid 2000) via app_process + Shizuku. OPSIONAL: butuh toggle\n" +
                    "# Shizuku di Pengaturan (bind /system /apex /vendor /odm\n" +
                    "# /linkerconfig /system_ext) + app Shizuku hidup.\n" +
                    "# TIDAK lewat script rish: cek [ -w ]-nya bocor di proot -0\n" +
                    "# (root palsu → -w selalu true walau dex 400) — hasil tes 17 Nov.\n" +
                    "export RISH_APPLICATION_ID=\"id.devtools.mobile\"\n" +
                    "export RISH_PRESERVE_ENV=0\n" +
                    "D=/root/.devshell-shizuku\n" +
                    "# audit 18 Des BUG-2: diagnosa mandiri per-file (bukan pesan generik)\n" +
                    "case \"\$1\" in diagnose|--diagnose|status)\n" +
                    "  echo '== diagnosa devshell-shizuku =='\n" +
                    "  [ -f \"\$D/bridge.py\" ] && echo '[OK] bridge.py ada' || echo '[--] bridge.py TIDAK ada — toggle Shizuku ON + SESI BARU'\n" +
                    "  [ -f \"\$D/api.py\" ] && echo '[OK] api.py ada' || echo '[--] api.py TIDAK ada'\n" +
                    "  [ -f \"\$D/env.sh\" ] && echo '[OK] env.sh ada' || echo '[--] env.sh TIDAK ada'\n" +
                    "  if [ -f \"\$D/rish_shizuku.dex\" ]; then echo \"[OK] dex mode=\$(stat -c %a \"\$D/rish_shizuku.dex\" 2>/dev/null)\"; else echo '[--] rish_shizuku.dex TIDAK ada'; fi\n" +
                    "  [ -x /system/bin/app_process64 ] && echo '[OK] bind app_process64 ada' || echo '[--] app_process64 TIDAK ter-bind (toggle OFF/sesi lama)'\n" +
                    "  [ -r /linkerconfig/ld.config.txt ] && echo '[OK] ld.config.txt terbaca' || echo '[--] ld.config.txt tak terbaca'\n" +
                    "  [ -d /vendor ] && echo '[OK] /vendor ter-bind' || echo '[--] /vendor TIDAK ter-bind'\n" +
                    "  echo 'catatan: semua [OK] + app Shizuku running = devshell-shizuku id harus uid=2000'\n" +
                    "  exit 0;;\n" +
                    "esac\n" +
                    "# BUG-10: help eksplisit + cegah REPL menggantung di non-TTY\n" +
                    "case \"\$1\" in -h|--help|help)\n" +
                    "  echo 'devshell-shizuku — shell ADB uid 2000 via bridge app'\n" +
                    "  echo 'pakai: devshell-shizuku          interaktif (TTY saja)'\n" +
                    "  echo '       devshell-shizuku -c <cmd>  satu perintah'\n" +
                    "  echo '       devshell-shizuku <cmd...>  satu perintah'\n" +
                    "  echo '       devshell-shizuku diagnose  cek file/bind/binder'\n" +
                    "  exit 0;;\n" +
                    "esac\n" +
                    "if [ \$# -eq 0 ] && [ ! -t 0 ]; then echo 'devshell-shizuku: interaktif butuh TTY — pakai -c <perintah> (diagnosa: devshell-shizuku diagnose)' >&2; exit 2; fi\n" +
                    "# v1.63 JEMBATAN: proses app yang bicara ke Shizuku (binder\n" +
                    "# proses utama); app_process di proot TIDAK PERNAH dapat\n" +
                    "# binder kedua — fallback loader di bawah hanya bila\n" +
                    "# bridge absen (toggle mati saat sesi dibuat).\n" +
                    "if [ -f \"\$D/bridge.py\" ] && python3 -c 'import socket; s=socket.socket(socket.AF_UNIX,socket.SOCK_STREAM); s.settimeout(3); s.connect(chr(0)+\"id.devtools.mobile.bridge\"); s.close()' 2>/dev/null 2>/dev/null; then\n" +
                    "  python3 \"\$D/bridge.py\" \"\$@\"; _brc=\$?\n" +
                    "  [ \$_brc -ne 3 ] && exit \$_brc\n" +
                    "  echo '>> bridge gagal sambung — fallback loader app_process' >&2\n" +
                    "fi\n" +
                    "if [ ! -f \"\$D/rish_shizuku.dex\" ]; then\n" +
                    "  echo \">> dex belum ada — aktifkan toggle Shizuku di Pengaturan, mulai SESI BARU\" >&2\n" +
                    "  exit 1\n" +
                    "fi\n" +
                    "if [ ! -x /system/bin/app_process64 ] && [ ! -x /system/bin/app_process ]; then\n" +
                    "  echo \">> /system tidak ter-bind — toggle Shizuku OFF? Aktifkan + SESI BARU\" >&2\n" +
                    "  exit 1\n" +
                    "fi\n" +
                    "# mode asli (proot -0 memalsukan -w; stat tetap jujur)\n" +
                    "_m=\$(stat -c %a \"\$D/rish_shizuku.dex\" 2>/dev/null)\n" +
                    "case \"\$_m\" in 400|440|444|600|640) ;; *)\n" +
                    "  echo \">> dex mode=\$_m (harus non-writable 400) — aktifkan toggle, SESI BARU\" >&2\n" +
                    "  exit 1\n" +
                    "esac\n" +
                    "# env session (LD_LIBRARY_PATH proot) merusak linker bionic\n" +
                    "unset LD_PRELOAD\n" +
                    "# v1.63 audit agent lapis 4-5: env ART dari proses app\n" +
                    "# (BOOTCLASSPATH benar — termasuk kelas MIUI — +\n" +
                    "# ANDROID_DATA yang bisa ditulis guest).\n" +
                    "if [ -f \"\$D/env.sh\" ]; then . \"\$D/env.sh\"; fi\n" +
                    "# tes ulang agent (17 Des): LD_LIBRARY_PATH PAKSA = konflik\n" +
                    "# simbol libbase.so dua arah — urutan apa pun kalah.\n" +
                    "# Namespace ld.config.txt (sudah ter-bind) yang memilih\n" +
                    "# lib per-binary dengan benar. Path paksa kini HANYA\n" +
                    "# fallback bila config tak terbaca di device itu.\n" +
                    "unset LD_LIBRARY_PATH\n" +
                    "if [ ! -r /linkerconfig/ld.config.txt ]; then\n" +
                    "  export LD_LIBRARY_PATH=\"/system/lib64:/apex/com.android.art/lib64:/apex/com.android.i18n/lib64:/system_ext/lib64:/vendor/lib64:/odm/lib64\"\n" +
                    "  echo '>> catatan: ld.config.txt tidak terbaca — LD_LIBRARY_PATH fallback (rawan konflik simbol)' >&2\n" +
                    "fi\n" +
                    "AP=/system/bin/app_process64\n" +
                    "[ -x \"\$AP\" ] || AP=/system/bin/app_process\n" +
                    "exec \"\$AP\" -Djava.class.path=\"\$D/rish_shizuku.dex\" \\\n" +
                    "  /system/bin --nice-name=rish rikka.shizuku.shell.ShizukuShellLoader \"\$@\"\n")
                // v1.62: akses /sdcard/Android/data — FUSE mengunci app uid
                // (kernel; semua app sama). Yang lolos = uid 2000 (shell) →
                // wrapper: perintah diteruskan ke devshell-shizuku (host).
                shim("devshell-data",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (v1.62): devshell-data — akses /sdcard/Android/data\n" +
                    "# lewat Shizuku (uid 2000 = shell, punya pengecualian FUSE yang\n" +
                    "# tidak dimiliki app uid). Perintah dijalankan host-side (toybox),\n" +
                    "# output balik ke layar ini. Butuh toggle Shizuku + app Shizuku hidup.\n" +
                    "if [ \$# -eq 0 ]; then\n" +
                    "  echo 'pakai:  devshell-data <perintah-host>' >&2\n" +
                    "  echo 'contoh: devshell-data ls /sdcard/Android/data' >&2\n" +
                    "  echo '        devshell-data ls /sdcard/Android/data/<pkg>/files' >&2\n" +
                    "  echo '        devshell-data cp /sdcard/Android/data/<pkg>/files/f /sdcard/Download/' >&2\n" +
                    "  echo 'catatan: jalan di host (toybox ls/cp/mv/cat/find)' >&2\n" +
                    "  exit 2\n" +
                    "fi\n" +
                    "# toleran: buang '-c' di depan bila user ikut menulisnya\n" +
                    "case \$1 in -c) shift;; esac\n" +
                    "# v1.63 code85: path guest -> host agar ketikan manual bekerja\n" +
                    "# (/root/storage/emulated/... dan /storage/emulated/0/... di host\n" +
                    "# tidak ada; ekuivalen host-nya /sdcard/...)\n" +
                    "_c=\"\$*\"\n" +
                    "_c=\$(printf '%s' \"\$_c\" | sed 's|/root/storage/emulated/0|/sdcard|g; s|/root/storage/emulated|/sdcard|g; s|/root/storage/shared|/sdcard|g; s|/storage/emulated/0|/sdcard|g; s|/storage/emulated|/sdcard|g')\n" +
                    "exec devshell-shizuku -c \"\$_c\"\n")
                // v1.63 P0 terakhir: devshell-api — Android API dari guest
                // lewat bridge proses app (bukan shell).
                shim("devshell-backup",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: devshell-backup — arsipkan seluruh rootfs\n" +
                    "# (paket + plugin terpasang + home ikut) ke Download untuk\n" +
                    "# dipindah ke perangkat lain; pulihkan: devshell-restore.\n" +
                    "OUT=/sdcard/Download/devshell-backup\n" +
                    "mkdir -p \"\$OUT\" 2>/dev/null\n" +
                    "TS=\$(date +%Y%m%d-%H%M%S 2>/dev/null || echo manual)\n" +
                    "F=\"\$OUT/devshell-rootfs-\$TS.tar.gz\"\n" +
                    "echo \">> membuat backup rootfs -> \$F\"\n" +
                    "echo '>> plugin terpasang & home ikut; cache apt, apt lists, mount bind & /root/storage dikecualikan'\n" +
                    "cd / || exit 1\n" +
                    "tar -cI 'gzip -1' --warning=no-file-changed --ignore-failed-read -f \"\$F\" --exclude='./proc' --exclude='./sys' --exclude='./dev' --exclude='./sdcard' --exclude='./storage' --exclude='./mnt' --exclude='./media' --exclude='./tmp/*' --exclude='./run/*' --exclude='./var/tmp/*' --exclude='./root/storage' --exclude='./root/.cache' --exclude='./var/cache/apt/archives/*.deb' --exclude='./var/lib/apt/lists/*' --exclude='./lost+found' --exclude='./root/.devshell-shizuku/android-data' --exclude='./var/log/*' --exclude='./root/.bash_history' --exclude='./root/.kxpwd' . || { echo '>> backup GAGAL (tar)' >&2; exit 1; }\n" +
                    "SZ=\$(du -h \"\$F\" 2>/dev/null | awk '{print \$1}')\n" +
                    "NP=\$(dpkg -l 2>/dev/null | grep -c '^ii')\n" +
                    "{ echo 'DevShell rootfs backup'; echo \"tanggal: \$TS\"; echo \"paket terpasang (dpkg ii): \$NP\"; echo \"ukuran arsip: \$SZ\"; echo \"pulihkan: salin file ini ke perangkat lain lalu: devshell-restore \$F\"; } > \"\$F.info.txt\"\n" +
                    "echo \">> selesai: \$F (\$SZ, \$NP paket)\"\n" +
                    "echo \">> di perangkat lain: salin file + .info.txt, jalankan: devshell-restore \$F\"\n")
                shim("devshell-restore",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: devshell-restore <arsip.tar.xz> — jadwalkan\n" +
                    "# restore rootfs saat DevShell dibuka berikutnya (pipeline\n" +
                    "# startup: ekstrak ke staging, verifikasi, swap atomik).\n" +
                    "if [ \$# -lt 1 ]; then\n" +
                    "  echo 'pakai: devshell-restore <file.tar.xz>' >&2\n" +
                    "  echo 'setelah itu TUTUP DevShell sepenuhnya lalu buka lagi' >&2\n" +
                    "  exit 2\n" +
                    "fi\n" +
                    "A=\"\$1\"\n" +
                    "case \"\$A\" in *.tar.xz|*.tar.gz) ;; *) echo \">> hanya .tar.xz/.tar.gz: \$A\" >&2; exit 2;; esac\n" +
                    "OUT=/sdcard/Download/devshell-backup\n" +
                    "mkdir -p \"\$OUT\" 2>/dev/null\n" +
                    "H=\$(printf '%s' \"\$A\" | sed 's|/root/storage/emulated/0|/sdcard|g; s|/root/storage/emulated|/sdcard|g; s|/root/storage/shared|/sdcard|g; s|/storage/emulated/0|/sdcard|g; s|/storage/emulated|/sdcard|g')\n" +
                    "if [ ! -f \"\$H\" ]; then\n" +
                    "  if [ -f \"\$OUT/\$(basename \"\$A\")\" ]; then H=\"\$OUT/\$(basename \"\$A\")\"; else echo \">> arsip tak ditemukan: \$A\" >&2; exit 1; fi\n" +
                    "fi\n" +
                    "printf '%s\\\\n' \"\$H\" > \"\$OUT/restore.request\"\n" +
                    "echo \">> restore dijadwalkan dari: \$H\"\n" +
                    "echo '>> PENTING: tutup DevShell sepenuhnya (EXIT semua sesi / swipe dari recents), lalu buka lagi.'\n" +
                    "echo '>> rootfs lama diganti atomik saat startup.'\n")
                shim("devshell-api",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (v1.63): devshell-api — Android API dari guest\n" +
                    "# lewat bridge proses app: clipboard-get/set, notification,\n" +
                    "# toast, battery-status, vibrate, share, open-url, wifi-info.\n" +
                    "D=/root/.devshell-shizuku\n" +
                    "case \"\$1\" in diagnose|--diagnose) echo '== diagnosa devshell-api =='; [ -f \"\$D/api.py\" ] && echo '[OK] api.py ada — bridge app yang menjawab' || echo '[--] api.py TIDAK ada — toggle Shizuku ON + SESI BARU'; exit 0;; esac\n" +
                    "if [ -f \"\$D/api.py\" ]; then\n" +
                    "  exec python3 \"\$D/api.py\" \"\$@\"\n" +
                    "fi\n" +
                    "echo \">> devshell-api absen — toggle Shizuku ON + SESI BARU (api.py ditulis app)\" >&2\n" +
                    "exit 1\n")
                shim("mknod", honest("mknod"))
                shim("chroot", honest("chroot"))
                shim("unshare", honest("unshare"))
                // BUG-04 (retest 17 Nov): netstat & lsof -i buta socket di
                // rootless (netlink diblok, /proc/net sebagian) → devshell-ports
                shim("netstat",
                    "#!/bin/sh\n# DevShell shim-v5 (rootless): netstat buta socket (netlink diblok)\necho '>> rootless: netstat tidak melihat socket — pakai devshell-ports'\nexec devshell-ports\n")
                // audit 18 Des BUG-4: ss juga buta netlink — wrapper jujur
                shim("ss",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (rootless): ss buta netlink — output asli\n" +
                    "# tetap ditampilkan; bila gagal diarahkan ke devshell-ports.\n" +
                    "if [ -x /usr/bin/ss ]; then\n" +
                    "  _e=\$(/usr/bin/ss \"\$@\" 2>&1); _rc=\$?\n" +
                    "  [ -n \"\$_e\" ] && printf '%s\\n' \"\$_e\"\n" +
                    "  case \"\$_e\" in *\"Cannot open netlink\"*|*\"Permission denied\"*) echo '>> ss gagal baca netlink di rootless — pakai: devshell-ports' >&2;; esac\n" +
                    "  if [ \$_rc -ne 0 ]; then echo '>> ss gagal di rootless — pakai: devshell-ports' >&2; fi\n" +
                    "  exit \$_rc\n" +
                    "fi\n" +
                    "echo '>> ss belum terpasang — pakai: devshell-ports' >&2\n" +
                    "exit 127\n")
                shim("lsof",
                    "#!/bin/sh\n# DevShell shim-v5 (rootless): lsof -i buta socket → devshell-ports; selain -i diteruskan\ncase \$* in\n  *-i*) echo '>> rootless: lsof -i tidak melihat socket — pakai devshell-ports'; exec devshell-ports ;;\nesac\nif [ -x /usr/bin/lsof ]; then exec /usr/bin/lsof \"\$@\"; fi\necho '>> lsof belum terpasang — pasang: apt-get install -y lsof'\nexit 127\n")
                shim("service",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (rootless): 'service ssh start' sukses palsu (BUG-01).\n" +
                    "# v2 (laporan 17 Nov R-01): terima DUA urutan argumen — service\n" +
                    "# <nama> <aksi> (standar Debian) ATAU service <aksi> <nama>;\n" +
                    "# fallback ke path asli yang benar (/usr/sbin/service lalu /usr/bin);\n" +
                    "# ssh dipaksa port 8022 (bind <1024 diblok rootless); exit jujur (pgrep).\n" +
                    "_1=\$1; _2=\$2\n" +
                    "case \$_1 in\n" +
                    "  start|stop|restart|status|reload|force-reload) _act=\$_1; _svc=\$_2 ;;\n" +
                    "  --status-all)\n" +
                    "    if [ -x /usr/sbin/service ]; then exec /usr/sbin/service \"\$@\"; fi\n" +
                    "    if [ -x /usr/bin/service ]; then exec /usr/bin/service \"\$@\"; fi\n" +
                    "    echo \"service: tidak ada binary asli — tidak didukung di rootless\" >&2; exit 127 ;;\n" +
                    "  *) _svc=\$_1; _act=\$_2 ;;\n" +
                    "esac\n" +
                    "_svcbin=\n" +
                    "[ -x /usr/sbin/service ] && _svcbin=/usr/sbin/service\n" +
                    "[ -z \"\$_svcbin\" ] && [ -x /usr/bin/service ] && _svcbin=/usr/bin/service\n" +
                    "_ssh_start(){\n" +
                    "  mkdir -p /run/sshd\n" +
                    "  if ! ls /etc/ssh/ssh_host_*_key >/dev/null 2>&1; then\n" +
                    "    echo \">> kunci host SSH belum ada — dibuat otomatis (ssh-keygen -A)...\"\n" +
                    "    ssh-keygen -A >/dev/null 2>&1\n" +
                    "  fi\n" +
                    "  if ! ls /etc/ssh/ssh_host_*_key >/dev/null 2>&1; then\n" +
                    "    echo \">> GAGAL: kunci host tetap tidak ada (ssh-keygen hilang?) — pasang: apt-get install -y openssh-client\" >&2\n" +
                    "    return 1\n" +
                    "  fi\n" +
                    "  if pgrep -x sshd >/dev/null 2>&1; then\n" +
                    "    echo \"sshd sudah berjalan (PID \$(pgrep -x sshd | head -1))\"; return 0\n" +
                    "  fi\n" +
                    "  /usr/sbin/sshd -p 8022\n" +
                    "  sleep 0.3\n" +
                    "  if pgrep -x sshd >/dev/null 2>&1; then\n" +
                    "    echo \"sshd berjalan di port 8022 (PID \$(pgrep -x sshd | head -1))\"; return 0\n" +
                    "  fi\n" +
                    "  echo \"sshd GAGAL berjalan — coba manual: mkdir -p /run/sshd; /usr/sbin/sshd -p 8022\" >&2\n" +
                    "  return 1\n" +
                    "}\n" +
                    "_ssh_stop(){\n" +
                    "  pkill -x sshd 2>/dev/null\n" +
                    "  sleep 0.3\n" +
                    "  if pgrep -x sshd >/dev/null 2>&1; then echo \"sshd masih ada\" >&2; return 1; fi\n" +
                    "  echo \"sshd dihentikan\"; return 0\n" +
                    "}\n" +
                    "_ssh_status(){\n" +
                    "  if pgrep -x sshd >/dev/null 2>&1; then\n" +
                    "    echo \"running (PID \$(pgrep -x sshd | head -1))\"; return 0\n" +
                    "  fi\n" +
                    "  echo \"stopped\"; return 3\n" +
                    "}\n" +
                    "case \"\$_act\" in\n" +
                    "  start)   if [ \"\$_svc\" = ssh ]; then _ssh_start; exit \$?; fi ;;\n" +
                    "  stop)    if [ \"\$_svc\" = ssh ]; then _ssh_stop; exit \$?; fi ;;\n" +
                    "  restart) if [ \"\$_svc\" = ssh ]; then _ssh_stop; _ssh_start; exit \$?; fi ;;\n" +
                    "  status)  if [ \"\$_svc\" = ssh ]; then _ssh_status; exit \$?; fi ;;\n" +
                    "esac\n" +
                    "case \"\$_act\" in start|restart) [ \"\$_svc\" != ssh ] && echo '>> catatan: service non-ssh di rootless sering butuh privilege/daemon — bila gagal, jalankan binary-nya langsung' >&2;; esac\n" +
                    "if [ -n \"\$_svcbin\" ] && [ -n \"\$_svc\" ] && [ -n \"\$_act\" ]; then\n" +
                    "  exec \"\$_svcbin\" \"\$_svc\" \"\$_act\"\n" +
                    "fi\n" +
                    "echo \"service: pemakaian: service <nama> <start|stop|restart|status>\" >&2\n" +
                    "exit 127\n"
                )
                shim("nmap",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5 (rootless): raw scan (-sS/-sU/-sA/-sW/-sN/-sF/-sX/-sM/-sO)\n" +
                    "# butuh socket raw — CapEff=0 → otomatis pakai -sT (connect scan)\n" +
                    "# + -Pn, dengan pemberitahuan (BUG-03 laporan 17 Nov).\n" +
                    "# v1.58: binary belum terpasang = pesan jelas + cara pasang (bukan \"not found\").\n" +
                    "if [ ! -x /usr/bin/nmap ]; then\n" +
                    "  echo \">> nmap belum terpasang di rootfs ini.\" >&2\n" +
                    "  echo \">> pasang: apt-get update && apt-get install -y nmap\" >&2\n" +
                    "  exit 127\n" +
                    "fi\n" +
                    "_has=0; _t=0; _ping=0; _args=\n" +
                    "for a in \"\$@\"; do\n" +
                    "  case \"\$a\" in\n" +
                    "    -sS|-sU|-sA|-sW|-sN|-sF|-sX|-sM|-sO|--scanflags*) _has=1 ;;\n" +
                    "    -sT) _t=1 ;;\n" +
                    "    -P*) _ping=1 ;;\n" +
                    "  esac\n" +
                    "  _args=\"\$_args \$a\"\n" +
                    "done\n" +
                    "if [ \"\$_has\" = 1 ]; then\n" +
                    "  echo '>> rootless: raw scan tidak tersedia (CapEff=0) — dipakai -sT (connect scan)' >&2\n" +
                    "  _clean=\n" +
                    "  for a in \$_args; do\n" +
                    "    case \"\$a\" in\n" +
                    "      -sS|-sU|-sA|-sW|-sN|-sF|-sX|-sM|-sO|--scanflags*) ;;\n" +
                    "      *) _clean=\"\$_clean \$a\" ;;\n" +
                    "    esac\n" +
                    "  done\n" +
                    "  if [ \"\$_t\" = 0 ]; then _clean=\"-sT\$_clean\"; fi\n" +
                    "  if [ \"\$_ping\" = 0 ]; then _clean=\"\$_clean -Pn\"; fi\n" +
                    "  exec /usr/bin/nmap \$_clean\n" +
                    "fi\n" +
                    "exec /usr/bin/nmap \"\$@\"\n"
                )
                shim("devshell-doctor",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: devshell-doctor — cek kesehatan environment\n" +
                    "# rootless (laporan 17 Nov R-04). Output siap ditempel ke audit.\n" +
                    "# Exit != 0 bila ada FAIL.\n" +
                    "_ok=0; _fail=0; _warn=0\n" +
                    "ok(){   _ok=\$((_ok+1));    echo \"[OK]   \$*\"; }\n" +
                    "fail(){ _fail=\$((_fail+1)); echo \"[FAIL] \$*\"; }\n" +
                    "warn(){ _warn=\$((_warn+1)); echo \"[WARN] \$*\"; }\n" +
                    "info(){ echo \"[INFO] \$*\"; }\n" +
                    "info \"DevShell: \$(cat /etc/devshell-version 2>/dev/null || echo '?') — slogan: native, eksperimental, canggih, ringan, powerful\"\n" +
                    "info \"distro: \$(sed -n 's/^PRETTY_NAME=//p' /etc/os-release | tr -d '\\\"') (\$(sed -n 's/^VERSION_ID=//p' /etc/os-release))\"\n" +
                    "for s in mount mknod chroot unshare service nmap devshell-doctor devshell-ports devshell-storage devshell-essentials netstat lsof devshell-shizuku devshell-data devshell-api ss devshell-backup devshell-restore; do\n" +
                    "  if [ -f /usr/local/bin/\$s ] && grep -q 'DevShell shim-v5' /usr/local/bin/\$s 2>/dev/null; then\n" +
                    "    ok \"shim \$s (v4)\"\n" +
                    "  elif [ -f /usr/local/bin/\$s ]; then\n" +
                    "    warn \"shim \$s = versi lama — mulai sesi baru untuk segarkan\"\n" +
                    "  else\n" +
                    "    fail \"shim \$s tidak ada — mulai sesi baru / update app\"\n" +
                    "  fi\n" +
                    "done\n" +
                    "_synok=0; for s in devshell-shizuku devshell-data devshell-api devshell-doctor service nmap ss devshell-backup devshell-restore; do\n" +
                    "  if [ -f /usr/local/bin/\$s ] && sh -n /usr/local/bin/\$s 2>/dev/null; then _synok=\$((_synok+1)); else fail \"sintaks shim \$s rusak — mulai sesi baru\"; fi\n" +
                    "done\n" +
                    "ok \"sintaks shim kritis OK (\$_synok/9) — tanpa bad-interpreter\"\n" +
                    "if [ -f /root/.devshell-shizuku/rish_shizuku.dex ]; then\n" +
                    "  _sm=\$(stat -c %a /root/.devshell-shizuku/rish_shizuku.dex 2>/dev/null)\n" +
                    "  info \"shizuku: dex ada (mode \$_sm, butuh 400) — shim siap, koneksi binder dicek di bawah\"\n" +
                    "  if python3 -c 'import socket; s=socket.socket(socket.AF_UNIX,socket.SOCK_STREAM); s.settimeout(3); s.connect(chr(0)+\"id.devtools.mobile.bridge\"); s.close()' 2>/dev/null 2>/dev/null; then\n" +
                    "    _sid=\$(timeout 25 devshell-shizuku -c id 2>/dev/null | head -1)\n" +
                    "    case \"\$_sid\" in *2000*) ok \"Shizuku TERHUBUNG via bridge (id: \$_sid)\" ;; *) warn \"bridge ada, id bukan 2000 ('\$_sid') — app Shizuku running? izin DevShell?\" ;; esac\n" +
                    "  else\n" +
                    "    warn \"bridge Shizuku absen — SESI BARU (toggle ON) lalu buka app Shizuku START\"\n" +
                    "  fi\n" +
                    "  if [ -f /root/.devshell-shizuku/env.sh ]; then ok \"env ART guest ada (BOOTCLASSPATH dari app)\"; else warn \"env.sh absen — sesi BARU dengan toggle ON\"; fi\n" +
                    "  [ -x /system/bin/app_process64 ] && ok \"bind app_process64 ada\" || warn \"app_process64 TIDAK ter-bind (toggle OFF/sesi lama)\"\n" +
                    "  [ -r /linkerconfig/ld.config.txt ] && ok \"ld.config.txt terbaca\" || warn \"ld.config.txt tak terbaca\"\n" +
                    "  if [ -d /vendor ] && ls /vendor/lib* >/dev/null 2>&1; then\n" +
                    "    ok \"bind /vendor /linkerconfig tampak ada (butuh toggle ON + sesi baru)\"\n" +
                    "  else\n" +
                    "    warn \"/vendor tidak terlihat — toggle Shizuku OFF atau sesi lama; mulai SESI BARU\"\n" +
                    "  fi\n" +
                    "else\n" +
                    "  info \"shizuku: tidak aktif (toggle di Pengaturan)\"\n" +
                    "fi\n" +
                    "_ce=\$(grep '^CapEff' /proc/self/status 2>/dev/null | awk '{print \$2}')\n" +
                    "info \"CapEff=\${_ce:-?} (0 = rootless: raw socket & bind <1024 tidak mungkin)\"\n" +
                    "info \"seccomp=\$(grep -m1 '^Seccomp:' /proc/self/status 2>/dev/null | awk '{print \$2}'), PROOT_NO_SECCOMP=\${PROOT_NO_SECCOMP:-unset}\"\n" +
                    "[ -n \"\$PROOT_NO_SECCOMP\" ] && info \"Mode performa OFF — exec lebih lambat tapi paling kompatibel\"\n" +
                    "if pgrep -x sshd >/dev/null 2>&1; then\n" +
                    "  ok \"sshd berjalan (PID \$(pgrep -x sshd | head -1))\"\n" +
                    "else\n" +
                    "  info \"sshd tidak berjalan (start: service ssh start)\"\n" +
                    "fi\n" +
                    "if [ -x /usr/sbin/sshd ]; then\n" +
                    "  if ls /etc/ssh/ssh_host_*_key >/dev/null 2>&1; then\n" +
                    "    ok \"hostkeys sshd ada\"\n" +
                    "  else\n" +
                    "    warn \"hostkeys sshd kosong — service ssh start akan membuat otomatis (ssh-keygen -A)\"\n" +
                    "  fi\n" +
                    "else\n" +
                    "  info \"openssh-server tidak terpasang (pasang: apt-get install -y openssh-server)\"\n" +
                    "fi\n" +
                    "if cat /proc/net/tcp >/dev/null 2>&1; then\n" +
                    "  ok \"/proc/net terbaca — devshell-ports bisa daftar port\"\n" +
                    "else\n" +
                    "  warn \"/proc/net tidak terbaca (SELinux/seccomp) + netlink socket diblok — devshell-ports pakai probe fallback berlabel TERBUKA(probe)\"\n" +
                    "fi\n" +
                    "if touch /dev/shm/.devshell-t 2>/dev/null; then\n" +
                    "  rm -f /dev/shm/.devshell-t\n" +
                    "  ok \"/dev/shm bisa ditulis (python multiprocessing OK)\"\n" +
                    "else\n" +
                    "  warn \"/dev/shm tetap ditolak — python multiprocessing gagal (v1.59 bind gagal? laporkan)\"\n" +
                    "fi\n" +
                    "if command -v python3 >/dev/null 2>&1; then\n" +
                    "  if python3 -c \"import socket;s=socket.socket();s.bind(('127.0.0.1',80))\" 2>/dev/null; then\n" +
                    "    ok \"bind port 80 — luar biasa (biasanya diblok rootless)\"\n" +
                    "  else\n" +
                    "    info \"bind port <1024 diblok (normal rootless); port tinggi (8022/8080) bisa\"\n" +
                    "  fi\n" +
                    "fi\n" +
                    "info \"disk /: \$(df -h / 2>/dev/null | tail -1 | awk '{print \$4}') bebas\"\n" +
                    "_freeKB=\$(df -P / 2>/dev/null | tail -1 | awk '{print \$4}'); if [ \"\${_freeKB:-999999999}\" -lt 10485760 ]; then warn \"disk rootfs hampir penuh (bebas ~\$((_freeKB/1024))MB) — bersihkan: apt-get clean; proyek lama pindah ke ~/storage\"; fi\n" +
                    "free -h 2>/dev/null | sed -n '2,3p' | sed 's/^/       /'\n" +
                    "_mc=\$(du -sm /var/cache/apt/archives 2>/dev/null | awk '{print \$1}')\n" +
                    "if [ \"\${_mc:-0}\" -ge 100 ]; then\n" +
                    "  warn \"cache apt warisan lama: \${_mc}M — bersihkan SEKALI: apt clean\"\n" +
                    "else\n" +
                    "  info \"cache apt: \${_mc:-0}M (kecil — aman)\"\n" +
                    "fi\n" +
                    "info \"auto-clean .deb baru: AKTIF (Keep-Downloaded-Packages=false) — cache warisan TIDAK ikut terhapus\"\n" +
                    "_n=0; _miss=\n" +
                    "for c in wget unzip zip htop tmux screen sqlite3 rsync ncdu dig netstat nc 7z man lsof file pip3; do\n" +
                    "  if command -v \$c >/dev/null 2>&1; then _n=\$((_n+1)); else _miss=\"\$_miss \$c\"; fi\n" +
                    "done\n" +
                    "if [ -n \"\$_miss\" ]; then\n" +
                    "  warn \"tool belum ada:\$_miss — PASANG: tab PLUGIN → DevShell Essentials\"\n" +
                    "else\n" +
                    "  ok \"tool essentials lengkap (\$_n/17)\"\n" +
                    "fi\n" +
                    "if python3 -c 'import ensurepip' >/dev/null 2>&1; then ok \"venv+pip siap (ensurepip) — python3 -m venv bisa\"; else warn \"python3-venv belum ada — pasang: apt-get install -y python3.14-venv (atau devshell-essentials)\"; fi\n" +
                    "_h=\$(hostname 2>/dev/null)\n" +
                    "if [ \"\$_h\" = kali ]; then ok \"hostname=kali\"; else warn \"hostname=\$_h (kernel, read-only di proot) — /etc/hostname sudah 'kali', prompt tidak menampilkan hostname palsu\"; fi\n" +
                    "echo\n" +
                    "echo \"Ringkasan: \$_ok OK, \$_warn WARN, \$_fail FAIL\"\n" +
                    "[ \$_fail -eq 0 ]\n"
                )
                shim("devshell-ports",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: port dari /proc/net bila terbaca; fallback\n" +
                    "# probe connect BERLABEL TERBUKA(probe) — bukan inventaris\n" +
                    "# LISTEN lengkap (audit 18 Des BUG-1).\n" +
                    "# Sumber 1: /proc/net/tcp(6) bila terbaca + PID/nama proses via /proc/*/fd.\n" +
                    "# Sumber 2: probe connect port umum (termasuk 8022 = port ssh DevShell).\n" +
                    "_py=\n" +
                    "for f in /proc/net/tcp /proc/net/tcp6 /proc/self/net/tcp /proc/self/net/tcp6; do\n" +
                    "  [ -r \"\$f\" ] && _py=\"\$_py \$f\"\n" +
                    "done\n" +
                    "if [ -n \"\$_py\" ]; then\n" +
                    "  echo \">> sumber: /proc/net + /proc/*/fd (netlink diblok)\"\n" +
                    "  python3 - \$_py <<'PYEOF'\n" +
                    "import sys, os, glob\n" +
                    "def ip4(h):\n" +
                    "    return \".\".join(str(int(h[i:i+2],16)) for i in (6,4,2,0))\n" +
                    "def ip6(h):\n" +
                    "    import ipaddress\n" +
                    "    b=bytes(int(h[i:i+2],16) for i in range(0,32,2))\n" +
                    "    b=b[3::-1]+b[7:3:-1]+b[11:7:-1]+b[15:11:-1]\n" +
                    "    return str(ipaddress.IPv6Address(b))\n" +
                    "pidmap={}\n" +
                    "try:\n" +
                    "    for d in glob.glob(\"/proc/[0-9]*\"):\n" +
                    "        try:\n" +
                    "            pid=d.rsplit('/',1)[1]\n" +
                    "            comm=open(d+\"/comm\").read().strip()\n" +
                    "            for fd in os.listdir(d+\"/fd\"):\n" +
                    "                try:\n" +
                    "                    t=os.readlink(d+\"/fd/\"+fd)\n" +
                    "                    if t.startswith(\"socket:[\"):\n" +
                    "                        pidmap[t[8:-1]]=(pid,comm)\n" +
                    "                except OSError:\n" +
                    "                    pass\n" +
                    "        except OSError:\n" +
                    "            pass\n" +
                    "except Exception:\n" +
                    "    pass\n" +
                    "LBL={\"0016\":\"ssh\",\"08AE\":\"ssh\",\"1F90\":\"http-alt\",\"0050\":\"http\",\"01BB\":\"https\",\n" +
                    "     \"0CEA\":\"mysql\",\"1538\":\"postgresql\",\"18EB\":\"redis\",\"1F91\":\"http-alt\",\n" +
                    "     \"22B8\":\"http-alt\",\"69A7\":\"mongodb\"}\n" +
                    "seen=set()\n" +
                    "for path in sys.argv[1:]:\n" +
                    "    try:\n" +
                    "        f=open(path)\n" +
                    "    except OSError:\n" +
                    "        continue\n" +
                    "    with f:\n" +
                    "        for i,line in enumerate(f):\n" +
                    "            if i==0: continue\n" +
                    "            p=line.split()\n" +
                    "            try:\n" +
                    "                if len(p)>9 and p[3]==\"0A\":\n" +
                    "                    la,lp=p[1].split(\":\")\n" +
                    "                    key=(la,lp)\n" +
                    "                    if key in seen: continue\n" +
                    "                    seen.add(key)\n" +
                    "                    addr=ip6(la) if len(la)==32 else ip4(la)\n" +
                    "                    extra=\"\"\n" +
                    "                    proc=pidmap.get(p[9])\n" +
                    "                    if proc:\n" +
                    "                        extra=\" pid=%s (%s)\" % proc\n" +
                    "                    elif lp in LBL:\n" +
                    "                        extra=\" (%s)\" % LBL[lp]\n" +
                    "                    print(\"LISTEN %s:%d%s\" % (addr,int(lp,16),extra))\n" +
                    "            except Exception:\n" +
                    "                continue\n" +
                    "PYEOF\n" +
                    "  exit 0\n" +
                    "fi\n" +
                    "echo \">> /proc/net diblok — probe connect port umum (label TERBUKA(probe), tanpa PID, port non-daftar tak terdeteksi):\"\n" +
                    "python3 - <<'PYEOF'\n" +
                    "import socket\n" +
                    "LBL={22:\"ssh\",2222:\"ssh\",8022:\"ssh (DevShell)\",80:\"http\",443:\"https\",\n" +
                    "     3306:\"mysql\",5432:\"postgresql\",6379:\"redis\",27017:\"mongodb\",\n" +
                    "     3000:\"dev\",5000:\"dev\",8000:\"http-alt\",8080:\"http-alt\",8081:\"http-alt\",\n" +
                    "     8888:\"http-alt\",9000:\"dev\",9090:\"dev\",49374:\"opencode\"}\n" +
                    "ports=sorted(LBL)\n" +
                    "hit=0\n" +
                    "for p in ports:\n" +
                    "    s=socket.socket(); s.settimeout(0.25)\n" +
                    "    if s.connect_ex((\"127.0.0.1\",p))==0:\n" +
                    "        hit+=1\n" +
                    "        print(\"TERBUKA(probe) 127.0.0.1:%d (%s)\" % (p,LBL[p]))\n" +
                    "    s.close()\n" +
                    "if hit==0:\n" +
                    "    print(\"(tidak ada listener di port umum — coba bila /proc terbaca)\")\n" +
                    "PYEOF\n"
                )
                shim("devshell-storage",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: helper storage (BUG-05). /sdcard = FUSE noexec\n" +
                    "# (batasan Android — sama di Termux/UserLAnd): JANGAN jalankan\n" +
                    "# proyek npm/venv/git-hook di /sdcard. /root/storage = folder\n" +
                    "# nyata di rootfs (bisa exec); salin balik dgn sync.\n" +
                    "# BUG-17 (laporan 17 Nov): tanpa rsync -> fallback cp -a.\n" +
                    "# BUG-02 (retest 17 Nov): rsync --no-links; cp -a lewati tautan\n" +
                    "# tingkat atas — FUSE /sdcard tidak menerima symlink.\n" +
                    "# Catatan jujur: cp -a tanpa --delete — file yang sudah dihapus\n" +
                    "# di sumber TIDAK ikut terhapus di tujuan; rsync utk sinkron penuh.\n" +
                    "case \$1 in\n" +
                    "  sync)\n" +
                    "    case \$2 in\n" +
                    "      push) _src=/root/storage; _dst=/sdcard/Download/devshell-storage ;;\n" +
                    "      pull) _src=/sdcard/Download/devshell-storage; _dst=/root/storage ;;\n" +
                    "      *) echo \"pemakaian: devshell-storage sync {push|pull}\"; exit 0 ;;\n" +
                    "    esac\n" +
                    "    mkdir -p \"\$_src\" \"\$_dst\" /sdcard/Download\n" +
                    "    if command -v rsync >/dev/null 2>&1; then\n" +
                    "      # --no-links (BUG-02): tautan tidak dibuat di FUSE\n" +
                    "      rsync -a --no-links \"\$_src/\" \"\$_dst/\" && echo \">> \$2 OK (rsync --no-links: \$_src -> \$_dst)\"\n" +
                    "    else\n" +
                    "      # BUG-02: FUSE tidak menerima symlink — salin non-tautan saja\n" +
                    "      (cd \"\$_src\" && find . -maxdepth 1 ! -name . ! -type l -exec cp -a {} \"\$_dst/\" \\;) && \\\n" +
                    "        echo \">> \$2 OK (cp -a, tautan dilewati — rsync belum ada; pasang: devshell-essentials)\"\n" +
                    "    fi ;;\n" +
                    "  *)\n" +
                    "    echo \"devshell-storage — /sdcard tidak bisa exec/symlink (FUSE Android)\"\n" +
                    "    echo \"  Proyek (npm/venv/git-hook): kerjakan di /root/storage (folder nyata, bisa exec)\"\n" +
                    "    echo \"  sync pull : ambil file dari /sdcard/Download/devshell-storage -> /root/storage\"\n" +
                    "    echo \"  sync push : salin hasil kerja kembali ke /sdcard/Download/devshell-storage\"\n" +
                    "    echo \"  catatan   : sync pakai rsync --no-links (tautan dilewati, FUSE); cp -a tak menghapus file lama\"\n" +
                    "    ;;\n" +
                    "esac\n"
                )
                shim("devshell-essentials",
                    "#!/bin/sh\n" +
                    "# DevShell shim-v5: pasang paket CLI harian dari terminal (R-03 —\n" +
                    "# versi CLI dari kartu plugin Essentials). Nama paket diverifikasi\n" +
                    "# pkg.kali.org 17 Nov: dnsutils sudah jadi bind9-dnsutils,\n" +
                    "# p7zip-full sudah jadi 7zip di Kali rolling.\n" +
                    "echo '>> memasang DevShell Essentials (18 paket)...'\n" +
                    "apt-get update -qq 2>/dev/null\n" +
                    "DEBIAN_FRONTEND=noninteractive apt-get -y --fix-broken install </dev/null >/dev/null 2>&1 || true\n" +
                    "DEBIAN_FRONTEND=noninteractive DEBCONF_NONINTERACTIVE_SEEN=true apt-get install -y \\\n" +
                    "  wget unzip zip htop tmux screen sqlite3 rsync ncdu \\\n" +
                    "  bind9-dnsutils net-tools netcat-traditional 7zip man-db lsof file python3-pip python3.14-venv </dev/null\n" +
                    "echo '>> selesai — cek hasil: devshell-doctor'\n"
                )
                                // buang fungsi bashrc lama (v1.51) — fungsi menghalau shim
                val rc = File(KaliPaths.rootfsDir, "root/.bashrc")
                if (rc.exists()) {
                    val t = rc.readText()
                    if (t.contains("DEVSHIELD-FAKE-SUCCESS")) rc.writeText(t.replace(
                        "\n# DEVSHIELD-FAKE-SUCCESS — rootless: syscall kernel ini dipalsukan proot\n" +
                        "mount(){ echo 'mount: dipalsukan proot (rc=0 palsu) — butuh kernel/root asli'; return 1; }\n" +
                        "mknod(){ echo 'mknod: dipalsukan proot — device node tidak benar-benar dibuat'; return 1; }\n" +
                        "unshare(){ echo 'unshare: dipalsukan proot — namespace tidak benar-benar dibuat'; return 1; }\n",
                        ""))
                }
            } catch (_: Throwable) {}
            try {
                File(KaliPaths.rootfsDir, "etc/apt/apt.conf.d").mkdirs()
                // S-3 (audit): Use-Pty=0 → maintainer script tidak menggantung
                // menunggu TTY; timeout eksplisit biar retry terukur
                File(KaliPaths.rootfsDir, "etc/apt/apt.conf.d/99devshell").writeText(
                    "Acquire::ForceIPv4 \"true\";\n" +
                    "Acquire::Retries \"3\";\n" +
                    "Acquire::http::Timeout \"30\";\n" +
                    "Acquire::https::Timeout \"30\";\n" +
                    // P1.3 audit 16 Nov: jangan unduh terjemahan indeks paket —
                    // hemat kuota & waktu apt update (belum pernah dipakai)
                    "Acquire::Languages \"none\";\n" +
                    // BUG-13 laporan 17 Nov: cache apt bisa membengkak (294 MB
                    // di device friend). Hapus .deb otomatis setelah terpasang —
                    // dua scope biar yakin (docker-clean pakai pola sama)
                    "Binary::apt::APT::Keep-Downloaded-Packages \"false\";\n" +
                    "APT::Keep-Downloaded-Packages \"false\";\n" +
                    "Dpkg::Use-Pty \"0\";\n" +
                    "Dpkg::Options {\"--force-confold\";\"--force-confdef\";};\n")
            } catch (_: Throwable) {}
            // 2) .bashrc: tema prompt + info sistem DevShell + trap cwd
            //    (bersihkan sisa v1.14 KX & baris neofetch lama — kini lewat DSX)
            val rc = File(home, ".bashrc")
            var txt = if (rc.exists()) rc.readText() else ""
            txt = txt.replace(
                "[ -f /root/.kx/kx.sh ] && . /root/.kx/kx.sh\n", "")
            txt = txt.replace(
                "if [ -t 0 ] && [ -z \"\$KX_FETCH\" ]; then export KX_FETCH=1; /root/.kx/bin/kxfetch; fi\n", "")
            txt = txt.replace(
                "if [ -t 0 ] && [ -z \"\$KALINATIVE_NF\" ] && command -v neofetch >/dev/null 2>&1; then export KALINATIVE_NF=1; neofetch; fi\n", "")
            val dsxLine =
                "[ -f /root/.config/devshell/prompt.sh ] && . /root/.config/devshell/prompt.sh\n" +
                "if [ -t 0 ] && [ -z \"\$DEVDSH_FETCH\" ]; then export DEVDSH_FETCH=1; /root/.config/devshell/fetch; fi\n"
            if (!txt.contains("devshell/prompt.sh")) txt = txt + dsxLine
            if (!txt.contains("KALINATIVE_TRAP")) txt = txt +
                "if [ -z \"\$KALINATIVE_TRAP\" ]; then export KALINATIVE_TRAP=1; trap 'printf %s \"\$PWD\" > /root/.kxpwd' EXIT; fi\n"
            // BUG-05 (laporan 17 Nov R-05): peringatan SEKALI saat user bekerja
            // di /sdcard — FUSE noexec, npm/venv/git-hook pasti gagal di sana
            // BUG-18 + BUG-18b (laporan 17 Nov): versi v1.54 menempel
            // fungsi ke PROMPT_COMMAND biasa — trik Kali
            // "PROMPT_COMMAND=echo" MENIMPA rantai mulai prompt kedua,
            // peringatan mati setelah prompt pertama. Fix: hapus versi lama
            // (rootfs dari v1.54/v1.55 ikut dibersihkan) lalu pasang rantai
            // yang memulihkan dirinya sendiri; pola case juga kini menangkap
            // /sdcard persis (bukan hanya /sdcard/*).
            val oldWarn = "devshell_cwd_warn(){ case \"\$PWD\" in /sdcard/*) [ -z \"\$DEVSHL_SW\" ] && export DEVSHL_SW=1 && echo '>> PERINGATAN: /sdcard tidak bisa exec/symlink (FUSE Android) — proyek di /root/storage, salin balik: devshell-storage sync push' ;; esac; }\n" +
                                "PROMPT_COMMAND=\"\${PROMPT_COMMAND:+\$PROMPT_COMMAND; }devshell_cwd_warn\""
            val newWarnPrev = "devshell_cwd_warn(){ case \"\$PWD\" in /sdcard|/sdcard/*) [ -z \"\$DEVSHL_SW\" ] && export DEVSHL_SW=1 && echo '>> PERINGATAN: /sdcard tidak bisa exec/symlink (FUSE Android) — proyek di /root/storage, salin balik: devshell-storage sync push' ;; esac; }\n" +
                                "# BUG-18 (laporan 17 Nov): JANGAN tempel fungsi ke string PROMPT_COMMAND\n" +
                                "# biasa — trik Kali \"PROMPT_COMMAND=echo\" menimpa rantai mulai prompt\n" +
                                "# kedua sehingga peringatan mati setelah prompt pertama. Rantai ini\n" +
                                "# memulihkan dirinya sendiri: prompt #1 menjalankan warn lalu mengganti\n" +
                                "# PROMPT_COMMAND menjadi \"echo; devshell_cwd_warn\" (baris kosong gaya\n" +
                                "# Kali tetap ada, dan warn jalan di SETIAP prompt).\n" +
                                "PROMPT_COMMAND='devshell_cwd_warn; PROMPT_COMMAND=\"echo; devshell_cwd_warn\"'"
            val newWarn = "devshell_cwd_warn(){ case \"\$PWD\" in /sdcard|/sdcard/*) [ -z \"\$DEVSHL_SW\" ] && export DEVSHL_SW=1 && echo '>> PERINGATAN: /sdcard tidak bisa exec/symlink (FUSE Android) — proyek di /root/storage, salin balik: devshell-storage sync push' ;; esac; case \"\$PWD\" in */Android/data|*/Android/data/*) [ -z \"\$DEVSHL_DATA_SW\"] && export DEVSHL_DATA_SW=1 && echo '>> di Android/data: ls otomatis via devshell-data (uid 2000); manual: devshell-data ls <folder>';; esac; }\n" +
                                "# BUG-18 (laporan 17 Nov): JANGAN tempel fungsi ke string PROMPT_COMMAND\n" +
                                "# biasa — trik Kali \"PROMPT_COMMAND=echo\" menimpa rantai mulai prompt\n" +
                                "# kedua sehingga peringatan mati setelah prompt pertama. Rantai ini\n" +
                                "# memulihkan dirinya sendiri: prompt #1 menjalankan warn lalu mengganti\n" +
                                "# PROMPT_COMMAND menjadi \"echo; devshell_cwd_warn\" (baris kosong gaya\n" +
                                "# Kali tetap ada, dan warn jalan di SETIAP prompt).\n" +
                                "PROMPT_COMMAND='devshell_cwd_warn; PROMPT_COMMAND=\"echo; devshell_cwd_warn\"'"
            val newWarn86 = "devshell_cwd_warn(){ case \"\$PWD\" in /sdcard|/sdcard/*) [ -z \"\$DEVSHL_SW\" ] && export DEVSHL_SW=1 && echo '>> PERINGATAN: /sdcard tidak bisa exec/symlink (FUSE Android) — proyek di /root/storage, salin balik: devshell-storage sync push' ;; esac; case \"\$PWD\" in */[Aa]ndroid/[Dd]ata|*/[Aa]ndroid/[Dd]ata/*) [ -z \"\$DEVSHL_DATA_SW\" ] && export DEVSHL_DATA_SW=1 && echo '>> di Android/data: ls otomatis via devshell-data (uid 2000); manual: devshell-data ls <folder>';; esac; }\n" +
                                "# BUG-18 (laporan 17 Nov): JANGAN tempel fungsi ke string PROMPT_COMMAND\n" +
                                "# biasa — trik Kali \"PROMPT_COMMAND=echo\" menimpa rantai mulai prompt\n" +
                                "# kedua sehingga peringatan mati setelah prompt pertama. Rantai ini\n" +
                                "# memulihkan dirinya sendiri: prompt #1 menjalankan warn lalu mengganti\n" +
                                "# PROMPT_COMMAND menjadi \"echo; devshell_cwd_warn\" (baris kosong gaya\n" +
                                "# Kali tetap ada, dan warn jalan di SETIAP prompt).\n" +
                                "PROMPT_COMMAND='devshell_cwd_warn; PROMPT_COMMAND=\"echo; devshell_cwd_warn\"'"
            txt = txt.replace(oldWarn, "")
            txt = txt.replace(newWarnPrev, newWarn)
            txt = txt.replace(newWarn, newWarn86)
            if (!txt.contains("devshell_cwd_warn")) txt = txt + newWarn
            // v1.63 code82 (request user): ls DI DALAM Android/data harus
            // dapat izin — fungsi ls khusus: cwd di Android/data + bridge
            // hidup → delegasi devshell-data (uid 2000, izin beneran);
            // bridge mati → ls asli + pesan arahan devshell-data.
            val lsFn =
                "\n# v1.63 FIX-86: ls di Android/data lewat devshell-data (uid 2000)\n" +
                "unalias ls 2>/dev/null\n" +
                "function devshell_ls_data(){\n" +
                "  local _ncm=0; shopt -q nocasematch && _ncm=1; shopt -s nocasematch\n" +
                "  case \"\$PWD\" in */Android/data|*/Android/data/*) ;; *) [ \"\$_ncm\" -eq 0 ] && shopt -u nocasematch; return 2;; esac\n" +
                "  local _hp=\"\$PWD\"\n" +
                "  case \"\$_hp\" in\n" +
                "    /root/storage/emulated/0*) _hp=\"/sdcard\${_hp#/root/storage/emulated/0}\";;\n" +
                "    /root/storage/emulated*) _hp=\"/sdcard\${_hp#/root/storage/emulated}\";;\n" +
                "    /root/storage/shared*) _hp=\"/sdcard\${_hp#/root/storage/shared}\";;\n" +
                "  esac\n" +
                "  local _args=() _p _has_path=0\n" +
                "  for _p in \"\$@\"; do\n" +
                "    case \"\$_p\" in\n" +
                "      -*) _args+=(\"\$_p\");;\n" +
                "      /*) case \"\$_p\" in /root/storage/emulated/0*) _args+=(\"/sdcard\${_p#/root/storage/emulated/0}\");; /root/storage/emulated*) _args+=(\"/sdcard\${_p#/root/storage/emulated}\");; /root/storage/shared*) _args+=(\"/sdcard\${_p#/root/storage/shared}\");; *) _args+=(\"\$_p\");; esac; _has_path=1;;\n" +
                "      *) _args+=(\"\$_hp/\$_p\"); _has_path=1;;\n" +
                "    esac\n" +
                "  done\n" +
                "  [ \"\$_has_path\" -eq 0 ] && _args+=(\"\$_hp\")\n" +
                "  [ \"\$_ncm\" -eq 0 ] && shopt -u nocasematch\n" +
                "  if [ -f /root/.devshell-shizuku/bridge.py ] && python3 -c 'import socket; s=socket.socket(socket.AF_UNIX,socket.SOCK_STREAM); s.settimeout(3); s.connect(chr(0)+\"id.devtools.mobile.bridge\"); s.close()' 2>/dev/null; then\n" +
                "    devshell-data ls \"\${_args[@]}\"\n" +
                "    return \$?\n" +
                "  fi\n" +
                "  command ls \"\$@\"; local _rc=\$?\n" +
                "  [ \$_rc -ne 0 ] && echo \">> Android/data terkunci untuk app uid. Pakai: devshell-data ls \$PWD\" >&2\n" +
                "  return \$_rc\n" +
                "}\n" +
                "function ls(){\n" +
                "  devshell_ls_data \"\$@\"; local _rc=\$?\n" +
                "  if [ \$_rc -eq 2 ]; then command ls --color=auto \"\$@\"; return \$?; fi\n" +
                "  return \$_rc\n" +
                "}\n"
            // code83: perbaiki sambungan rusak code82 (newWarn tanpa \n + lsFn)
            txt = txt.replace("\"'# v1.63 code82", "\"'\n# v1.63 code82")
            // code84: definisi "ls(){" code82/83 bentrok dengan alias ls
            // bawaan Kali (alias ter-expand -> syntax error; alias juga
            // menang atas fungsi saat dipanggil). Migrasi file lama:
            // keyword function + unalias + warna ls dipertahankan manual.
            txt = txt.replace("\nls(){\n", "\nfunction ls(){\n")
            if (!txt.contains("unalias ls")) {
                txt = txt.replace(
                    "# v1.63 code82: ls di Android/data lewat devshell-data (uid 2000)\n",
                    "# v1.63 code82: ls di Android/data lewat devshell-data (uid 2000)\n" +
                    "unalias ls 2>/dev/null\n")
            }
            txt = txt.replace("if [ \$_rc -eq 2 ]; then command ls \"\$@\"",
                "if [ \$_rc -eq 2 ]; then command ls --color=auto \"\$@\"")
            // code86: blok ls lama (termasuk patch guest agent) diganti
            // versi app terbaru sekali — dicirikan marker FIX-86.
            if (!txt.contains("FIX-86") && txt.contains("devshell_ls_data")) {
                val s0 = txt.indexOf("# v1.63 code82")
                if (s0 >= 0) {
                    var s1 = txt.indexOf("function ls(){", s0)
                    if (s1 < 0) s1 = txt.indexOf("ls(){", s0)
                    val e0 = if (s1 >= 0) txt.indexOf("\n}\n", s1) else -1
                    if (s1 > s0 && e0 > s1)
                        txt = txt.substring(0, s0) + txt.substring(e0 + 3)
                }
            }
            if (!txt.contains("devshell_ls_data")) txt = txt + lsFn
            rc.writeText(txt)
            File(home, ".kx").deleteRecursively()
            // 3) neofetch asli dari GitHub — di-bundle di assets, dipasang langsung ke rootfs
            val nf = File(KaliPaths.rootfsDir, "usr/bin/neofetch")
            if (!nf.exists()) {
                try {
                    nf.parentFile?.mkdirs()
                    assets.open("neofetch").use { input ->
                        nf.outputStream().use { input.copyTo(it) }
                    }
                    nf.setExecutable(true, false)
                    RootfsState.log("neofetch dipasang dari bundle ke /usr/bin/neofetch\n")
                } catch (e: Throwable) {
                    RootfsState.log("pasang neofetch gagal: " + e.message + "\n")
                }
            }
            // 4) DSX — tema prompt + tool info sistem (ditulis ulang = selalu segar)
            val spx = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            val dsxDir = File(home, ".config/devshell")
            dsxDir.mkdirs()
            assetCopy("themes/prompt/" + (spx.getString("promptTheme", "default") ?: "default")
                + ".sh", File(dsxDir, "prompt.sh"))
            // code85: fungsi ls khusus Android/data juga dipasang di prompt.sh
            // (di-source tiap shell lewat .bashrc) — jaring pengaman bila
            // blok akhir .bashrc tidak tereksekusi pada urutan tertentu.
            try {
                val pf2 = File(dsxDir, "prompt.sh")
                val pt = if (pf2.exists()) pf2.readText() else ""
                if (!pt.contains("devshell_ls_data")) pf2.appendText(lsFn)
            } catch (_: Throwable) {}
            assetCopy("dsx/fetch", File(dsxDir, "fetch"))?.setExecutable(true, false)
            File(dsxDir, "tool.conf").writeText(
                spx.getString("fetchTool", "neofetch") ?: "neofetch")
            // tool fetch yang SUDAH DI-BUNDLE — user tidak perlu unduh apa pun
            File(KaliPaths.rootfsDir, "usr/local/bin").mkdirs()
            assetCopy("dsx/fetchers/pfetch",
                File(KaliPaths.rootfsDir, "usr/local/bin/pfetch"))?.setExecutable(true, false)
            assetCopy("dsx/bin/nettest",
                File(KaliPaths.rootfsDir, "usr/local/bin/nettest"))?.setExecutable(true, false)
            assetCopy("dsx/bin/fastfetch",
                File(KaliPaths.rootfsDir, "usr/local/bin/fastfetch"))?.setExecutable(true, false)
            assetCopy("dsx/bin/macchina",
                File(KaliPaths.rootfsDir, "usr/local/bin/macchina"))?.setExecutable(true, false)
            assetCopy("dsx/bin/screenfetch",
                File(KaliPaths.rootfsDir, "usr/local/bin/screenfetch"))?.setExecutable(true, false)
            // hyfetch (bundled — GPL-3.0, hyfetch/hyfetch): pohon python3 + 2 biner
            val hyRoot = File(KaliPaths.rootfsDir, "usr")
            assetCopyTree("dsx/hyfetchusr", hyRoot)
            // config default hyfetch (preset rainbow — tampilan klasik) agar TANPA
            // wizard manual: dipasang bila belum ada ATAU masih skema lama yang rusak
            try {
                val hyCfg = File(KaliPaths.rootfsDir, "root/.config/hyfetch.json")
                // S-8 (audit): kondisi tadinya terbalik — config valid user malah
                // ditimpa tiap sesi. Sekarang: pasang hanya kalau belum ada.
                if (!hyCfg.exists()) assetCopy("dsx/hyfetch.json", hyCfg)
            } catch (_: Throwable) {}
        } catch (_: Throwable) {}
    }

    /** salin asset → file rootfs (folder dibuat otomatis) */
    private fun assetCopy(asset: String, out: File): File? = try {
        out.parentFile?.mkdirs()
        assets.open(asset).use { i -> out.outputStream().use { i.copyTo(it) } }
        out
    } catch (e: Throwable) {
        RootfsState.log("dsx asset " + asset + " gagal: " + e.message)
        null
    }

    /** salin folder asset secara rekursif → rootfs */
    private fun assetCopyTree(assetDir: String, dstRoot: File) {
        try {
            val items = assets.list(assetDir) ?: return
            if (items.isEmpty()) {
                // file biasa — salin
                assetCopy(assetDir, File(dstRoot, assetDir.substringAfterLast('/')))
                return
            }
            for (it in items) {
                val child = assetDir + "/" + it
                val dst = File(dstRoot, it)
                if ((assets.list(child) ?: arrayOf()).isEmpty()) {
                    assetCopy(child, dst)?.setExecutable(true, false)
                } else {
                    dst.mkdirs()
                    assetCopyTree(child, dst)
                }
            }
        } catch (e: Throwable) {
            RootfsState.log("dsx tree " + assetDir + " gagal: " + e.message)
        }
    }

    /** pasang session ke terminalView (tunggu ukuran kalau perlu) */
    private fun attachTo(s: TerminalSession) {
        val tryAttach = {
            if (terminalView.width > 0 && !attached) {
                attached = true
                terminalView.attachSession(s)
                terminalView.requestFocus()
            }
        }
        if (terminalView.width > 0) tryAttach()
        else terminalView.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> tryAttach() }
    }

    // ==== keep-frame alive: HyperOS kadang membiarkan doFrame TIDAK dijadwalkan —
    // Artinya invalidate ditandai tapi tidak pernah dirender. Loop Choreographer
    // memaksa doFrame terus berjalan (1.6 dtk setelah aktivitas terakhir).
    // RINGAN (v1.44): dulu loop ini invalidate() SETIAP frame — saat opencode
    // jalan (TUI terus mengeluarkan output) loop tak pernah berhenti → repaint
    // penuh 60-120 fps tanpa henti → CPU terbakar → lag. Sekarang: rantai doFrame
    // tetap dipelihara (obat stall HyperOS), tapi invalidate hanya jika buffer
    // terminal BENAR-BENAR berubah (frameDirty).
    private val choro = android.view.Choreographer.getInstance()
    private var paintAlive = false
    private var lastFrameActivity = 0L
    @Volatile private var frameDirty = false
    private val keepFrameCb = object : android.view.Choreographer.FrameCallback {
        override fun doFrame(frameTimeNanos: Long) {
            if (!paintAlive) return
            if (frameDirty) {
                frameDirty = false
                try { terminalView.invalidate() } catch (_: Throwable) {}
            }
            val now = android.os.SystemClock.elapsedRealtime()
            if (now - lastFrameActivity < 1600) choro.postFrameCallback(this)
            else { paintAlive = false; dbg("keepFrame stop") }
        }
    }
    private fun keepFrame() {
        lastFrameActivity = android.os.SystemClock.elapsedRealtime()
        frameDirty = true   // ada perubahan → frame berikutnya men-render
        if (!paintAlive) {
            paintAlive = true
            dbg("keepFrame start")
            choro.postFrameCallback(keepFrameCb)
        }
    }

    override fun onPause() {
        super.onPause()
        paintAlive = false
    }

    override fun onResume() {
        super.onResume()
        keepFrame()
        try { ShizukuKit.startBridge(this) } catch (_: Throwable) {}
        // code89: self-heal sesi berjalan — file guest (bridge.py/api.py/
        // env.sh) ditulis app sekarang bila toggle aktif, tanpa sesi baru
        try {
            if (ShizukuKit.enabled(this)) ShizukuKit.extractRish(this)
        } catch (_: Throwable) {}
        // bug laporan user: setelah PASANG selesai di plugin, tombol JALANKAN di
        // drawer tidak muncul sampai pindah tab — refresh isi drawer di sini
        if (drawer != null) refreshDrawer()
        if (drawerTab == 1) refreshPluginPane()
        // terapkan state bar tombol dari Pengaturan / tombol ⌨ drawer
        val sp = getSharedPreferences("devshell", Activity.MODE_PRIVATE)
        keysBar?.visibility =
            if (sp.getBoolean("keysBarOn", true)) android.view.View.VISIBLE
            else android.view.View.GONE
        applyThemeIfDirty(sp)
    }

    /** tema warna/font diubah dari ThemeActivity → pasang di terminal + bar */
    private fun applyThemeIfDirty(sp: android.content.SharedPreferences) {
        val colorId = sp.getString("themeColor", "kali") ?: "kali"
        val fontId = sp.getString("fontId", "meslo") ?: "meslo"
        val applyColors = RootfsState.themeDirty || colorId != lastColorId
        val applyFont = RootfsState.fontDirty || fontId != lastFontId
        if (!applyColors && !applyFont) return
        if (applyColors) {
            RootfsState.themeDirty = false
            lastColorId = colorId
            ThemeStore.applyColorTheme(this, colorId)
            terminalView.invalidate()
            val t = ThemeStore.loadColorTheme(this, colorId)
            keysBar?.setBackgroundColor(t?.bg ?: Color.BLACK)
            (terminalView.parent as? android.view.ViewGroup)?.setBackgroundColor(
                t?.bg ?: Color.BLACK)
        }
        if (applyFont) {
            RootfsState.fontDirty = false
            lastFontId = fontId
            try { terminalView.setTypeface(ThemeStore.typeface(this, fontId)) }
            catch (_: Throwable) {}
        }
    }
    private var lastColorId = "kali"
    private var lastFontId = "mono"

    private var dbgCount = 0

    // ================== fase 2: GUI XFCE — DIHAPUS (DevShell = CLI murni) ==================

    /** log mentah ke Download/DevShell-terminal.log (max 250 entri) — untuk debug keyboard */
    private fun dbg(msg: String) {
        // T-5 (audit): debug logging hanya di build debug — rilis tidak menulis
        // disk dari UI thread tiap frame/tombol
        if (!BuildConfig.DEBUG) return
        try {
            if (dbgCount++ > 250) return
            RootfsState.downloadLogFile?.appendText(
                (System.currentTimeMillis() % 100000).toString() + " " + msg + "\n")
        } catch (_: Throwable) {}
    }

    /** device IME/HyperOS: buffer commitText bikin huruf untuk muncul harus ada interaksi lain.
        bypass: key event non-system dikirim langsung path Termux (TerminalView.onKeyDown),
        IME tidak pernah nampung/batch — tulisannya langsung di-write ke pty */
    override fun dispatchKeyEvent(ev: KeyEvent): Boolean {
        // sensor SIDIK JARI (Xiaomi dkk.) mengirim tombol F1-F12 ke app → terminal
        // mencetak "~"/karakter aneh saat tidak sengaja menyentuhnya. Blokir total —
        // HP tanpa keyboard fisik tak perlu F-key.
        if (ev.keyCode >= KeyEvent.KEYCODE_F1 && ev.keyCode <= KeyEvent.KEYCODE_F12)
            return true
        // mode input terbuka? ketikan mesti ke kolom input, BUKAN ke terminal
        if (inputMode) return super.dispatchKeyEvent(ev)
        // code105: kolom teks berfokus (search plugin dll.) — BACKSPACE
        // dsb. milik EditText; jangan kirim ke terminal (hapus teks rusak)
        if (currentFocus is android.widget.EditText) return super.dispatchKeyEvent(ev)
        val down = ev.action == KeyEvent.ACTION_DOWN && !ev.isSystem()
        val s = session
        if (down && s != null && s.isRunning) {
            val r = terminalView.onKeyDown(ev.keyCode, ev)
            dbg("key kc=" + ev.keyCode + " uni=" + ev.unicodeChar + " consumed=" + r +
                " t=" + (System.currentTimeMillis() % 100000))
            keepFrame()
            return r
        }
        return super.dispatchKeyEvent(ev)
    }

    // ================== TerminalSessionClient ==================
    override fun onTextChanged(changedSession: TerminalSession?) {
        terminalView.onScreenUpdated()
        keepFrame()
        // (Kira, audit render): delay 120/260 ms diganti frame-scheduling bawaan
        // Android — redraw menyatu dengan vsync berikutnya, tidak nundaa-nundaa.
        // Ini solusi gejala HyperOS "teks muncul setelah tap" tanpa menambah delay.
        terminalView.postInvalidateOnAnimation()
        dbg("onTextChanged tiles=" + (System.currentTimeMillis() % 100000))
    }
    override fun onTitleChanged(changedSession: TerminalSession?) {}
    /** v1.58: exit lewat konfirmasi — kode exit paksa TIDAK dianggap error
        (tanpa toast "shell exited" / layar diagnosa palsu). */
    private var silentKill = false
    override fun onSessionFinished(finishedSession: TerminalSession?) {
        var code = finishedSession?.getExitStatus() ?: -1
        if (silentKill) {
            silentKill = false
            code = 0
        }
        try {
            val err = prootLog?.takeIf { it.exists() }?.readText()?.take(3000) ?: ""
            RootfsState.log("terminal exit=" + code + " diag=" + isDiagnostic +
                (if (err.isNotEmpty()) "\nstderr: " + err else ""))
        } catch (_: Throwable) {}
        if (isDiagnostic) {
            isDiagnostic = false
            return
        }
        val idx = sessions.indexOf(finishedSession)
        if (idx < 0) return // sesi yang tidak terdaftar (diag transien) — abaikan
        if (drawerTab == 1) refreshPluginPane()
        removeSessionAt(idx, code)
    }

    /** buang sesi ke-i dari daftar; kosong = tutup app/diagnostik, isi = pindah tetangga */
    private fun removeSessionAt(idx: Int, code: Int) {
        val dead = sessions[idx]
        RootfsState.sessionNames.remove(dead)
        sessions.removeAt(idx)
        if (sessions.isEmpty()) {
            RootfsState.heldSession = null
            RootfsState.heldSessionTag = null
            if (code == 0) markSessionCleanExit()
            if (code != 0) {
                // sesi terakhir mati tidak normal: tampilkan diagnosa sekali
                Toast.makeText(this, getString(R.string.toast_shell_exit, code),
                    Toast.LENGTH_LONG).show()
                terminalView.post { startDiagnosticSession() }
            } else {
                terminalView.post { exitTerminal() }
            }
            return
        }
        // masih ada sesi lain: pindah ke tetangga
        current = (idx - 1).coerceIn(0, sessions.size - 1)
        session = sessions[current]
        attached = false
        refreshDrawer()
        attachTo(sessions[current])
        if (code != 0) Toast.makeText(this, getString(R.string.toast_term_exit, idx + 1, code),
            Toast.LENGTH_SHORT).show()
    }

    /** v1.58 (permintaan user): proses tamu yang masih jalan di sesi —
        turunan proses sesi di /proc, di luar rantai dasar sh/proot/bash.
        Return: (pasangan pid-nama proses ekstra, pid bash guest). */
    private fun guestTree(shPid: Int): Pair<List<Pair<Int, String>>, Int> {
        val extras = ArrayList<Pair<Int, String>>()
        var bashPid = 0
        try {
            val ppidOf = HashMap<Int, Int>()
            val commOf = HashMap<Int, String>()
            for (d in File("/proc").listFiles() ?: emptyArray()) {
                val pid = d.name.toIntOrNull() ?: continue
                if (pid <= 0) continue
                val stat = try { File(d, "stat").readText() } catch (_: Throwable) { continue }
                val open = stat.indexOf('(')
                val close = stat.lastIndexOf(')')
                if (open < 0 || close < 0 || close <= open) continue
                val f = stat.substring(close + 2).split(' ')
                if (f.size < 2) continue
                val pp = f[1].trim().toIntOrNull() ?: continue
                ppidOf[pid] = pp
                commOf[pid] = stat.substring(open + 1, close)
            }
            val kidsOf = HashMap<Int, MutableList<Int>>()
            for ((pid, pp) in ppidOf) kidsOf.getOrPut(pp) { ArrayList() }.add(pid)
            val kidsRoot = kidsOf[shPid] ?: emptyList()
            val base = setOf("sh", "proot", "bash")
            val q = ArrayDeque<Int>()
            q.addAll(kidsRoot)
            while (q.isNotEmpty()) {
                val pid = q.removeFirst()
                val nm = commOf[pid] ?: continue
                // bash guest = bash PERTAMA dari akar (urut BFS) — bisa anak
                // langsung (sh exec) atau cucu via proot; nested bash belakangan
                if (nm == "bash" && bashPid == 0) bashPid = pid
                if (nm !in base) extras.add(pid to nm)
                q.addAll(kidsOf[pid] ?: emptyList())
            }
        } catch (_: Throwable) {}
        return extras to bashPid
    }

    /** klik EXIT di drawer: ada proses jalan → minta konfirmasi dulu;
        tanpa proses → langsung exit seperti biasa (tanpa dialog). */
    private fun confirmExitIfRunning() {
        val s = session ?: return
        if (!s.isRunning) { killCurrent(); return }
        val (extras, _) = guestTree(s.getPid())
        if (extras.isEmpty()) { killCurrent(); return }
        val names = extras.groupingBy { it.second }.eachCount().entries
            .sortedByDescending { it.value }
            .joinToString(", ") { if (it.value > 1) it.key + " x" + it.value else it.key }
        android.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.exit_proc_title))
            .setMessage(getString(R.string.exit_proc_msg, names))
            .setNegativeButton(getString(R.string.act_cancel), null)
            .setPositiveButton(getString(R.string.exit_proc_yes)) { _, _ -> killCurrentHard() }
            .show()
    }

    /** exit terkonfirmasi: proses tamu dimatikan berurutan (SIGTERM →
        SIGKILL, lalu bash guest) supaya tidak ada sisa; shell sesi disuduti
        via finishIfRunning — buku onSessionFinished tetap jalan normal. */
    private fun killCurrentHard() {
        val s = session ?: return
        val shPid = s.getPid()
        val (extras, bashPid) = guestTree(shPid)
        val sigTerm = android.system.OsConstants.SIGTERM
        val sigKill = android.system.OsConstants.SIGKILL
        fun sigAll(pids: List<Int>, sig: Int) {
            for (p in pids) try { android.system.Os.kill(p, sig) } catch (_: Throwable) {}
        }
        if (extras.isNotEmpty() || bashPid > 0) {
            sigAll(extras.map { it.first }, sigTerm)
            try { Thread.sleep(300) } catch (_: Throwable) {}
            sigAll(extras.map { it.first }, sigKill)
            if (bashPid > 0) try { android.system.Os.kill(bashPid, sigKill) } catch (_: Throwable) {}
            try { Thread.sleep(150) } catch (_: Throwable) {}
        }
        silentKill = true
        if (s.isRunning) {
            s.finishIfRunning()
        } else {
            silentKill = false
            val idx = sessions.indexOf(s)
            if (idx >= 0) removeSessionAt(idx, 0)
        }
    }

    /** EXIT di drawer: akhiri HANYA sesi yang sedang dipilih */
    private fun killCurrent() {
        val s = session ?: return
        if (s.isRunning) {
            s.finishIfRunning()   // buku-nya ditangani onSessionFinished → removeSessionAt
        } else {
            val idx = sessions.indexOf(s)
            if (idx >= 0) removeSessionAt(idx, 0)   // sesi basi (sudah mati): buang langsung
        }
    }

    /** tekan-lama sesi: ganti nama — panel modern lebar (bukan popup kecil) */
    private fun renameDialog(i: Int) {
        val s = sessions.getOrNull(i) ?: return
        val dm = resources.displayMetrics
        val pad = (20 * dm.density).toInt()
        val accent = 0xFF5C5CFF.toInt()
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF0D0F0D.toInt())
            setPadding(pad, pad, pad, pad)
        }
        box.addView(TextView(this).apply {
            text = getString(R.string.rename_title)
            setTextColor(Color.WHITE)
            textSize = 18f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        })
        box.addView(TextView(this).apply {
            text = getString(R.string.rename_for, RootfsState.sessionNames[s]
                ?: getString(R.string.terminal_n, i + 1))
            setTextColor(0xFF9AA0A6.toInt())
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setPadding(0, (4 * dm.density).toInt(), 0, (14 * dm.density).toInt())
        })
        val input = EditText(this)
        input.setSingleLine(true)
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(0xFF555555.toInt())
        input.hint = "nama baru"
        input.textSize = 16f
        input.setTypeface(Typeface.MONOSPACE)
        input.setText(RootfsState.sessionNames[s] ?: getString(R.string.terminal_n, i + 1))
        input.setSelectAllOnFocus(true)
        input.background = android.graphics.drawable.GradientDrawable().apply {
            setColor(0xFF141414.toInt())
            setStroke((1.5f * dm.density).toInt(), accent)
            cornerRadius = 14f * dm.density
        }
        input.setPadding((14 * dm.density).toInt(), (12 * dm.density).toInt(),
            (14 * dm.density).toInt(), (12 * dm.density).toInt())
        box.addView(input)
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.END
            setPadding(0, (16 * dm.density).toInt(), 0, 0)
        }
        fun tBtn(label: String, fg: Int, bg: Int, bold: Boolean, act: () -> Unit) {
            row.addView(TextView(this).apply {
                text = label
                setTextColor(fg)
                textSize = 15f
                typeface = if (bold) Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                           else Typeface.MONOSPACE
                background = android.graphics.drawable.GradientDrawable().apply {
                    setColor(bg)
                    cornerRadius = 14f * dm.density
                }
                setPadding((18 * dm.density).toInt(), (10 * dm.density).toInt(),
                    (18 * dm.density).toInt(), (10 * dm.density).toInt())
                (layoutParams as? LinearLayout.LayoutParams)?.let { lp ->
                    lp.leftMargin = (10 * dm.density).toInt()
                }
                setOnClickListener { act() }
            })
        }
        val dlg = android.app.AlertDialog.Builder(this).create()
        tBtn(getString(R.string.act_cancel), 0xFF9AA0A6.toInt(), 0xFF1A1A1A.toInt(), false) { dlg.dismiss() }
        tBtn(getString(R.string.act_set), 0xFF000000.toInt(), accent, true) {
            val n = input.text.toString().trim()
            if (n.isNotEmpty()) RootfsState.sessionNames[s] = n
            refreshDrawer()
            dlg.dismiss()
        }
        box.addView(row)
        dlg.setView(box)
        dlg.show()
        dlg.window?.apply {
            setLayout((dm.widthPixels * 0.92f).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT)
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT))
        }
        input.requestFocus()
        try {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showSoftInput(input, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT)
        } catch (_: Throwable) {}
    }

    /** sesi diagnostik: bash dibuka non-interaktif dengan stderr->file, hasil dicetak */
    private fun startDiagnosticSession() {
        if (isDiagnostic) return
        isDiagnostic = true
        attached = false
        session?.finishIfRunning()

        val prootPath = KaliPaths.prootPath
        val rootfsDir = KaliPaths.rootfsDir
        val bashPath = if (File(rootfsDir, "bin/bash").exists()) "/bin/bash" else "/usr/bin/bash"
        val logFile = prootLog ?: return

        val script = "'" + prootPath + "' --link2symlink --kill-on-exit -0 --rootfs='" +
            rootfsDir.absolutePath + "' --cwd=/root " +
            "--bind=/dev --bind=/proc --bind=/sys --bind=/sdcard --bind=/storage " +
            // BUG-01 (retest 17 Nov): /dev/shm tidak ada → python multiprocessing
            // mati (sem_open hardcodes /dev/shm). Dir milik app di-bind ke sana.
            "--bind='" + KaliPaths.shmDir.apply { mkdirs() }.absolutePath + ":/dev/shm' " +
            "--bind=/dev/null:/sys/fs/selinux " +
            "'" + bashPath + "' -c 'echo diag-ok; id; uname -m; echo DIAG-SELESAI' 2>'" +
            logFile.absolutePath + "'\n" +
            "echo '--- isi stderr diagnostik ---'\n" +
            "cat '" + logFile.absolutePath + "'\n" +
            "exit 0\n"

        val env = arrayOf(
            "LD_LIBRARY_PATH=" + KaliPaths.libDir.absolutePath,
            "PROOT_LOADER=" + KaliPaths.prootLoaderPath,
            "PROOT_TMP_DIR=" + KaliPaths.prootTmpDir.absolutePath,
            "PROOT_NO_SECCOMP=1",
            "TERM=xterm-256color",
            "LANG=C.UTF-8",
            "COLORTERM=truecolor"
        )
        val s = TerminalSession("/system/bin/sh", filesDir.absolutePath,
            arrayOf("/system/bin/sh", "-c", script), env, null, this)
        session = s
        attachTo(s)
    }
    override fun onPasteTextFromClipboard(session: TerminalSession?) {
        sendPaste()
    }
    override fun onBell(session: TerminalSession?) {}
    override fun onColorsChanged(session: TerminalSession?) {
        terminalView.onScreenUpdated()
    }
    override fun onTerminalCursorStateChange(state: Boolean) {}
    override fun getTerminalCursorStyle(): Int = TerminalEmulator.DEFAULT_TERMINAL_CURSOR_STYLE
    override fun onCopyTextToClipboard(session: TerminalSession?, text: String?) {
        try {
            val t = text ?: return
            if (t.isNotEmpty()) {
                val cm = getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                    as android.content.ClipboardManager
                cm.setPrimaryClip(android.content.ClipData.newPlainText("kali", t))
            }
        } catch (_: Throwable) {}
    }
    override fun logError(tag: String?, message: String?) { android.util.Log.e(tag ?: "KALI", message ?: "") }
    override fun logWarn(tag: String?, message: String?) { android.util.Log.w(tag ?: "KALI", message ?: "") }
    override fun logInfo(tag: String?, message: String?) { android.util.Log.i(tag ?: "KALI", message ?: "") }
    override fun logDebug(tag: String?, message: String?) {}
    override fun logVerbose(tag: String?, message: String?) {}
    override fun logStackTraceWithMessage(tag: String?, message: String?, e: Exception?) {
        android.util.Log.e(tag ?: "KALI", message ?: "", e)
    }
    override fun logStackTrace(tag: String?, e: Exception?) {
        android.util.Log.e(tag ?: "KALI", "stacktrace", e)
    }

    // ================== TerminalViewClient ==================
    override fun onScale(scale: Float): Float {
        // CUBIT = zoom font ala Termux/UserLAnd: akumulasi faktor, terapkan tiap
        // melampaui 5%, lalu akumulasi dimulai ulang dari ukuran baru
        if (Math.abs(scale - 1.0f) >= 0.05f) {
            val old = termFontSize.coerceAtLeast(8)
            termFontSize = (old * scale).toInt().coerceIn(8, 48)
            if (termFontSize != old) {
                terminalView.setTextSize(termFontSize)
                saveFontPref()
                keepFrame()
            }
            return 1.0f
        }
        return scale
    }
    override fun onSingleTapUp(e: MotionEvent?) {
        terminalView.requestFocus()
        showKeyboard()
    }    override fun shouldBackButtonBeMappedToEscape(): Boolean = false
    override fun shouldEnforceCharBasedInput(): Boolean = true
    override fun shouldUseCtrlSpaceWorkaround(): Boolean = false
    override fun isTerminalViewSelected(): Boolean = true
    override fun copyModeChanged(copyMode: Boolean) {}
    override fun onKeyDown(keyCode: Int, e: KeyEvent?, session: TerminalSession?): Boolean {
        // (Kira, audit render) forceRedraw per-tombol DIHAPUS: perubahan buffer
        // sudah memicu onScreenUpdated via onTextChanged — redraw paksa tiap
        // tombol hanya menambah kerja UI thread tanpa manfaat.
        return false
    }

    override fun onKeyUp(keyCode: Int, e: KeyEvent?): Boolean = false
    override fun onLongPress(event: MotionEvent?): Boolean {
        // selection ala Termux: TerminalView menangani sendiri → ActionMode copy/paste di system clipboard
        return false
    }
    // latch modifier: dibaca IME saat ketik karakter, lalu auto-consume (ala Termux)
    private fun readAndConsume(active: Boolean, set: () -> Unit): Boolean {
        if (active) {
            set()
            refreshKeys()
            return true
        }
        return false
    }

    override fun readControlKey(): Boolean =
        readAndConsume(ctrlActive) { ctrlActive = false }

    override fun readAltKey(): Boolean =
        readAndConsume(altActive) { altActive = false }
    override fun readShiftKey(): Boolean = false
    override fun readFnKey(): Boolean = false
    override fun onCodePoint(codePoint: Int, ctrlDown: Boolean, session: TerminalSession?): Boolean = false
    override fun onEmulatorSet() {
        terminalView.setTopRow(0)
    }

    override fun onBackPressed() {
        // drawer terbuka? back = tutup drawer dulu
        val d = drawer
        if (d != null && d.isDrawerOpen(Gravity.START)) {
            d.closeDrawer(Gravity.START); return
        }
        val s = session
        if (s == null || !s.isRunning) {
            exitTerminal()
            return
        }
        // di home (rootfs/root)? -> app ke background, sesi TETAP hidup (ala Termux)
        val home = try { File(KaliPaths.rootfsDir, "root").canonicalPath } catch (_: Throwable) { null }
        val cwd = try {
            android.system.Os.readlink("/proc/" + s.getPid() + "/cwd")
        } catch (_: Throwable) { null }
        val bashPid = findGuestBashPid(s.getPid())
        val cwd2 = if (bashPid > 0) try {
            android.system.Os.readlink("/proc/" + bashPid + "/cwd")
        } catch (_: Throwable) { null } else null
        val effective = cwd2 ?: cwd ?: ""
        val inHome = home != null && effective == home
        if (inHome) {
            moveTaskToBack(true)
        } else {
            val cmd = "cd ~\n".toByteArray(Charsets.UTF_8)
            s.write(cmd, 0, cmd.size)
        }
    }

    private fun exitTerminal() {
        // EXIT di drawer: akhiri SEMUA sesi + tutup app (ala "exit" Termux)
        for (s in sessions.toList()) try { s.finishIfRunning() } catch (_: Throwable) {}
        sessions.clear()
        session = null
        current = -1
        attached = false
        RootfsState.heldSession = null
        RootfsState.heldSessionTag = null
        markSessionCleanExit()
        KaliSessionService.stop(this@TerminalActivity)
        finish()
    }

    /** cari pid bash guest: child dari pid session proot (rootfs terlihat di cwd-nya) */
    private fun findGuestBashPid(parent: Int): Int {
        try {
            var best = 0; var bestNum = -1
            val dir = File("/proc")
            for (d in dir.listFiles() ?: emptyArray()) {
                val pid = d.name.toIntOrNull() ?: continue
                if (pid <= bestNum) continue
                val stat = try { d.resolve("stat").readText() } catch (_: Throwable) { continue }
                // field 4 = ppid (setelah "(comm)", mulai tanda ')' terakhir)
                val close = stat.lastIndexOf(')')
                if (close < 0) continue
                val fields = stat.substring(close + 2).split(' ')
                if (fields.size < 2) continue
                val ppid = fields[1].trim().toIntOrNull() ?: continue
                if (ppid != parent && ppid != 0) continue
                bestNum = pid; best = pid
            }
            return best
        } catch (_: Throwable) { return 0 }
    }

    @Deprecated("Deprecated in Java")
    override fun finish() {
        // JANGAN bunuh session: biar tetap hidup di background (dihentikan lewat tombol Keluar)
        super.finish()
    }
}
