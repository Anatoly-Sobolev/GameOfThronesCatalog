@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package ru.`as`.gameofthronescatalog

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import ru.`as`.gameofthronescatalog.navigation.Navigator
import ru.`as`.gameofthronescatalog.navigation.catalogAddress
import ru.`as`.gameofthronescatalog.navigation.screensForAddress

private fun currentHash(): String = js("window.location.hash")
private fun pushAddress(address: String) {
    js("history.pushState({catalogParent: location.hash || '#/'}, '', address)")
}
private fun backTo(address: String) {
    js("if (history.state && history.state.catalogParent === address) history.back(); else history.replaceState(null, '', address)")
}
private fun observeAddress(callback: () -> Unit) {
    js("window.addEventListener('popstate', callback); window.addEventListener('hashchange', callback)")
}

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val navigator = Navigator(screensForAddress(currentHash())) { stack, back ->
        val address = catalogAddress(stack)
        if (back) backTo(address) else pushAddress(address)
    }
    observeAddress { navigator.restore(screensForAddress(currentHash())) }
    ComposeViewport { App(navigator) }
}
