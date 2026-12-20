package id.kalinative.app

/** v1.63 hybrid Kotlin + Rust: inti native (libdevshellcore.so, JNI) untuk
 *  kerja berat murni. SEMUA fungsi opsional — bila library gagal dimuat di
 *  perangkat mana pun, pemanggil memakai jalur Java yang sudah terbukti.
 *  Kotlin tetap orkestrator; Rust tidak menyentuh lifecycle sama sekali. */
object DevShellNative {

    @Volatile private var loadTried = false
    @Volatile private var loadOk = false

    private fun ensureLoaded(): Boolean {
        if (!loadTried) {
            synchronized(this) {
                if (!loadTried) {
                    loadTried = true
                    loadOk = try {
                        System.loadLibrary("devshellcore")
                        nativeAvailable()
                    } catch (_: Throwable) { false }
                }
            }
        }
        return loadOk
    }

    /** true bila lib Rust berhasil dimuat dan merespons */
    val available: Boolean get() = ensureLoaded()

    /** Ekstrak tar.xz rootfs ke destDir (strip prefix folder bila ada).
     *  @return jumlah file reguler, -1 bila gagal (pemanggil fallback Java) */
    fun extractTarXz(archivePath: String, destDir: String, stripPrefix: String): Long {
        if (!ensureLoaded()) return -1
        return try {
            nativeExtractTarXz(archivePath, destDir, stripPrefix)
        } catch (_: Throwable) { -1 }
    }

    /** SHA-256 file (hex lower-case) atau null bila tak tersedia/gagal */
    fun sha256Hex(path: String): String? {
        if (!ensureLoaded()) return null
        return try { nativeSha256(path) } catch (_: Throwable) { null }
    }

    private external fun nativeAvailable(): Boolean
    private external fun nativeExtractTarXz(archive: String, dest: String, prefix: String): Long
    private external fun nativeSha256(path: String): String?
}
