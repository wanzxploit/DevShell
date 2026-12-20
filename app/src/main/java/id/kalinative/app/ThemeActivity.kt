package id.kalinative.app

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast

/** Pemilih tema dengan LIVE PREVIEW: panel contoh terminal di atas langsung
    berubah mengikuti pilihan; TERAPKAN = pasang (persis seperti yang diminta).
    mode: "colors" (background/warna) | "fonts" | "prompt" | "sysinfo" */
class ThemeActivity : LocActivity() {

    private val accent = 0xFF5C5CFF.toInt()   // biru skema Kali (color12)
    private val dim = 0xFF9AA0A6.toInt()
    private val card = 0xFF0D0F0D.toInt()
    private val line = 0xFF1E2226.toInt()
    private val sp by lazy { getSharedPreferences("devshell", MODE_PRIVATE) }
    private val dm by lazy { resources.displayMetrics }
    private val dp: Int get() = dm.density.toInt()

    private lateinit var mode: String
    private lateinit var previewHost: LinearLayout
    private lateinit var listBox: LinearLayout
    private var selectedId: String? = null
    private var initialId: String? = null
    private var selectedFont: ThemeStore.FontDef? = null
    private var currentTheme: ThemeStore.ColorTheme? = null
    private var selectedLogo = "kali"
    private var logoBox: LinearLayout? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mode = intent.getStringExtra("mode") ?: "colors"
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.BLACK))

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }

        // ── header ──
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp * 16, dp * 18, dp * 16, dp * 12)
        }
        header.addView(TextView(this).apply {
            text = "‹"
            setTextColor(Color.WHITE)
            textSize = 26f
            typeface = Typeface.MONOSPACE
            setPadding(dp * 4, 0, dp * 20, 0)
            setOnClickListener { confirmExitIfDirty() }
        })
        header.addView(TextView(this).apply {
            text = title()
            setTextColor(Color.WHITE)
            textSize = 19f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        root.addView(header)
        root.addView(View(this).apply { setBackgroundColor(line) },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp))

        // ── live preview ──
        previewHost = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 14, dp * 12, dp * 14, dp * 6)
        }
        root.addView(previewHost)

        // ── daftar pilihan ──
        val scroll = ScrollView(this).apply { setBackgroundColor(Color.BLACK) }
        listBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 14, dp * 8, dp * 14, dp * 16)
        }
        scroll.addView(listBox)
        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        // ── tombol TERAPKAN ──
        val apply = TextView(this).apply {
            text = getString(R.string.apply_btn)
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            textSize = 15f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(accent); cornerRadius = 14f * dm.density }
            setPadding(0, dp * 14, 0, dp * 14)
            setOnClickListener { apply() }
        }
        root.addView(apply, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            setMargins(dp * 14, dp * 6, dp * 14, dp * 18) })

        setContentView(root)
        selectedId = currentPrefId()
        initialId = selectedId
        if (mode == "fonts")
            selectedFont = ThemeStore.fonts.firstOrNull { it.id == selectedId } ?: ThemeStore.fonts[0]
        if (mode == "sysinfo")
            selectedLogo = sp.getString("logo_$selectedId", "kali") ?: "kali"
        currentTheme = ThemeStore.loadColorTheme(this,
            sp.getString("themeColor", "kali") ?: "kali") ?: ThemeStore.loadColorTheme(this, "kali")
        renderPreview()
        renderList()
    }

    private fun title() = when (mode) {
        "colors" -> getString(R.string.title_colors)
        "fonts" -> getString(R.string.title_fonts)
        "prompt" -> getString(R.string.title_prompt)
        else -> getString(R.string.title_sysinfo)
    }

    private fun currentPrefId() = when (mode) {
        "colors" -> sp.getString("themeColor", "kali") ?: "kali"
        "fonts" -> sp.getString("fontId", "meslo") ?: "meslo"
        "prompt" -> sp.getString("promptTheme", "default") ?: "default"
        else -> sp.getString("fetchTool", "neofetch") ?: "neofetch"
    }

    // ─────────────────── keluar dengan konfirmasi ───────────────────

    /** true bila pilihan sekarang ≠ tema yang sedang aktif */
    private fun isDirty(): Boolean = when (mode) {
        "fonts" -> (selectedFont?.id ?: "mono") != (initialId ?: "mono")
        "sysinfo" -> (selectedId ?: "") != (initialId ?: "") ||
            selectedLogo != (sp.getString("logo_${selectedId ?: ""}", "kali") ?: "kali")
        else -> (selectedId ?: "") != (initialId ?: "")
    }

    /** keluar: kalau ada pilihan yang belum diterapkan → tanya dulu.
        pilihan masih = tema aktif → keluar langsung tanpa notifikasi. */
    private fun confirmExitIfDirty() {
        if (!isDirty()) { finish(); return }
        android.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.dlg_back_title))
            .setMessage(getString(R.string.dlg_back_msg))
            .setNegativeButton(getString(R.string.act_cancel), null)
            .setPositiveButton(getString(R.string.dlg_back_yes)) { _, _ -> finish() }
            .show()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        confirmExitIfDirty()
    }

    // ─────────────────── live preview ───────────────────

    /** panel contoh terminal: latar warna tema + baris teks berwarna */
    private fun renderPreview() {
        previewHost.removeAllViews()
        val theme = when (mode) {
            "colors" -> ThemeStore.loadColorTheme(this, selectedId ?: "kali") ?: currentTheme
            else -> currentTheme
        } ?: return
        val face = when (mode) {
            "fonts" -> ThemeStore.typeface(this, selectedFont?.id ?: "mono")
            else -> ThemeStore.typeface(this, sp.getString("fontId", "meslo") ?: "meslo")
        }

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(theme.bg)
            setPadding(dp * 14, dp * 12, dp * 14, dp * 12)
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0, dp * 4, 0, dp * 8) }
        }
        fun tv(txt: String, color: Int, size: Float, tf: Typeface = face): TextView =
            TextView(this).apply {
                text = txt; setTextColor(color); textSize = size; typeface = tf
                setLineSpacing(0f, 1.15f)
            }
        /** SATU TextView dengan span warna per segmen — \n benar-benar pindah baris
            (TextView terpisah dalam baris horizontal TIDAK ikut pindah baris) */
        fun tvSpan(segs: List<Pair<Int, String>>, size: Float): TextView {
            val sb = SpannableStringBuilder()
            segs.forEach { (c, s) ->
                if (s.isNotEmpty()) {
                    val st = sb.length
                    sb.append(s)
                    sb.setSpan(ForegroundColorSpan(c), st, sb.length,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                }
            }
            return TextView(this).apply {
                text = sb; textSize = size; typeface = face
                setLineSpacing(0f, 1.15f)
            }
        }

        when (mode) {
            "colors", "fonts" -> {
                panel.addView(tv("root@localhost:~$ neofetch", theme.fg, 13f))
                panel.addView(tv("OS: Kali GNU/Linux Rolling", theme.ansi[2], 13f))
                panel.addView(tv("Kernel: 6.12 ~ Uptime: 2 jam", theme.ansi[4], 13f))
                // strip palet ANSI 0-15
                val row1 = LinearLayout(this)
                val row2 = LinearLayout(this)
                for (i in 0..15) {
                    val cell = View(this).apply { setBackgroundColor(theme.ansi[i]) }
                    val lp = LinearLayout.LayoutParams(dp * 14, dp * 14).apply {
                        setMargins(0, dp * 8, dp * 4, 0) }
                    (if (i < 8) row1 else row2).addView(cell, lp)
                }
                panel.addView(row1); panel.addView(row2)
            }
            "prompt" -> {
                val p = ThemeStore.prompts.firstOrNull { it.id == selectedId }
                    ?: ThemeStore.prompts[0]
                // satu TextView ber-span: "\n" benar pindah baris (prompt dua baris utuh)
                panel.addView(tvSpan(p.sample, 13f))
                panel.addView(tv("ls  build.sh  logo.png", theme.ansi[7], 13f))
            }
            else -> {
                val t = ThemeStore.fetchTools.firstOrNull { it.id == selectedId }
                    ?: ThemeStore.fetchTools[0]
                // art ASLI per tool: naga (neofetch/fastfetch/screenfetch),
                // pelangi (hyfetch), Tux (pfetch), tanpa art (macchina)
                val rowL = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                // logo custom (menu LOGO) menimpa art bawaan — art persis dari tool asli
                val lg = if (selectedLogo != "kali")
                    FetchLogos.find(t.id, selectedLogo) else null
                val artView: View? = if (lg != null) {
                    // kode SGR asli → warna tema aktif (-2 = warna default terminal)
                    tvSpan(lg.segs.map { (c, s) ->
                        Pair(if (c == -2) theme.fg else theme.ansi[c], s) }, 8f)
                } else if (t.art == "rainbow") {
                    val rainbow = intArrayOf(0xFFFF5555.toInt(), 0xFFFFA500.toInt(),
                        0xFFFFFF00.toInt(), 0xFF2BD96B.toInt(), 0xFF39C5CF.toInt(),
                        0xFF5FA8D3.toInt(), 0xFFBD93F9.toInt())
                    LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        ThemeStore.KALI_ART.split("\n").forEachIndexed { i, line ->
                            addView(tv(line, rainbow[i % rainbow.size], 7f))
                        }
                    }
                } else if (t.art == "sf") {
                    // swirl screenfetch PERSIS output aslinya di Kali:
                    // 1;30 abu, mata + inner putih 1;37, shading kuning 1;33
                    val g = theme.ansi[8]; val w = theme.ansi[15]; val y = theme.ansi[11]
                    tvSpan(listOf(
                        Pair(g, "         #####\n"),
                        Pair(g, "        #######\n"),
                        Pair(g, "        ##"), Pair(w, "O"), Pair(g, "#"),
                        Pair(w, "O"), Pair(g, "##\n"),
                        Pair(g, "        #"), Pair(y, "#####"), Pair(g, "#\n"),
                        Pair(g, "      ##"), Pair(w, "##"), Pair(y, "###"),
                        Pair(w, "##"), Pair(g, "##\n"),
                        Pair(g, "     #"), Pair(w, "##########"), Pair(g, "##\n"),
                        Pair(g, "    #"), Pair(w, "############"), Pair(g, "##\n"),
                        Pair(g, "    #"), Pair(w, "############"), Pair(g, "###\n"),
                        Pair(y, "   ##"), Pair(g, "#"), Pair(w, "###########"),
                        Pair(g, "##"), Pair(y, "#\n"),
                        Pair(y, " ######"), Pair(g, "#"), Pair(w, "#######"),
                        Pair(g, "#"), Pair(y, "######\n"),
                        Pair(y, " #######"), Pair(g, "#"), Pair(w, "#####"),
                        Pair(g, "#"), Pair(y, "#######\n"),
                        Pair(y, "   #####"), Pair(g, "#######"), Pair(y, "#####")), 8f)
                } else if (t.art == "dragon") {
                    tv(ThemeStore.KALI_ART, theme.ansi[4], 7f)
                } else if (t.art == "mach") {
                    // Tux — art bawaan macchina di Linux (penguin Joan Stark
                    // putih-kuning, dari source macchina) = yang tampil di terminal
                    tvSpan(FetchLogos.machTuxSegs.map { (c, s) ->
                        Pair(if (c == -2) theme.fg else theme.ansi[c], s) }, 8f)
                } else if (t.art == "swirl") {
                    tv(ThemeStore.SWIRL_ART, 0xFFFFFFFF.toInt(), 7f)
                } else if (t.art == "tux") {
                    // warna persis pfetch: c4 biru, c7 putih (mata/kaki), c5 magenta (kaki)
                    val b = theme.ansi[4]; val mg = theme.ansi[5]; val w = theme.ansi[7]
                    tvSpan(listOf(
                        Pair(b, "    ___\n"),
                        Pair(b, "   ("), Pair(w, ".. "), Pair(b, "|\n"),
                        Pair(b, "   ("), Pair(mg, "<> "), Pair(b, "|\n"),
                        Pair(b, "  / "), Pair(w, "__  "), Pair(b, "\\\n"),
                        Pair(b, " ( "), Pair(w, "/  \\ "), Pair(b, "/|\n"),
                        Pair(mg, "_"), Pair(b, "/\\ "), Pair(w, "__"), Pair(b, "/"),
                        Pair(mg, "_"), Pair(b, ")\n"),
                        Pair(mg, "\\/"), Pair(b, "-____"), Pair(mg, "\\/")), 9f)
                } else null   // tanpa art (macchina memang tampil info saja)
                artView?.let { rowL.addView(it) }
                val col = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(dp * 12, 0, 0, 0)
                }
                // satu TextView ber-span: info rapat & \n benar (seperti output asli)
                col.addView(tvSpan(t.lines, 11f))
                rowL.addView(col)
                panel.addView(rowL)
            }
        }
        previewHost.addView(panel)
    }

    // ─────────────────── daftar pilihan ───────────────────

    private fun renderList() {
        when (mode) {
            "colors" -> ThemeStore.colorThemes(this).forEach { (id, label) ->
                listBox.addView(colorRow(id, label), rowLp()) }
            "fonts" -> ThemeStore.fonts.forEach { f ->
                listBox.addView(fontRow(f), rowLp()) }
            "prompt" -> ThemeStore.prompts.forEach { p ->
                listBox.addView(simpleRow(p.id, p.label, p.sub), rowLp()) }
            else -> {
                ThemeStore.fetchTools.forEach { t ->
                    listBox.addView(simpleRow(t.id, t.label, t.sub), rowLp()) }
                // ── bagian logo custom (berubah sesuai tool terpilih) ──
                logoBox = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
                listBox.addView(logoBox)
            }
        }
        select(selectedId ?: "")
    }

    /** isi ulang bagian logo sesuai tool yang dipilih — hanya logo yang
        BENAR-BENAR didukung tool itu yang tampil di menu */
    private fun renderLogos() {
        val box = logoBox ?: return
        box.removeAllViews()
        box.addView(TextView(this).apply {
            text = getString(R.string.logo_section, ThemeStore.fetchTools
                .firstOrNull { it.id == selectedId }?.label ?: "")
            setTextColor(dim); textSize = 12f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            setPadding(dp * 4, dp * 10, 0, dp * 8)
        })
        // Kali (bawaan) selalu ada
        box.addView(logoRow("kali", getString(R.string.logo_kali)), rowLp())
        FetchLogos.forTool(selectedId ?: "").forEach { lg ->
            box.addView(logoRow(lg.id, lg.label), rowLp())
        }
    }

    private fun logoRow(id: String, label: String): LinearLayout {
        val active = id == selectedLogo
        val r = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            tag = "logo_$id"
            setPadding(dp * 12, dp * 12, dp * 12, dp * 12)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(if (active) 0x225C5CFF else card)
                setStroke(dp, if (active) accent else line)
                cornerRadius = 12f * dm.density
            }
            setOnClickListener { selectLogo(id) }
        }
        r.addView(TextView(this).apply {
            text = label; setTextColor(Color.WHITE); textSize = 15f
            typeface = Typeface.MONOSPACE
        })
        return r
    }

    private fun selectLogo(id: String) {
        selectedLogo = id
        renderPreview()
        renderLogos()
    }

    private fun rowLp() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
        bottomMargin = dp * 8
    }

    private fun select(id: String) {
        selectedId = id
        if (mode == "fonts")
            selectedFont = ThemeStore.fonts.firstOrNull { it.id == id } ?: selectedFont
        if (mode == "sysinfo") {
            // pilihan logo IKUT pindah tool; balik ke Kali hanya bila tool baru
            // tidak mendukung logo itu (atau user memilih Kali sendiri)
            if (selectedLogo != "kali" &&
                FetchLogos.forTool(id).none { it.id == selectedLogo })
                selectedLogo = "kali"
            renderLogos()
        }
        renderPreview()
        for (i in 0 until listBox.childCount) {
            val r = listBox.getChildAt(i)
            val tag = r.tag as? String ?: continue
            r.background = android.graphics.drawable.GradientDrawable().apply {
                setColor(if (tag == id) 0x225C5CFF else card)
                setStroke(dp, if (tag == id) accent else line)
                cornerRadius = 12f * dm.density
            }
        }
    }

    private fun baseRow(tagId: String): LinearLayout {
        val r = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            tag = tagId
            setPadding(dp * 12, dp * 12, dp * 12, dp * 12)
        }
        r.background = android.graphics.drawable.GradientDrawable().apply {
            setColor(card); setStroke(dp, line); cornerRadius = 12f * dm.density }
        r.setOnClickListener { select(tagId) }
        (r.layoutParams as? LinearLayout.LayoutParams)?.let { lp ->
            lp.bottomMargin = dp * 8 }
        return r
    }

    private fun colorRow(id: String, label: String): LinearLayout {
        val r = baseRow(id)
        r.addView(LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(TextView(this@ThemeActivity).apply {
                text = label; setTextColor(Color.WHITE); textSize = 15f
                typeface = Typeface.MONOSPACE
            }, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            val t = ThemeStore.loadColorTheme(this@ThemeActivity, id)
            if (t != null) {
                val order = intArrayOf(0, 1, 2, 3, 4, 6)
                order.forEach { ci ->
                    addView(View(this@ThemeActivity).apply { setBackgroundColor(t.ansi[ci]) },
                        LinearLayout.LayoutParams(dp * 13, dp * 13).apply {
                            setMargins(dp * 2, 0, 0, 0) })
                }
            }
        })
        r.addView(TextView(this@ThemeActivity).apply {
            text = "Gogh — MIT — github.com/Gogh-Co/Gogh"
            setTextColor(dim); textSize = 10f; typeface = Typeface.MONOSPACE
            setPadding(0, dp * 3, 0, 0)
        })
        return r
    }

    private fun fontRow(f: ThemeStore.FontDef): LinearLayout {
        val r = baseRow(f.id)
        r.orientation = LinearLayout.HORIZONTAL
        r.gravity = Gravity.CENTER_VERTICAL
        r.addView(TextView(this).apply {
            text = "Aa"; setTextColor(accent); textSize = 22f
            typeface = ThemeStore.typeface(this@ThemeActivity, f.id)
            setPadding(0, 0, dp * 14, 0)
        })
        r.addView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(TextView(this@ThemeActivity).apply {
                text = f.label; setTextColor(Color.WHITE); textSize = 15f
                typeface = Typeface.MONOSPACE })
            addView(TextView(this@ThemeActivity).apply {
                text = f.credit; setTextColor(dim); textSize = 10f
                typeface = Typeface.MONOSPACE; setPadding(0, dp * 3, 0, 0) })
        }, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        return r
    }

    private fun simpleRow(id: String, label: String, sub: String): LinearLayout {
        val r = baseRow(id)
        r.addView(TextView(this).apply {
            text = label; setTextColor(Color.WHITE); textSize = 15f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        })
        r.addView(TextView(this).apply {
            text = sub; setTextColor(dim); textSize = 12f
            typeface = Typeface.MONOSPACE; setPadding(0, dp * 3, 0, 0)
        })
        return r
    }

    // ─────────────────── terapkan ───────────────────

    private fun apply() {
        val id = selectedId ?: return
        when (mode) {
            "colors" -> {
                sp.edit().putString("themeColor", id).apply()
                ThemeStore.applyColorTheme(this, id)   // palet sesi hidup langsung di-reset
                RootfsState.themeDirty = true          // TerminalActivity: invalidate + bar ikut warna
            }
            "fonts" -> {
                sp.edit().putString("fontId", id).apply()
                RootfsState.fontDirty = true
            }
            "prompt" -> {
                sp.edit().putString("promptTheme", id).apply()
                try {  // pasang ke rootfs sekarang + reload di sesi yang jalan
                    val home = java.io.File(KaliPaths.rootfsDir, "root")
                    java.io.File(home, ".config/devshell").mkdirs()
                    assets.open("themes/prompt/$id.sh").use { i ->
                        java.io.File(home, ".config/devshell/prompt.sh")
                            .outputStream().use { i.copyTo(it) }
                    }
                    RootfsState.liveSessions.lastOrNull()?.let { s ->
                        // clear dulu → bersih seperti terminal dibuka ulang
                        val u = ("clear; . /root/.config/devshell/prompt.sh; " +
                            "/root/.config/devshell/fetch\n").toByteArray(Charsets.UTF_8)
                        s.write(u, 0, u.size)
                    }
                } catch (_: Throwable) {}
            }
            else -> {
                sp.edit().putString("fetchTool", id).apply()
                // logo dipilih per tool (kali = bawaan)
                sp.edit().putString("logo_$id", selectedLogo).apply()
                try {  // tulis tool.conf + logos/<tool> ke rootfs — fetch wrapper membacanya
                    val home = java.io.File(KaliPaths.rootfsDir, "root")
                    java.io.File(home, ".config/devshell").mkdirs()
                    java.io.File(home, ".config/devshell/tool.conf").writeText(id)
                    val lf = java.io.File(home, ".config/devshell/logos/$id")
                    lf.parentFile?.mkdirs()
                    // isi file = nama flag untuk tool tsb (kali = bawaan)
                    val lg0 = if (selectedLogo == "kali") null
                        else FetchLogos.find(id, selectedLogo)
                    lf.writeText(lg0?.flag ?: "kali")
                    // macchina + logo custom: art file (dengan ANSI asli) + tema
                    // devshell.toml minimal (custom_ascii TANPA color → warna ANSI
                    // di file dipertahankan; tema minimal = tampilan persis bawaan)
                    // — try sendiri: kegagalan di sini TIDAK boleh membatalkan reload
                    if (id == "macchina" && lg0 != null) try {
                        val artDir = java.io.File(home, ".config/devshell/logos-art")
                        artDir.mkdirs()
                        java.io.File(artDir, "macchina-${lg0.id}.txt").writeText(lg0.ansi())
                        val themeDir = java.io.File(home, ".config/macchina/themes")
                        themeDir.mkdirs()
                        java.io.File(themeDir, "devshell.toml").writeText(
"""[custom_ascii]
path = "/root/.config/devshell/logos-art/macchina-${lg0.id}.txt"
""")
                    } catch (_: Throwable) {}
                    // RELOAD langsung di terminal utama: jalankan fetch dengan tool baru
                    RootfsState.liveSessions.lastOrNull()?.let { s ->
                        // clear dulu → bersih seperti terminal dibuka ulang
                        val u = "clear; /root/.config/devshell/fetch\n".toByteArray(Charsets.UTF_8)
                        s.write(u, 0, u.size)
                    }
                } catch (_: Throwable) {}
                Toast.makeText(this, getString(R.string.toast_sysinfo,
                    ThemeStore.fetchTools.firstOrNull { it.id == id }?.label ?: id),
                    Toast.LENGTH_LONG).show()
                finish()
                return
            }
        }
        Toast.makeText(this, getString(R.string.toast_applied), Toast.LENGTH_SHORT).show()
        finish()
    }
}
