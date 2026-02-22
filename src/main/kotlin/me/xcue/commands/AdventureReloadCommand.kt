package me.xcue.commands

import me.xcue.config.ConfigManager
import me.xcue.constants.Permission
import me.xcue.lib.commands.CommandConfig
import me.xcue.lib.commands.CommandResult
import me.xcue.lib.commands.SubCommand
import net.kyori.adventure.text.Component
import org.bukkit.command.CommandSender
import org.bukkit.plugin.java.JavaPlugin

class AdventureReloadCommand(plugin: JavaPlugin) : SubCommand(plugin, "reload", CommandConfig()) {
    override fun getPermission(): String {
        return Permission.RELOAD.node
    }

    override fun execute(
        sender: CommandSender,
        args: Array<String>
    ): CommandResult {
        ConfigManager.instance.reload()

        send(sender, ConfigManager.instance.messages.commands.reload.success)

        return CommandResult.SUCCESS
    }

    override fun tabComplete(
        sender: CommandSender,
        args: Array<String>
    ): List<String> {
        return listOf()
    }

    override fun getUsageMsg(): Component {
        return ConfigManager.instance.messages.commands.reload.usage
    }
}