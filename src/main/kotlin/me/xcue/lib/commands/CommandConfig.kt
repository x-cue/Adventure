package me.xcue.lib.commands

import org.bukkit.command.CommandSender
import kotlin.reflect.KClass

data class CommandConfig(
    /**
     * Specific type of CommandSender allowed to execute this command
     */
    val requiredSender: KClass<out CommandSender>? = null,

    /**
     * Whether OP players can execute it without the specific permission node
     */
    val allowOpOverride: Boolean = false,

    /**
     * Minimum arguments required
     */
    val minArgs: Int = 0,

    /**
     * Maximum arguments allowed (unbounded by default)
     */
    val maxArgs: Int = Int.MAX_VALUE,
) {
    init {
        require(minArgs >= 0) { "minArgs cannot be negative" }
        require(maxArgs >= 0) { "maxArgs cannot be negative" }
        require(minArgs <= maxArgs) {
            "minArgs ($minArgs) cannot be greater than maxArgs ($maxArgs)"
        }
    }
}