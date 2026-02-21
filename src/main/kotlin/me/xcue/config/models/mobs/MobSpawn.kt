package me.xcue.config.models.mobs

import me.xcue.mobs.SpawnMethod

data class MobSpawn(
    val method: SpawnMethod = SpawnMethod.GROUP,
    val min: Int = 1,
    val max: Int = 1,
    val sound: String = "BELL",
    val captainChance: Double = 1.0,
    val chance: Double = 1.0 // for OVERRIDE_SINGLE / ADD_SINGLE
)