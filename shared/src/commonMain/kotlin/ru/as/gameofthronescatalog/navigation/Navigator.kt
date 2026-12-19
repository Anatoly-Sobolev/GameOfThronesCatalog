package ru.`as`.gameofthronescatalog.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.`as`.gameofthronescatalog.Screen

class Navigator(
    initial: List<Screen> = listOf(Screen.List),
    private val addressChanged: (List<Screen>, Boolean) -> Unit = { _, _ -> },
) {
    private val _backStack = MutableStateFlow(initial)
    val backStack = _backStack.asStateFlow()

    fun open(screen: Screen) {
        val stack = _backStack.value
        if (stack.last() == screen) return
        _backStack.value = stack + screen
        addressChanged(_backStack.value, false)
    }

    fun back() {
        val stack = _backStack.value
        if (stack.size == 1) return
        _backStack.value = stack.dropLast(1)
        addressChanged(_backStack.value, true)
    }

    fun restore(stack: List<Screen>) {
        _backStack.value = stack
    }
}
