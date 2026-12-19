package ru.`as`.gameofthronescatalog.domain

data class CatalogData<out T>(val value: T, val fromCache: Boolean = false)

interface CharacterRepository {
    suspend fun getCharacters(query: String, page: Int): CatalogData<List<Character>>
    suspend fun getCharacter(id: Int): CatalogData<Character?>
}
