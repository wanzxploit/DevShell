package id.kalinative.app

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat

/**
 * Foreground service ala Termux: notifikasi "DevShell — N session(s)".
 * Hitungan diambil LANGSUNG dari register sesi hidup (RootfsState.liveSessions)
 * setiap 2 detik — tidak bergantung state activity.
 *
 * Tombol aksi di notifikasi (ala Termux, tanpa membuka app):
 *   • Exit            — hentikan SEMUA sesi + service dengan aman
 *   • Acquire WakeLock — CPU tetap jalan saat layar mati (proses Linux aman)
 *   • Release WakeLock — lepaskan wake lock
 * Notifikasi otomatis diperbarui mengikuti jumlah sesi & status wake lock.
 */
class KaliSessionService : Service() {

    private val channelId = "devtools-session"
    private val notifId = 43
    private val handler = Handler(Looper.getMainLooper())
    private var lastShown = -1
    private var wl: PowerManager.WakeLock? = null

    companion object {
        const val ACTION_EXIT = "id.devtools.mobile.action.EXIT"
        const val ACTION_WAKE_ACQUIRE = "id.devtools.mobile.action.WAKE_ACQUIRE"
        const val ACTION_WAKE_RELEASE = "id.devtools.mobile.action.WAKE_RELEASE"

        fun start(context: Context) {
            val i = Intent(context, KaliSessionService::class.java)
            if (Build.VERSION.SDK_INT >= 26) context.startForegroundService(i)
            else context.startService(i)
        }

        fun stop(context: Context) {
            try { context.stopService(Intent(context, KaliSessionService::class.java)) }
            catch (_: Throwable) {}
        }
    }

    private fun liveCount(): Int = try {
        RootfsState.liveSessions.count { it.isRunning }
    } catch (_: Throwable) { 0 }

    private val refresher = object : Runnable {
        override fun run() {
            val n = liveCount()
            if (n != lastShown) {
                notifyNow()
                lastShown = n
            }
            // notifikasi persisten HANYA selama ada sesi aktif (ala Termux)
            if (n == 0) {
                releaseWlQuiet()
                handler.removeCallbacksAndMessages(null)
                stopForegroundCompat()
                stopSelf()
                return
            }
            handler.postDelayed(this, 2000)
        }
    }

    override fun onCreate() {
        super.onCreate()
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(
                NotificationChannel(channelId, "Sesi terminal DevShell",
                    NotificationManager.IMPORTANCE_LOW)
            )
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_EXIT -> { exitAll(); return START_NOT_STICKY }
            ACTION_WAKE_ACQUIRE -> { acquireWl(); return START_STICKY }
            ACTION_WAKE_RELEASE -> { releaseWl(); return START_STICKY }
        }
        startForegroundCompat()
        handler.removeCallbacks(refresher)
        handler.postDelayed(refresher, 2000)
        // START_STICKY: sistem boleh restart supaya sesi tetap hidup selama mungkin
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        releaseWlQuiet()
        super.onDestroy()
    }

    // ══════════ tombol aksi ══════════

    /** Exit: matikan semua sesi (proses proot menerima SIGTERM) → bereskan
        state global → lepaskan wake lock → hentikan service + notifikasi. */
    private fun exitAll() {
        for (s in RootfsState.liveSessions.toList())
            try { s.finishIfRunning() } catch (_: Throwable) {}
        try { RootfsState.heldSession = null } catch (_: Throwable) {}
        try { RootfsState.heldSessionTag = null } catch (_: Throwable) {}
        releaseWlQuiet()
        handler.removeCallbacksAndMessages(null)
        stopForegroundCompat()
        stopSelf()
    }

    private fun acquireWl() {
        try {
            if (wl == null) {
                val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
                wl = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "devshell:session")
                @Suppress("DEPRECATION")
                wl?.setReferenceCounted(false)
            }
            if (wl?.isHeld != true) wl?.acquire()
        } catch (_: Throwable) {}
        notifyNow()   // tombol berganti jadi "Release WakeLock"
    }

    private fun releaseWl() {
        releaseWlQuiet()
        notifyNow()   // tombol berganti jadi "Acquire WakeLock"
    }

    private fun releaseWlQuiet() {
        try { if (wl?.isHeld == true) wl?.release() } catch (_: Throwable) {}
    }

    // ══════════ notifikasi ══════════

    private fun pi(action: String): PendingIntent {
        val i = Intent(this, KaliSessionService::class.java).setAction(action)
        var f = PendingIntent.FLAG_UPDATE_CURRENT
        // Android 12+ (S, API 31) wajib mutability eksplisit — aman utk 15+
        if (Build.VERSION.SDK_INT >= 23) f = f or PendingIntent.FLAG_IMMUTABLE
        return PendingIntent.getService(this, action.hashCode(), i, f)
    }

    private fun startForegroundCompat() {
        val notif: Notification = buildNotif()
        if (Build.VERSION.SDK_INT >= 26) startForeground(notifId, notif)
        else @Suppress("DEPRECATION") startForeground(notifId, notif)
        lastShown = liveCount()
    }

    private fun notifyNow() {
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(notifId, buildNotif())
    }

    private fun stopForegroundCompat() {
        try {
            ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        } catch (_: Throwable) {}
    }

    private fun buildNotif(): Notification {
        val wake = try { wl?.isHeld == true } catch (_: Throwable) { false }
        val txt = liveCount().toString() + " session(s)" +
            if (wake) " · wake lock AKTIF" else ""
        val b = NotificationCompat.Builder(this, channelId)
            .setContentTitle("DevShell")
            .setContentText(txt)
            .setSmallIcon(R.drawable.kali_dragon_sil)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            // aksi dieksekusi service langsung — app TIDAK dibuka
            .addAction(0, "Exit", pi(ACTION_EXIT))
        b.addAction(0,
            if (wake) "Release WakeLock" else "Acquire WakeLock",
            pi(if (wake) ACTION_WAKE_RELEASE else ACTION_WAKE_ACQUIRE))
        return b.build()
    }
}
