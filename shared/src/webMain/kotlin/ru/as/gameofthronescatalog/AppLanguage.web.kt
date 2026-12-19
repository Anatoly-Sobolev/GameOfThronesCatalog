@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
private fun setLanguage(tag: String) {
    js("Object.defineProperty(window.navigator, 'languages', {configurable: true, value: [tag]})")
}

@Composable
actual fun ProvideLanguage(language: AppLanguage, content: @Composable () -> Unit) {
    remember(language) { setLanguage(language.tag) }
    content()
}
