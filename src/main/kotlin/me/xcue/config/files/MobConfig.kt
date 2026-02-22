package me.xcue.config.files

import me.xcue.config.ConfigModel
import me.xcue.config.getOrDefault
import me.xcue.config.models.mobs.CaptainLoot
import me.xcue.config.models.mobs.MobGlobals
import me.xcue.config.models.mobs.MobSpawn
import me.xcue.config.models.mobs.MobStats
import me.xcue.lib.data.configuration.Config
import me.xcue.mobs.SpawnMethod
import me.xcue.util.AdventureLog

class MobConfig(config: Config, private val rarityConfig: RarityConfig) : ConfigModel(config) {
    companion object {
        const val DEFAULT_HEALTH = 20.0
        const val DEFAULT_DAMAGE = 2.0
        const val DEFAULT_POINTS = 0
    }

    var byRarity = mapOf<String, MobStats>()
        private set

    var globals: MobGlobals = MobGlobals()
        private set

    override fun load() {
        globals = MobGlobals(
            glow = config.getOrDefault("mobs.globals.glow", globals.glow),
            spawnSound = config.getOrDefault("mobs.globals.spawn_sound", globals.spawnSound),
            captainLootWeightModifier = config.getOrDefault(
                "mobs.globals.captain_loot_weight_modifier",
                globals.captainLootWeightModifier
            ),
            captainLootCount = config.getOrDefault("mobs.globals.captain_loot_count", globals.captainLootCount),
            captainSpawnChance = config.getOrDefault("mobs.globals.captain_spawn_chance", globals.captainSpawnChance)
        )

        val rarityNames = config.getOrDefault<Map<String, Any>>("mobs.rarities", mapOf())
        val rarities = mutableMapOf<String, MobStats>()
        for (rarityName in rarityNames.keys) {
            val upper = rarityName.uppercase()
            if (upper !in rarityConfig.rarities) {
                AdventureLog.warn("Unknown rarity '$rarityName' in mobs config")
                continue
            }

            val methodStr = config.get("mobs.rarities.$upper.spawn.method", String::class.java)
            val method = try {
                SpawnMethod.valueOf(methodStr?.uppercase() ?: "GROUP")
            } catch (_: IllegalArgumentException) {
                AdventureLog.warn("Invalid spawn method for $upper: '$methodStr'")
                SpawnMethod.GROUP
            }
            val spawnData = MobSpawn(
                method,
                min = config.getOrDefault("mobs.rarities.$upper.spawn.min", 1),
                max = config.getOrDefault("mobs.rarities.$upper.spawn.max", 1),
                sound = config.getOrDefault("mobs.rarities.$upper.spawn.sound", globals.spawnSound),
                captainChance = config.getOrDefault(
                    "mobs.rarities.$upper.spawn.captain_chance",
                    globals.captainSpawnChance
                ),
                chance = config.getOrDefault("mobs.rarities.$upper.spawn.chance", 1.0)
            )

            val captainLoot = CaptainLoot(
                itemCount = config.getOrDefault(
                    "mobs.rarities.$upper.captain_loot.item_count",
                    globals.captainLootCount
                ),
                rarities = config.getOrDefault("mobs.rarities.$upper.captain_loot.rarities", listOf(upper)),
                weightModifier = config.getOrDefault(
                    "mobs.rarities.$upper.captain_loot.weight_modifier",
                    globals.captainLootWeightModifier
                )
            )


            rarities[upper] = MobStats(
                config.getOrDefault("mobs.rarities.$upper.health", DEFAULT_HEALTH),
                config.getOrDefault("mobs.rarities.$upper.damage", DEFAULT_DAMAGE),
                config.getOrDefault("mobs.rarities.$upper.points", DEFAULT_POINTS),
                config.getOrDefault("mobs.rarities.$upper.glow", globals.glow),
                spawnData,
                captainLoot,
                customEffects = config.getOrDefault("mobs.rarities.$upper.custom_effects", emptyList())
            )
        }

        byRarity = rarities
    }
}