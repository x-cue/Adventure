package me.xcue.config.models

import me.xcue.animation.ParticleAnimation

data class ChestGlobals(
    val lifetimeTicks: Int = 1200,
    val lootableAfterTicks: Int = 100,
    val despawnWhenEmpty: Boolean = true,
    val particleAnimation: ParticleAnimation = ParticleAnimation.OSCILLATING,
    val spawnSound: String = "CHEST_OPEN",
    val breakSound: String = "CHEST_CLOSE",
    val rollWeight: Int = 50
)
