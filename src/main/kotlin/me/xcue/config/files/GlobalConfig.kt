package me.xcue.config.files

import me.xcue.config.ConfigModel
import me.xcue.config.getOrDefault
import me.xcue.config.models.GameplaySettings
import me.xcue.lib.data.configuration.Config

class GlobalConfig(config: Config) : ConfigModel(config) {
    /**
     * Set of registered rarities UPPERCASED
     */
    var gameplay: GameplaySettings = GameplaySettings()
        private set

    override fun load() {
        gameplay = GameplaySettings(
            config.getOrDefault("gameplay.bossbar_enabled", true),
            config.getOrDefault("gameplay.reset_chest_on_disconnect", true),
            config.getOrDefault("gameplay.reset_chest_on_world_change", true)
        )
    }
}