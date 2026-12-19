package ru.`as`.gameofthronescatalog.data.store

import androidx.compose.runtime.Composable

interface KeyValueStore {
    fun read(key: String): String?
    fun write(key: String, value: String)
}

@Composable
expect fun rememberKeyValueStore(): KeyValueStore
