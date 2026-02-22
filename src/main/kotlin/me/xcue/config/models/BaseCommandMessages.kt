package me.xcue.config.models

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextComponent

data class BaseCommandMessages(
    val permission: TextComponent = Component.text("MESSAGE NOT SET"),
    val sender: TextComponent = Component.text("MESSAGE NOT SET"),
    val usage: TextComponent = Component.text("MESSAGE NOT SET")
)