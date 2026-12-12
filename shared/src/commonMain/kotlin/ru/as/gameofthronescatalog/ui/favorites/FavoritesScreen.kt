package ru.`as`.gameofthronescatalog.ui.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gameofthronescatalog.shared.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import ru.`as`.gameofthronescatalog.domain.Character
import ru.`as`.gameofthronescatalog.ui.list.CharacterCard

@Composable
fun FavoritesScreen(items: List<Character>, onOpen: (Int) -> Unit, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        TextButton(onClick = onBack) { Text(stringResource(Res.string.back)) }
        Text(stringResource(Res.string.favorites), Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium)
        if (items.isEmpty()) Text(stringResource(Res.string.no_favorites), Modifier.padding(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items, key = { it.id }) { CharacterCard(it, onOpen) }
        }
    }
}
