package id.kalinative.app

import java.io.File

/** Semua path yang dipakai app dalam satu tempat (DevShell — CLI). */
object KaliPaths {

    @Volatile lateinit var filesDir: File
        private set

    @Volatile lateinit var cacheDir: File
        private set

    @Volatile lateinit var nativeLibraryDir: String
        private set

    fun init(files: File, cache: File, nativeLibDir: String) {
        filesDir = files
        cacheDir = cache
        nativeLibraryDir = nativeLibDir
    }

    private val files: File get() = filesDir
    private val cache: File get() = cacheDir

    val rootfsDir: File get() = File(files, "kali/rootfs")

    /** identitas rootfs yang dibundel di APK (berubah = re-extract) */
    const val ROOTFS_ID = "devtools-mini-2"   // v2 = +debconf (fix dpkg libc6 postinst) + apt non-interaktif

    /** marker dibuat setelah unpack rootfs sukses */
    val rootfsMarker: File get() = File(rootfsDir, ".devtools-installed")

    /** rootfs mini (terminal-only) dibundel di assets APK — tanpa internet */
    const val ROOTFS_ASSET = "rootfs-mini.tar.xz"
    const val ROOTFS_ASSET_SIZE: Long = 125_846_088L

    /** direktori berisi libtalloc.so.2 & libandroid-shmem.so (untuk LD_LIBRARY_PATH) */
    val libDir: File get() = File(files, "kali/lib")

    /** dir app utk bind /dev/shm (BUG-01 retest 17 Nov: sem_open multiprocessing
     *  hardcodes /dev/shm — dir milik app di-bind proot ke sana tiap sesi) */
    val shmDir: File get() = File(files, "kali/shm")

    /** tmp dir proot (PROOT_TMP_DIR) */
    val prootTmpDir: File get() = File(cache, "proot-tmp")

    // binary yang di-extract Android ke nativeLibraryDir tersendiri
    val prootPath: String get() = "$nativeLibraryDir/libproot.so"
    val prootLoaderPath: String get() = "$nativeLibraryDir/libproot_loader.so"

    /** code99: nama distro ASLI dari /etc/os-release rootfs untuk tampilan
     *  (About/doctor) — bukan nama internal paket "devtools-mini-2". */
    fun distroName(): String {
        return try {
            val f = File(rootfsDir, "etc/os-release")
            if (!f.isFile) return ROOTFS_ID
            var pretty = ""
            var ver = ""
            f.readLines().forEach { ln ->
                when {
                    ln.startsWith("PRETTY_NAME=") -> pretty = ln.substringAfter("=").trim().trim('"')
                    ln.startsWith("VERSION_ID=") -> ver = ln.substringAfter("=").trim().trim('"')
                }
            }
            when {
                pretty.isNotEmpty() && ver.isNotEmpty() -> "$pretty ($ver)"
                pretty.isNotEmpty() -> pretty
                else -> ROOTFS_ID
            }
        } catch (_: Throwable) { ROOTFS_ID }
    }
}
