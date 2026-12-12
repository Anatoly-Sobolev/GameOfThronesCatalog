package ru.`as`.gameofthronescatalog.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.nio.file.Files
import java.nio.file.Path

@Composable
actual fun rememberFileExporter(): FileExporter = remember {
    FileExporter { json ->
        withContext(Dispatchers.IO) {
            val dir = Files.createDirectories(Path.of(System.getProperty("user.home"), "Downloads"))
            val file = Files.createTempFile(dir, "got-favorites-", ".json")
            Files.writeString(file, json)
            ExportResult.Saved(file.toString())
        }
    }
}
