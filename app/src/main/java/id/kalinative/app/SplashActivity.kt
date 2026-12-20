package id.kalinative.app

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import java.io.File

/**
 * DevShell — CLI murni.
 * Rootfs Kali mini (terminal-only) dibundel di APK: buka pertama = ekstraksi saja
 * (ala bootstrap Termux), buka berikutnya = langsung terminal.
 */
class SplashActivity : LocActivity() {

    private var pollTicks = 0
    private var phaseView: TextView? = null
    private var bar: ProgressBar? = null
    private var subView: TextView? = null
    private var retryBtn: Button? = null
    private var blink: android.os.Handler? = null
    private var cursor: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CrashHook.install(this)
        KaliPaths.init(filesDir, cacheDir, applicationInfo.nativeLibraryDir)

        // izin storage (targetSdk 28): utk /sdcard di dalam terminal + log ke Download.
        // TANPA syarat versi — KaliNative meminta tanpa syarat dan log-nya TERTULIS
        // di perangkat yang sama; gerbang SDK_INT < 29 membuat DevShell buta log.
        try {
            val need = PackageManager.PERMISSION_GRANTED !=
                checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            if (need) requestPermissions(arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE), 7)
        } catch (_: Throwable) {}

        if (rootfsReady()) openTerminal()
        else showExtractScreen()
    }

    private fun rootfsReady(): Boolean = try {
        // code96: restore yang dijadwalkan guest harus jalan dulu
        if (RestoreRequest.pending()) false
        else KaliPaths.rootfsMarker.exists() &&
            (File(KaliPaths.rootfsDir, "usr/bin/bash").exists() ||
             File(KaliPaths.rootfsDir, "bin/bash").exists())
    } catch (_: Throwable) { false }

    private fun openTerminal() {
        startActivity(Intent(this, TerminalActivity::class.java))
        finish()
    }

    private fun showExtractScreen() {
        val dm = resources.displayMetrics
        val d = dm.density
        val pad = (20 * d).toInt()
        val accent = 0xFF5C5CFF.toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }
        // spacer atas/bawah → konten benar-benar di tengah, footer nempel di dasar
        root.addView(LinearLayout(this), LinearLayout.LayoutParams(1, 0, 1f))
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }

        // logo Kali dragon di atas kartu — identitas resmi
        col.addView(ImageView(this).apply {
            setImageResource(R.drawable.kali_dragon)
        }, LinearLayout.LayoutParams((64 * d).toInt(), (64 * d).toInt()).apply {
            setMargins(0, 0, 0, (14 * d).toInt())
        })

        // ── kartu "jendela terminal" ──
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = GradientDrawable().apply {
                setColor(0xFF0D0F0D.toInt())
                setStroke((1 * d).toInt().coerceAtLeast(1), 0xFF1E2226.toInt())
                cornerRadius = 18f * d
            }
        }
        // bar atas jendela: titik aksen + dua titik redup
        val dots = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding((16 * d).toInt(), (12 * d).toInt(), (16 * d).toInt(), (12 * d).toInt())
        }
        listOf(accent, 0xFF2A2E33.toInt(), 0xFF2A2E33.toInt()).forEach { c ->
            dots.addView(LinearLayout(this).apply {
                background = GradientDrawable().apply {
                    shape = GradientDrawable.OVAL
                    setColor(c)
                }
            }, LinearLayout.LayoutParams((9 * d).toInt(), (9 * d).toInt()).apply {
                setMargins(0, 0, (7 * d).toInt(), 0)
            })
        }
        card.addView(dots)
        card.addView(LinearLayout(this).apply {
            setBackgroundColor(0xFF1E2226.toInt())
        }, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
            (1 * d).toInt().coerceAtLeast(1)))

        // isi kartu: baris prompt hidup + wordmark dua warna
        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((20 * d).toInt(), (18 * d).toInt(), (20 * d).toInt(), (24 * d).toInt())
        }
        val prow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        prow.addView(TextView(this).apply {
            text = "$ devshell --boot"
            setTextColor(0xFF6F7680.toInt())
            textSize = 12f
            typeface = Typeface.MONOSPACE
        })
        cursor = TextView(this).apply {
            text = "▌"
            setTextColor(accent)
            textSize = 12f
            typeface = Typeface.MONOSPACE
        }
        prow.addView(cursor)
        body.addView(prow)
        body.addView(TextView(this).apply {
            val s = android.text.SpannableString("DevShell")
            s.setSpan(android.text.style.ForegroundColorSpan(Color.WHITE), 0, 3, 0)
            s.setSpan(android.text.style.ForegroundColorSpan(accent), 3, 8, 0)
            text = s
            textSize = 32f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            setPadding(0, (6 * d).toInt(), 0, 0)
        })
        card.addView(body)
        // lebar responsif: 280dp, dibatasi 86% layar — mobile-friendly di semua ukuran
        col.addView(card, LinearLayout.LayoutParams(
            minOf((280 * d).toInt(), (dm.widthPixels * 0.86f).toInt()),
            LinearLayout.LayoutParams.WRAP_CONTENT))

        // tagline + progres + fase + tombol coba lagi
        subView = TextView(this).apply {
            text = getString(R.string.splash_sub)
            setTextColor(0xFF9AA0A6.toInt())
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, (18 * d).toInt(), 0, (16 * d).toInt())
        }
        col.addView(subView)
        bar = ProgressBar(this).apply {
            isIndeterminate = true
            indeterminateTintList = android.content.res.ColorStateList.valueOf(accent)
        }
        col.addView(bar, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        phaseView = TextView(this).apply {
            text = getString(R.string.splash_starting)
            setTextColor(Color.WHITE)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, (12 * d).toInt(), 0, 0)
        }
        col.addView(phaseView)
        retryBtn = Button(this).apply {
            text = getString(R.string.act_retry)
            visibility = android.view.View.GONE
            backgroundTintList = android.content.res.ColorStateList.valueOf(0xFF141414.toInt())
            setTextColor(accent)
            setOnClickListener {
                it.visibility = android.view.View.GONE
                phaseView?.text = getString(R.string.splash_restarting)
                bar?.isIndeterminate = true
                startService(Intent(this@SplashActivity, RootfsService::class.java))
            }
        }
        col.addView(retryBtn)
        root.addView(col, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        root.addView(LinearLayout(this), LinearLayout.LayoutParams(1, 0, 1f))

        // footer versi — bukti build mana yang terpasang
        val vName = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
        } catch (_: Throwable) { "?" }
        root.addView(TextView(this).apply {
            text = "DevShell v$vName · by Wanz Xploit · id.devtools.mobile"
            setTextColor(0xFF565B63.toInt())
            textSize = 10f
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, (14 * d).toInt())
        }, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        setContentView(root)

        // kursor berkedip — kartu terasa hidup
        blink = android.os.Handler(android.os.Looper.getMainLooper())
        val tg = object : Runnable {
            override fun run() {
                cursor?.visibility = if (cursor?.visibility == android.view.View.VISIBLE)
                    android.view.View.INVISIBLE else android.view.View.VISIBLE
                blink?.postDelayed(this, 500)
            }
        }
        blink?.postDelayed(tg, 500)

        startService(Intent(this, RootfsService::class.java))
        poll()
    }

    private fun poll() {
        pollTicks++
        val ph = RootfsState.phase
        phaseView?.text = RootfsState.phaseDetail.ifEmpty { ph }
        when (ph) {
            "done" -> { openTerminal(); return }
            "error" -> {
                bar?.isIndeterminate = false
                subView?.text = getString(R.string.extract_fail, RootfsState.error ?: "?")
                retryBtn?.visibility = android.view.View.VISIBLE
                return
            }
        }
        if (pollTicks < 600) // max 5 menit
            window.decorView.postDelayed({ poll() }, 500)
        else {
            // S-1 (audit): timeout tidak boleh macet diam-diam —
            // tampil pesan + tombol coba lagi
            bar?.isIndeterminate = false
            subView?.text = getString(R.string.extract_fail,
                "timeout 5 menit — cek notifikasi/pencakar ruang, lalu coba lagi")
            retryBtn?.visibility = android.view.View.VISIBLE
        }
    }

    override fun onDestroy() {
        blink?.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
