package id.kalinative.app

/** code108: catatan rilis in-app. Update berikutnya cukup tambah Entry
 *  baru di PALING ATAS list — dialog changelog hanya tampil sekali per
 *  versi (pref changelogSeen), baris menu Changelog selalu bisa dibuka. */
object Changelog {

    data class Entry(val version: String, val items: List<Int>)

    val entries: List<Entry> = listOf(
        Entry(
            "1.0.0", listOf(
                R.string.ch100_1, R.string.ch100_2, R.string.ch100_3, R.string.ch100_4,
                R.string.ch100_5, R.string.ch100_6, R.string.ch100_7, R.string.ch100_8
            )
        )
    )
}
