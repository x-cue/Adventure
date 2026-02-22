package me.xcue.lib.data.configuration.sources

import me.xcue.lib.FileUtils
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.configuration.MemorySection
import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.Plugin
import java.io.File

class FileConfigSource(
    private val fileName: String,
    private val plugin: Plugin
) : ConfigSource() {

    private lateinit var source: FileConfiguration

    override fun reload() {
        val file: File = FileUtils.load(fileName, plugin)
        source = YamlConfiguration.loadConfiguration(file)
    }

    override fun <T : Any> getObject(path: String, clazz: Class<T>): T? {
        ensureLoaded()
        val value = source.get(path) ?: return null

        @Suppress("UNCHECKED_CAST")
        return when {
            // Auto-convert MemorySection -> Map<String, Any> if requested
            value is MemorySection && clazz == Map::class.java -> memorySectionToMap(value) as T
            clazz.isInstance(value) -> value as T
            else -> null
        }
    }

    override fun isSet(path: String): Boolean {
        ensureLoaded()
        return source.isSet(path)
    }

    private fun ensureLoaded() {
        check(::source.isInitialized) {
            "FileConfigSource for '$fileName' accessed before reload()"
        }
    }

    private fun memorySectionToMap(section: ConfigurationSection): Map<String, Any> {
        return section.getKeys(false).associateWith { key ->
            when (val child = section.get(key)) {
                is ConfigurationSection -> memorySectionToMap(child)
                else -> child!!
            }
        }
    }
}