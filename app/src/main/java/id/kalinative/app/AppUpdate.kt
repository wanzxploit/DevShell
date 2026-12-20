package id.kalinative.app

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

/** code108: updater via GitHub Releases (wanzxploit/DevShell).
 *  Versi dicek dari tag rilis terbaru; APK aset rilis diunduh dengan
 *  progres, lalu dipasang lewat installer sistem (signature APK rilis
 *  harus sama dengan APK terpasang agar update-over-install bisa). */
object AppUpdate {

    private const val API_URL =
        "https://api.github.com/repos/wanzxploit/DevShell/releases/latest"

    data class ReleaseInfo(val tag: String, val name: String, val apkUrl: String?, val notes: String)

    @Volatile var dlPct: Int = -1
    @Volatile var dlDone: Boolean = false
    @Volatile var dlError: String? = null

    fun parseVer(s: String): List<Int> =
        s.trim().removePrefix("v").split('.')
            .map { it.takeWhile { c -> c.isDigit() }.toIntOrNull() ?: 0 }

    fun isNewer(remote: String, local: String): Boolean {
        val a = parseVer(remote)
        val b = parseVer(local)
        val n = maxOf(a.size, b.size)
        for (i in 0 until n) {
            val x = a.getOrElse(i) { 0 }
            val y = b.getOrElse(i) { 0 }
            if (x != y) return x > y
        }
        return false
    }

    /** blocking — panggil dari background thread */
    fun fetchLatest(): ReleaseInfo? {
        val c = URL(API_URL).openConnection() as HttpURLConnection
        c.connectTimeout = 15000
        c.readTimeout = 30000
        c.setRequestProperty("User-Agent", "DevShell-Updater")
        c.setRequestProperty("Accept", "application/vnd.github+json")
        if (c.responseCode != 200)
            throw IllegalStateException("HTTP " + c.responseCode)
        val text = c.inputStream.bufferedReader().use { it.readText() }
        val o = JSONObject(text)
        val tag = o.optString("tag_name", "")
        if (tag.isEmpty()) return null
        var apk: String? = null
        val assets = o.optJSONArray("assets")
        if (assets != null) for (i in 0 until assets.length()) {
            val a = assets.optJSONObject(i) ?: continue
            val nm = a.optString("name", "")
            if (nm.endsWith(".apk")) {
                apk = a.optString("browser_download_url")
                if (nm.contains("arm64") || nm.contains("DevShell")) break
            }
        }
        return ReleaseInfo(tag, o.optString("name", tag), apk, o.optString("body", ""))
    }

    fun updateFile(ctx: Context): File {
        val base = ctx.getExternalFilesDir(null) ?: ctx.filesDir
        return File(base, "update.apk")
    }

    /** unduh di background; progres di dlPct (0-100, -1 = tak diketahui) */
    fun startDownload(ctx: Context, url: String) {
        dlPct = 0; dlDone = false; dlError = null
        Thread {
            try {
                val dest = updateFile(ctx)
                val c = URL(url).openConnection() as HttpURLConnection
                c.connectTimeout = 15000
                c.readTimeout = 60000
                c.instanceFollowRedirects = true
                val total = c.contentLength.toLong()
                c.inputStream.use { inp ->
                    dest.outputStream().use { out ->
                        val buf = ByteArray(64 * 1024)
                        var doneBytes = 0L
                        while (true) {
                            val n = inp.read(buf)
                            if (n < 0) break
                            out.write(buf, 0, n)
                            doneBytes += n
                            dlPct = if (total > 0)
                                ((doneBytes * 100 / total).toInt().coerceIn(0, 100)) else -1
                        }
                    }
                }
                dlPct = 100
                dlDone = true
            } catch (t: Throwable) {
                dlError = t.message ?: "error"
            }
        }.start()
    }

    fun installIntent(ctx: Context): Intent {
        val uri = FileProvider.getUriForFile(ctx, ctx.packageName + ".provider", updateFile(ctx))
        return Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
}
