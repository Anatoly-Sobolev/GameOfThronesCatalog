package ru.`as`.gameofthronescatalog.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.`as`.gameofthronescatalog.Screen

class Navigator {
    private val _backStack = MutableStateFlow<List<Screen>>(listOf(Screen.List))
    val backStack = _backStack.asStateFlow()

    fun open(screen: Screen) {
        _backStack.update { if (it.last() == screen) it else it + screen }
    }

    fun back() {
        _backStack.update { stack ->
            if (stack.size > 1) stack.dropLast(1) else stack
        }
    }
}
