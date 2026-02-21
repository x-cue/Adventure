package me.xcue.config

import me.xcue.lib.data.configuration.Config

abstract class ConfigModel(protected val config: Config) {
    abstract fun load()
}