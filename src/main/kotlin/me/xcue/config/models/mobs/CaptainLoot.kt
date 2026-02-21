package me.xcue.config.models.mobs

data class CaptainLoot(
    val itemCount: Int = 1,
    val rarities: List<String> = emptyList(),
    val weightModifier: Double = 0.0
)
