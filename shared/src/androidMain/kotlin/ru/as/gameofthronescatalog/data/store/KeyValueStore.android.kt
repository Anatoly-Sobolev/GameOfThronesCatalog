package ru.`as`.gameofthronescatalog.data.store

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun rememberKeyValueStore(): KeyValueStore {
    val context = LocalContext.current.applicationContext
    return remember(context) {
        val prefs = context.getSharedPreferences("characters", Context.MODE_PRIVATE)
        object : KeyValueStore {
            override fun read(key: String) = prefs.all[key] as? String
            override fun write(key: String, value: String) {
                prefs.edit().putString(key, value).apply()
            }
        }
    }
}
