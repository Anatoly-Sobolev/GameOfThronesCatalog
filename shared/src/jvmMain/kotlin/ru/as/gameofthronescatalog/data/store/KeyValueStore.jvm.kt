package ru.`as`.gameofthronescatalog.data.store

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption.*
import java.security.MessageDigest
import java.util.HexFormat

class FileKeyValueStore(private val directory: Path) : KeyValueStore {
    private fun path(key: String): Path {
        val digest = MessageDigest.getInstance("SHA-256").digest(key.toByteArray())
        return directory.resolve(HexFormat.of().formatHex(digest))
    }

    override fun read(key: String): String? {
        val file = path(key)
        return if (Files.isRegularFile(file)) Files.readString(file) else null
    }

    override fun write(key: String, value: String) {
        Files.createDirectories(directory)
        val pending = Files.createTempFile(directory, "write-", ".tmp")
        try {
            Files.writeString(pending, value)
            try {
                Files.move(pending, path(key), ATOMIC_MOVE, REPLACE_EXISTING)
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(pending, path(key), REPLACE_EXISTING)
            }
        } finally {
            Files.deleteIfExists(pending)
        }
    }
}

@Composable
actual fun rememberKeyValueStore(): KeyValueStore = remember {
    FileKeyValueStore(Path.of(System.getProperty("user.home"), ".got-catalog"))
}
