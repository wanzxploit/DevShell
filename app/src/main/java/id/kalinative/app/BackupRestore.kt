package id.kalinative.app

import android.app.Activity
import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract
import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

/** v1.63 code97/98: backup & restore rootfs dari UI Pengaturan.
 *  Backup berjalan app-side: satu proses proot sekali-tembak men-tar
 *  seluruh rootfs (plugin terpasang ikut). Lokasi simpan bisa dipilih:
 *  Download internal, direktori app di microSD, Download bersama microSD,
 *  atau folder khusus via SAF (stream langsung, tanpa path file sistem).
 *  Restore memakai jalur code96: restore.request -> pipeline startup. */
object BackupRestore {

    @Volatile var state: String = "idle"   // idle|running|done|error
    @Volatile var detail: String = ""
    @Volatile var outName: String = ""
    @Volatile var outSize: String = ""
    // code100: progres asli untuk dialog (pct -1 = tahap awal/indeterminate)
    @Volatile var progressPct: Int = -1
    @Volatile var doneBytes: Long = 0
    @Volatile var totalBytes: Long = 0

    fun downloadDir(act: Activity): File {
        val dl = try {
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        } catch (_: Throwable) { null }
        return File(dl ?: File(act.filesDir, "backup"), "devshell-backup")
    }

    fun backupDir(act: Activity): File = downloadDir(act).apply { mkdirs() }

    /** direktori backup di penyimpanan app eksternal (tiap volume, mis. microSD) */
    fun externalAppDirs(act: Activity): List<File> {
        val out = mutableListOf<File>()
        try {
            act.getExternalFilesDirs(null).forEach {
                if (it != null) out.add(File(it, "devshell-backup"))
            }
        } catch (_: Throwable) {}
        return out.distinctBy { it.absolutePath }
    }

    /** Download bersama di kartu SD lain: /storage/<volume>/Download/devshell-backup */
    fun sharedSdDirs(act: Activity): List<File> {
        val out = mutableListOf<File>()
        try {
            File("/storage").listFiles()?.forEach { v ->
                if (v.isDirectory && v.name.contains("-"))
                    out.add(File(v, "Download/devshell-backup"))
            }
        } catch (_: Throwable) {}
        return out
    }

    /** semua lokasi yang dipindai pemilih restore (unik per path) */
    fun allDirs(act: Activity): List<File> =
        (listOf(downloadDir(act)) + externalAppDirs(act) + sharedSdDirs(act))
            .distinctBy { it.absolutePath }

    fun listBackups(act: Activity): List<File> {
        val seen = mutableSetOf<String>()
        val res = mutableListOf<File>()
        for (d in allDirs(act)) {
            d.listFiles { f -> f.name.endsWith(".tar.xz") || f.name.endsWith(".tar.gz") }?.forEach {
                if (seen.add(it.absolutePath)) res.add(it)
            }
        }
        return res.sortedByDescending { it.lastModified() }
    }

    fun scheduleRestore(act: Activity, archive: File) {
        backupDir(act)
        RestoreRequest.file().parentFile?.mkdirs()
        RestoreRequest.file().writeText(archive.absolutePath + "\n")
    }

    fun startBackup(act: Activity) = startBackupTo(act, backupDir(act))

    fun startBackupTo(act: Activity, destDir: File) {
        if (state == "running") return
        state = "running"; detail = ""; outName = ""; outSize = ""
        progressPct = -1; doneBytes = 0; totalBytes = 0
        Thread { runBackup(act, destDir, null) }.start()
    }

    fun startBackupSaf(act: Activity, treeUri: Uri) {
        if (state == "running") return
        state = "running"; detail = ""; outName = ""; outSize = ""
        progressPct = -1; doneBytes = 0; totalBytes = 0
        Thread { runBackup(act, null, treeUri) }.start()
    }

    private fun runBackup(act: Activity, destDir: File?, safTree: Uri?) {
        try {
            KaliPaths.init(act.filesDir, act.cacheDir, act.applicationInfo.nativeLibraryDir)
            val ts = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US)
                .format(java.util.Date())
            // rootfs-mini TIDAK punya binary xz (gzip selalu ada) — format .tar.gz
            val name = "devshell-rootfs-$ts.tar.gz"
            detail = "Menghitung ukuran rootfs…"
            totalBytes = try { estimateTotal(KaliPaths.rootfsDir) } catch (_: Throwable) { 0L }
            // code101: gagal DI AWAL bila ruang tujuan jelas tidak cukup,
            // bukan mati di tengah dengan exit 2 misterius
            if (safTree == null) {
                val dest = destDir ?: backupDir(act)
                val free = try {
                    android.os.StatFs(dest.absolutePath).availableBytes
                } catch (_: Throwable) { Long.MAX_VALUE }
                val need = totalBytes * 8 / 10
                if (totalBytes > 0 && need > free) {
                    state = "error"
                    detail = "ruang tidak cukup di tujuan: butuh ~" +
                        android.text.format.Formatter.formatShortFileSize(act, need) +
                        ", bebas " + android.text.format.Formatter.formatShortFileSize(act, free)
                    return
                }
            }
            detail = "Mengarsipkan rootfs…"

            var docUri: Uri? = null
            var outStream: java.io.OutputStream? = null
            val outGuest: String
            val cmd = mutableListOf(
                KaliPaths.prootPath, "--link2symlink", "--kill-on-exit", "-0",
                "--rootfs=" + KaliPaths.rootfsDir.absolutePath, "--cwd=/",
                "--bind=/dev", "--bind=/proc", "--bind=/sdcard",
                "--bind=" + KaliPaths.shmDir.apply { mkdirs() }.absolutePath + ":/dev/shm")
            if (safTree != null) {
                val resolver = act.contentResolver
                val treeDoc = DocumentsContract.buildDocumentUriUsingTree(
                    safTree, DocumentsContract.getTreeDocumentId(safTree))
                docUri = DocumentsContract.createDocument(
                    resolver, treeDoc, "application/octet-stream", name)
                    ?: throw IllegalStateException("gagal membuat file di folder tujuan")
                outStream = resolver.openOutputStream(docUri!!)
                    ?: throw IllegalStateException("gagal membuka stream folder tujuan")
                outGuest = "-"
            } else {
                val d = destDir ?: backupDir(act)
                d.mkdirs()
                cmd.add("--bind=" + d.absolutePath + ":/backup-out")
                outGuest = "/backup-out/$name"
            }
            cmd.addAll(listOf("/bin/bash", "-c", innerCmd(outGuest)))

            val pb = ProcessBuilder(cmd)
            pb.directory(act.filesDir)
            pb.environment().apply {
                put("LD_LIBRARY_PATH", KaliPaths.libDir.absolutePath)
                put("PROOT_LOADER", KaliPaths.prootLoaderPath)
                put("PROOT_TMP_DIR", KaliPaths.prootTmpDir.absolutePath)
                put("HOME", "/root")
                put("TERM", "dumb")
                put("USER", "root")
                put("PATH", "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin")
                put("PROOT_NO_SECCOMP", "1")
                put("MALLOC_ARENA_MAX", "2")
            }
            if (safTree != null) {
                // stdout = stream tar biner; stderr dipisah ke file log
                pb.redirectError(File(act.cacheDir, "backup-err.log"))
            } else {
                pb.redirectErrorStream(true)
                pb.redirectOutput(File(act.cacheDir, "backup.log"))
            }
            val safBytes = java.util.concurrent.atomic.AtomicLong(0)
            val pollStop = java.util.concurrent.atomic.AtomicBoolean(false)
            val writtenFile = if (safTree != null) null else File(destDir ?: backupDir(act), name)
            val poller = Thread {
                while (!pollStop.get()) {
                    val w = if (safTree != null) safBytes.get() else (writtenFile?.length() ?: 0L)
                    doneBytes = w
                    progressPct = if (totalBytes > 0)
                        ((w * 100 / totalBytes).toInt().coerceIn(0, 99)) else -1
                    try { Thread.sleep(500) } catch (_: Throwable) {}
                }
            }.apply { start() }
            val p = pb.start()
            var copyThread: Thread? = null
            if (outStream != null) {
                val os2 = outStream
                val inp = p.inputStream
                copyThread = Thread {
                    try {
                        val buf = ByteArray(128 * 1024)
                        while (true) {
                            val n = inp.read(buf)
                            if (n < 0) break
                            os2.write(buf, 0, n)
                            safBytes.addAndGet(n.toLong())
                        }
                        os2.flush()
                    } catch (_: Throwable) {}
                    try { os2.close() } catch (_: Throwable) {}
                }.apply { start() }
            }
            val done = p.waitFor(30, TimeUnit.MINUTES)
            pollStop.set(true)
            poller.join(2_000)
            if (!done) {
                p.destroyForcibly()
                state = "error"; detail = "timeout 30 menit"; return
            }
            copyThread?.join(15_000)
            val okSize: Long = if (safTree != null) {
                var sz = 0L
                try {
                    act.contentResolver.query(docUri!!,
                        arrayOf(DocumentsContract.Document.COLUMN_SIZE), null, null, null)
                        ?.use { c -> if (c.moveToFirst()) sz = c.getLong(0) }
                } catch (_: Throwable) {}
                sz
            } else {
                val f = File(destDir ?: backupDir(act), name)
                if (f.isFile) f.length() else 0L
            }
            if (p.exitValue() != 0 || okSize == 0L) {
                val logF = File(act.cacheDir, if (safTree != null) "backup-err.log" else "backup.log")
                val tail = try {
                    logF.readLines().takeLast(3).joinToString(" | ")
                } catch (_: Throwable) { "" }
                state = "error"
                detail = "tar gagal (exit " + p.exitValue() + ")" +
                    (if (tail.isNotBlank()) " — " + tail else "")
                return
            }
            outName = name
            outSize = android.text.format.Formatter.formatShortFileSize(act, okSize)
            if (destDir != null) {
                val np = try {
                    File(KaliPaths.rootfsDir, "var/lib/dpkg/status").readText()
                        .split("\n\n").count { it.startsWith("Package:") }
                } catch (_: Throwable) { 0 }
                File(destDir, "$name.info.txt").writeText(
                    "DevShell rootfs backup\n" +
                    "tanggal: $ts\n" +
                    "paket terpasang (dpkg): $np\n" +
                    "ukuran arsip: $outSize\n" +
                    "pulihkan: di perangkat tujuan buka Pengaturan > Pulihkan Rootfs\n")
            }
            progressPct = 100
            state = "done"
            detail = "Selesai"
        } catch (t: Throwable) {
            state = "error"
            detail = t.message ?: "error"
        }
    }

    /** estimasi total byte rootfs (exclude sama dengan daftar --exclude tar) */
    private fun estimateTotal(root: File): Long {
        val skipTop = setOf("proc", "sys", "dev", "sdcard", "storage", "mnt", "media",
            "tmp", "run", "lost+found")
        var total = 0L
        root.walkTopDown().onEnter { dir ->
            if (dir == root) return@onEnter true
            val rel = dir.relativeTo(root).path
            when {
                rel in skipTop -> false
                rel == "root/storage" || rel == "root/.cache" -> false
                rel == "root/.devshell-shizuku/android-data" -> false
                rel == "var/tmp" || rel == "var/lib/apt/lists" -> false
                rel == "var/cache/apt/archives" -> false
                rel == "var/log" || rel == "var/cache/man" -> false
                rel == "root/.local/share/Trash" -> false
                else -> true
            }
        }.forEach { f ->
            if (f.isFile && !java.nio.file.Files.isSymbolicLink(f.toPath()))
                total += f.length()
        }
        return total
    }

    private fun innerCmd(outGuest: String): String {
        val ex = listOf(
            "./proc", "./sys", "./dev", "./sdcard", "./storage", "./mnt", "./media",
            "./tmp/*", "./run/*", "./var/tmp/*", "./root/storage", "./root/.cache",
            "./var/lib/apt/lists/*", "./lost+found",
            "./root/.devshell-shizuku/android-data",
            "./var/log/*", "./root/.bash_history", "./root/.kxpwd",
            "./root/.python_history", "./var/cache/man", "./root/.local/share/Trash")
        val exStr = ex.joinToString(" ") { "--exclude='$it'" }
        return "tar -cI 'gzip -1' --warning=no-file-changed --ignore-failed-read -f '$outGuest' $exStr ."
    }
}
