package me.xcue.config.files

import me.xcue.animation.ParticleAnimation
import me.xcue.config.ConfigModel
import me.xcue.config.getOrDefault
import me.xcue.config.models.ChestGlobals
import me.xcue.config.models.ChestStats
import me.xcue.lib.data.configuration.Config
import me.xcue.util.AdventureLog

class ChestConfig(config: Config, private val rarityConfig: RarityConfig) : ConfigModel(config) {
    var globals: ChestGlobals = ChestGlobals()
        private set

    var byRarity: Map<String, ChestStats> = mapOf()
        private set

    override fun load() {
        globals = ChestGlobals(
            lifetimeTicks = config.getOrDefault("chests.globals.lifetime_ticks", globals.lifetimeTicks),
            lootableAfterTicks = config.getOrDefault("chests.globals.lootable_after_ticks", globals.lootableAfterTicks),
            despawnWhenEmpty = config.getOrDefault("chests.globals.despawn_when_empty", globals.despawnWhenEmpty),
            particleAnimation = config.getOrDefault("chests.globals.particle_animation", globals.particleAnimation),
            spawnSound = config.getOrDefault("chests.globals.spawn_sound", globals.spawnSound),
            breakSound = config.getOrDefault("chests.globals.break_sound", globals.breakSound),
            rollWeight = config.getOrDefault("chests.globals.roll_weight", globals.rollWeight),
        )

        val rarityNames = config.getOrDefault<Map<String, Any>>("chests.rarities", mapOf())
        val rarities = mutableMapOf<String, ChestStats>()
        for (rarityName in rarityNames.keys) {
            val upper = rarityName.uppercase()
            if (upper !in rarityConfig.rarities) {
                AdventureLog.warn("Unknown rarity '$rarityName' in chest config")
                continue
            }

            val paS = config.getOrDefault("chests.rarities.$upper.particle_animation", "OSCILLATING")
            val particleAnimation = try {
                ParticleAnimation.valueOf(paS.uppercase())
            } catch (_: IllegalArgumentException) {
                AdventureLog.warn("Invalid particle_animation for '$upper': '${paS.uppercase()}' ")
                ParticleAnimation.OSCILLATING
            }

            rarities[upper] = ChestStats(
                config.getOrDefault("chests.rarities.$upper.spawn_sound", globals.spawnSound),
                config.getOrDefault("chests.rarities.$upper.break_sound", globals.breakSound),
                config.getOrDefault("chests.rarities.$upper.roll_weight", globals.rollWeight),
                particleAnimation
            )
        }

        byRarity = rarities
    }
}