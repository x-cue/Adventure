package me.xcue.lib.data.configuration.sources

abstract class ConfigSource {

    /**
     * Returns the value at [path] or null if missing or wrong type.
     */
    abstract fun <T : Any> getObject(path: String, clazz: Class<T>): T?

    /**
     * Whether this source contains the path.
     */
    abstract fun isSet(path: String): Boolean

    /**
     * Reload underlying data.
     */
    abstract fun reload()
}