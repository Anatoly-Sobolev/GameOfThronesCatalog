package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.Foundation.NSUserDefaults

@Composable
actual fun ProvideLanguage(language: AppLanguage, content: @Composable () -> Unit) {
    remember(language) { NSUserDefaults.standardUserDefaults.setObject(listOf(language.tag), forKey = "AppleLanguages") }
    content()
}
