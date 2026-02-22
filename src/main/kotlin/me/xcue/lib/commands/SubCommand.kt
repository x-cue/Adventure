package me.xcue.lib.commands

import org.bukkit.plugin.java.JavaPlugin

abstract class SubCommand(
    plugin: JavaPlugin,
    name: String,
    config: CommandConfig = CommandConfig()
) : AbstractCommand(plugin, name, config)