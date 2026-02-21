package me.xcue

import me.xcue.config.ConfigManager
import me.xcue.lib.data.configuration.Config
import me.xcue.util.AdventureLog
import org.bukkit.plugin.java.JavaPlugin

class Adventure : JavaPlugin() {
    override fun onEnable() {
        AdventureLog.logger = logger
        ConfigManager(this).reload()

    }

    override fun onDisable() {
        // Plugin shutdown logic

    }
}
