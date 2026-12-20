package id.kalinative.app

import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.attribute.PosixFilePermission
import java.util.concurrent.atomic.AtomicBoolean
import org.apache.commons.compress.archivers.tar.TarArchiveEntry
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.xz.XZCompressorInputStream
import org.apache.commons.compress.utils.IOUtils
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

/** Status rootfs yang bisa dibaca UI (polling via RootfsState). */
object RootfsState {
    @Volatile var phase: String = "idle"        // idle|extracting|finishing|done|error
    @Volatile var extCount: Int = 0
    @Volatile var extTotal: Int = 0
    @Volatile var phaseDetail: String = ""
    @Volatile var error: String? = null

    /** session terminal dipelihara lintas activity/service (ala Termux) */
    @Volatile var heldSession: com.termux.terminal.TerminalSession? = null

    /** mode plugin yang melahirkan heldSession ("opencode" dst.) — dipakai
        agar Run plugin yang sama TIDAK melahirkan sesi kedua (2×±0,5 GB =
        RAM habis → Android menutup app). null/"bash" = sesi bash biasa. */
    @Volatile var heldSessionTag: String? = null

    /** register SEMUA sesi hidup — sumber kebenaran untuk drawer & notifikasi */
    val liveSessions = java.util.concurrent.CopyOnWriteArrayList<com.termux.terminal.TerminalSession>()

    /** nama kustom sesi (tekan-lama di drawer untuk mengganti) */
    val sessionNames = HashMap<com.termux.terminal.TerminalSession, String>()

    /** gerbang tingkat-app: false = user menonaktifkan lewat Pengaturan → app MENOLAK
        memakai fitur (meski izin sistem terkirim). */
    @Volatile var gateStorage = true

    /** tanda tema/font baru diubah dari ThemeActivity — TerminalActivity apply saat resume */
    @Volatile var themeDirty = false
    @Volatile var fontDirty = false

    /** memori log ring untuk UI + file */
    private val logLines = ArrayDeque<String>()
    @Volatile var internalLogFile: java.io.File? = null
    @Volatile var downloadLogFile: java.io.File? = null

    @Synchronized fun log(msg: String) {
        val line = "${java.text.SimpleDateFormat("MM-dd HH:mm:ss", java.util.Locale.US).format(java.util.Date())}  $msg"
        synchronized(logLines) {
            logLines.addLast(line)
            while (logLines.size > 200) logLines.removeFirst()
        }
        try { internalLogFile?.appendText(line + "\n") } catch (_: Throwable) {}
        if (gateStorage) try { downloadLogFile?.appendText(line + "\n") } catch (_: Throwable) {}
    }

    @Synchronized fun logTail(n: Int): List<String> =
        synchronized(logLines) { logLines.takeLast(n) }
}

/** code96: permintaan restore rootfs dari guest (devshell-restore).
 *  File request di Download/devshell-backup/restore.request berisi path
 *  arsip (atau nama file di folder yang sama). */
object RestoreRequest {
    fun file(): File {
        val dl = try {
            android.os.Environment.getExternalStoragePublicDirectory(
                android.os.Environment.DIRECTORY_DOWNLOADS)
        } catch (_: Throwable) { null }
        return File(dl ?: File("/sdcard/Download"), "devshell-backup/restore.request")
    }

    fun archive(req: File): File? {
        return try {
            val name = req.readText().lines().map { it.trim() }
                .firstOrNull { it.isNotEmpty() }?.removeSuffix("\\n") ?: return null
            val direct = File(name)
            if (direct.isFile) direct
            else {
                val alt = File(req.parentFile, File(name).name)
                if (alt.isFile) alt else null
            }
        } catch (_: Throwable) { null }
    }

    fun pending(): Boolean = try {
        val r = file()
        r.isFile && archive(r) != null
    } catch (_: Throwable) { false }
}

/**
 * Service ekstraksi rootfs Kali mini (terminal-only) dari assets APK:
 *   asset -> prefix-detect -> extract (flatten) -> libs -> verifikasi -> marker.
 * TANPA internet, TANPA download — persis alur bootstrap Termux.
 * Single-flight: start kedua saat berjalan diabaikan.
 */
class RootfsService : Service() {

    private val channelId = "devtools"
    private val notifId = 42
    private val running = AtomicBoolean(false)

    override fun onCreate() {
        super.onCreate()
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(
                NotificationChannel(channelId, "DevShell install", NotificationManager.IMPORTANCE_LOW)
            )
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!running.compareAndSet(false, true)) {
            return START_NOT_STICKY
        }
        startForegroundCompat()
        Thread(Runnable {
            try {
                runPipeline()
            } finally {
                running.set(false)
            }
        }).start()
        return START_NOT_STICKY
    }

    override fun onBind(p0: Intent?): IBinder? = null

    private fun startForegroundCompat() {
        val notif: Notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("DevShell")
            .setContentText("menyiapkan Kali terminal…")
            .setSmallIcon(R.drawable.kali_dragon_sil)
            .build()
        if (Build.VERSION.SDK_INT >= 26) startForeground(notifId, notif)
        else @Suppress("DEPRECATION") startForeground(notifId, notif)
    }

    private fun notifyProgress() {
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val b = NotificationCompat.Builder(this, channelId)
            .setContentTitle("DevShell")
            .setContentText(RootfsState.phaseDetail)
            .setSmallIcon(R.drawable.kali_dragon_sil)
            .setOngoing(true)
            .setProgress(0, 0, true)
        nm.notify(notifId, b.build())
    }

    private fun runPipeline() {
        try {
            // code96: permintaan restore dari guest mengalahkan skip di bawah
            val restoreReq = RestoreRequest.file()
            val restoreArchive = if (restoreReq.isFile) RestoreRequest.archive(restoreReq) else null
            val restoreMode = restoreArchive != null
            if (restoreReq.isFile && !restoreMode) {
                RootfsState.log("restore.request ada tapi arsip tak ditemukan — diabaikan+dihapus")
                try { restoreReq.delete() } catch (_: Throwable) {}
            }
            if (restoreMode) RootfsState.log("RESTORE rootfs dari: " + restoreArchive!!.absolutePath)
            // K-2 (audit): kalau rootfs sudah valid — JANGAN PERNAH ekstrak ulang.
            // Ekstraksi menghapus folder rootfs; di sinilah data user bisa hilang.
            // (restoreMode = pengecualian: user memang meminta ganti rootfs.)
            if (!restoreMode && KaliPaths.rootfsMarker.exists() &&
                (File(KaliPaths.rootfsDir, "usr/bin/bash").exists() ||
                 File(KaliPaths.rootfsDir, "bin/bash").exists())) {
                RootfsState.log("pipeline skip — rootfs sudah valid")
                RootfsState.run { phase = "done"; phaseDetail = "Kali terminal siap" }
                return
            }
            RootfsState.run { phase = "extracting"; error = null; extCount = 0 }
            // log ke 2 lokasi: app dir (internal) + Download (terbaca host)
            try {
                val ext = getExternalFilesDir(null)
                if (ext != null) {
                    val lf = File(ext, "install.log")
                    if (lf.exists() && lf.length() > 256 * 1024) lf.delete()
                    RootfsState.internalLogFile = lf
                }
            } catch (_: Throwable) {}
            try {
                val dl = android.os.Environment.getExternalStoragePublicDirectory(
                    android.os.Environment.DIRECTORY_DOWNLOADS)
                if (dl != null) {
                    val lf2 = File(dl, "DevShell-install.log")
                    if (lf2.exists() && lf2.length() > 512 * 1024) lf2.delete()
                    RootfsState.downloadLogFile = lf2
                }
            } catch (_: Throwable) {}
            RootfsState.log("=== install run start ===")
            RootfsState.log("sdk=" + Build.VERSION.SDK_INT + " freeSpace=" +
                (android.os.StatFs(filesDir.absolutePath).availableBytes / 1_048_576) + "MB")

            val prefix = if (restoreMode) "" else detectPrefix { openAsset() }
            RootfsState.log("detectPrefix -> '" + prefix + "'")

            RootfsState.phase = "extracting"
            RootfsState.phaseDetail = "mengekstrak Kali terminal…"
            notifyProgress()
            val stat0 = android.os.StatFs(filesDir.absolutePath).availableBytes
            extractRootfs(if (restoreMode) ({ restoreArchive!!.inputStream() }) else ({ openAsset() }),
                KaliPaths.rootfsDir, prefix, restoreArchive)
            val stat1 = android.os.StatFs(filesDir.absolutePath).availableBytes
            RootfsState.log("free space: sebelum=" + (stat0/1_048_576) + "MB sesudah=" + (stat1/1_048_576) + "MB")

            RootfsState.phase = "finishing"
            RootfsState.phaseDetail = "verifikasi & pembersihan…"
            notifyProgress()
            postProcess()

            KaliPaths.rootfsMarker.writeText(KaliPaths.ROOTFS_ID + "\n")
            RootfsState.log("MARKER ditulis — install sukses")
            if (restoreMode) {
                try { restoreReq.delete() } catch (_: Throwable) {}
                RootfsState.log("restore selesai — restore.request dihapus")
            }
            RootfsState.phase = "done"
            RootfsState.phaseDetail = "Kali terminal siap"
            notifyProgress()
        } catch (e: Throwable) {
            RootfsState.phase = "error"
            RootfsState.error = e.javaClass.simpleName + ": " + e.message
            RootfsState.phaseDetail = RootfsState.error ?: "?"
            RootfsState.log("FATAL " + RootfsState.error)
            val sw = java.io.StringWriter()
            e.printStackTrace(java.io.PrintWriter(sw))
            RootfsState.log(sw.toString().take(4000))
            notifyProgress()
        } finally {
            // K-2 (audit): pipeline selesai/salah — service harus berhenti.
            // Tadinya foreground notification tak pernah hilang (boros baterai).
            try {
                androidx.core.app.ServiceCompat.stopForeground(
                    this, androidx.core.app.ServiceCompat.STOP_FOREGROUND_REMOVE)
            } catch (_: Throwable) {}
            stopSelf()
        }
    }

    private fun openAsset(): InputStream = assets.open(KaliPaths.ROOTFS_ASSET)

    /**
     * Deteksi top-level prefix pada tar (rootfs ini dibungkus folder "kali-arm64/"),
     * dengan data sampel 600 entri pertama.
     */
    private fun detectPrefix(opener: () -> InputStream): String {
        val counts = HashMap<String, Int>()
        var scanned = 0
        TarArchiveInputStream(XZCompressorInputStream(opener().buffered(1 shl 16))).use { tar ->
            while (scanned < 600) {
                val entry = tar.nextTarEntry ?: break
                val name = entry.name.trimStart('.').trimStart('/')
                if (name.isEmpty()) continue
                val top = name.split('/')[0]
                counts[top] = (counts[top] ?: 0) + 1
                scanned++
            }
        }
        if (counts.isEmpty()) return ""
        if (counts.size <= 1) return counts.keys.first()
        return ""
    }

    private fun extractRootfs(opener: () -> InputStream, destDir: File, prefix: String, rustArchive: File? = null) {
        // v1.63 Stability Core: ekstrak ke STAGING dulu, verifikasi bash,
        // BARU tukar atomik (rename). Mati proses/listrik di tengah TIDAK
        // lagi menghancurkan rootfs lama (penyebab install macet + data
        // hilang permanen di versi sebelumnya).
        val parent = destDir.parentFile ?: throw RuntimeException("rootfs parent null")
        parent.mkdirs()
        // pulihkan rootfs lama bila swap sesi sebelumnya mati di tengah
        val orphan = File(parent, destDir.name + ".old")
        if (!destDir.exists() && orphan.exists() &&
            (File(orphan, "usr/bin/bash").exists() || File(orphan, "bin/bash").exists())) {
            if (orphan.renameTo(destDir)) RootfsState.log("rootfs lama dipulihkan dari backup .old")
        }
        val staging = File(parent, destDir.name + ".staging")
        if (staging.exists()) staging.deleteRecursively()
        staging.mkdirs()
        val workDir = staging

        var count = 0
        var skipped = 0
        // v1.63 hybrid (code87): ekstraktor Rust (liblzma native) dicoba
        // dulu ke staging yang sama — Kotlin tetap pemilik staging,
        // verifikasi bash, dan swap atomik. Gagal apa pun -> jalur Java.
        var rustCount = -1L
        try {
            if (DevShellNative.available && (rustArchive?.name?.endsWith(".xz") ?: true)) {
                // restore: arsip user dipakai langsung; install biasa: asset ke cache
                val rustSrc = rustArchive ?: File(cacheDir, "rootfs-extract.tar.xz").also { cf ->
                    assets.open(KaliPaths.ROOTFS_ASSET).use { inp ->
                        cf.outputStream().use { out -> inp.copyTo(out) }
                    }
                }
                RootfsState.phaseDetail = "ekstrak Rust (native)…"
                notifyProgress()
                rustCount = DevShellNative.extractTarXz(
                    rustSrc.absolutePath, workDir.absolutePath, prefix)
                if (rustArchive == null) try { rustSrc.delete() } catch (_: Throwable) {}
                RootfsState.log("rust extract: count=" + rustCount)
            }
        } catch (t: Throwable) {
            RootfsState.log("rust extract error, fallback Java: " + t.message)
            rustCount = -1
        }
        if (rustCount > 0) {
            count = rustCount.toInt()
        } else {
            // bersihkan sisa percobaan Rust agar jalur Java mulai bersih
            try { staging.listFiles()?.forEach { it.deleteRecursively() } } catch (_: Throwable) {}
        // code99: deteksi format dari magic bytes (xz = FD 37 7A 58 5A,
        // gzip = 1F 8B) — arsip backup kini .tar.gz, asset bawaan .tar.xz
        val peek = java.io.PushbackInputStream(opener().buffered(1 shl 16), 2)
        val pb0 = peek.read(); val pb1 = peek.read()
        if (pb1 >= 0) peek.unread(pb1)
        if (pb0 >= 0) peek.unread(pb0)
        val compIn: java.io.InputStream = if (pb0 == 0x1f && pb1 == 0x8b)
            org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream(peek)
        else XZCompressorInputStream(peek)
        TarArchiveInputStream(compIn).use { tar ->
            while (true) {
                val entry = tar.nextTarEntry ?: break
                var name = entry.name.trimStart('.').trimStart('/')
                if (name.isEmpty()) continue
                if (prefix.isNotEmpty()) {
                    if (!name.startsWith("$prefix/")) {
                        skipped++
                        continue
                    }
                    name = name.substring(prefix.length + 1)
                    if (name.isEmpty() || name.endsWith("/")) continue
                }
                if (name.startsWith("/")) continue
                val out = File(workDir, name)

                if (out.parentFile != null) out.parentFile.mkdirs()

                when {
                    entry.isLink() -> {
                        // KRITIS: linkName hardlink ikut membawa prefix tar ("kali-arm64/…")
                        // — dulu tidak di-strip → Os.link ENOENT → /usr/bin/perl (hardlink
                        // ke perl5.x) tidak pernah terbuat → SEMUA script perl (#/usr/bin/perl:
                        // dpkg-preconfigure, debconf frontend) gagal "not found" saat apt.
                        var src = entry.linkName.trimStart('.').trimStart('/')
                        if (prefix.isNotEmpty() && src.startsWith("$prefix/"))
                            src = src.substring(prefix.length + 1)
                        try {
                            android.system.Os.link(File(workDir, src).absolutePath, out.absolutePath)
                        } catch (e: Throwable) {
                            // fallback: salin isi file aslinya (hardlink = isi sama)
                            try {
                                val f = File(workDir, src)
                                if (f.isFile) {
                                    if (out.exists()) out.delete()
                                    f.copyTo(out, overwrite = true)
                                    applyMode(out, entry.mode)
                                } else skipped++
                            } catch (_: Throwable) { skipped++ }
                            RootfsState.log("hardlink fallback: $name ($e)")
                        }
                    }
                    entry.isSymbolicLink() -> {
                        try {
                            if (out.exists()) out.delete()
                            android.system.Os.symlink(entry.linkName, out.absolutePath)
                        } catch (_: Throwable) {}
                    }
                    entry.isCharacterDevice() || entry.isBlockDevice() || entry.isFIFO() -> {
                        // skip device/pipes
                    }
                    entry.isDirectory() -> out.mkdirs()
                    else -> {
                        try {
                            if (out.exists()) out.delete()
                            FileOutputStream(out).use { IOUtils.copy(tar, it) }
                            applyMode(out, entry.mode)
                        } catch (_: Throwable) {
                            skipped++
                        }
                        count++
                    }
                }
                if (count % 2048 == 0) {
                    RootfsState.extCount = count
                    RootfsState.phaseDetail = "ekstrak $count file…"
                    notifyProgress()
                }
            }
        }
        } // akhir else (jalur ekstraksi Java)
        // verifikasi staging SEBELUM menyentuh rootfs aktif
        val stagedBash = File(workDir, "usr/bin/bash").exists() ||
            File(workDir, "bin/bash").exists()
        if (!stagedBash || count == 0) {
            throw RuntimeException("ekstrak staging tidak valid (bash=" + stagedBash +
                ", file=" + count + ") — rootfs lama dipertahankan")
        }
        val backup = File(parent, destDir.name + ".old")
        if (backup.exists()) backup.deleteRecursively()
        var movedOld = false
        if (destDir.exists()) {
            movedOld = destDir.renameTo(backup)
            if (!movedOld) throw RuntimeException("gagal memindahkan rootfs lama ke backup")
        }
        val installed = workDir.renameTo(destDir)
        if (!installed) {
            // rollback: kembalikan rootfs lama utuh
            if (movedOld) backup.renameTo(destDir)
            throw RuntimeException("gagal memasang rootfs baru")
        }
        try { if (backup.exists()) backup.deleteRecursively() } catch (_: Throwable) {}
        RootfsState.log("rootfs swap OK: $count file (skip $skipped)")
        RootfsState.extCount = count
        RootfsState.phaseDetail = "ekstrak selesai: $count file (skip $skipped)"
    }

    private fun postProcess() {
        val rootfs = KaliPaths.rootfsDir
        val hasBash = File(rootfs, "usr/bin/bash").exists() || File(rootfs, "bin/bash").exists()
        if (!hasBash) {
            val top = rootfs.listFiles()?.joinToString(", ", limit = 6) { it.name } ?: "(rootfs kosong!)"
            throw RuntimeException("rootfs tidak lengkap; isi: $top")
        }
        // v1.63 hybrid: sidik jari integritas bash via Rust (log diagnostik)
        try {
            val bashF = if (File(rootfs, "usr/bin/bash").exists())
                File(rootfs, "usr/bin/bash") else File(rootfs, "bin/bash")
            DevShellNative.sha256Hex(bashF.absolutePath)?.let {
                RootfsState.log("rust sha256 bash=" + it.take(16) + "…")
            }
        } catch (_: Throwable) {}

        File(rootfs, "root").mkdirs()
        File(rootfs, "tmp").mkdirs()
        File(rootfs, "etc/apt/preferences.d").mkdirs()
        File(rootfs, "etc/apt/sources.list.d").mkdirs()
        File(rootfs, "etc/apt/apt.conf.d").mkdirs()
        File(rootfs, "etc/apt/trusted.gpg.d").mkdirs()
        File(rootfs, "var/lib/apt/lists/partial").mkdirs()
        File(rootfs, "var/log/apt").mkdirs()
        File(rootfs, "run/lock").mkdirs()

        // apt anti-stall: conffile konflik otomatis pakai versi lama (tidak berhenti
        // menunggu jawaban di tengah upgrade) + retry unduhan jaringan tak stabil
        File(rootfs, "etc/apt/apt.conf.d/99devshell").writeText(
            "Dpkg::Options {\"--force-confold\";\"--force-confdef\";};\n" +
            "Acquire::Retries \"3\";\n"
        )

        val etc = File(rootfs, "etc")
        if (etc.isDirectory) {
            val resolv = File(etc, "resolv.conf")
            try { if (resolv.exists()) resolv.delete() } catch (_: Throwable) {}
            resolv.writeText(
                "nameserver 8.8.8.8\nnameserver 1.1.1.1\noptions timeout:3 attempts:3\n"
            )
            val hosts = File(etc, "hosts")
            try { if (!hosts.exists()) hosts.writeText("127.0.0.1\tlocalhost\n::1\tlocalhost\n") } catch (_: Throwable) {}
            // hostname terminal = kali (cosmetik prompt; env HOSTNAME di-set TerminalActivity)
            try { File(etc, "hostname").writeText("kali\n") } catch (_: Throwable) {}
        }

        // libs proot dari assets (proot butuh talloc; shmem utk IPC)
        KaliPaths.libDir.mkdirs()
        for (a in listOf("libtalloc.so.2", "libandroid-shmem.so", "noSelinux.so")) {
            try {
                val dst = File(KaliPaths.libDir, a)
                if (!dst.exists() || dst.length() == 0L) {
                    assets.open("kalinative/" + a).use { inp ->
                        dst.outputStream().use { inp.copyTo(it) }
                    }
                    dst.setExecutable(true, false)
                }
            } catch (e: Throwable) {
                RootfsState.log("salin lib $a gagal: " + e.message)
            }
        }
        KaliPaths.prootTmpDir.mkdirs()
    }

    private fun applyMode(f: File, mode: Int) {
        val perms = java.util.HashSet<PosixFilePermission>()

        fun add(cls: Int, base: PosixFilePermission, w: PosixFilePermission, x: PosixFilePermission) {
            if ((cls and 4) == 4) perms.add(base)
            if ((cls and 2) == 2) perms.add(w)
            if ((cls and 1) == 1) perms.add(x)
        }
        add((mode shr 6) and 7, PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE)
        add((mode shr 3) and 7, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE)
        add(mode and 7, PosixFilePermission.OTHERS_READ, PosixFilePermission.OTHERS_WRITE, PosixFilePermission.OTHERS_EXECUTE)

        try {
            Files.setPosixFilePermissions(Paths.get(f.absolutePath), perms)
        } catch (_: Throwable) {
        }
    }
}
