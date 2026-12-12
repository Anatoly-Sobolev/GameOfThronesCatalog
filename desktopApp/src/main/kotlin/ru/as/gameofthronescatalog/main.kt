package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import gameofthronescatalog.shared.generated.resources.Res
import gameofthronescatalog.shared.generated.resources.app_name
import org.jetbrains.compose.resources.stringResource
import ru.`as`.gameofthronescatalog.data.store.AppSettings
import ru.`as`.gameofthronescatalog.data.store.rememberKeyValueStore

fun main() = application {
    val store = rememberKeyValueStore()
    val settings = remember(store) { AppSettings(store) }
    var language by remember { mutableStateOf(settings.language) }
    ProvideLanguage(language) {
        val title = key(language) { stringResource(Res.string.app_name) }
        Window(onCloseRequest = ::exitApplication, title = title) {
            App(store, language) { settings.language = it; language = it }
        }
    }
}
