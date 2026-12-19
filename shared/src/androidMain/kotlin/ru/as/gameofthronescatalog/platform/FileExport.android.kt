package ru.`as`.gameofthronescatalog.platform

import androidx.compose.runtime.Composable
import android.os.Environment
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

@Composable
actual fun rememberFileExporter(): FileExporter {
    val context = LocalContext.current.applicationContext
    return remember(context) {
        FileExporter { json ->
            withContext(Dispatchers.IO) {
                val dir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: context.filesDir
                val file = File.createTempFile("got-favorites-", ".json", dir)
                file.writeText(json)
                ExportResult.Saved(file.absolutePath)
            }
        }
    }
}
