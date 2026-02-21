package me.xcue.config.models

data class GameplaySettings(
    val bossbarEnabled: Boolean = true,
    val resetChestOnDisconnect: Boolean = true,
    val resetChestOnWorldChange: Boolean = true
)