package ru.`as`.gameofthronescatalog.platform

import androidx.compose.runtime.Composable

@Composable
actual fun rememberFileExporter(): FileExporter = FileExporter { ExportResult.Unsupported }
