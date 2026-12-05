package com.artk.tool.core

import android.content.Context
import android.content.SharedPreferences
import java.io.File
import java.util.concurrent.Executors

/**
 * 模块开关的持久化层。
 *
 * 文件固定为 `artk_module_prefs`，键名规则 `feature_<id>`，与 [Feature.id] 一一对应。
 * Hook 侧通过 [com.artk.tool.entry.HookPrefs] 以 XSharedPreferences 读取同一份数据，
 * 因此文件名与键规则不要在两边单独改动。
 *
 * ── 为什么需要镜像（实测踩坑，勿删）────────────────────────────────────
 * ColorOS / Android 17 上 [Context.getSharedPreferences] 被重定向到
 * `/data/misc/apexdata/<uuid>/prefs/<pkg>/`，而 LSPosed 侧 [XSharedPreferences]
 * 只会去标准路径 `/data/user/0/<pkg>/shared_prefs/` 读取 → 那里是一份陈旧文件，
 * Hook 永远读到"全关"。因此每次写入后都要把当前快照用原始文件 IO 镜像回
 * legacy 路径并放开可读权限（LSPosed 对已启用模块也会放行 SELinux 读取）。
 */
object ModulePrefs {

    const val FILE_NAME = "artk_module_prefs"
    const val KEY_MASTER = "master_enabled"

    /** 用户主动点「检测 root 授权」并通过后的标记；未通过时总开关不允许打开。 */
    const val KEY_ROOT_VERIFIED = "root_verified"

    private const val KEY_PREFIX = "feature_"

    private const val PACKAGE_NAME = "com.artk.tool"
    private const val LEGACY_DIR = "/data/user/0/$PACKAGE_NAME/shared_prefs"

    private val mirrorExecutor = Executors.newSingleThreadExecutor()

    /**
     * 必须用 MODE_WORLD_READABLE 获取（LSPosed New XSharedPreferences 约定）：
     * 声明 xposedsharedprefs 元数据后，LSPosed 会 hook 模块进程的 ContextImpl，
     * 仅当以 MODE_WORLD_READABLE 请求时才把偏好文件放开为宿主可读
     * （SELinux/MLS 一并处理），Hook 侧 XSharedPreferences 才能读到。
     * 模块未激活（或未走 LSPosed 注入）时该模式抛 SecurityException，回落 MODE_PRIVATE。
     */
    fun prefs(context: Context): SharedPreferences = try {
        context.getSharedPreferences(FILE_NAME, Context.MODE_WORLD_READABLE)
    } catch (e: SecurityException) {
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
    }

    fun isMasterEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_MASTER, true)

    fun setMasterEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_MASTER, enabled).apply()
        mirrorForHook(context)
    }

    /** 总开关关闭时，任何功能都视为关闭。 */
    fun isEnabled(context: Context, id: String): Boolean =
        isMasterEnabled(context) && prefs(context).getBoolean(KEY_PREFIX + id, false)

    fun setEnabled(context: Context, id: String, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_PREFIX + id, enabled).apply()
        mirrorForHook(context)
    }

    fun enabledIds(context: Context): Set<String> {
        if (!isMasterEnabled(context)) return emptySet()
        val all = prefs(context).all
        return all.asSequence()
            .filter { (key, value) -> key.startsWith(KEY_PREFIX) && value == true }
            .map { it.key.removePrefix(KEY_PREFIX) }
            .toSet()
    }

    fun enabledCount(context: Context): Int = enabledIds(context).size

    fun isRootVerified(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ROOT_VERIFIED, false)

    fun setRootVerified(context: Context, verified: Boolean) {
        prefs(context).edit().putBoolean(KEY_ROOT_VERIFIED, verified).apply()
        mirrorForHook(context)
    }

    /**
     * 把当前偏好快照镜像到 legacy 路径（后台单线程执行，小文件 IO）。
     * 应用启动时也调一次，保证覆盖安装 / 升级后 Hook 侧立即可读到最新配置。
     */
    fun mirrorForHook(context: Context) {
        val appContext = context.applicationContext
        mirrorExecutor.execute {
            runCatching { writeLegacyMirror(appContext) }
                .onFailure {
                    AppLog.w("ModulePrefs", "偏好镜像写入失败: ${it.message}")
                }
        }
    }

    private fun writeLegacyMirror(context: Context) {
        val snapshot = prefs(context).all
        val dir = File(LEGACY_DIR)
        dir.mkdirs()
        // 目录放开读+执行，LSPosed 宿主进程才能穿透到文件
        dir.setReadable(true, false)
        dir.setExecutable(true, false)

        val target = File(dir, "$FILE_NAME.xml")
        val tmp = File(dir, "$FILE_NAME.xml.mirror.tmp")
        tmp.bufferedWriter(Charsets.UTF_8).use { w ->
            w.write("<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n")
            w.write("<map>\n")
            for ((key, value) in snapshot.entries.sortedBy { it.key }) {
                when (value) {
                    is Boolean -> w.write("    <boolean name=\"${xmlEscape(key)}\" value=\"$value\" />\n")
                    is Int -> w.write("    <int name=\"${xmlEscape(key)}\" value=\"$value\" />\n")
                    is Long -> w.write("    <long name=\"${xmlEscape(key)}\" value=\"$value\" />\n")
                    is Float -> w.write("    <float name=\"${xmlEscape(key)}\" value=\"$value\" />\n")
                    is String -> w.write("    <string name=\"${xmlEscape(key)}\">${xmlEscape(value)}</string>\n")
                }
            }
            w.write("</map>\n")
        }
        if (!tmp.renameTo(target)) {
            target.delete()
            if (!tmp.renameTo(target)) throw IllegalStateException("rename 失败: $tmp → $target")
        }
        target.setReadable(true, false)
        AppLog.d("ModulePrefs", "偏好已镜像: ${target.absolutePath} (${snapshot.size} 项)")
    }

    private fun xmlEscape(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&apos;")
}
