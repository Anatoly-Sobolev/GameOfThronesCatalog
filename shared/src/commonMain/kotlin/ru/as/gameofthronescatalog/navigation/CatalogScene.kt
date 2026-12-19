package ru.`as`.gameofthronescatalog.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import gameofthronescatalog.shared.generated.resources.Res
import gameofthronescatalog.shared.generated.resources.select_character
import org.jetbrains.compose.resources.stringResource
import ru.`as`.gameofthronescatalog.Screen

internal val catalogSceneStrategy = SceneStrategy<Screen> { stack ->
    CatalogScene(stack.first(), stack.lastOrNull()?.takeIf { stack.size > 1 }, stack.dropLast(1))
}

private data class CatalogScene(
    val catalog: NavEntry<Screen>,
    val selected: NavEntry<Screen>?,
    override val previousEntries: List<NavEntry<Screen>>,
) : Scene<Screen> {
    override val key: Any = Screen.List
    override val entries = listOfNotNull(catalog, selected)
    override val content: @Composable () -> Unit = {
        Row(Modifier.fillMaxSize()) {
            Box(Modifier.weight(0.45f)) { catalog.Content() }
            VerticalDivider()
            Box(Modifier.weight(0.55f).fillMaxHeight(), contentAlignment = Alignment.Center) {
                if (selected == null) Text(stringResource(Res.string.select_character))
                else selected.Content()
            }
        }
    }
}
