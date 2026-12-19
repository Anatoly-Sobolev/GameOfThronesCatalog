package ru.`as`.gameofthronescatalog.data

import kotlinx.serialization.Serializable
import ru.`as`.gameofthronescatalog.domain.Character

@Serializable
internal data class StoredCharacter(
    val id: Int,
    val name: String,
    val gender: String,
    val culture: String,
    val born: String,
    val died: String,
    val titles: List<String>,
    val fatherId: Int? = null,
) {
    fun toCharacter() = Character(id, name, gender, culture, born, died, titles, fatherId)
}

internal fun Character.toStored() = StoredCharacter(id, name, gender, culture, born, died, titles, fatherId)
