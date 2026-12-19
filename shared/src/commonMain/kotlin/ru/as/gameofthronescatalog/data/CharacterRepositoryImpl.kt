package ru.`as`.gameofthronescatalog.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import ru.`as`.gameofthronescatalog.domain.CatalogData
import ru.`as`.gameofthronescatalog.domain.Character
import ru.`as`.gameofthronescatalog.domain.CharacterRepository

@Serializable
private data class CharacterDto(
    val url: String, val name: String, val gender: String, val culture: String,
    val born: String, val died: String, val titles: List<String>,
    val aliases: List<String>, val father: String,
)

private fun CharacterDto.toCharacter(): Character {
    val id = url.substringAfterLast('/').toInt()
    return Character(id, name.ifBlank { aliases.firstOrNull { it.isNotBlank() } ?: "#$id" },
        gender, culture, born, died, titles.filter { it.isNotBlank() }, father.substringAfterLast('/').toIntOrNull())
}

class CharacterRepositoryImpl(private val cache: CharacterCache) : CharacterRepository {
    private val client = HttpClient {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        install(HttpTimeout) { requestTimeoutMillis = 15000 }
    }
    private val endpoint = "https://anapioficeandfire.com/api/characters"

    override suspend fun getCharacters(query: String, page: Int) = load(
        key = "page.$page.${query.trim().lowercase()}",
        request = {
            client.get(endpoint) {
                parameter("page", page)
                // ViewModel uses this same page size to detect the end of the list.
                parameter("pageSize", 20)
                if (query.isNotBlank()) parameter("name", query.trim())
            }
        },
        decode = { it.body<List<CharacterDto>>().map(CharacterDto::toCharacter) },
    )

    override suspend fun getCharacter(id: Int): CatalogData<Character?> {
        val result = load("character.$id", { client.get("$endpoint/$id") }, allowMissing = true) {
            listOf(it.body<CharacterDto>().toCharacter())
        }
        return CatalogData(result.value.firstOrNull { it.id == id }, result.fromCache)
    }

    private suspend fun load(
        key: String,
        request: suspend () -> HttpResponse,
        allowMissing: Boolean = false,
        decode: suspend (HttpResponse) -> List<Character>,
    ): CatalogData<List<Character>> = withContext(Dispatchers.Default) {
        // Try the network first. A failed request can fall back to the saved page or card.
        val response = try {
            request()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Throwable) {
            // Ktor 3.1 on JS and Wasm wraps a rejected browser fetch in Error.
            if (failure !is Exception && !(failure is Error && failure.message == "Fail to fetch")) throw failure
            val saved = cache.read(key) ?: throw IllegalStateException("Network request failed", failure)
            return@withContext CatalogData(saved, fromCache = true)
        }
        if (allowMissing && response.status == HttpStatusCode.NotFound) {
            cache.save(key, emptyList())
            return@withContext CatalogData(emptyList())
        }
        check(response.status.isSuccess()) { "HTTP ${response.status.value}" }
        val characters = decode(response)
        cache.save(key, characters)
        CatalogData(characters)
    }

    fun close() = client.close()
}
