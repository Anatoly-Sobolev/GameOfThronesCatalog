package ru.`as`.gameofthronescatalog.ui.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import ru.`as`.gameofthronescatalog.platform.ExportResult
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gameofthronescatalog.shared.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import ru.`as`.gameofthronescatalog.domain.Character
import ru.`as`.gameofthronescatalog.ui.list.CharacterCard

@Composable
fun FavoritesScreen(items: List<Character>, onOpen: (Int) -> Unit, onBack: () -> Unit, onExport: suspend () -> ExportResult) {
    val scope = rememberCoroutineScope()
    var result by remember { mutableStateOf<ExportResult?>(null) }
    Column(Modifier.fillMaxSize()) {
        TextButton(onClick = onBack) { Text(stringResource(Res.string.back)) }
        Text(stringResource(Res.string.favorites), Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium)
        OutlinedButton(modifier = Modifier.padding(horizontal = 16.dp), onClick = {
            scope.launch {
                result = try { onExport() } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) { ExportResult.Failed }
            }
        }) { Text(stringResource(Res.string.export_favorites)) }
        val message = when (val report = result) {
            is ExportResult.Saved -> stringResource(Res.string.export_saved, report.path)
            ExportResult.Downloaded -> stringResource(Res.string.export_downloaded)
            ExportResult.Unsupported -> stringResource(Res.string.export_unsupported)
            ExportResult.Failed -> stringResource(Res.string.export_failed)
            null -> null
        }
        if (message != null) Text(message, Modifier.padding(16.dp))
        if (items.isEmpty()) Text(stringResource(Res.string.no_favorites), Modifier.padding(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items, key = { it.id }) { CharacterCard(it, onOpen) }
        }
    }
}
