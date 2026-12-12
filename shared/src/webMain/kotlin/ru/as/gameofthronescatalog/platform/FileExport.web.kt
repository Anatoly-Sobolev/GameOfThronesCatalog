@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package ru.`as`.gameofthronescatalog.platform

import androidx.compose.runtime.Composable

private fun download(json: String) {
    js("""{
        const url = URL.createObjectURL(new Blob([json], {type: 'application/json;charset=utf-8'}));
        const link = document.createElement('a');
        link.href = url;
        link.download = 'got-favorites-' + Date.now() + '.json';
        link.click();
        setTimeout(() => URL.revokeObjectURL(url), 1000);
    }""")
}

@Composable
actual fun rememberFileExporter(): FileExporter = FileExporter {
    download(it)
    ExportResult.Downloaded
}
