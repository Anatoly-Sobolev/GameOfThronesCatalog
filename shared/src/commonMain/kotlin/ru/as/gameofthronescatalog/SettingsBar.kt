package ru.`as`.gameofthronescatalog

import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gameofthronescatalog.shared.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun SettingsBar(
    isDarkTheme: Boolean,
    language: AppLanguage,
    onToggleTheme: () -> Unit,
    onToggleLanguage: () -> Unit,
    onFavorites: () -> Unit,
) {
    FlowRow(modifier = Modifier.padding(horizontal = 8.dp)) {
        TextButton(onClick = onToggleTheme) {
            val mode = if (isDarkTheme) Res.string.dark_theme else Res.string.light_theme
            Text("${stringResource(Res.string.theme)}: ${stringResource(mode)}")
        }
        TextButton(onClick = onToggleLanguage) {
            val label = if (language == AppLanguage.Russian) Res.string.russian_language else Res.string.english_language
            Text(stringResource(label))
        }
        TextButton(onClick = onFavorites) { Text(stringResource(Res.string.favorites)) }
    }
}
