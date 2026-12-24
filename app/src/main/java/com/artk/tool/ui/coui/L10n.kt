package com.artk.tool.ui.coui

import android.content.Context
import java.security.MessageDigest
import java.util.Collections

/**
 * 硬编码中文文案 → Android 字符串资源的薄桥接层。
 *
 * 翻译全部放在 values / values-en / values-zh-rTW 的 strings_ui.xml 中，
 * 由 attachBaseContext 设置的 Configuration.locale 自动选择；这里不保存任何译文，
 * 只把句子映射成脚本生成的资源名并缓存 id，未收录（如动态拼接句）原样返回。
 */
object L10n {

    private val ids = Collections.synchronizedMap(HashMap<String, Int>())

    fun of(context: Context, text: String): String {
        if (!text.any { it in '\u4e00'..'\u9fff' }) return text
        val key = resourceName(text)
        val id = ids[key] ?: context.resources
            .getIdentifier(key, "string", context.packageName)
            .also { ids[key] = it }
        return if (id != 0) runCatching { context.getString(id) }.getOrDefault(text) else text
    }

    private fun resourceName(text: String): String {
        val hex = MessageDigest.getInstance("MD5")
            .digest(text.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        return "s_" + hex.take(10)
    }
}
