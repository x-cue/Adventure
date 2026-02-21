package me.xcue.config.models

import me.xcue.animation.ParticleAnimation

data class ChestStats(
    val spawnSound: String,
    val breakSound: String,
    val rollWeight: Int,
    val particleAnimation: ParticleAnimation,
)