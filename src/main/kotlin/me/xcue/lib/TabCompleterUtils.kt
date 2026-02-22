package me.xcue.lib

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import java.util.Locale

object TabCompleterUtils {
    fun matchOnlinePlayers(query: String, startsWith: Boolean): List<String> {
        val lowerQuery = query.lowercase(Locale.ROOT)

        return Bukkit.getOnlinePlayers()
            .asSequence()
            .map(Player::getName)
            .filter { name ->
                val lower = name.lowercase(Locale.ROOT)
                if (startsWith) lower.startsWith(lowerQuery)
                else lower.contains(lowerQuery)
            }
            .toList()
    }

    fun filterMatches(query: String, values: List<String>, startsWith: Boolean): List<String> {
        val lowerQuery = query.lowercase(Locale.ROOT)

        return values.filter { value ->
            val lower = value.lowercase(Locale.ROOT)
            if (startsWith) lower.startsWith(lowerQuery)
            else lower.contains(lowerQuery)
        }
    }

    inline fun <reified T : Enum<T>> enumNames(): List<String> =
        enumValues<T>().asList().map { it.name }

    fun range(min: Int, max: Int): List<String> =
        (min until max).map(Int::toString)

    fun range(max: Int): List<String> =
        (0 until max).map(Int::toString)
}