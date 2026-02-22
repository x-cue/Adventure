package me.xcue.config

import me.xcue.config.files.ChestConfig
import me.xcue.config.files.GlobalConfig
import me.xcue.config.files.MessagesConfig
import me.xcue.config.files.MobConfig
import me.xcue.config.files.RarityConfig
import me.xcue.lib.data.configuration.Config
import me.xcue.lib.data.configuration.sources.FileConfigSource
import me.xcue.util.AdventureLog
import org.bukkit.plugin.java.JavaPlugin

class ConfigManager(plugin: JavaPlugin) {
    companion object {
        val instance: ConfigManager
            get() = _instance ?: error("ConfigManager accessed before initialization")

        private var _instance: ConfigManager? = null
    }

    init {
        check(_instance == null) {
            "ConfigManager initialized twice... this should not happen."
        }

        _instance = this
    }

    private val config = Config()

    init {
        config.addSource(FileConfigSource("config.yml", plugin))
        config.addSource(FileConfigSource("rarities.yml", plugin))
        config.addSource(FileConfigSource("mobs.yml", plugin))
        config.addSource(FileConfigSource("chests.yml", plugin))
        config.addSource(FileConfigSource("zones.yml", plugin))
        config.addSource(FileConfigSource("messages.yml", plugin))
    }

    val messages = MessagesConfig(config)
    val globals = GlobalConfig(config)
    val rarities = RarityConfig(config)
    val chests = ChestConfig(config, rarities)
    val mobs = MobConfig(config, rarities)

    fun reload() {
        AdventureLog.info("Loading config values into memory...")
        config.reload()
        AdventureLog.info("Loading messages...")
        messages.load()
        AdventureLog.info("Loading globals...")
        globals.load()
        AdventureLog.info("Loading rarities...")
        rarities.load()
        AdventureLog.info("Loading mobs...")
        mobs.load()
        AdventureLog.info("Loading chests...")
        chests.load()
        AdventureLog.info("Done!")
    }
}