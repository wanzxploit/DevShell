package id.kalinative.app

import android.content.Context
import android.os.Binder
import android.os.IBinder
import android.os.Parcel

/** v1.62 — UserService Shizuku: kode kita berjalan dengan identitas
 *  shell (uid 2000) / root di proses milik server Shizuku.
 *
 *  DITULIS MANUAL (bukan AIDL): binary `aidl` di SDK lokal berupa x86_64
 *  (host arm64 tidak bisa menjalankannya). Interface-nya sederhana —
 *  2 transaction code, setara persis dgn pola AIDL resmi demo Shizuku-API:
 *   • 1        = exec(cmd) → balas String
 *   • 16777114 = destroy() (server Shizuku memanggil kode ini; pola demo
 *                "void destroy() = 16777114")
 *
 *  `pm grant` level shell INI yang menggantikan langkah manual
 *  Settings → izin runtime di tab PERIZINAN.
 */
class DevShizukuService : Binder {

    companion object {
        const val CODE_EXEC = 1
        const val CODE_DESTROY = 16777114
        const val DESCRIPTOR = "id.kalinative.app.IDevShizukuService"
    }

    @Suppress("unused")
    constructor() : super() { attach() }

    @Suppress("unused")
    constructor(ctx: Context) : this()

    private fun attach() {
        // Binder dasar butuh IInterface utk queryLocalInterface — bungkus minimal
        attachInterface(object : android.os.IInterface {
            override fun asBinder(): IBinder = this@DevShizukuService
        }, DESCRIPTOR)
    }

    override fun onTransact(code: Int, data: Parcel, reply: Parcel?, flags: Int): Boolean {
        return when (code) {
            CODE_EXEC -> {
                data.enforceInterface(DESCRIPTOR)
                val cmd = data.readString()
                reply?.writeString(exec(cmd))
                true
            }
            CODE_DESTROY -> {
                destroy()
                true
            }
            else -> super.onTransact(code, data, reply, flags)
        }
    }

    /** jalankan perintah level-shell (pm/dumpsys/cmd/settings), stdout+stderr */
    fun exec(cmd: String?): String {
        if (cmd == null) return ""
        return try {
            // v1.63: stream digabung — baca stdout saja tak akan deadlock
            // walau stderr penuh (bug lama: baca out dulu baru err).
            val p = ProcessBuilder("/system/bin/sh", "-c", cmd)
                .redirectErrorStream(true).start()
            val out = p.inputStream.readBytes()
            p.waitFor()
            out.toString(Charsets.UTF_8)
        } catch (t: Throwable) {
            "devshizuku error: ${t.message}"
        }
    }

    /** pola resmi: cleanup lalu matikan proses service */
    fun destroy() {
        System.exit(0)
    }
}
