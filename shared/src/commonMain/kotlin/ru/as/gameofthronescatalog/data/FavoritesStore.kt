package ru.`as`.gameofthronescatalog.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import ru.`as`.gameofthronescatalog.domain.Character

class FavoritesStore(private val cache: CharacterCache) {
    private val key = "favorites"
    private val _items = MutableStateFlow(cache.read(key).orEmpty())
    val items = _items.asStateFlow()
    private val writes = Mutex()

    private val exportFormat = kotlinx.serialization.json.Json { prettyPrint = true }

    fun asJson(): String = exportFormat.encodeToString(items.value.map { it.toStored() })

    suspend fun toggle(character: Character) = writes.withLock {
        val current = _items.value
        val updated = if (current.any { it.id == character.id }) {
            current.filterNot { it.id == character.id }
        } else {
            current + character
        }
        withContext(Dispatchers.Default) { cache.save(key, updated) }
        _items.value = updated
    }
}
