package ru.`as`.gameofthronescatalog.data.store

import androidx.compose.runtime.Composable
import platform.Foundation.NSUserDefaults

private object DefaultsStore : KeyValueStore {
    private val defaults = NSUserDefaults.standardUserDefaults
    override fun read(key: String) = defaults.stringForKey(key)
    override fun write(key: String, value: String) = defaults.setObject(value, forKey = key)
}

@Composable
actual fun rememberKeyValueStore(): KeyValueStore = DefaultsStore
