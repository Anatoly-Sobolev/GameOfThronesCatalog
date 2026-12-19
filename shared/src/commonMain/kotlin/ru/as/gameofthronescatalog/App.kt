package ru.`as`.gameofthronescatalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.`as`.gameofthronescatalog.data.FavoritesStore
import ru.`as`.gameofthronescatalog.data.CharacterCache
import ru.`as`.gameofthronescatalog.data.CharacterRepositoryImpl
import ru.`as`.gameofthronescatalog.data.store.AppSettings
import ru.`as`.gameofthronescatalog.data.store.KeyValueStore
import ru.`as`.gameofthronescatalog.data.store.rememberKeyValueStore
import ru.`as`.gameofthronescatalog.navigation.AppNavDisplay
import ru.`as`.gameofthronescatalog.navigation.Navigator
import ru.`as`.gameofthronescatalog.ui.detail.CharacterDetailViewModelFactory
import ru.`as`.gameofthronescatalog.ui.list.CharacterListViewModelFactory

@Composable
@Preview
fun App(navigator: Navigator = remember { Navigator() }) {
    val store = rememberKeyValueStore()
    val settings = remember(store) { AppSettings(store) }
    var language by remember { mutableStateOf(settings.language) }
    ProvideLanguage(language) {
        App(store, language, navigator) {
            settings.language = it
            language = it
        }
    }
}

@Composable
fun App(
    store: KeyValueStore,
    language: AppLanguage,
    navigator: Navigator = remember { Navigator() },
    onLanguageChanged: (AppLanguage) -> Unit,
) {
    val settings = remember(store) { AppSettings(store) }
    var isDarkTheme by remember { mutableStateOf(settings.dark) }
    val cache = remember(store) { CharacterCache(store) }
    val favorites = remember(cache) { FavoritesStore(cache) }
    val repository = remember(cache) { CharacterRepositoryImpl(cache) }
    androidx.compose.runtime.DisposableEffect(repository) { onDispose { repository.close() } }
    val listViewModelFactory = remember {
        CharacterListViewModelFactory(navigator, repository)
    }
    val detailViewModelFactory = remember {
        CharacterDetailViewModelFactory(navigator, repository)
    }

    key(language) {
        AppTheme(isDarkTheme) {
            Surface(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.safeDrawingPadding()) {
                    SettingsBar(
                        isDarkTheme = isDarkTheme,
                        language = language,
                        onFavorites = { navigator.open(Screen.Favorites) },
                        onToggleTheme = {
                            settings.dark = !isDarkTheme
                            isDarkTheme = !isDarkTheme
                        },
                        onToggleLanguage = {
                            val newLanguage = if (language == AppLanguage.Russian) {
                                AppLanguage.English
                            } else {
                                AppLanguage.Russian
                            }
                            onLanguageChanged(newLanguage)
                        },
                    )
                    AppNavDisplay(
                        navigator = navigator,
                        favorites = favorites,
                        listViewModelFactory = listViewModelFactory,
                        detailViewModelFactory = detailViewModelFactory,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}
