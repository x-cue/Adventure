package me.xcue.config.files

import me.xcue.config.ConfigModel
import me.xcue.config.getOrDefault
import me.xcue.lib.data.configuration.Config
import net.kyori.adventure.text.format.NamedTextColor

class RarityConfig(config: Config) : ConfigModel(config) {
    /**
     * Set of registered rarities UPPERCASED
     */
    var rarities: Set<String> = setOf()
        private set

    var rarityColors: Map<String, NamedTextColor> = mapOf()
        private set

    override fun load() {
        val rarityMap = config.getOrDefault("rarities", mapOf<String, Any>())
        rarities = rarityMap.keys.map { it.uppercase() }.toSet()

        val newColors = mutableMapOf<String, NamedTextColor>()
        for (rarity in rarityMap.keys) {
            val upperColor = config.getOrDefault("rarities.$rarity.color", "BLACK").uppercase()
            val color = NamedTextColor.NAMES.valueOr(upperColor, NamedTextColor.BLACK)
            newColors[rarity] = color
        }

        rarityColors = newColors
    }
}