@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package ru.`as`.gameofthronescatalog.data.store

import androidx.compose.runtime.Composable

private fun readLocal(key: String): String? = js("window.localStorage.getItem(key)")
private fun writeLocal(key: String, value: String) { js("window.localStorage.setItem(key, value)") }

private object BrowserStore : KeyValueStore {
    override fun read(key: String) = readLocal("got.$key")
    override fun write(key: String, value: String) = writeLocal("got.$key", value)
}

@Composable
actual fun rememberKeyValueStore(): KeyValueStore = BrowserStore
