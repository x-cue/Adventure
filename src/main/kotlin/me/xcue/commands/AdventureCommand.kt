package me.xcue.commands

import me.xcue.config.ConfigManager
import me.xcue.constants.Permission
import me.xcue.lib.commands.Command
import me.xcue.lib.commands.CommandConfig
import me.xcue.lib.commands.CommandResult
import net.kyori.adventure.text.Component
import org.bukkit.command.CommandSender
import org.bukkit.plugin.java.JavaPlugin

class AdventureCommand(plugin: JavaPlugin) : Command(plugin, "adventure", CommandConfig(minArgs = 1, maxArgs = 1)) {
    override fun getPermissionMsg(): Component {
        return ConfigManager.instance.messages.commands.base.permission
    }

    override fun getInvalidSenderMsg(): Component {
        return ConfigManager.instance.messages.commands.base.sender
    }

    override fun getUsageMsg(): Component {
        return ConfigManager.instance.messages.commands.base.usage
    }

    override fun getPermission(): String {
        return Permission.BASE.node
    }

    override fun execute(
        sender: CommandSender,
        args: Array<String>
    ): CommandResult {
        TODO("Not yet implemented")
    }

    override fun tabComplete(
        sender: CommandSender,
        args: Array<String>
    ): List<String> {
        return listOf()
    }
}