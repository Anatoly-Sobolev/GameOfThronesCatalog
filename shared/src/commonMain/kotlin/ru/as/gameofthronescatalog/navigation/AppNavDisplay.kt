package ru.`as`.gameofthronescatalog.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import ru.`as`.gameofthronescatalog.data.FavoritesStore
import ru.`as`.gameofthronescatalog.ui.favorites.FavoritesScreen
import ru.`as`.gameofthronescatalog.Screen
import ru.`as`.gameofthronescatalog.ui.detail.CharacterDetailScreen
import ru.`as`.gameofthronescatalog.ui.detail.CharacterDetailViewModel
import ru.`as`.gameofthronescatalog.ui.detail.CharacterDetailViewModelFactory
import ru.`as`.gameofthronescatalog.ui.list.CharacterListScreen
import ru.`as`.gameofthronescatalog.ui.list.CharacterListViewModel
import ru.`as`.gameofthronescatalog.ui.list.CharacterListViewModelFactory

private const val TransitionMilliseconds = 300

@Composable
fun AppNavDisplay(
    navigator: Navigator,
    favorites: FavoritesStore,
    listViewModelFactory: CharacterListViewModelFactory,
    detailViewModelFactory: CharacterDetailViewModelFactory,
    modifier: Modifier = Modifier,
) {
    val backStack by navigator.backStack.collectAsStateWithLifecycle()

    val saved by favorites.items.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val exporter = ru.`as`.gameofthronescatalog.platform.rememberFileExporter()

    BoxWithConstraints(modifier) {
        val strategies = if (maxWidth >= 840.dp) listOf(catalogSceneStrategy) else emptyList()
        NavDisplay(
            sceneStrategies = strategies,
            backStack = backStack,
            onBack = navigator::back,
            transitionSpec = { slide(AnimatedContentTransitionScope.SlideDirection.Start) },
            popTransitionSpec = { slide(AnimatedContentTransitionScope.SlideDirection.End) },
            predictivePopTransitionSpec = { slide(AnimatedContentTransitionScope.SlideDirection.End) },
            entryProvider = entryProvider {
                entry<Screen.List> {
                    val viewModel: CharacterListViewModel = viewModel(factory = listViewModelFactory)
                    val state by viewModel.state.collectAsStateWithLifecycle()
                    CharacterListScreen(state = state, onIntent = viewModel::onIntent)
                }

                entry<Screen.Favorites> {
                    FavoritesScreen(saved, { navigator.open(Screen.Detail(it)) }, navigator::back) {
                        // The favorites store supplies JSON. The platform exporter writes or downloads it.
                        exporter.export(favorites.asJson())
                    }
                }
                entry<Screen.Detail> { screen ->
                    val viewModel: CharacterDetailViewModel = viewModel(
                        key = "detail-${screen.characterId}",
                        factory = detailViewModelFactory,
                        extras = CharacterDetailViewModelFactory.extrasFor(screen.characterId),
                    )
                    val state by viewModel.state.collectAsStateWithLifecycle()
                    CharacterDetailScreen(
                        state, viewModel::onIntent,
                        isFavorite = saved.any { it.id == screen.characterId },
                        onToggleFavorite = { character -> scope.launch { favorites.toggle(character) } },
                    )
                }
            },
        )
    }
}

private fun AnimatedContentTransitionScope<*>.slide(
    direction: AnimatedContentTransitionScope.SlideDirection,
): ContentTransform =
    (slideIntoContainer(direction, tween(TransitionMilliseconds)) + fadeIn(tween(TransitionMilliseconds)))
        .togetherWith(
            slideOutOfContainer(direction, tween(TransitionMilliseconds)) +
                fadeOut(tween(TransitionMilliseconds)),
        )
