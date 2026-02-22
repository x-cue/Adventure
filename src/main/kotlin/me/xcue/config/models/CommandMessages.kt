package me.xcue.config.models

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextComponent

data class CommandMessages(
    val usage: TextComponent = Component.text("MESSAGE NOT SET"),
    val success: TextComponent = Component.text("MESSAGE NOT SET")
)
