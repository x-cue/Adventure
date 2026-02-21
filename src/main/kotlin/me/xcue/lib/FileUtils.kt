package me.xcue.lib

import org.bukkit.plugin.Plugin
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.logging.Level

object FileUtils {
    fun copy(input: InputStream, target: File) {
        try {
            target.parentFile?.mkdirs()
            input.use { stream ->
                Files.copy(stream, target.toPath(), StandardCopyOption.REPLACE_EXISTING)
            }
        } catch (ex: IOException) {
            throw RuntimeException("Failed to copy resource to ${target.path}", ex)
        }
    }

    fun mkdirs(dir: File) {
        if (!dir.exists() && !dir.mkdirs()) {
            throw IllegalStateException("Failed to create directory: ${dir.path}")
        }
    }

    /**
     * Ensures a resource-backed file exists in the plugin data folder.
     */
    fun load(fileName: String, plugin: Plugin): File {
        val file = File(plugin.dataFolder, fileName)

        if (!file.exists()) {
            try {
                file.parentFile?.mkdirs()
                plugin.saveResource(fileName, false)
            } catch (ex: Exception) {
                plugin.logger.log(Level.SEVERE, "Error creating file $fileName", ex)
                throw RuntimeException("Failed to load resource: $fileName", ex)
            }
        }

        return file
    }
}