package id.kalinative.app

import android.app.Activity
import android.content.ComponentName
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import java.io.File
import rikka.shizuku.Shizuku

/** v1.62 — kit integrasi Shizuku (OPSIONAL, toggle di Pengaturan, pref
 *  "shizukuOn"). Semua fungsi aman-dipanggil walau Shizuku tidak ada:
 *  graceful degradation, app tetap normal 100%.
 *
 *  Yang diberikan Shizuku ke DevShell (riset 17 Nov 2026, guide resmi
 *  RikkaApps/Shizuku-API):
 *   1. shell level ADB (uid 2000) — via rish (Sesi Shizuku + shim
 *      devshell-shizuku di guest): pm/dumpsys/cmd/settings, ping dgn
 *      file-cap net_raw dari /system/bin/ping.
 *   2. auto-grant izin runtime — `pm grant` lewat UserService shell-uid,
 *      tombol di tab PERIZINAN. (Raw socket / CAP_NET_RAW TIDAK diberikan
 *      — shell uid juga tidak punya; itu batasan inti yang tetap.)
 *
 *  TIDAK ada izin manifest baru; tidak ada perubahan profil Play Protect.
 */
object ShizukuKit {

    private const val PREF = "shizukuOn"
    private const val REQ = 7001
    /** nama paket aplikasi Shizuku manager (resmi RikkaApps) */
    private const val SHIZUKU_PKG = "moe.shizuku.privileged.api"

    private val main = Handler(Looper.getMainLooper())
    private var service: IBinder? = null
    private var pendingGrant: ((String) -> Unit)? = null

    // code89: default ON — bridge aktif segera bila server Shizuku hidup;
    // tanpa Shizuku app tetap normal (semua jalur cek ping dulu).
    fun enabled(act: Activity): Boolean =
        act.getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            .getBoolean(PREF, true)

    fun setEnabled(act: Activity, on: Boolean) {
        act.getSharedPreferences("devshell", Activity.MODE_PRIVATE)
            .edit().putBoolean(PREF, on).apply()
    }

    /** binder Shizuku hidup? (app tidak terpasang / server mati = false) */
    fun ping(): Boolean = try { Shizuku.pingBinder() } catch (_: Throwable) { false }

    fun granted(): Boolean = try {
        ping() && !Shizuku.isPreV11() &&
            Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
    } catch (_: Throwable) { false }

    fun uid(): Int = try { if (ping()) Shizuku.getUid() else -1 } catch (_: Throwable) { -1 }

    /** 3 status utk tab PERIZINAN: id string terpasang/hidup/mati */
    fun statusRes(act: Activity): Int {
        if (!ping()) {
            val installed = try {
                act.packageManager.getPackageInfo(SHIZUKU_PKG, 0) != null
            } catch (_: Throwable) { false }
            return if (installed) R.string.shizuku_status_off
                   else R.string.shizuku_status_none
        }
        return if (granted()) R.string.shizuku_status_ok
               else R.string.shizuku_status_perm
    }

    // ── 1) ekstraksi rish (dipanggil saat membangun sesi, murah ±60 KB) ──
    // Android 14+: dex app_process TIDAK boleh writable → chmod 400 pada
    // ext4 asli (filesDir app & rootfs guest — keduanya fs asli app).
    fun extractRish(act: Activity) {
        try {
            extractTo(File(act.filesDir, "shizuku"), act.assets)
            val rootfs = KaliPaths.rootfsDir
            if (rootfs.isDirectory) {
                val guest = File(rootfs, "root/.devshell-shizuku")
                extractTo(guest, act.assets)
                writeGuestEnv(guest)
                // lapis 4 audit: ART juga cari dalvik-cache di ANDROID_DATA=/data
                try { File(rootfs, "data/dalvik-cache/arm64").mkdirs() } catch (_: Throwable) {}
            }
        } catch (_: Throwable) {}
    }

    /** v1.63 (audit agent lapis 4-5): salin env ART proses app
     *  (BOOTCLASSPATH/DEX2OATBOOTCLASSPATH — termasuk kelas tambahan MIUI)
     *  ke guest sebagai env.sh yang di-source shim devshell-shizuku.
     *  ANDROID_DATA diarahkan ke dir guest yang bisa ditulis app. */
    private fun writeGuestEnv(dir: File) {
        try {
            dir.mkdirs()
            File(dir, "android-data/dalvik-cache/arm64").mkdirs()
            val sb = StringBuilder()
            for (k in listOf("BOOTCLASSPATH", "DEX2OATBOOTCLASSPATH",
                             "ANDROID_ROOT", "ANDROID_ART_ROOT")) {
                val v = System.getenv(k) ?: continue
                if (v.isBlank()) continue
                sb.append("export ").append(k).append("='")
                    .append(v.replace("'", "'\\''")).append("'\n")
            }
            // path GUEST absolut (bukan path host filesDir — tak valid di proot)
            sb.append("export ANDROID_DATA='/root/.devshell-shizuku/android-data'\n")
            File(dir, "env.sh").writeText(sb.toString())
            // klien guest untuk jembatan socket (python3 selalu ada di rootfs)
            val bridgePy = """
import socket, sys
SOCK = chr(0) + "id.devtools.mobile.bridge"
EOF = b"__DEVSHELL_EOF__"
def run(cmd):
    try:
        s = socket.socket(socket.AF_UNIX, socket.SOCK_STREAM)
        s.settimeout(180)
        s.connect(SOCK)
        s.sendall((cmd + "\n").encode())
        buf = b""
        while EOF not in buf:
            d = s.recv(65536)
            if not d:
                break
            buf += d
        s.close()
    except Exception as e:
        sys.stderr.write("bridge: " + str(e) + "\n")
        sys.exit(3)
    t = buf.decode(errors="replace")
    i = t.rfind("__DEVSHELL_EOF__")
    if i >= 0:
        t = t[:i]
    sys.stdout.write(t)
    sys.stdout.flush()
a = sys.argv[1:]
if a and a[0] == "-c":
    run(" ".join(a[1:]))
elif a:
    run(" ".join(a))
else:
    sys.stdout.write(">> SHELL SHIZUKU (bridge app, uid 2000). 'exit' keluar. cwd tidak persisten antar-perintah.\n")
    while True:
        try:
            line = input("shizuku:~" + chr(36) + " ")
        except EOFError:
            break
        if line.strip() in ("exit", "quit"):
            break
        if line.strip():
            run(line)
"""
            try { File(dir, "bridge.py").writeText(bridgePy.trim()) } catch (_: Throwable) {}
            val apiPy = """
import socket, sys, json
SOCK = chr(0) + "id.devtools.mobile.bridge"
def main():
    a = sys.argv[1:]
    if not a:
        print("pakai: devshell-api clipboard-get|clipboard-set <teks>|notification <judul> [isi]|toast <teks>|battery-status|vibrate [ms]|share <teks>|open-url <url>|wifi-info")
        return
    try:
        s = socket.socket(socket.AF_UNIX, socket.SOCK_STREAM)
        s.settimeout(30)
        s.connect(SOCK)
    except Exception as e:
        sys.stderr.write("devshell-api: bridge tidak tersambung (" + str(e) + ")\n")
        sys.exit(3)
    s.sendall(("__API__ " + json.dumps(a) + "\n").encode())
    buf = b""
    while b"__DEVSHELL_EOF__" not in buf:
        d = s.recv(65536)
        if not d:
            break
        buf += d
    s.close()
    t = buf.decode(errors="replace")
    i = t.rfind("__DEVSHELL_EOF__")
    if i >= 0:
        t = t[:i]
    sys.stdout.write(t)
main()
"""
            try { File(dir, "api.py").writeText(apiPy.trim()) } catch (_: Throwable) {}
        } catch (_: Throwable) {}
    }

    private fun extractTo(dir: File, assets: android.content.res.AssetManager) {
        dir.mkdirs()
        val scr = File(dir, "rish")
        val dex = File(dir, "rish_shizuku.dex")
        val ver = File(dir, ".devshell-ver")
        val want = BuildConfig.VERSION_CODE.toString()
        val have = try { ver.readText().trim() } catch (_: Throwable) { "" }
        // v1.63: versi sama + file ada → JANGAN salin ulang (dex yang sedang
        // dipakai app_process tak tersentuh; hemat I/O tiap sesi).
        if (scr.isFile && dex.isFile && have == want) {
            dex.setReadable(true, true)
            dex.setWritable(false, false)
            dex.setExecutable(false, false)
            return
        }
        val scrTmp = File(dir, "rish.tmp")
        val dexTmp = File(dir, "rish_shizuku.dex.tmp")
        assets.open("rish").use { i -> scrTmp.outputStream().use { o -> i.copyTo(o) } }
        assets.open("rish_shizuku.dex").use { i -> dexTmp.outputStream().use { o -> i.copyTo(o) } }
        if (!scrTmp.renameTo(scr)) { scrTmp.copyTo(scr, overwrite = true); scrTmp.delete() }
        if (!dexTmp.renameTo(dex)) { dexTmp.copyTo(dex, overwrite = true); dexTmp.delete() }
        // chmod 400 pada dex (syarat Android 14+, script rish juga cek sendiri)
        dex.setReadable(true, true)
        dex.setWritable(false, false)
        dex.setExecutable(false, false)
        try { ver.writeText(want) } catch (_: Throwable) {}
    }

    // ── 2) UserService: exec perintah level-shell + auto-grant izin ──

    private val permListener = Shizuku.OnRequestPermissionResultListener { _, grantResult ->
        val cb = pendingGrant
        pendingGrant = null
        if (grantResult == PackageManager.PERMISSION_GRANTED) {
            val act = lastActivity
            if (act != null) runGrant(act, cb ?: {}) else cb?.invoke("")
        } else {
            cb?.invoke(">> izin Shizuku ditolak user")
        }
    }

    private var lastActivity: Activity? = null

    /** tombol "GRANT VIA SHIZUKU" di tab PERIZINAN — minta izin Shizuku
     *  dulu bila perlu (pola resmi requestPermission), lalu pm grant semua
     *  izin runtime yang dideklarasikan manifest. */
    fun requestGrant(act: Activity, cb: (String) -> Unit) {
        lastActivity = act
        if (!ping()) {
            cb(act.getString(statusRes(act)))
            return
        }
        if (granted()) { runGrant(act, cb); return }
        pendingGrant = cb
        try {
            Shizuku.addRequestPermissionResultListener(permListener)
            Shizuku.requestPermission(REQ)
        } catch (t: Throwable) {
            pendingGrant = null
            cb(">> Shizuku: ${t.message}")
        }
    }

    private fun runGrant(act: Activity, cb: (String) -> Unit) {
        val cmd = grantCmd(act.packageName, android.os.Build.VERSION.SDK_INT)
        exec(act, cmd, cb)
    }

    /** payload `pm grant` — daftar izin runtime sesuai API level device.
     *  pm grant gagal utk izin yg tak berlaku di level itu → dibiarkan
     *  (loop lanjut, output menunjukkan mana yang sukses). */
    private fun grantCmd(pkg: String, sdk: Int): String {
        val l = mutableListOf(
            "android.permission.CAMERA",
            "android.permission.RECORD_AUDIO",
            "android.permission.ACCESS_FINE_LOCATION",
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.READ_CONTACTS",
            "android.permission.WRITE_CONTACTS",
            "android.permission.READ_CALENDAR",
            "android.permission.WRITE_CALENDAR",
            "android.permission.BODY_SENSORS",
            "android.permission.WRITE_EXTERNAL_STORAGE",
            "android.permission.READ_EXTERNAL_STORAGE")
        if (sdk >= 29) l.add("android.permission.ACTIVITY_RECOGNITION")
        if (sdk >= 31) {
            l.add("android.permission.BLUETOOTH_CONNECT")
            l.add("android.permission.BLUETOOTH_SCAN")
            l.add("android.permission.BLUETOOTH_ADVERTISE")
        }
        if (sdk >= 33) {
            l.add("android.permission.POST_NOTIFICATIONS")
            l.add("android.permission.READ_MEDIA_IMAGES")
            l.add("android.permission.READ_MEDIA_VIDEO")
            l.add("android.permission.READ_MEDIA_AUDIO")
        }
        return "for p in " + l.joinToString(" ") + "; do " +
            "echo \"== \$p\"; pm grant " + pkg + " \$p 2>&1; done; " +
            "echo '>> selesai — baris tanpa \"Failure\" = sukses'"
    }

    /** jalankan perintah level-shell (shell uid 2000) — dijalankan sinkron
     *  di thread pemanggil lewat execSync, hasil dikirim balik ke main. */
    fun exec(act: Activity, cmd: String, cb: (String) -> Unit) {
        if (!ping()) { cb(act.getString(statusRes(act))); return }
        Thread {
            val out = execSync(act, cmd)
            main.post { cb(out) }
        }.start()
    }

    // ── 3) jembatan socket guest → app → UserService (uid 2000) ──
    // v1.63 (audit agent, logcat device): spawn app_process DI DALAM proot
    // TIDAK PERNAH bisa — proses utama sudah memegang binder hidup,
    // Shizuku menolak mengirim binder kedua ("sendBinder is called when
    // already a living binder") → loader exit diam 0 byte. Jembatan ini
    // melewati itu: yang bicara ke Shizuku adalah proses app sendiri.
    private const val BRIDGE_NAME = "id.devtools.mobile.bridge"
    @Volatile private var bridgeOn = false
    @Volatile private var execBinder: IBinder? = null
    private val execLock = Any()

    @Volatile private var bindLatch: java.util.concurrent.CountDownLatch? = null
    private var userConn: ServiceConnection? = null

    private fun ensureUserConn(): ServiceConnection {
        userConn?.let { return it }
        val c = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName?, ib: IBinder?) {
                if (ib != null) {
                    execBinder = ib
                    try { ib.linkToDeath({ execBinder = null }, 0) } catch (_: Throwable) {}
                }
                bindLatch?.countDown()
            }
            override fun onServiceDisconnected(name: ComponentName?) {
                execBinder = null
            }
        }
        userConn = c
        return c
    }

    // v1.63 code79: Shizuku.newProcess<String[], String[], String> PRIVATE
    // di API 13.1.5 — dipanggil refleksi dari proses kita sendiri. Server
    // mengeksekusi langsung sebagai shell: tanpa bind, tanpa callback.
    private var npMethod: java.lang.reflect.Method? = null
    @Volatile private var npLastError: String? = null

    private fun newProcessMethod(): java.lang.reflect.Method? {
        npMethod?.let { return it }
        return try {
            val m = Shizuku::class.java.getDeclaredMethod("newProcess",
                Array<String>::class.java, Array<String>::class.java, String::class.java)
            m.isAccessible = true
            npMethod = m
            m
        } catch (_: Throwable) { null }
    }

    /** null = refleksi tak tersedia/gagal total → pemanggil fallback ke bind */
    private fun execViaNewProcess(cmd: String): String? {
        val m = newProcessMethod() ?: return null
        val proc = try {
            m.invoke(null, arrayOf("/system/bin/sh", "-c", cmd), null, null) as Process
        } catch (t: Throwable) { npLastError = t.message; return null }
        val outBox = arrayOfNulls<ByteArray>(1)
        val errBox = arrayOfNulls<ByteArray>(1)
        val tOut = Thread {
            outBox[0] = try { proc.inputStream.readBytes() } catch (_: Throwable) { ByteArray(0) }
        }
        val tErr = Thread {
            errBox[0] = try { proc.errorStream.readBytes() } catch (_: Throwable) { ByteArray(0) }
        }
        tOut.start(); tErr.start()
        val done = try {
            (proc as? rikka.shizuku.ShizukuRemoteProcess)
                ?.waitForTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
                ?: proc.waitFor(20, java.util.concurrent.TimeUnit.SECONDS)
        } catch (_: Throwable) { false }
        if (!done) { try { proc.destroy() } catch (_: Throwable) {} }
        tOut.join(3000); tErr.join(3000)
        val o = outBox[0]?.toString(Charsets.UTF_8) ?: ""
        val e = errBox[0]?.toString(Charsets.UTF_8) ?: ""
        val merged = o + e
        return if (!done) merged + "\nbridge(np): timeout 20 dtk" else merged
    }

    /** eksekusi sinkron level-shell dari thread bridge; binder di-cache.
     *  v1.63 code78: bind SELALU dari main thread (callback Shizuku
     *  bermasalah dari thread tanpa looper — timeout di code77), koneksi
     *  persisten di-reuse (callback telat tetap mengisi cache), binderDied
     *  membersihkan cache (rebind otomatis), transact dibatasi 20 dtk. */
    fun execSync(act: Activity, cmd: String): String {
        synchronized(execLock) {
            try {
                if (!Shizuku.pingBinder()) {
                    return "bridge: Shizuku server tidak hidup"
                }
                // code79: jalur utama newProcess (tanpa bind) — di device
                // ini callback bindUserService tidak kunjung datang
                val viaNp = execViaNewProcess(cmd)
                if (viaNp != null) return viaNp
                var b = execBinder
                if (b == null || !b.pingBinder()) {
                    val latch = java.util.concurrent.CountDownLatch(1)
                    bindLatch = latch
                    val args = Shizuku.UserServiceArgs(
                        ComponentName(act.packageName, DevShizukuService::class.java.name))
                        .daemon(false).processNameSuffix("bridge")
                        .tag("devshell_shizuku")
                        .version(BuildConfig.VERSION_CODE)
                    val conn = ensureUserConn()
                    Handler(Looper.getMainLooper()).post {
                        try { Shizuku.bindUserService(args, conn) } catch (_: Throwable) { latch.countDown() }
                    }
                    if (!latch.await(15, java.util.concurrent.TimeUnit.SECONDS)) {
                        // callback bisa datang terlambat — conn persisten akan
                        // mengisi execBinder; panggilan berikut langsung pakai
                        return "bridge: binder tidak kunjung datang (15 dtk)"
                    }
                    b = execBinder
                }
                if (b == null) return "bridge: binder Shizuku kosong — cek app Shizuku hidup + izin DevShell" +
                    (npLastError?.let { " (np: " + it + ")" } ?: "")
                val box = arrayOfNulls<String>(1)
                val done = java.util.concurrent.CountDownLatch(1)
                val binder = b
                Thread {
                    try {
                        val data = android.os.Parcel.obtain()
                        val reply = android.os.Parcel.obtain()
                        try {
                            data.writeInterfaceToken(DevShizukuService.DESCRIPTOR)
                            data.writeString(cmd)
                            binder.transact(DevShizukuService.CODE_EXEC, data, reply, 0)
                            box[0] = reply.readString() ?: ""
                        } finally { data.recycle(); reply.recycle() }
                    } catch (t: Throwable) {
                        box[0] = "bridge: " + t.message
                    } finally { done.countDown() }
                }.start()
                if (!done.await(20, java.util.concurrent.TimeUnit.SECONDS)) {
                    execBinder = null
                    return "bridge: eksekusi timeout 20 dtk (service macet?)"
                }
                return box[0] ?: ""
            } catch (t: Throwable) {
                execBinder = null
                return "bridge: " + t.message
            }
        }
    }

    /** v1.63 P0 terakhir: devshell-api — perintah Android API dari guest,
     *  dijawab proses app dengan API asli (bukan shell). Input: JSON argv. */
    fun handleApi(act: Activity, jsonArgs: String): String {
        return try {
            val arr = org.json.JSONArray(jsonArgs)
            val cmd = if (arr.length() > 0) arr.optString(0) else ""
            val rest = (1 until arr.length()).joinToString(" ") { arr.optString(it) }
            when (cmd) {
                "clipboard-get" -> {
                    val cm = act.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                        as android.content.ClipboardManager
                    val clip = cm.primaryClip
                    val text = if (clip != null && clip.itemCount > 0)
                        clip.getItemAt(0).coerceToText(act) else null
                    if (text.isNullOrEmpty()) "(clipboard kosong)" else text.toString()
                }
                "clipboard-set" -> {
                    if (rest.isEmpty()) "ERROR: teks kosong"
                    else {
                        val cm = act.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                            as android.content.ClipboardManager
                        cm.setPrimaryClip(android.content.ClipData.newPlainText("DevShell", rest))
                        "OK: clipboard diset (" + rest.length + " karakter)"
                    }
                }
                "notification" -> {
                    val parts = rest.split(" ", limit = 2)
                    val title = if (rest.isEmpty()) "DevShell" else parts[0]
                    val body = if (parts.size > 1) parts[1] else ""
                    notifyApi(act, title, body)
                    "OK: notifikasi dikirim"
                }
                "toast" -> {
                    if (rest.isEmpty()) "ERROR: teks kosong"
                    else {
                        val latch = java.util.concurrent.CountDownLatch(1)
                        main.post {
                            try {
                                android.widget.Toast.makeText(act, rest, android.widget.Toast.LENGTH_LONG).show()
                            } catch (_: Throwable) {}
                            latch.countDown()
                        }
                        latch.await(3, java.util.concurrent.TimeUnit.SECONDS)
                        "OK: toast ditampilkan"
                    }
                }
                "battery-status" -> batteryStatus(act)
                "vibrate" -> {
                    val ms = (rest.trim().toLongOrNull() ?: 300L).coerceIn(1L, 5000L)
                    // code82: device nyata mengembalikan SystemVibrator
                    // untuk VIBRATOR_SERVICE bahkan di SDK31+ — cast buta
                    // ke VibratorManager meledak. Terima dua-duanya.
                    val vibSvc = act.getSystemService(android.content.Context.VIBRATOR_SERVICE)
                    val vib: android.os.Vibrator? =
                        if (android.os.Build.VERSION.SDK_INT >= 31) {
                            when (vibSvc) {
                                is android.os.VibratorManager -> vibSvc.defaultVibrator
                                is android.os.Vibrator -> vibSvc
                                else -> null
                            }
                        } else {
                            @Suppress("DEPRECATION") vibSvc as? android.os.Vibrator
                        }
                    if (vib == null) "ERROR: vibrator tidak tersedia"
                    else {
                        vib.vibrate(android.os.VibrationEffect.createOneShot(
                            ms, android.os.VibrationEffect.DEFAULT_AMPLITUDE))
                        "OK: vibrate " + ms + "ms"
                    }
                }
                "share" -> {
                    if (rest.isEmpty()) "ERROR: teks kosong"
                    else {
                        val send = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(android.content.Intent.EXTRA_TEXT, rest)
                        }
                        val chooser = android.content.Intent.createChooser(send, "Bagikan via…").apply {
                            addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        act.startActivity(chooser)
                        "OK: dialog share dibuka"
                    }
                }
                "open-url" -> {
                    if (rest.isEmpty()) "ERROR: url kosong"
                    else {
                        var url = rest.trim()
                        if (!url.contains("://")) url = "https://" + url
                        val view = android.content.Intent(
                            android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url)).apply {
                            addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        try { act.startActivity(view); "OK: membuka " + url }
                        catch (t: Throwable) { "ERROR: tidak ada app untuk membuka: " + t.message }
                    }
                }
                "wifi-info" -> wifiInfo(act)
                else -> "pakai: devshell-api clipboard-get|clipboard-set <teks>|notification <judul> [isi]|toast <teks>|battery-status|vibrate [ms]|share <teks>|open-url <url>|wifi-info"
            }
        } catch (t: Throwable) {
            "devshell-api error: " + t.message
        }
    }

    private fun notifyApi(act: Activity, title: String, body: String) {
        val nm = act.getSystemService(android.content.Context.NOTIFICATION_SERVICE)
            as android.app.NotificationManager
        val chan = "devshell_api"
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(android.app.NotificationChannel(
                chan, "DevShell API", android.app.NotificationManager.IMPORTANCE_DEFAULT))
        }
        val n = androidx.core.app.NotificationCompat.Builder(act, chan)
            .setSmallIcon(R.drawable.kali_dragon_sil)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(androidx.core.app.NotificationCompat.BigTextStyle().bigText(body))
            .setAutoCancel(true)
            .build()
        nm.notify(777, n)
    }

    private fun batteryStatus(act: Activity): String {
        return try {
            val bm = act.getSystemService(android.content.Context.BATTERY_SERVICE)
                as android.os.BatteryManager
            val intent = act.registerReceiver(null,
                android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED))
            val s = intent?.getIntExtra(android.os.BatteryManager.EXTRA_STATUS, -1) ?: -1
            val st = when (s) {
                android.os.BatteryManager.BATTERY_STATUS_CHARGING -> "charging (mengisi)"
                android.os.BatteryManager.BATTERY_STATUS_DISCHARGING -> "discharging (menguras)"
                android.os.BatteryManager.BATTERY_STATUS_NOT_CHARGING -> "not charging"
                android.os.BatteryManager.BATTERY_STATUS_FULL -> "full (penuh)"
                else -> "unknown"
            }
            val cap = bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY)
            val plugged = intent?.getIntExtra(android.os.BatteryManager.EXTRA_PLUGGED, 0) ?: 0
            "level: " + cap + "%\nstatus: " + st + "\nplugged: " + plugged
        } catch (t: Throwable) { "battery error: " + t.message }
    }

    private fun wifiInfo(act: Activity): String {
        return try {
            @Suppress("DEPRECATION")
            val wm = act.getSystemService(android.content.Context.WIFI_SERVICE)
                as android.net.wifi.WifiManager
            @Suppress("DEPRECATION")
            val info = wm.connectionInfo
            if (info == null) "wifi: tidak terhubung"
            else {
                val ip = info.ipAddress
                val ipStr = if (ip == 0) "-" else
                    ((ip and 0xff).toString() + "." + ((ip shr 8) and 0xff) + "." +
                        ((ip shr 16) and 0xff) + "." + ((ip shr 24) and 0xff))
                "ssid: " + info.ssid + "\nip: " + ipStr + "\nlink: " + info.linkSpeed +
                    " Mbps freq: " + info.frequency + " MHz\nrssi: " + info.rssi + " dBm" +
                    (if (info.ssid == "<unknown ssid>")
                        "\ncatatan: SSID tersembunyi tanpa izin lokasi" else "")
            }
        } catch (t: Throwable) { "wifi error: " + t.message }
    }

    /** server socket lokal di filesDir — guest menjangkau via bind
     *  /devshell-host. Protokol: 1 baris perintah → output + penanda EOF. */
    fun startBridge(act: Activity) {
        if (bridgeOn || !enabled(act)) return
        bridgeOn = true
        Thread {
            try {
                // ctor publik LocalServerSocket(String) = namespace ABSTRAK;
                // guest proot satu network-namespace → tersambung via @nama
                // (terdaftar di /proc/net/unix — dipakai shim & doctor).
                val server = android.net.LocalServerSocket(BRIDGE_NAME)
                while (true) {
                    val client = try { server.accept() } catch (_: Throwable) { break }
                    Thread {
                        try {
                            try { client.setSoTimeout(60_000) } catch (_: Throwable) {}
                            val inp = client.inputStream.bufferedReader()
                            val outw = client.outputStream.bufferedWriter()
                            while (true) {
                                val line = inp.readLine() ?: break
                                if (line.isEmpty()) continue
                                val res = if (line.startsWith("__API__ ")) {
                                    try { handleApi(act, line.removePrefix("__API__ ")) }
                                    catch (t: Throwable) { "devshell-api error: " + t.message }
                                } else execSync(act, line)
                                outw.write(res)
                                if (!res.endsWith("\n")) outw.write("\n")
                                outw.write("__DEVSHELL_EOF__\n")
                                outw.flush()
                            }
                        } catch (_: Throwable) {
                        } finally {
                            try { client.close() } catch (_: Throwable) {}
                        }
                    }.start()
                }
            } catch (t: Throwable) {
                bridgeOn = false
            }
        }.start()
    }
}
