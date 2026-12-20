package id.kalinative.app

import android.Manifest
import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast

/** Pengaturan layar-penuh ala terminal: tab PENGATURAN / PERIZINAN / LISENSI / TENTANG.
    Hitam pekat + aksen biru (#5C5CFF — skema Kali), font mono — rasa Kali Dark. */
class SettingsActivity : LocActivity() {

    private val accent = 0xFF5C5CFF.toInt()
    private val dim = 0xFF9AA0A6.toInt()
    private val card = 0xFF0D0F0D.toInt()
    private val line = 0xFF1E2226.toInt()
    private val sp by lazy { getSharedPreferences("devshell", MODE_PRIVATE) }
    private val dm by lazy { resources.displayMetrics }
    private val dp: Int get() = dm.density.toInt()

    private lateinit var tabRow: LinearLayout
    private lateinit var content: FrameLayout
    // tab = id resource string — labelnya ikut bahasa terpilih
    private val tabs = listOf(R.string.tab_general, R.string.tab_perms,
        R.string.tab_license, R.string.tab_about)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.BLACK))

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }

        // ── header: ‹ kembali · judul · versi ──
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
            setOnClickListener { finish() }
        })
        header.addView(TextView(this).apply {
            text = getString(R.string.set_title)
            setTextColor(Color.WHITE)
            textSize = 19f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        header.addView(TextView(this).apply {
            text = "v" + versionName()
            setTextColor(accent)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(0x225C5CFF)
                cornerRadius = 14f * dm.density
                setStroke(1, 0x555C5CFF)
            }
            setPadding(dp * 10, dp * 3, dp * 10, dp * 3)
        })
        root.addView(header)
        root.addView(View(this).apply { setBackgroundColor(line) },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp))

        // ── baris tab ──
        tabRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setBackgroundColor(Color.BLACK)
        }
        tabs.forEach { t ->
            val cell = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
            }
            // lebar MATCH_PARENT + gravity CENTER → label pasti di tengah sel
            cell.addView(TextView(this).apply {
                text = getString(t)
                textSize = 12f
                typeface = Typeface.MONOSPACE
                gravity = Gravity.CENTER
                setPadding(dp * 2, dp * 10, dp * 2, dp * 8)
            }, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT))
            cell.addView(View(this).apply {
                setBackgroundColor(Color.TRANSPARENT)
            }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp * 3))
            cell.setOnClickListener { selectTab(tabs.indexOf(t)) }
            tabRow.addView(cell, LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        root.addView(tabRow)
        root.addView(View(this).apply { setBackgroundColor(line) },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp))

        // ── konten ──
        content = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        root.addView(content, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        setContentView(root)
        selectTab(0)
    }

    private fun versionName(): String = try {
        packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
    } catch (_: Throwable) { "?" }

    private fun selectTab(i: Int) {
        curTab = i
        for (c in 0 until tabRow.childCount) {
            val cell = tabRow.getChildAt(c) as LinearLayout
            val tv = cell.getChildAt(0) as TextView
            val under = cell.getChildAt(1) as View
            val on = c == i
            tv.setTextColor(if (on) Color.WHITE else dim)
            tv.typeface = if (on) Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                          else Typeface.MONOSPACE
            under.setBackgroundColor(if (on) accent else Color.TRANSPARENT)
        }
        content.removeAllViews()
        val page = when (i) {
            0 -> buildGeneral()
            1 -> buildPerms()
            2 -> buildLicence()
            else -> buildAbout()
        }
        content.addView(page, FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
    }

    // ───────────────────────── halaman ─────────────────────────

    private fun page(): Pair<ScrollView, LinearLayout> {
        val sv = ScrollView(this).apply { setBackgroundColor(Color.BLACK) }
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 20, dp * 16, dp * 20, dp * 32)
        }
        sv.addView(box)
        return sv to box
    }

    private fun section(box: LinearLayout, title: String) {
        box.addView(TextView(this).apply {
            text = title
            setTextColor(accent)
            textSize = 11f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            setPadding(dp * 6, dp * 18, 0, dp * 6)
        })
    }

    private fun divider(box: LinearLayout) {
        box.addView(View(this).apply { setBackgroundColor(line) },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp))
    }

    private fun row(box: LinearLayout, title: String, sub: String? = null,
                    click: (() -> Unit)? = null): LinearLayout {
        val r = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 10, dp * 12, dp * 10, dp * 12)
            if (click != null) {
                isClickable = true
                isFocusable = true
                background = android.graphics.drawable.RippleDrawable(
                    android.content.res.ColorStateList.valueOf(0x30FFFFFF),
                    android.graphics.drawable.GradientDrawable().apply {
                        setColor(card); cornerRadius = 12f * dm.density },
                    android.graphics.drawable.GradientDrawable().apply {
                        setColor(0xFF454545.toInt()); cornerRadius = 12f * dm.density })
            }
        }
        val titleTv = TextView(this).apply {
            text = title
            setTextColor(Color.WHITE)
            textSize = 15f
            maxLines = 2
            ellipsize = android.text.TextUtils.TruncateAt.END
        }
        androidx.core.widget.TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(
            titleTv, 12, 15, 1, android.util.TypedValue.COMPLEX_UNIT_SP)
        r.addView(titleTv)
        if (sub != null) {
            val subTv = TextView(this).apply {
                text = sub
                setTextColor(dim)
                textSize = 12f
                typeface = Typeface.MONOSPACE
                maxLines = 2
                ellipsize = android.text.TextUtils.TruncateAt.END
                setPadding(0, dp * 2, 0, 0)
            }
            androidx.core.widget.TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(
                subTv, 10, 12, 1, android.util.TypedValue.COMPLEX_UNIT_SP)
            r.addView(subTv)
        }
        if (click != null) r.setOnClickListener { click() }
        box.addView(r, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        return r
    }

    private fun switchRow(box: LinearLayout, title: String, sub: String,
                          group: String?, init: () -> Boolean,
                          onChange: (Boolean) -> Unit) {
        val r = row(box, title, sub)
        val sw = Switch(this).apply {
            isClickable = false
            isChecked = init()
        }
        r.addView(sw, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.END or Gravity.CENTER_VERTICAL
        })
        r.gravity = Gravity.CENTER_VERTICAL
        r.setOnClickListener { sw.isChecked = !sw.isChecked }
        sw.setOnCheckedChangeListener { _, on -> onChange(on) }
    }

    /** v1.60 (permintaan user): toggle berisiko → dialog konfirmasi dengan
        peringatan eksplisit, baik saat MENYALAKAN (risiko) maupun
        MEMATIKAN (kehilangan manfaat). Tidak ada perubahan diam-diam. */
    private fun confirmSwitchRow(box: LinearLayout, title: String, sub: String,
                                 init: () -> Boolean, onChange: (Boolean) -> Unit,
                                 tOn: String, mOn: String, mOff: String) {
        val r = row(box, title, sub)
        val sw = Switch(this).apply {
            isClickable = false
            isChecked = init()
        }
        r.addView(sw, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.END or Gravity.CENTER_VERTICAL
        })
        r.gravity = Gravity.CENTER_VERTICAL
        r.setOnClickListener {
            val target = !sw.isChecked
            val box = cardBox()
            cardTitle(box, if (target) tOn else title)
            cardMsg(box, if (target) mOn else mOff)
            val rb = btnRow(box)
            val cancelBtn = pillButton(getString(R.string.act_cancel), false)
            val okBtn = pillButton(if (target) getString(R.string.act_on)
                else getString(R.string.act_off), true)
            rb.addView(cancelBtn)
            rb.addView(okBtn, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                marginStart = dp * 10
            })
            val dlg = showCool(box)
            cancelBtn.setOnClickListener { dlg.dismiss() }
            okBtn.setOnClickListener { dlg.dismiss(); sw.isChecked = target }
        }
        sw.setOnCheckedChangeListener { _, on -> onChange(on) }
    }

    // ── code97: dialog kartu custom backup/restore (bukan AlertDialog polos)
    private fun coolCardBg(): android.graphics.drawable.GradientDrawable =
        android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.RECTANGLE
            cornerRadius = 26f * dm.density
            setColor(0xFF12141A.toInt())
            setStroke((1.5f * dm.density).toInt(), accent)
        }

    private fun pillButton(text: String, primary: Boolean, color: Int = 0): Button = Button(this).apply {
        this.text = text
        isAllCaps = false
        textSize = 14f
        maxLines = 1
        ellipsize = android.text.TextUtils.TruncateAt.END
        minWidth = 0
        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        setTextColor(if (primary) Color.WHITE else dim)
        background = android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.RECTANGLE
            cornerRadius = 999f
            if (primary) setColor(if (color != 0) color else accent)
            else {
                setColor(Color.TRANSPARENT)
                setStroke((1.2f * dm.density).toInt(), line)
            }
        }
        setPadding(dp * 18, dp * 9, dp * 18, dp * 9)
    }

    private fun cardBox(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        background = coolCardBg()
        val padH = if (dm.widthPixels / dm.density < 360) dp * 16 else dp * 22
        setPadding(padH, dp * 20, padH, dp * 18)
    }

    private fun cardTitle(box: LinearLayout, t: String) {
        box.addView(ImageView(this).apply {
            setImageResource(R.drawable.kali_dragon)
            layoutParams = LinearLayout.LayoutParams(dp * 54, dp * 54).apply {
                gravity = Gravity.CENTER_HORIZONTAL
            }
        })
        box.addView(TextView(this).apply {
            text = t
            setTextColor(Color.WHITE)
            textSize = 19f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, dp * 8, 0, 0)
        })
    }

    private fun cardMsg(box: LinearLayout, m: String) {
        box.addView(TextView(this).apply {
            text = m
            setTextColor(dim)
            textSize = 13.5f
            gravity = Gravity.CENTER
            setPadding(0, dp * 8, 0, 0)
        })
    }

    private fun btnRow(box: LinearLayout): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.END
        setPadding(0, dp * 16, 0, 0)
    }.also { box.addView(it) }

    private fun showCool(box: LinearLayout, cancelable: Boolean = true): android.app.AlertDialog {
        // code101: kartu terlalu tinggi untuk layar pendek/landscape
        // dibungkus ScrollView agar selalu bisa dijangkau jempol
        val maxW = (dm.widthPixels * 0.88).toInt()
        val maxH = (dm.heightPixels * 0.85).toInt()
        box.measure(
            View.MeasureSpec.makeMeasureSpec(maxW, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(maxH, View.MeasureSpec.AT_MOST))
        val view: View = if (box.measuredHeight >= maxH) {
            ScrollView(this).apply {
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

    private fun locItem(list: LinearLayout, title: String, sub: String, onClick: () -> Unit) {
        val item = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 12, dp * 10, dp * 12, dp * 10)
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                cornerRadius = 14f * dm.density
                setColor(card)
                setStroke(dp, line)
            }
            isClickable = true
            isFocusable = true
        }
        item.addView(TextView(this).apply {
            text = title
            setTextColor(Color.WHITE)
            textSize = 13.5f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        })
        if (sub.isNotEmpty()) item.addView(TextView(this).apply {
            text = sub
            setTextColor(dim)
            textSize = 11f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
        })
        item.setOnClickListener { onClick() }
        list.addView(item, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            bottomMargin = dp * 8
        })
    }

    private fun backupFlow() {
        val box = cardBox()
        cardTitle(box, getString(R.string.backup_pick_loc))
        val listT = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val scroll = ScrollView(this).apply { addView(listT) }
        box.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            topMargin = dp * 12
        })
        lateinit var dlg: android.app.AlertDialog
        val dl = BackupRestore.downloadDir(this)
        locItem(listT, getString(R.string.loc_internal), dl.absolutePath) {
            dlg.dismiss(); confirmBackup(dl, null)
        }
        BackupRestore.externalAppDirs(this).forEach { d ->
            locItem(listT, getString(R.string.loc_external) + " (app)", d.absolutePath) {
                dlg.dismiss(); confirmBackup(d, null)
            }
        }
        BackupRestore.sharedSdDirs(this).forEach { d ->
            locItem(listT, getString(R.string.loc_external), d.absolutePath) {
                dlg.dismiss(); confirmBackup(d, null)
            }
        }
        locItem(listT, getString(R.string.loc_custom), "") {
            dlg.dismiss(); pickSafFolder()
        }
        val rb = btnRow(box)
        val cancelBtn = pillButton(getString(R.string.act_cancel), false)
        rb.addView(cancelBtn)
        dlg = showCool(box)
        cancelBtn.setOnClickListener { dlg.dismiss() }
    }

    private fun confirmBackup(dir: java.io.File?, saf: android.net.Uri?) {
        val box = cardBox()
        cardTitle(box, getString(R.string.row_backup))
        val where = dir?.absolutePath ?: saf.toString()
        cardMsg(box, getString(R.string.backup_confirm_msg) + "\n\n" + where)
        val rb = btnRow(box)
        val cancelBtn = pillButton(getString(R.string.act_cancel), false)
        val okBtn = pillButton(getString(R.string.row_backup), true)
        rb.addView(cancelBtn)
        rb.addView(okBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            marginStart = dp * 10
        })
        val dlg = showCool(box)
        cancelBtn.setOnClickListener { dlg.dismiss() }
        okBtn.setOnClickListener { dlg.dismiss(); backupProgress(dir, saf) }
    }

    private fun backupProgress(destDir: java.io.File?, safTree: android.net.Uri?) {
        val box = cardBox()
        cardTitle(box, getString(R.string.row_backup))
        val bar = android.widget.ProgressBar(this).apply {
            max = 100
            progress = 0
            isIndeterminate = true
            indeterminateTintList = android.content.res.ColorStateList.valueOf(accent)
            progressTintList = android.content.res.ColorStateList.valueOf(accent)
        }
        box.addView(bar, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.CENTER_HORIZONTAL
            topMargin = dp * 14
        })
        val status = TextView(this).apply {
            text = getString(R.string.backup_running)
            setTextColor(dim)
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, dp * 10, 0, 0)
        }
        box.addView(status)
        val rb = btnRow(box)
        val doneBtn = pillButton(getString(R.string.act_done), true).apply {
            visibility = View.GONE
        }
        rb.addView(doneBtn)
        val dlg = showCool(box, cancelable = false)
        doneBtn.setOnClickListener { dlg.dismiss() }
        if (safTree != null) BackupRestore.startBackupSaf(this, safTree)
        else BackupRestore.startBackupTo(this, destDir ?: BackupRestore.backupDir(this))
        val handler = android.os.Handler(android.os.Looper.getMainLooper())
        lateinit var poll: Runnable
        poll = object : Runnable {
            override fun run() {
                when (BackupRestore.state) {
                    "done" -> {
                        bar.isIndeterminate = false
                        bar.progress = 100
                        bar.visibility = View.GONE
                        status.text = getString(R.string.backup_done_msg,
                            BackupRestore.outName, BackupRestore.outSize)
                        doneBtn.visibility = View.VISIBLE
                    }
                    "error" -> {
                        bar.visibility = View.GONE
                        status.text = getString(R.string.backup_fail_msg, BackupRestore.detail)
                        doneBtn.text = getString(R.string.act_cancel)
                        doneBtn.visibility = View.VISIBLE
                    }
                    else -> {
                        val pct = BackupRestore.progressPct
                        if (pct >= 0) {
                            bar.isIndeterminate = false
                            bar.progress = pct
                            status.text = getString(R.string.backup_running) + " · " + pct + "%" +
                                (if (BackupRestore.totalBytes > 0)
                                    " (" + android.text.format.Formatter.formatShortFileSize(
                                        this@SettingsActivity, BackupRestore.doneBytes) +
                                    " / " + android.text.format.Formatter.formatShortFileSize(
                                        this@SettingsActivity, BackupRestore.totalBytes) + ")"
                                else "")
                        }
                        handler.postDelayed(this, 700)
                    }
                }
            }
        }
        handler.postDelayed(poll, 700)
    }

    private fun restoreFlow() {
        val files = BackupRestore.listBackups(this)
        if (files.isEmpty()) {
            val box = cardBox()
            cardTitle(box, getString(R.string.row_restore))
            cardMsg(box, getString(R.string.restore_none_msg))
            val rb = btnRow(box)
            val ok = pillButton(getString(R.string.act_done), true)
            rb.addView(ok)
            val dlg = showCool(box)
            ok.setOnClickListener { dlg.dismiss() }
            return
        }
        val box = cardBox()
        cardTitle(box, getString(R.string.restore_pick_title))
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val scroll = ScrollView(this).apply { addView(list) }
        box.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            (dm.heightPixels * 0.42).toInt()).apply { topMargin = dp * 12 })
        lateinit var dlg: android.app.AlertDialog
        files.forEach { f ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp * 12, dp * 10, dp * 12, dp * 10)
                background = android.graphics.drawable.GradientDrawable().apply {
                    shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                    cornerRadius = 14f * dm.density
                    setColor(card)
                    setStroke(dp, line)
                }
                isClickable = true
                isFocusable = true
            }
            item.addView(TextView(this).apply {
                text = f.name
                setTextColor(Color.WHITE)
                textSize = 13f
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            })
            item.addView(TextView(this).apply {
                val sz = android.text.format.Formatter
                    .formatShortFileSize(this@SettingsActivity, f.length())
                val dt = java.text.SimpleDateFormat("dd MMM yyyy HH:mm",
                    java.util.Locale.getDefault()).format(java.util.Date(f.lastModified()))
                text = sz + " · " + dt
                setTextColor(dim)
                textSize = 11f
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
            })
            item.setOnClickListener { dlg.dismiss(); confirmRestore(f) }
            list.addView(item, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp * 8 })
        }
        locItem(list, getString(R.string.restore_pick_other), "") {
            dlg.dismiss(); pickRestoreFile()
        }
        val rb = btnRow(box)
        val cancelBtn = pillButton(getString(R.string.act_cancel), false)
        rb.addView(cancelBtn)
        dlg = showCool(box)
        cancelBtn.setOnClickListener { dlg.dismiss() }
    }

    private fun confirmRestore(f: java.io.File) {
        val box = cardBox()
        cardTitle(box, getString(R.string.row_restore))
        cardMsg(box, getString(R.string.restore_confirm_msg, f.name))
        val rb = btnRow(box)
        val cancelBtn = pillButton(getString(R.string.act_cancel), false)
        val okBtn = pillButton(getString(R.string.act_close_restore), true)
        rb.addView(cancelBtn)
        rb.addView(okBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            marginStart = dp * 10
        })
        val dlg = showCool(box)
        cancelBtn.setOnClickListener { dlg.dismiss() }
        okBtn.setOnClickListener {
            BackupRestore.scheduleRestore(this, f)
            dlg.dismiss()
            scheduledRestore()
        }
    }

    private fun scheduledRestore() {
        val box = cardBox()
        cardTitle(box, getString(R.string.row_restore))
        cardMsg(box, getString(R.string.restore_scheduled_msg))
        val rb = btnRow(box)
        val okBtn = pillButton(getString(R.string.act_close_restore), true)
        rb.addView(okBtn)
        val dlg = showCool(box, cancelable = false)
        okBtn.setOnClickListener {
            dlg.dismiss()
            finishAffinity()
            android.os.Process.killProcess(android.os.Process.myPid())
        }
    }

    private fun pickSafFolder() {
        val intent = android.content.Intent(
            android.content.Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
            addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or
                android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        startActivityForResult(intent, 9101)
    }

    private fun pickRestoreFile() {
        val intent = android.content.Intent(
            android.content.Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or
                android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            putExtra(android.content.Intent.EXTRA_MIME_TYPES,
                arrayOf("application/x-tar", "application/x-xz", "application/octet-stream"))
        }
        startActivityForResult(intent, 9102)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int,
                                  data: android.content.Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != Activity.RESULT_OK) return
        val uri = data?.data ?: return
        when (requestCode) {
            9101 -> {
                try {
                    contentResolver.takePersistableUriPermission(uri,
                        android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or
                        android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
                } catch (_: Throwable) {}
                sp.edit().putString("backupTreeUri", uri.toString()).apply()
                backupProgress(null, uri)
            }
            9102 -> {
                try {
                    val dir = BackupRestore.backupDir(this)
                    val nm = if ((uri.lastPathSegment ?: "")
                        .endsWith(".tar.gz")) "restore-picked.tar.gz" else "restore-picked.tar.xz"
                    val out = java.io.File(dir, nm)
                    contentResolver.openInputStream(uri)?.use { inp ->
                        out.outputStream().use { oo -> inp.copyTo(oo) }
                    }
                    confirmRestore(out)
                } catch (t: Throwable) {
                    Toast.makeText(this, "gagal membaca file: " + t.message,
                        Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    // code108: laporkan bug via email (mailto) dgn konteks otomatis:
    // versi, perangkat, dan ekor log terminal+install — user tinggal
    // menulis deskripsi lalu kirim dari app email pilihannya.
    private fun reportBug() {
        try {
            val ver = try {
                packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
            } catch (_: Throwable) { "?" }
            val dl = android.os.Environment.getExternalStoragePublicDirectory(
                android.os.Environment.DIRECTORY_DOWNLOADS)
            fun tail(file: java.io.File, n: Int): String = try {
                if (file.isFile) file.readLines().takeLast(n).joinToString("\n")
                else "(tidak ada)"
            } catch (_: Throwable) { "(gagal dibaca)" }
            val body = buildString {
                append("DevShell v" + ver + " (" + versionCode() + ")\n")
                append(android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL +
                    " · Android " + android.os.Build.VERSION.RELEASE +
                    " (API " + android.os.Build.VERSION.SDK_INT + ")\n\n")
                append("=== Deskripsikan bug di sini ===\n\n")
                append("=== DevShell-terminal.log (terakhir) ===\n")
                append(tail(java.io.File(dl, "DevShell-terminal.log"), 30))
                append("\n\n=== DevShell-install.log (terakhir) ===\n")
                append(tail(java.io.File(dl, "DevShell-install.log"), 20))
            }
            val intent = android.content.Intent(android.content.Intent.ACTION_SENDTO).apply {
                data = android.net.Uri.parse("mailto:wanzxploit@gmail.com")
                putExtra(android.content.Intent.EXTRA_SUBJECT, "[DevShell Bug] v" + ver)
                putExtra(android.content.Intent.EXTRA_TEXT, body)
            }
            startActivity(android.content.Intent.createChooser(intent,
                getString(R.string.row_report_bug)))
        } catch (_: Throwable) {
            val box = cardBox()
            cardTitle(box, getString(R.string.row_report_bug))
            cardMsg(box, "wanzxploit@gmail.com")
            val rb = btnRow(box)
            val okBtn = pillButton(getString(R.string.act_done), true)
            rb.addView(okBtn)
            val dlg = showCool(box)
            okBtn.setOnClickListener { dlg.dismiss() }
        }
    }

    private fun buildPage(i: Int): View = when (i) {
        0 -> buildGeneral()
        1 -> buildPerms()
        2 -> buildLicence()
        else -> buildAbout()
    }
    // ── tab 1: PENGATURAN ──
    private var curTab = 0

    private fun buildGeneral(): View {
        val (sv, box) = page()
        section(box, getString(R.string.sec_theme))
        fun curColor() = ThemeStore.themeLabel(this,
            sp.getString("themeColor", "kali") ?: "kali")
        fun curFont() = ThemeStore.fonts.firstOrNull {
            it.id == (sp.getString("fontId", "meslo") ?: "meslo") }?.label
            ?: getString(R.string.mono_system)
        fun curPrompt() = ThemeStore.prompts.firstOrNull {
            it.id == (sp.getString("promptTheme", "default") ?: "default") }?.label
            ?: getString(R.string.kali_default)
        fun curSys() = ThemeStore.fetchTools.firstOrNull {
            it.id == (sp.getString("fetchTool", "neofetch") ?: "neofetch") }?.label ?: "Neofetch"
        fun themeRow(label: String, sub: String, mode: String) {
            row(box, label, sub) {
                startActivity(android.content.Intent(this, ThemeActivity::class.java)
                    .putExtra("mode", mode))
            }
            divider(box)
        }
        themeRow(getString(R.string.row_color),
            curColor() + " — " + getString(R.string.live_preview), "colors")
        themeRow(getString(R.string.row_font), curFont(), "fonts")
        themeRow(getString(R.string.row_prompt), curPrompt(), "prompt")
        themeRow(getString(R.string.row_fetch), curSys(), "sysinfo")

        // ── bahasa aplikasi: label barisnya tetap dwibahasa agar mudah dicari ──
        section(box, "BAHASA / LANGUAGE")
        row(box, getString(R.string.lang_row),
            LocActivity.nativeName(LocActivity.langTag(this))) {
            val names = LocActivity.LANGS.map { it.second }.toTypedArray()
            val cur = LocActivity.langTag(this)
            val box = cardBox()
            cardTitle(box, getString(R.string.lang_dlg))
            val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            val scroll = ScrollView(this).apply { addView(list) }
            box.addView(scroll, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                (dm.heightPixels * 0.42).toInt()).apply { topMargin = dp * 12 })
            lateinit var dlg: android.app.AlertDialog
            LocActivity.LANGS.forEach { (tag, name) ->
                locItem(list, name, if (tag == cur) "✓" else "") {
                    dlg.dismiss()
                    if (tag != cur) {
                        sp.edit().putString("lang", tag).apply()
                        recreate()
                    }
                }
            }
            dlg = showCool(box)
        }
        divider(box)

        section(box, getString(R.string.sec_display))
        switchRow(box, getString(R.string.row_keysbar),
            getString(R.string.sub_keysbar), "keysbar",
            init = { sp.getBoolean("keysBarOn", true) },
            onChange = { on ->
                sp.edit().putBoolean("keysBarOn", on).apply()
                Toast.makeText(this, getString(
                    if (on) R.string.toast_bar_on else R.string.toast_bar_off),
                    Toast.LENGTH_SHORT).show()
            })
        divider(box)
        row(box, getString(R.string.row_zoom), getString(R.string.sub_zoom))
        divider(box)

        section(box, getString(R.string.sec_system))
        // P0.1/P0.2 audit 16 Nov: toggle mode proot — default OFF (perilaku
        // lama yang sudah stabil); berlaku utk SESI BARU
        // v1.60 (permintaan user): toggle ini minta KONFIRMASI dengan
        // peringatan jelas — menyala (risiko) maupun mati (kehilangan manfaat)
        confirmSwitchRow(box, getString(R.string.row_seccomp),
            getString(R.string.sub_seccomp),
            init = { sp.getBoolean("perfSeccomp", false) },
            onChange = { on ->
                sp.edit().putBoolean("perfSeccomp", on).apply()
            },
            tOn = getString(R.string.dlg_perf_title),
            mOn = getString(R.string.dlg_perf_on),
            mOff = getString(R.string.dlg_perf_off))
        divider(box)
        confirmSwitchRow(box, getString(R.string.row_compat),
            getString(R.string.sub_compat),
            init = { sp.getBoolean("prootCompat", false) },
            onChange = { on ->
                sp.edit().putBoolean("prootCompat", on).apply()
            },
            tOn = getString(R.string.dlg_compat_title),
            mOn = getString(R.string.dlg_compat_on),
            mOff = getString(R.string.dlg_compat_off))
        divider(box)
        // v1.62: integrasi Shizuku (default ON sejak code89) — shell ADB (uid 2000):
        // Sesi Shizuku di drawer, shim devshell-shizuku di guest, auto-grant
        // izin runtime di tab PERIZINAN. Graceful degradation: tanpa Shizuku,
        // app normal 100%.
        confirmSwitchRow(box, getString(R.string.row_shizuku),
            getString(R.string.sub_shizuku),
            init = { sp.getBoolean("shizukuOn", true) },
            onChange = { on -> ShizukuKit.setEnabled(this, on) },
            tOn = getString(R.string.shizuku_enable_title),
            mOn = getString(R.string.shizuku_enable_msg),
            mOff = getString(R.string.shizuku_disable_msg))
        divider(box)
        // code97: backup & restore rootfs dari UI (pengganti terminal)
        row(box, getString(R.string.row_backup), getString(R.string.sub_backup)) {
            backupFlow()
        }
        row(box, getString(R.string.row_restore), getString(R.string.sub_restore)) {
            restoreFlow()
        }
        row(box, getString(R.string.row_check_update), getString(R.string.sub_check_update)) {
            startActivity(android.content.Intent(this, TerminalActivity::class.java)
                .putExtra("checkUpdate", true)
                .addFlags(android.content.Intent.FLAG_ACTIVITY_REORDER_TO_FRONT))
        }
        switchRow(box, getString(R.string.row_auto_update), getString(R.string.sub_auto_update),
            "autoUpdate",
            init = { sp.getBoolean("autoUpdate", true) },
            onChange = { on -> sp.edit().putBoolean("autoUpdate", on).apply() })
        row(box, getString(R.string.row_report_bug), getString(R.string.sub_report_bug)) {
            reportBug()
        }
        row(box, getString(R.string.row_changelog), getString(R.string.sub_changelog)) {
            startActivity(android.content.Intent(this, TerminalActivity::class.java)
                .putExtra("showChangelog", true)
                .addFlags(android.content.Intent.FLAG_ACTIVITY_REORDER_TO_FRONT))
        }
        divider(box)
        row(box, getString(R.string.row_reset), getString(R.string.sub_reset)) {
            val box = cardBox()
            cardTitle(box, getString(R.string.dlg_reset_title))
            cardMsg(box, getString(R.string.dlg_reset_msg))
            val rb = btnRow(box)
            val cancelBtn = pillButton(getString(R.string.act_cancel), false)
            val okBtn = pillButton(getString(R.string.act_reset), true, 0xFFE5484D.toInt())
            rb.addView(cancelBtn)
            rb.addView(okBtn, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                marginStart = dp * 10
            })
            val dlg = showCool(box)
            cancelBtn.setOnClickListener { dlg.dismiss() }
            okBtn.setOnClickListener {
                dlg.dismiss()
                try { KaliPaths.rootfsDir.deleteRecursively() } catch (_: Throwable) {}
                val li = packageManager.getLaunchIntentForPackage(packageName)
                li?.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
                    android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK)
                if (li != null) startActivity(li)
                android.os.Process.killProcess(android.os.Process.myPid())
            }
        }
        return sv
    }

    // ── tab 2: PERIZINAN — switch = status izin SISTEM yang sebenarnya.
    //    Aktif → ketuk minta izin (dialog Android). Sudah aktif → ketuk
    //    menampilkan tutor nonaktifkan lewat Info Aplikasi (permintaan user:
    //    app tak bisa mencabut izin sendiri; begitu dicabut, switch mati otomatis).
    private fun granted(p: String): Boolean = try {
        checkSelfPermission(p) == android.content.pm.PackageManager.PERMISSION_GRANTED
    } catch (_: Throwable) { false }

    private fun permRow(box: LinearLayout, label: String, sub: String,
                        gateKey: String? = null, vararg perms: String) {
        val r = row(box, label, sub)
        val sw = Switch(this).apply { isClickable = false }
        r.addView(sw, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.END or Gravity.CENTER_VERTICAL
        })
        r.gravity = Gravity.CENTER_VERTICAL
        fun refresh() {
            var g = perms.all { granted(it) }
            if (gateKey != null) g = g && sp.getBoolean(gateKey, true)
            sw.isChecked = g
        }
        refresh()
        r.setOnClickListener {
            if (perms.all { granted(it) }) showRevokeTutorial(label)
            else requestPermissions(perms, 91)
        }
        divider(box)
    }

    private fun showRevokeTutorial(label: String) {
        val box = cardBox()
        cardTitle(box, getString(R.string.revoke_title))
        cardMsg(box, getString(R.string.revoke_msg, label))
        val rb = btnRow(box)
        val cancelBtn = pillButton(getString(R.string.act_cancel), false)
        val okBtn = pillButton(getString(R.string.revoke_open), true)
        rb.addView(cancelBtn)
        rb.addView(okBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            marginStart = dp * 10
        })
        val dlg = showCool(box)
        cancelBtn.setOnClickListener { dlg.dismiss() }
        okBtn.setOnClickListener {
            dlg.dismiss()
            try {
                startActivity(android.content.Intent(
                    android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    android.net.Uri.fromParts("package", packageName, null)))
            } catch (_: Throwable) {}
        }
    }

    private fun buildPerms(): View {
        val (sv, box) = page()
        box.addView(TextView(this).apply {
            text = getString(R.string.perms_hint)
            setTextColor(dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setPadding(dp * 6, 0, dp * 6, dp * 6)
        })
        section(box, getString(R.string.sec_features))
        permRow(box, getString(R.string.perm_storage), getString(R.string.sub_storage),
            "perm_storage",
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
            Manifest.permission.READ_EXTERNAL_STORAGE)
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            permRow(box, getString(R.string.perm_notif), getString(R.string.sub_notif),
                null, Manifest.permission.POST_NOTIFICATIONS)
        }
        // ── izin lanjutan (permintaan user v1.55): SEMUA yang bisa diizinkan
        //    runtime — kamera/mik/SMS/telepon/kontak/dll. Dipakai jembatan
        //    app↔CLI (devshell-api) begitu dirilis; diminta sekarang agar
        //    user tidak perlu izin ulang nanti.
        section(box, getString(R.string.sec_adv))
        box.addView(TextView(this).apply {
            text = getString(R.string.perms_adv_hint)
            setTextColor(dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setPadding(dp * 6, 0, dp * 6, dp * 6)
        })
        permRow(box, getString(R.string.perm_camera), getString(R.string.sub_camera),
            null, Manifest.permission.CAMERA)
        permRow(box, getString(R.string.perm_mic), getString(R.string.sub_mic),
            null, Manifest.permission.RECORD_AUDIO)
        permRow(box, getString(R.string.perm_location), getString(R.string.sub_location),
            null, Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION)
        permRow(box, getString(R.string.perm_contacts), getString(R.string.sub_contacts),
            null, Manifest.permission.READ_CONTACTS, Manifest.permission.WRITE_CONTACTS)
        permRow(box, getString(R.string.perm_calendar), getString(R.string.sub_calendar),
            null, Manifest.permission.READ_CALENDAR, Manifest.permission.WRITE_CALENDAR)
        // SMS & Telepon DITARIK dari build default (v1.56): Google Play
        // Protect memblokir install app sideloaded yang mendeklarasikan
        // izin SMS/log-panggilan — kembali saat devshell-api / varian full.
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            permRow(box, getString(R.string.perm_bluetooth), getString(R.string.sub_bluetooth),
                null, Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_ADVERTISE)
        } else {
            @Suppress("DEPRECATION")
            permRow(box, getString(R.string.perm_bluetooth), getString(R.string.sub_bluetooth),
                null, Manifest.permission.BLUETOOTH, Manifest.permission.BLUETOOTH_ADMIN)
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            permRow(box, getString(R.string.perm_media), getString(R.string.sub_media),
                null, Manifest.permission.READ_MEDIA_IMAGES,
                Manifest.permission.READ_MEDIA_VIDEO, Manifest.permission.READ_MEDIA_AUDIO)
        }
        permRow(box, getString(R.string.perm_sensors), getString(R.string.sub_sensors),
            null, Manifest.permission.BODY_SENSORS)
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            permRow(box, getString(R.string.perm_activity), getString(R.string.sub_activity),
                null, Manifest.permission.ACTIVITY_RECOGNITION)
        }
        // ── v1.62: Shizuku — auto-grant izin runtime SEKALI-KETUK (opsional).
        //    Muncul hanya saat toggle Shizuku di PENGATURAN menyala. Butuh
        //    aplikasi Shizuku terpasang & servernya hidup (status ditampilkan).
        if (ShizukuKit.enabled(this)) {
            divider(box)
            section(box, "SHIZUKU")
            val st = TextView(this).apply {
                text = "Shizuku: " + getString(ShizukuKit.statusRes(this@SettingsActivity))
                setTextColor(dim)
                textSize = 12f
                typeface = Typeface.MONOSPACE
                setPadding(dp * 6, 0, dp * 6, dp * 4)
            }
            box.addView(st)
            box.addView(Button(this, null, android.R.attr.buttonBarButtonStyle).apply {
                text = getString(R.string.shizuku_grant_btn)
                isAllCaps = true
                setTextColor(0xFF5C5CFF.toInt())
                backgroundTintList = android.content.res.ColorStateList.valueOf(Color.BLACK)
                setOnClickListener {
                    ShizukuKit.requestGrant(this@SettingsActivity) { out ->
                        st.text = "Shizuku: " + getString(ShizukuKit.statusRes(this@SettingsActivity))
                        if (out.isNotBlank()) {
                            val box = cardBox()
                            cardTitle(box, getString(R.string.shizuku_grant_title))
                            val scroll = ScrollView(this@SettingsActivity)
                            val msgTv = TextView(this@SettingsActivity).apply {
                                text = out
                                setTextColor(dim)
                                textSize = 11.5f
                                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
                                setPadding(0, dp * 8, 0, 0)
                            }
                            scroll.addView(msgTv)
                            box.addView(scroll, LinearLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                (dm.heightPixels * 0.4).toInt()).apply { topMargin = dp * 8 })
                            val rb = btnRow(box)
                            val okBtn = pillButton(getString(R.string.act_set), true)
                            rb.addView(okBtn)
                            val dlg = showCool(box)
                            okBtn.setOnClickListener { dlg.dismiss() }
                        }
                    }
                }
            })
        }
        return sv
    }

    // ── tab 3: LISENSI — ringkasan dalam kartu, komponen per kategori,
    //     lencana lisensi di kanan — hierarki tipografi yang disengaja ──
    private fun buildLicence(): View {
        val (sv, box) = page()

        // ── kepala: identitas + versi ──
        box.addView(TextView(this).apply {
            text = "DevShell"
            setTextColor(Color.WHITE)
            textSize = 20f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        })
        box.addView(TextView(this).apply {
            text = "v" + versionName() + " · id.devtools.mobile"
            setTextColor(accent)
            textSize = 11f
            typeface = Typeface.MONOSPACE
            setPadding(0, dp * 2, 0, 0)
        })

        // ── kartu ringkasan lisensi ──
        box.addView(TextView(this).apply {
            text = getString(R.string.license_text)
            setTextColor(dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setLineSpacing(dp * 2.toFloat(), 1f)
            setPadding(dp * 14, dp * 14, dp * 14, dp * 14)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(card)
                setStroke(dp, line)
                cornerRadius = 14f * dm.density
            }
        }, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            topMargin = dp * 16 })

        /** baris komponen: nama + tautan (kiri) · lencana lisensi (kanan) */
        fun comp(nama: String, url: String, lisensi: String) {
            val r = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp * 6, dp * 10, dp * 6, dp * 10)
            }
            val col = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            col.addView(TextView(this).apply {
                text = nama
                setTextColor(Color.WHITE)
                textSize = 14f
            })
            col.addView(TextView(this).apply {
                text = url
                setTextColor(dim)
                textSize = 11f
                typeface = Typeface.MONOSPACE
                setPadding(0, dp * 2, 0, 0)
            })
            r.addView(col, LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            r.addView(TextView(this).apply {
                text = lisensi
                setTextColor(accent)
                textSize = 10f
                typeface = Typeface.MONOSPACE
                background = android.graphics.drawable.GradientDrawable().apply {
                    setColor(0x225C5CFF)
                    setStroke(dp, 0x555C5CFF)
                    cornerRadius = 8f * dm.density
                }
                setPadding(dp * 8, dp * 3, dp * 8, dp * 3)
            })
            box.addView(r, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT))
            divider(box)
        }

        section(box, getString(R.string.g_fetch))
        comp("neofetch", "github.com/dylanaraps/neofetch", "GPL-3.0")
        comp("fastfetch", "github.com/fastfetch-cli/fastfetch", "MIT")
        comp("HyFetch", "github.com/hyfetch/hyfetch", "GPL-3.0")
        comp("screenFetch", "github.com/KittyKatt/screenFetch", "GPL-3.0")
        comp("macchina", "github.com/Macchina-CLI/macchina", "MIT")
        comp("pfetch", "github.com/dylanaraps/pfetch", "MIT")

        section(box, getString(R.string.g_terminal))
        comp("Termux terminal-emulator & terminal-view",
            "github.com/termux/termux-packages", "GPL-3.0")

        section(box, getString(R.string.g_theme))
        comp("Gogh — 84 color schemes", "github.com/Gogh-Co/Gogh", "MIT")

        section(box, getString(R.string.g_prompt))
        comp("oh-my-zsh", "github.com/ohmyzsh/ohmyzsh", "MIT")

        section(box, getString(R.string.g_fonts))
        comp("Nerd Fonts", "github.com/ryanoasis/nerd-fonts", "MIT")
        comp("JetBrains Mono", "github.com/JetBrains/JetBrainsMono", "OFL 1.1")
        comp("Fira Code", "github.com/tonsky/FiraCode", "OFL 1.1")
        comp("Hack", "github.com/source-foundry/Hack", "OFL 1.1")
        comp("Roboto Mono", "github.com/googlefonts/RobotoMono", "OFL 1.1")
        comp("MesloLGS NF", "github.com/romkatv/powerlevel10k-media", "OFL 1.1")

        section(box, getString(R.string.g_infra))
        comp("proot — PRoot ME",
            "github.com/proot-me/proot", "GPL-3.0")
        comp("opencode — AI coding agent",
            "github.com/anomalyco/opencode", "MIT")
        comp("Apache Commons Compress",
            "commons.apache.org — Apache Software Foundation", "Apache-2.0")
        comp("Kali Linux — rootfs (NetHunter minimal)",
            "kali.org — " + getString(R.string.g_mixed), getString(R.string.g_mixed))
        comp("Font Awesome — app icons",
            "fontawesome.com — Fonticons, Inc.", "CC BY 4.0")
        comp("marked.js — README plugin renderer",
            "marked.js.org — Christopher Jeffrey", "MIT")
        comp("Shizuku API & Provider — shell uid 2000",
            "github.com/RikkaApps/Shizuku-API", "Apache-2.0")
        comp("Rust core — jni, tar, lzma-rs, os_pipe, sha2",
            "crates.io — inti native DevShell", "MIT / Apache-2.0")
        comp("XZ for Java",
            "tukaani.org/xz-java", "LGPL-2.1")
        return sv
    }

    private val QRIS_URL = "https://devtools.biz.id/assets/images/qris.jpg?v=1792694759"

    // code106: donasi -> popup kartu QRIS (gambar diunduh sekali lalu
    // di-cache lokal) + instruksi cara donasi
    private fun donateFlow() {
        // code112: QRIS FULL-SCREEN — layar penuh khusus donasi, QR besar
        // di kartu putih agar mudah dipindai kamera HP lain
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(card)
            setPadding(dp * 24, dp * 18, dp * 24, dp * 24)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        root.addView(View(this).apply {
            background = android.graphics.drawable.GradientDrawable().apply {
                cornerRadius = 999f
                setColor(line)
            }
        }, LinearLayout.LayoutParams(dp * 44, dp * 4).apply {
            gravity = Gravity.CENTER_HORIZONTAL
            bottomMargin = dp * 18
        })
        root.addView(ImageView(this).apply {
            setImageResource(R.drawable.kali_dragon)
            layoutParams = LinearLayout.LayoutParams(dp * 60, dp * 60).apply {
                gravity = Gravity.CENTER_HORIZONTAL
            }
        })
        root.addView(TextView(this).apply {
            text = getString(R.string.donate_btn)
            setTextColor(Color.WHITE)
            textSize = 21f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, dp * 10, 0, 0)
        })
        root.addView(TextView(this).apply {
            text = getString(R.string.donate_instructions)
            setTextColor(dim)
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(dp * 8, dp * 10, dp * 8, 0)
        })
        val img = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            visibility = View.GONE
        }
        val imgCard = FrameLayout(this).apply {
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                cornerRadius = 20f * dm.density
                setColor(Color.WHITE)
            }
            setPadding(dp * 14, dp * 14, dp * 14, dp * 14)
            addView(img, FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT))
        }
        root.addView(imgCard, LinearLayout.LayoutParams(
            (dm.widthPixels * 0.82).toInt(), dp * 340).apply {
            gravity = Gravity.CENTER_HORIZONTAL
            topMargin = dp * 18
        })
        val loading = TextView(this).apply {
            text = getString(R.string.donate_loading)
            setTextColor(dim)
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, dp * 14, 0, 0)
        }
        root.addView(loading)
        val okBtn = pillButton(getString(R.string.act_done), true)
        root.addView(okBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.CENTER_HORIZONTAL
            topMargin = dp * 20
        })
        val scrollRoot = ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(card)
            addView(root, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT))
        }
        val dlg = android.app.AlertDialog.Builder(this).setView(scrollRoot)
            .setCancelable(true).create()
        okBtn.setOnClickListener { dlg.dismiss() }
        dlg.show()
        dlg.window?.setBackgroundDrawable(
            android.graphics.drawable.ColorDrawable(Color.TRANSPARENT))
        dlg.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        val cacheF = java.io.File(cacheDir, "qris.jpg")
        Thread {
            try {
                if (!cacheF.isFile || cacheF.length() == 0L) {
                    val c = java.net.URL(QRIS_URL).openConnection()
                        as java.net.HttpURLConnection
                    c.connectTimeout = 15000
                    c.readTimeout = 30000
                    c.inputStream.use { inp ->
                        cacheF.outputStream().use { out -> inp.copyTo(out) }
                    }
                }
                val bmp = android.graphics.BitmapFactory.decodeFile(cacheF.absolutePath)
                runOnUiThread {
                    if (bmp != null) {
                        img.setImageBitmap(bmp)
                        img.visibility = View.VISIBLE
                        loading.visibility = View.GONE
                    } else {
                        loading.text = getString(R.string.donate_load_fail)
                    }
                }
            } catch (_: Throwable) {
                runOnUiThread { loading.text = getString(R.string.donate_load_fail) }
            }
        }.start()
    }

    // ── tab 4: TENTANG ──
    private fun buildAbout(): View {
        val (sv, box) = page()
        box.addView(ImageView(this).apply {
            setImageResource(R.drawable.kali_dragon)
            adjustViewBounds = true
            alpha = 0.55f
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp * 90)
            setColorFilter(0xFF33403A.toInt(), android.graphics.PorterDuff.Mode.MULTIPLY)
        }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT))
        box.addView(TextView(this).apply {
            val s = android.text.SpannableString("DevShell")
            s.setSpan(android.text.style.ForegroundColorSpan(Color.WHITE), 0, 3, 0)
            s.setSpan(android.text.style.ForegroundColorSpan(accent), 3, 8, 0)
            text = s
            textSize = 22f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, dp * 10, 0, dp * 2)
        }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT))
        box.addView(TextView(this).apply {
            text = getString(R.string.about_tagline)
            setTextColor(dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp * 14)
        }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT))
        // kredit pembuat — di bawah tagline, tidak mengganggu (permintaan user)
        box.addView(TextView(this).apply {
            text = "by Wanz Xploit"
            setTextColor(accent)
            textSize = 12f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp * 14)
        }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT))
        section(box, getString(R.string.sec_info))
        fun info(t: String, v: String) {
            row(box, t, v)
            divider(box)
        }
        info(getString(R.string.info_version),
            "v" + versionName() + " (code " + versionCode() + ")")
        info(getString(R.string.info_package), packageName)
        info(getString(R.string.info_rootfs), KaliPaths.distroName())
        info(getString(R.string.info_device), android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL +
            " · Android " + android.os.Build.VERSION.RELEASE +
            " (API " + android.os.Build.VERSION.SDK_INT + ")")

        // ── tombol donasi ──
        val dBtn = TextView(this).apply {
            text = getString(R.string.donate_btn)
            setTextColor(Color.WHITE)
            textSize = 14f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(dp * 12, dp * 12, dp * 12, dp * 12)
            // ikon hati kecil di kiri teks (Font Awesome)
            setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_heart, 0, 0, 0)
            compoundDrawableTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
            compoundDrawablePadding = dp * 8
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(0x225C5CFF)
                setStroke(dp, 0xFF5C5CFF.toInt())
                cornerRadius = 14f * dm.density
            }
        }
        dBtn.setOnClickListener { donateFlow() }
        box.addView(dBtn, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp * 20 })

        // ── kredit kreator — tiap baris membuka tautannya ──
        section(box, getString(R.string.sec_creator))
        fun linkRow(icon: Int, label: String, sub: String, url: String) {
            val r = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp * 10, dp * 12, dp * 10, dp * 12)
            }
            r.addView(android.widget.ImageView(this).apply {
                setImageResource(icon)
                imageTintList = android.content.res.ColorStateList.valueOf(accent)
            }, LinearLayout.LayoutParams(dp * 22, dp * 22))
            val col = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            col.addView(TextView(this).apply {
                text = label
                setTextColor(Color.WHITE)
                textSize = 14f
                setPadding(dp * 12, 0, 0, 0)
            })
            col.addView(TextView(this).apply {
                text = sub
                setTextColor(dim)
                textSize = 11f
                typeface = Typeface.MONOSPACE
                setPadding(dp * 12, dp * 2, 0, 0)
            })
            r.addView(col, LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            r.setOnClickListener { open(url) }
            box.addView(r, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT))
            divider(box)
        }
        linkRow(R.drawable.ic_globe, "Website", "devtools.biz.id", "https://devtools.biz.id")
        linkRow(R.drawable.ic_github, "GitHub", "@wanzxploit", "https://github.com/wanzxploit")
        linkRow(R.drawable.ic_youtube, "YouTube", "WanzXploit",
            "https://www.youtube.com/@WanzXploit")
        linkRow(R.drawable.ic_tiktok, "TikTok", "@reyzroam", "https://www.tiktok.com/@reyzroam")
        return sv
    }

    /** buka tautan di browser (tanpa crash bila tak ada browser) */
    private fun open(url: String) = try {
        startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW,
            android.net.Uri.parse(url)))
    } catch (_: Throwable) {}

    private fun versionCode(): Int = try {
        packageManager.getPackageInfo(packageName, 0).let {
            if (android.os.Build.VERSION.SDK_INT >= 28) it.longVersionCode.toInt()
            else it.versionCode
        }
    } catch (_: Throwable) { 0 }

    override fun onResume() {
        super.onResume()
        // balik dari ThemeActivity/Info Aplikasi → segarkan tab aktif
        selectTab(curTab)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, results: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, results)
        if (requestCode == 91) selectTab(1)   // segarkan state switch
    }
}
