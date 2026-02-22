package me.xcue.lib

import me.xcue.lib.data.configuration.Config
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextComponent
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer

object MessageUtil {
    private var cfg: Config? = null

    private val legacy = LegacyComponentSerializer.legacyAmpersand()
    private val hexPattern = Regex("<#([0-9A-Fa-f]{6})>")

    fun setConfig(newCfg: Config) {
        cfg = newCfg
    }

    private fun <T : Any> getCfg(path: String, clazz: Class<T>, def: T): T {
        val config = requireNotNull(cfg) { "MessageUtil config has not been set." }
        return config.getOrDefault(path, clazz, def)
    }

    fun getMessage(path: String): TextComponent =
        toComponent(getMessageStr(path))

    fun getMessageStr(path: String): String =
        getCfg(path, String::class.java, "")

    fun getMessages(path: String): List<TextComponent> =
        getMessageStrs(path).map(::toComponent)

    @Suppress("UNCHECKED_CAST")
    fun getMessageStrs(path: String): List<String> =
        getCfg(path, List::class.java as Class<List<String>>, emptyList())

    fun toString(component: Component): String =
        legacy.serialize(component)

    fun toComponent(input: String): TextComponent {
        val parsed = parseHex(input)
        val component = legacy.deserialize(parsed)
        return normalizeItalics(component) as TextComponent
    }

    private fun normalizeItalics(component: Component): Component {
        val base =
            if (component.decoration(TextDecoration.ITALIC) == TextDecoration.State.NOT_SET) {
                component.decoration(TextDecoration.ITALIC, false)
            } else component

        return base.children(
            base.children().map(::normalizeItalics)
        )
    }

    private fun parseHex(input: String): String =
        hexPattern.replace(input) { match ->
            "&#${match.groupValues[1]}"
        }
}