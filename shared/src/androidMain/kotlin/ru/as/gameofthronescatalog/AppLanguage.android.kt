package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import android.content.res.Configuration
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

@Composable
actual fun ProvideLanguage(language: AppLanguage, content: @Composable () -> Unit) {
    val base = LocalContext.current
    val current = LocalConfiguration.current
    val localized = remember(current, language) {
        val locale = Locale.forLanguageTag(language.tag)
        Locale.setDefault(locale)
        Configuration(current).apply { setLocale(locale) }
    }
    val context = remember(base, localized) { base.createConfigurationContext(localized) }
    CompositionLocalProvider(LocalConfiguration provides localized, LocalContext provides context, content = content)
}
