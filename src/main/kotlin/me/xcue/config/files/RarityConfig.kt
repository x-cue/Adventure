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
        val rarityMap = config.getOrDefault("rarities", mapOf<String, String>())
        rarities = rarityMap.keys.map { it.uppercase() }.toSet()

        val newColors = mutableMapOf<String, NamedTextColor>()
        for (entry in rarityMap.entries) {
            val color = NamedTextColor.NAMES.valueOr(entry.value.uppercase(), NamedTextColor.BLACK)
            newColors[entry.key.uppercase()] = color
        }

        rarityColors = newColors
    }
}