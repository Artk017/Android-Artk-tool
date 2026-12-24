package com.artk.tool.ui.coui

import android.content.Context
import com.artk.tool.R
import java.security.MessageDigest

/**
 * 硬编码中文文案 → Android 字符串资源的薄桥接层。
 *
 * 翻译全部放在 values / values-en / values-zh-rTW 的 strings_ui.xml 中，
 * 由 attachBaseContext 设置的 Configuration.locale 自动选择；这里不保存任何译文，
 * 只把句子映射成脚本生成的资源名，未收录（如动态拼接句）原样返回。
 *
 * 资源名 → id 在进程启动时一次性从 [R.string] 反射建表（并在 App 空闲期预热）：
 * 早期实现对每条新文案调用 `Resources.getIdentifier`，首次进入某个页面会集中做几十次
 * native 资源表查找，正好落在页面切换动画的首帧里造成掉帧，第二次进入因缓存命中而流畅。
 */
object L10n {

    private val ids: Map<String, Int> by lazy {
        runCatching {
            R.string::class.java.declaredFields.mapNotNull { field ->
                runCatching { field.getInt(null) }.getOrNull()?.let { field.name to it }
            }.toMap()
        }.getOrDefault(emptyMap())
    }

    /** App 空闲期调用，把反射建表成本移出页面动画首帧。 */
    fun prewarm() {
        ids.size
    }

    fun of(context: Context, text: String): String {
        if (!text.any { it in '\u4e00'..'\u9fff' }) return text
        val id = ids[resourceName(text)] ?: return text
        return if (id != 0) runCatching { context.getString(id) }.getOrDefault(text) else text
    }

    private fun resourceName(text: String): String {
        val hex = MessageDigest.getInstance("MD5")
            .digest(text.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        return "s_" + hex.take(10)
    }
}
