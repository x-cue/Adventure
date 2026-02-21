package me.xcue.config

import me.xcue.lib.data.configuration.Config
import me.xcue.util.AdventureLog

inline fun <reified T : Any> Config.get(path: String): T? {
    return get(path, T::class.java)
}

inline fun <reified T : Any> Config.getOrDefault(path: String, def: T): T {
    val value = get(path, T::class.java)

    if (value != null) return value

    AdventureLog.warn("Missing config key '$path' using default '$def'")
    return def
}