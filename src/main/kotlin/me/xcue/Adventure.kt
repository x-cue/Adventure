package me.xcue

import me.xcue.commands.AdventureCommand
import me.xcue.commands.AdventureReloadCommand
import me.xcue.config.ConfigManager
import me.xcue.util.AdventureLog
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class Adventure : JavaPlugin() {
    override fun onEnable() {
        AdventureLog.logger = logger
        ConfigManager(this).reload()

        registerCommands()
    }

    override fun onDisable() {
        // Plugin shutdown logic

    }

    private fun registerCommands() {
        val adventureCommand = AdventureCommand(this)
        adventureCommand.addCommand(AdventureReloadCommand(this))

        Bukkit.getPluginCommand("adventure")?.setExecutor(adventureCommand)
    }
}
