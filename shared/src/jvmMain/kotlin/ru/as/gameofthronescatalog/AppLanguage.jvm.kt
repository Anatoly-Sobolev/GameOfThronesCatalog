package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.util.Locale

@Composable
actual fun ProvideLanguage(language: AppLanguage, content: @Composable () -> Unit) {
    remember(language) { Locale.setDefault(Locale.forLanguageTag(language.tag)) }
    content()
}
