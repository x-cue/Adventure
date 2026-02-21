package me.xcue.lib.data.configuration.sources

import me.xcue.lib.FileUtils
import me.xcue.lib.data.configuration.sources.ConfigSource
import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.Plugin
import java.io.File

class FileConfigSource(
    private val fileName: String,
    private val plugin: Plugin
) : ConfigSource() {

    private var source: FileConfiguration = YamlConfiguration()

    override fun reload() {
        val file: File = FileUtils.load(fileName, plugin)
        source = YamlConfiguration.loadConfiguration(file)
    }

    override fun <T : Any> getObject(path: String, clazz: Class<T>): T? {
        ensureLoaded()
        return source.getObject(path, clazz)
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
}