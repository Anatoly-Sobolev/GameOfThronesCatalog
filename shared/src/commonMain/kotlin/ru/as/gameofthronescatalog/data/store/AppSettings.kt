package ru.`as`.gameofthronescatalog.data.store

import ru.`as`.gameofthronescatalog.AppLanguage

class AppSettings(private val store: KeyValueStore) {
    var language: AppLanguage
        get() = AppLanguage.fromTag(store.read("language"))
        set(value) = store.write("language", value.tag)

    var dark: Boolean
        get() = store.read("theme") == "dark"
        set(value) = store.write("theme", if (value) "dark" else "light")
}
