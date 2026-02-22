package me.xcue.lib

import org.bukkit.ChatColor
import java.util.Locale

object TextUtils {
    fun capitalizeFirst(text: String): String {
        if (text.isEmpty()) return text
        return text.replaceFirstChar { it.uppercase(Locale.ROOT) }
    }

    fun toTitleCase(str: String, delim: Char = ' '): String =
        str.split(delim)
            .joinToString(" ") { word ->
                word.lowercase(Locale.ROOT)
                    .replaceFirstChar { it.uppercase(Locale.ROOT) }
            }

    fun translateColor(str: String, pref: Char): String =
        ChatColor.translateAlternateColorCodes(pref, str)

    fun translateColor(str: String): String =
        translateColor(str, '&')
}