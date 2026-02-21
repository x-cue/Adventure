package me.xcue.config.models.mobs

data class MobStats(
    val health: Double,
    val damage: Double,
    val points: Int,
    val glow: Boolean,
    val spawn: MobSpawn = MobSpawn(),
    val captainLoot: CaptainLoot = CaptainLoot(),
    val customEffects: List<String> = emptyList()
)
