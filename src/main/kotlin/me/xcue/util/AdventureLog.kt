package me.xcue.util

import java.util.logging.Logger

object AdventureLog {
    var logger: Logger? = null

    fun info(str: String) {
        logger?.info(str)
    }

    fun warn(str: String) {
        logger?.warning(str)
    }

    fun error(str: String) {
        logger?.severe(str)
    }
}