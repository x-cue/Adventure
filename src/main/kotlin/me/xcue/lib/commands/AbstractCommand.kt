package me.xcue.lib.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
import org.bukkit.command.CommandSender
import org.bukkit.plugin.java.JavaPlugin

abstract class AbstractCommand(
    protected val plugin: JavaPlugin,
    val name: String,
    val configData: CommandConfig = CommandConfig()
) {
    abstract fun getPermission(): String

    fun hasPermission(sender: CommandSender): Boolean {
        val perm = getPermission()
        return perm.isEmpty()
                || (configData.allowOpOverride && sender.isOp)
                || sender.hasPermission(perm)
    }

    fun isValidSender(sender: CommandSender): Boolean {
        val required = configData.requiredSender ?: return true
        return required.isInstance(sender)
    }

    @Suppress("UNCHECKED_CAST")
    protected fun <T : CommandSender> castSender(sender: CommandSender): T {
        val required = configData.requiredSender
            ?: error("No requiredSender configured for command '$name'")

        if (!required.isInstance(sender)) {
            throw IllegalStateException(
                "Command '$name' expected sender ${required.simpleName} but got ${sender::class.simpleName}"
            )
        }

        return sender as T
    }

    protected fun sendMsg(sender: CommandSender, msg: String) {
        val component = LegacyComponentSerializer.legacyAmpersand().deserialize(msg)
        sender.sendMessage(component)
    }

    protected fun send(sender: CommandSender, component: Component) {
        sender.sendMessage(component)
    }

    abstract fun execute(sender: CommandSender, args: Array<String>): CommandResult

    /**
     * Lowest-level of command completion. Should either return an empty list, or specific args that do not map to sub-commands.
     */
    abstract fun tabComplete(sender: CommandSender, args: Array<String>): List<String>

    abstract fun getUsageMsg(): Component
}