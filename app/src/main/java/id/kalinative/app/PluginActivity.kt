package id.kalinative.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Toast
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.webkit.WebView
import android.webkit.WebViewClient
import java.io.File

/** Layar PLUGIN = halaman DETAIL satu plugin (permintaan user: halaman daftar
    dihapus — daftar sudah ada di drawer tab PLUGIN, ala VSCode/Acode).
    Dibuka dari kartu drawer dgn extra "pid". BACK dari sini → langsung
    terminal (finish()). Tombol: PASANG / PERBARUI+UNINSTALL sesuai status.
    README markdown (ganti bahasa + gambar, marked.js MIT) hanya utk opencode. */
class PluginActivity : LocActivity() {

    private val accent = 0xFF5C5CFF.toInt()
    private val dim = 0xFF9AA0A6.toInt()
    private val card = 0xFF0D0F0D.toInt()
    private val line = 0xFF1E2226.toInt()
    private val dm by lazy { resources.displayMetrics }
    private val dp: Int get() = dm.density.toInt()

    private lateinit var pl: PluginRegistry.Plugin
    private var lastInstalled = false
    private var readmeWeb: WebView? = null
    private lateinit var root: LinearLayout

    override fun onDestroy() {
        // RINGAN: WebView dilepas eksplisit — proses renderer-nya ikut mati
        readmeWeb?.let { try { it.stopLoading(); it.destroy() } catch (_: Throwable) {} }
        readmeWeb = null
        super.onDestroy()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        KaliPaths.init(filesDir, cacheDir, applicationInfo.nativeLibraryDir)
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.BLACK))
        // extra "pid" dari kartu drawer (default: opencode — plugin bawaan)
        pl = PluginRegistry.byId(intent?.getStringExtra("pid") ?: "opencode")
        lastInstalled = PluginRegistry.installed(pl)

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }
        setContentView(root)

        // ── header: ‹ · judul (tanpa ikon puzzle — bersih) ──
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
            // back dari halaman detail → langsung terminal (halaman list ga ada)
            setOnClickListener { finish() }
        })
        header.addView(TextView(this).apply {
            text = getString(R.string.plugin_title)
            setTextColor(Color.WHITE)
            textSize = 20f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        root.addView(header)

        root.addView(buildContent(), LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
    }

    /** isi halaman detail: judul+badge → deskripsi → tombol → link docs
        → README (khusus opencode). Dipanggil ulang saat status berubah. */
    private fun buildContent(): LinearLayout {
        val installed = PluginRegistry.installed(pl)
        lastInstalled = installed
        val v = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp * 12, dp * 4, dp * 12, dp * 12)
        }

        // ── judul: avatar + nama + badge verified (Bootstrap patch, MIT) ──
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp * 4, dp * 6, dp * 4, dp * 10)
        }
        top.addView(avatar(),
            LinearLayout.LayoutParams(dp * 30, dp * 27).also {
                it.setMargins(0, 0, dp * 12, 0)
            })
        top.addView(TextView(this).apply {
            text = pl.name
            setTextColor(Color.WHITE)
            textSize = 17f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        if (pl.official) top.addView(ImageView(this).apply {
            setImageResource(R.drawable.ic_verified)
        }, LinearLayout.LayoutParams(dp * 17, dp * 17))
        v.addView(top)

        // ── deskripsi singkat fungsi tool ──
        v.addView(TextView(this).apply {
            text = pl.desc
            setTextColor(dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setPadding(dp * 4, 0, dp * 4, dp * 10)
        })

        // ── status terpasang / belum ──
        v.addView(TextView(this).apply {
            text = getString(if (installed) R.string.plugin_installed
                             else R.string.plugin_not_installed)
            setTextColor(if (installed) 0xFF4ADE80.toInt() else dim)
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setPadding(dp * 4, 0, dp * 4, dp * 12)
        })

        // ── peringatan ETIKA pemakaian (permintaan user): pengguna bertanggung
        //    jawab penuh atas tindakannya — tampil untuk semua tool keamanan ──
        if (pl.id != "opencode" && pl.id != "essentials") v.addView(TextView(this).apply {
            text = "⚠ " + getString(R.string.plugin_ethics)
            setTextColor(0xFFF87171.toInt())
            textSize = 11f
            typeface = Typeface.MONOSPACE
            background = GradientDrawable().apply {
                setColor(0x1AF87171.toInt())
                setStroke(dp, 0x66F87171.toInt())
                cornerRadius = dp * 8f
            }
            setPadding(dp * 10, dp * 8, dp * 10, dp * 8)
        }, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).also {
            it.setMargins(dp * 4, 0, dp * 4, dp * 12)
        })

        // ── tombol: PASANG — atau PERBARUI + UNINSTALL (sudah terpasang).
        //    JALANKAN tidak di sini: tombol RUN hanya di kartu drawer. ──
        val btns = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val inst = if (pl.id == "opencode") "opencode_install"
                   else "pkg:" + pl.id + ":install"
        val upd = if (pl.id == "opencode") "opencode_update"
                  else "pkg:" + pl.id + ":install"   // apt install = upgrade
        val uni = if (pl.id == "opencode") "opencode_uninstall"
                  else "pkg:" + pl.id + ":uninstall"
        if (!installed) {
            btns.addView(button(getString(R.string.plugin_install),
                R.drawable.ic_refresh, true).apply {
                setOnClickListener { openTerminal(inst) }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        } else {
            btns.addView(button(getString(R.string.plugin_update),
                R.drawable.ic_refresh, true).apply {
                setOnClickListener { openTerminal(upd) }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).also {
                it.setMargins(0, 0, dp * 6, 0)
            })
            btns.addView(button(getString(R.string.plugin_uninstall),
                R.drawable.ic_refresh, false).apply {
                setOnClickListener { openTerminal(uni) }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        v.addView(btns, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).also {
            it.setMargins(0, 0, 0, dp * 10)
        })

        // ── link dokumentasi resmi (buka di browser) ──
        val gh = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            background = rrect(card, line)
            setPadding(dp * 14, dp * 10, dp * 14, dp * 10)
            setOnClickListener { openLink(pl.docsUrl) }
        }
        gh.addView(ImageView(this).apply {
            setImageResource(R.drawable.ic_github)
            imageTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
        }, LinearLayout.LayoutParams(dp * 18, dp * 18).also {
            it.setMargins(0, 0, dp * 10, 0)
        })
        gh.addView(TextView(this).apply {
            text = pl.docsUrl.removePrefix("https://")
            setTextColor(Color.WHITE)
            textSize = 13f
            typeface = Typeface.MONOSPACE
        }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        gh.addView(TextView(this).apply {
            text = "↗"
            setTextColor(accent)
            textSize = 16f
            typeface = Typeface.MONOSPACE
        })
        v.addView(gh, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).also { it.setMargins(0, 0, 0, dp * 10) })

        // ── README asli tool — dibundel di assets (diambil dari repo resmi),
        //    untuk SEMUA tool yang punya readme (ganti bahasa + gambar tetap
        //    jalan: link .md di-intercept → fetch & render dalam app) ──
        // code106: semua plugin kini punya README bundel — yang entrinya
        // tidak mendeklarasikan readmeAsset dicari sbg readme-<id>.md
        val readmeName = pl.readmeAsset.ifEmpty { "readme-" + pl.id + ".md" }
        val hasReadme = try { assets.open(readmeName).close(); true }
                        catch (_: Throwable) { false }
        if (hasReadme) {
            val webView = WebView(this).apply {
                setBackgroundColor(Color.BLACK)
                settings.javaScriptEnabled = true
                settings.allowFileAccess = true
                settings.loadWithOverviewMode = true
                settings.useWideViewPort = true
                settings.builtInZoomControls = false
                // RINGAN: cache jangan numpuk utk halaman read-only
                settings.cacheMode = android.webkit.WebSettings.LOAD_NO_CACHE
                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        v: WebView, url: String): Boolean =
                        if (url.endsWith(".md") &&
                            (url.startsWith("https://raw.githubusercontent.com/") ||
                             url.startsWith("https://github.com/"))) {
                            // link bahasa (.md) → render ulang DI DALAM app
                            openReadmeUrl(url); true
                        } else openLink(url)
                    @Deprecated("kompatibilitas")
                    override fun shouldOverrideUrlLoading(
                        v: WebView, request: android.webkit.WebResourceRequest): Boolean =
                        if (request.url.toString().endsWith(".md") &&
                            (request.url.toString()
                                .startsWith("https://raw.githubusercontent.com/") ||
                             request.url.toString().startsWith("https://github.com/"))) {
                            openReadmeUrl(request.url.toString()); true
                        } else openLink(request.url.toString())
                }
                loadDataWithBaseURL("file:///android_asset/",
                    readmeHtml(readReadme(readmeName), pl.readmeBase),
                    "text/html", "utf-8", null)
            }
            readmeWeb = webView
            v.addView(webView, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f).also {
                it.setMargins(0, 0, 0, dp * 10)
            })
        } else {
            // tanpa README (tak seharusnya) → isi fleksibel
            v.addView(LinearLayout(this), LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        }

        // kredit pembuat — kecil & tidak mengganggu (permintaan user)
        v.addView(TextView(this).apply {
            text = "DevShell · by Wanz Xploit"
            setTextColor(0xFF565B63.toInt())
            textSize = 10f
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, dp * 2, 0, dp * 8)
        })
        return v
    }

    /** avatar: logo asli opencode → ikon resmi Kali → avatar-huruf berwarna */
    private fun avatar(): View {
        if (pl.id == "opencode")
            return ImageView(this).apply { setImageResource(R.drawable.opencode_logo) }
        if (pl.icon.isNotEmpty()) {
            val rid = resources.getIdentifier(pl.icon, "drawable", packageName)
            if (rid != 0) return ImageView(this).apply { setImageResource(rid) }
        }
        val hue = (pl.id.hashCode() and 0x7F) * 360 / 127
        val color = android.graphics.Color.HSVToColor(
            floatArrayOf(hue.toFloat(), 0.55f, 0.55f))
        return TextView(this).apply {
            text = pl.name.take(1).uppercase()
            setTextColor(Color.WHITE)
            textSize = 13f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            gravity = Gravity.CENTER
            background = GradientDrawable().apply {
                setColor(color); cornerRadius = dp * 8f
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // balik dari terminal setelah PASANG/UNINSTALL → tombol & status
        // harus berubah — bangun ulang isi halaman
        if (PluginRegistry.installed(pl) != lastInstalled) {
            root.removeViewAt(root.childCount - 1)
            root.addView(buildContent(), LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        }
    }

    private fun button(label: String, icon: Int, filled: Boolean): LinearLayout {
        val b = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            background = if (filled) GradientDrawable().apply {
                setColor(accent); cornerRadius = dp * 10f
            } else GradientDrawable().apply {
                setColor(card); setStroke(dp, line); cornerRadius = dp * 10f
            }
            setPadding(dp * 12, dp * 12, dp * 12, dp * 12)
        }
        b.addView(ImageView(this).apply {
            setImageResource(icon)
            imageTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
        }, LinearLayout.LayoutParams(dp * 18, dp * 17).also {
            it.setMargins(0, 0, dp * 8, 0)
        })
        b.addView(TextView(this).apply {
            text = label
            setTextColor(Color.WHITE)
            textSize = 14f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        })
        return b
    }

    private fun openTerminal(mode: String) {
        // opencode makan ±0,5 GB — peringatkan RAM sebelum masuk terminal
        TerminalActivity.warnLowRam(this)
        startActivity(Intent(this, TerminalActivity::class.java).putExtra("mode", mode))
        // RINGAN: tutup halaman plugin — WebView README (beserta proses
        // renderernya) dilepas sebelum sesi jalan. Buka lagi via drawer.
        finish()
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() { finish() }

    // ══════════ README (semua tool yang punya asset) ══════════

    /** cache md terakhir yang dirender (untuk render ulang saat ganti bahasa) */
    private var currentMd: String? = null
    private var currentBase: String = ""

    /** v1.60 (laporan user): readme ikut bahasa app — terjemahan dibundel
        dgn pola <nama>-<tag>.md (mis. readme-nmap-in.md = Indonesia);
        bahasa tanpa terjemahan -> fallback README resmi (EN). */
    private fun readReadme(asset: String): String {
        val tag = LocActivity.langTag(this)
        if (tag != "en") {
            val lokal = asset.replace(".md", "-" + tag + ".md")
            try {
                return assets.open(lokal).bufferedReader().use { it.readText() }
            } catch (_: Throwable) {}
        }
        return try {
            assets.open(asset).bufferedReader().use { it.readText() }
        } catch (_: Throwable) { "# " + pl.name + "\n\n(README tidak tersedia)" }
    }

    /** link bahasa di README (README.zh.md dst.) dibuka DALAM app:
        unduh md-nya (Thread), lalu render ulang di WebView yang sama. */
    private fun openReadmeUrl(url: String) {
        // github.com/owner/repo/blob/branch/x.md → raw.githubusercontent
        val raw = if (url.startsWith("https://github.com/"))
            url.replace("https://github.com/", "https://raw.githubusercontent.com/")
               .replace("/blob/", "/")
        else url
        val dir = raw.substringBeforeLast('/') + "/"
        Toast.makeText(this, "…", Toast.LENGTH_SHORT).show()
        Thread {
            val text = try {
                val c = java.net.URL(raw).openConnection() as java.net.HttpURLConnection
                c.connectTimeout = 15000; c.readTimeout = 20000
                c.instanceFollowRedirects = true
                c.inputStream.bufferedReader().use { it.readText() }
            } catch (e: Throwable) { null }
            runOnUiThread {
                if (text != null && text.length > 32) {
                    currentMd = text; currentBase = dir
                    readmeWeb?.loadDataWithBaseURL("file:///android_asset/",
                        readmeHtml(text, dir), "text/html", "utf-8", null)
                } else {
                    // gagal unduh → browser sebagai jalan terakhir
                    try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(raw))) }
                    catch (_: Throwable) {}
                }
            }
        }.start()
    }

    /** markdown lengkap → HTML: marked.js (MIT) dibundel di assets dan di-inline
        supaya offline; teks md di-escape jadi string JS aman.
        GAMBAR AKTIF (permintaan user) — base href mengarah ke folder repo yang
        membaca md itu, jadi gambar relative ikut benar. */
    private fun readmeHtml(mdRaw: String, base: String): String {
        val marked = try {
            assets.open("marked.min.js").bufferedReader().use { it.readText() }
        } catch (_: Throwable) { "null" }
        val md = mdRaw
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\r", "")
            .replace("\n", "\\n")
            .replace("<", "\\u003c")   // cegah "</script>" memutus blok JS
        return "<!DOCTYPE html><html><head>" +
            "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">" +
            // gambar/logo relative README diarahkan ke folder repo sumber md
            "<base href=\"" + base + "\">" +
            "<style>" + readmeCss + "</style></head><body>" +
            "<div id=\"c\"></div>" +
            "<script>" + marked + "</script>" +
            "<script>var md=\"" + md + "\";" +
            "document.getElementById('c').innerHTML=marked.parse(md);" +
            "</script></body></html>"
    }

    private fun openLink(url: String): Boolean = try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))); true
    } catch (_: Throwable) { false }

    private val readmeCss =
        "body{background:#000;color:#d7dce0;font-family:monospace;font-size:13px;" +
        "line-height:1.55;padding:10px 12px;margin:0;-webkit-text-size-adjust:100%}" +
        "h1,h2,h3,h4{color:#5C5CFF;line-height:1.3}" +
        "h1{font-size:20px;border-bottom:1px solid #1e2226;padding-bottom:6px}" +
        "h2{font-size:16px}h3{font-size:14px}" +
        "code{background:#0d0f0d;border:1px solid #1e2226;border-radius:4px;" +
        "padding:1px 4px;color:#8be9a8;font-size:12px}" +
        "pre{background:#0d0f0d;border:1px solid #1e2226;border-radius:8px;" +
        "padding:10px;overflow-x:auto}pre code{border:none;background:none;padding:0}" +
        "img{max-width:100%;height:auto;border-radius:6px}" +
        "a{color:#5C5CFF}" +
        "table{border-collapse:collapse;width:100%}" +
        "th,td{border:1px solid #1e2226;padding:4px 8px}" +
        "th{color:#fff;background:#0d0f0d}" +
        "hr{border:none;border-top:1px solid #1e2226}" +
        "blockquote{border-left:3px solid #5C5CFF;margin:8px 0;padding:2px 10px;color:#9aa0a6}"

    private fun rrect(bg: Int, stroke: Int) = GradientDrawable().apply {
        setColor(bg); setStroke(dp, stroke); cornerRadius = dp * 10f
    }
}
