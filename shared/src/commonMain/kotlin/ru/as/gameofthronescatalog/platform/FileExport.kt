package ru.`as`.gameofthronescatalog.platform

import androidx.compose.runtime.Composable

sealed interface ExportResult {
    data class Saved(val path: String) : ExportResult
    data object Downloaded : ExportResult
    data object Unsupported : ExportResult
    data object Failed : ExportResult
}

fun interface FileExporter {
    suspend fun export(json: String): ExportResult
}

@Composable
expect fun rememberFileExporter(): FileExporter
