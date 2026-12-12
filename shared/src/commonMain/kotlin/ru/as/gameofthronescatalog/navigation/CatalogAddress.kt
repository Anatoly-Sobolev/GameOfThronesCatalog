package ru.`as`.gameofthronescatalog.navigation

import ru.`as`.gameofthronescatalog.Screen

fun catalogAddress(stack: List<Screen>): String = buildString {
    append("#/")
    append(stack.drop(1).joinToString("/") { screen ->
        when (screen) {
            Screen.List -> error("The catalog must be the root")
            Screen.Favorites -> "favorites"
            is Screen.Detail -> "characters/${screen.characterId}"
        }
    })
}

fun screensForAddress(hash: String): List<Screen> {
    val root = listOf(Screen.List)
    val path = hash.removePrefix("#").trim('/')
    if (path.isEmpty()) return root
    val segments = path.split('/').iterator()
    val stack = root.toMutableList<Screen>()
    while (segments.hasNext()) {
        when (segments.next()) {
            "favorites" -> stack.add(Screen.Favorites)
            "characters" -> {
                if (!segments.hasNext()) return root
                val id = segments.next().toIntOrNull()?.takeIf { it > 0 } ?: return root
                stack.add(Screen.Detail(id))
            }
            else -> return root
        }
    }
    return stack
}
