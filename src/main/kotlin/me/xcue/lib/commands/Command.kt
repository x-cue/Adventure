package me.xcue.lib.commands

import me.xcue.lib.TabCompleterUtils
import net.kyori.adventure.text.Component
import org.bukkit.command.*
import org.bukkit.command.Command
import org.bukkit.plugin.java.JavaPlugin

abstract class Command(
    plugin: JavaPlugin,
    name: String,
    config: CommandConfig = CommandConfig()
) : AbstractCommand(plugin, name, config), CommandExecutor, TabCompleter {

    private val subCommands = mutableMapOf<String, AbstractCommand>()

    fun addCommand(command: SubCommand) {
        subCommands[command.name.lowercase()] = command
    }

    final override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<String>
    ): Boolean {

        val arg1 = args.firstOrNull()?.lowercase()
        val finalCmd = subCommands[arg1] ?: this

        if (!finalCmd.hasPermission(sender)) {
            send(sender, getPermissionMsg())
            return false
        }

        if (!finalCmd.isValidSender(sender)) {
            send(sender, getInvalidSenderMsg())
            return false
        }

        val trimmedArgs =
            if (arg1 == finalCmd.name.lowercase()) args.drop(1).toTypedArray()
            else args

        if (trimmedArgs.size < finalCmd.configData.minArgs ||
            trimmedArgs.size > finalCmd.configData.maxArgs
        ) {
            send(sender, getUsageMsg())
            return false
        }

        return when (finalCmd.execute(sender, trimmedArgs)) {
            CommandResult.SUCCESS -> true
            CommandResult.USAGE -> {
                send(sender, getUsageMsg()); false
            }

            CommandResult.PERMISSION -> {
                send(sender, getPermissionMsg()); false
            }

            CommandResult.SENDER -> {
                send(sender, getInvalidSenderMsg()); false
            }

            CommandResult.FAILURE -> false
        }
    }

    protected abstract fun getPermissionMsg(): Component
    protected abstract fun getInvalidSenderMsg(): Component
    protected abstract fun getUsageMsg(): Component

    override fun tabComplete(sender: CommandSender, args: Array<String>): List<String> {
        if (!hasPermission(sender)) return emptyList()

        val arg1 = args.firstOrNull()?.lowercase() ?: return emptyList()

        if (args.size == 1) {
            val subs = subCommands.values
                .filter { it.hasPermission(sender) }
                .map { it.name }

            return TabCompleterUtils.filterMatches(arg1, subs + tabComplete(sender, args), true)
        }

        val finalCmd = subCommands[arg1] ?: return emptyList()
        return finalCmd.tabComplete(sender, args.drop(1).toTypedArray())
    }
}