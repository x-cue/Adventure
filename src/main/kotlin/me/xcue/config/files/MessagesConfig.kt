package me.xcue.config.files

import me.xcue.config.ConfigModel
import me.xcue.config.get
import me.xcue.config.models.BaseCommandMessages
import me.xcue.config.models.CommandMessages
import me.xcue.lib.MessageUtil
import me.xcue.lib.data.configuration.Config

class MessagesConfig(config: Config) : ConfigModel(config) {
    val commands = Commands()

    class Commands() {
        var base: BaseCommandMessages = BaseCommandMessages()
            internal set
        var reload: CommandMessages = CommandMessages()
            internal set
    }

    override fun load() {
        loadCommands()
    }

    private fun loadCommands() {
        loadCommandBase()
        loadCommandReload()
    }

    private fun loadCommandReload() {
        val success = config.get<String>("messages.commands.reload.success")?.let { MessageUtil.toComponent(it) }
            ?: commands.reload.success
        val usage =
            config.get<String>("messages.commands.reload.usage")?.let { MessageUtil.toComponent(it) }
                ?: commands.reload.usage

        commands.reload = CommandMessages(
            usage = usage,
            success = success
        )
    }

    private fun loadCommandBase() {
        val permission = config.get<String>("messages.commands.permission")?.let { MessageUtil.toComponent(it) }
            ?: commands.base.permission
        val usage =
            config.get<String>("messages.commands.usage")?.let { MessageUtil.toComponent(it) } ?: commands.base.usage
        val sender =
            config.get<String>("messages.commands.sender")?.let { MessageUtil.toComponent(it) } ?: commands.base.sender

        commands.base = BaseCommandMessages(
            permission = permission,
            sender = sender,
            usage = usage
        )
    }
}