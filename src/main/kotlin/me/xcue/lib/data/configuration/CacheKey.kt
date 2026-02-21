package me.xcue.lib.data.configuration

internal data class CacheKey(
    val path: String,
    val type: Class<*>
)