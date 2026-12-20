package id.kalinative.app

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import java.io.File

/** code111: ContentProvider sendiri untuk installer updater — pengganti
 *  androidx FileProvider yang class-nya ternyata tidak terbaket di dex
 *  rilis (ClassNotFoundException saat proses mulai -> force close di
 *  code109/110, dibuktikan dari logcat + inspeksi class_defs dex).
 *  Hanya melayani file bernama polos di direktori app (update.apk). */
class UpdateFileProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    private fun bases(): List<File> =
        listOfNotNull(context?.getExternalFilesDir(null), context?.filesDir, context?.cacheDir)

    private fun fileFor(uri: Uri): File {
        val safe = File(uri.lastPathSegment ?: "update.apk").name
        for (b in bases()) {
            val f = File(b, safe)
            if (f.isFile) return f
        }
        return File(bases().first(), safe)
    }

    override fun query(
        uri: Uri, projection: Array<out String>?, selection: String?,
        selectionArgs: Array<out String>?, sortOrder: String?
    ): Cursor {
        val f = fileFor(uri)
        val c = MatrixCursor(arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE))
        c.addRow(arrayOf<Any>(f.name, f.length()))
        return c
    }

    override fun getType(uri: Uri): String = "application/vnd.android.package-archive"

    override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor =
        ParcelFileDescriptor.open(fileFor(uri), ParcelFileDescriptor.parseMode(mode))

    override fun insert(uri: Uri, values: ContentValues?): Uri? =
        throw UnsupportedOperationException("read-only")

    override fun delete(
        uri: Uri, selection: String?, selectionArgs: Array<out String>?
    ): Int = throw UnsupportedOperationException("read-only")

    override fun update(
        uri: Uri, values: ContentValues?, selection: String?,
        selectionArgs: Array<out String>?
    ): Int = throw UnsupportedOperationException("read-only")

    companion object {
        fun uriFor(ctx: Context, file: File): Uri =
            Uri.Builder()
                .scheme("content")
                .authority(ctx.packageName + ".provider")
                .path("/" + file.name)
                .build()
    }
}
