package ru.`as`.gameofthronescatalog

import androidx.compose.runtime.Composable

enum class AppLanguage(val tag: String) {
    Russian("ru"),
    English("en");

    companion object {
        fun fromTag(tag: String?) = entries.firstOrNull { it.tag == tag } ?: Russian
    }
}

@Composable
expect fun ProvideLanguage(language: AppLanguage, content: @Composable () -> Unit)
