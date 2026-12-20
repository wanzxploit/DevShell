package id.kalinative.app

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/** Activity dengan bahasa pilihan (pref "lang", default: Inggris).
    Semua activity app mewarisi ini agar seluruh UI mengikuti bahasa terpilih.
    Locale diterapkan lewat createConfigurationContext di attachBaseContext —
    bekerja tanpa AppCompat di semua API level yang didukung app. */
abstract class LocActivity : Activity() {

    /** bahasa yang aktif saat activity ini dibuat — untuk deteksi pergantian */
    private var attachedLang: String? = null

    override fun attachBaseContext(newBase: Context) {
        val tag = langTag(newBase)
        attachedLang = tag
        val loc = Locale.forLanguageTag(tag)
        val cfg = Configuration(newBase.resources.configuration)
        cfg.setLocale(loc)
        cfg.setLocales(android.os.LocaleList(loc))
        super.attachBaseContext(newBase.createConfigurationContext(cfg))
    }

    override fun onResume() {
        super.onResume()
        // bahasa diganti di layar lain (Settings) → bangun ulang agar teks ikut
        val now = langTag(this)
        if (attachedLang != null && now != attachedLang) recreate()
    }

    companion object {
        /** bahasa yang ditawarkan: Inggris (default) + Indonesia + negara dengan
            komunitas programmer terbesar / bahasa paling umum (TIOBE, Stack Overflow) */
        val LANGS = listOf(
            "en" to "English",
            "in" to "Bahasa Indonesia",
            "zh" to "中文",
            "hi" to "हिन्दी",
            "es" to "Español",
            "pt" to "Português (BR)",
            "ru" to "Русский",
            "de" to "Deutsch",
            "fr" to "Français",
            "ja" to "日本語")

        fun langTag(ctx: Context): String =
            ctx.getSharedPreferences("devshell", Context.MODE_PRIVATE)
                .getString("lang", "en") ?: "en"

        /** nama asli bahasa — selalu tampil dalam bahasanya sendiri */
        fun nativeName(tag: String): String =
            LANGS.firstOrNull { it.first == tag }?.second ?: tag
    }
}
