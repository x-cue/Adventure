package me.xcue.config.models.mobs

data class MobGlobals(
    val glow: Boolean = true,
    val spawnSound: String = "BELL",
    val captainLootWeightModifier: Double = 1.0,
    val captainLootCount: Int = 5,
    val captainSpawnChance: Double = 1.0
)