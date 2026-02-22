package me.xcue.lib.data.configuration

import me.xcue.config.get
import me.xcue.lib.data.configuration.sources.ConfigSource

class Config {

    // Ordered sources (first wins)
    private val sources = mutableListOf<ConfigSource>()

    // Typed cache
    private val cache = mutableMapOf<CacheKey, Any?>()

    /**
     * Reload all sources and clear cache.
     */
    fun reload() {
        cache.clear()
        sources.forEach { it.reload() }
    }

    /**
     * Add a source with optional priority.
     * Lower index = higher priority.
     */
    fun addSource(source: ConfigSource, index: Int? = null) {
        if (index == null) {
            sources.add(source)
        } else {
            sources.add(index.coerceIn(0, sources.size), source)
        }
    }

    fun removeSource(source: ConfigSource): Boolean {
        return sources.remove(source)
    }

    /**
     * Typed fetch (nullable).
     */
    fun <T : Any> get(path: String, clazz: Class<T>): T? {
        val key = CacheKey(path, clazz)

        @Suppress("UNCHECKED_CAST")
        cache[key]?.let { return it as T? }

        val value = resolve(path, clazz)
        cache[key] = value
        return value
    }

    fun <T : Any> getOrDefault(path: String, clazz: Class<T>, def: T): T {
        return get(path, clazz) ?: def
    }

    /**
     * Internal resolution across sources.
     */
    private fun <T : Any> resolve(path: String, clazz: Class<T>): T? {
        for (source in sources) {
            if (source.isSet(path)) {
                return source.getObject(path, clazz)
            }
        }
        return null
    }
}