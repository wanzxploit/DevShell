package id.kalinative.app

import android.app.Activity
import android.os.Environment
import android.util.Log
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Perekam crash: semua uncaught exception ditulis ke Download/DevShell-crash.log
 *  SEBELUM handler default (Android mematikan process seperti biasa). */
object CrashHook {
    private var installed = false

    fun install(act: Activity) {
        if (installed) return
        installed = true
        val def = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { t, e ->
            try {
                val dl = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val f = if (dl != null && dl.isDirectory) File(dl, "DevShell-crash.log")
                        else File(act.filesDir, "DevShell-crash.log")
                val time = SimpleDateFormat("MM-dd HH:mm:ss", Locale.US).format(Date())
                f.appendText(
                    "\n=== crash thread=" + t.name + " time=" + time + " ===\n" +
                    Log.getStackTraceString(e) + "\n"
                )
            } catch (_: Throwable) {}
            // jangan telan: lempar ke handler default supaya Android menutup seperti biasa
            def?.uncaughtException(t, e)
        }
    }
}
