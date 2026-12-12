package ru.`as`.gameofthronescatalog.data

import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import ru.`as`.gameofthronescatalog.data.store.KeyValueStore
import ru.`as`.gameofthronescatalog.domain.Character

class CharacterCache(private val store: KeyValueStore) {
    private val format = Json { ignoreUnknownKeys = true }

    internal fun read(key: String): List<Character>? {
        val raw = store.read(key) ?: return null
        return try {
            format.decodeFromString<List<StoredCharacter>>(raw).map { it.toCharacter() }
        } catch (_: SerializationException) {
            null
        }
    }

    internal fun save(key: String, records: List<Character>) {
        store.write(key, format.encodeToString(records.map { it.toStored() }))
    }
}
