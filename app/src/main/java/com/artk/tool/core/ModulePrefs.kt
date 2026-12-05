package com.artk.tool.core

import android.content.Context
import android.content.SharedPreferences

/**
 * 模块开关的持久化层。
 *
 * 文件固定为 `artk_module_prefs`，键名规则 `feature_<id>`，与 [Feature.id] 一一对应。
 * 后续 Hook 侧通过 [com.artk.tool.entry.HookPrefs] 以 XSharedPreferences 读取同一份数据，
 * 因此文件名与键规则不要在两边单独改动。
 */
object ModulePrefs {

    const val FILE_NAME = "artk_module_prefs"
    const val KEY_MASTER = "master_enabled"

    /** 用户主动点「检测 root 授权」并通过后的标记；未通过时总开关不允许打开。 */
    const val KEY_ROOT_VERIFIED = "root_verified"

    private const val KEY_PREFIX = "feature_"

    fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun isMasterEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_MASTER, true)

    fun setMasterEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_MASTER, enabled).apply()
    }

    /** 总开关关闭时，任何功能都视为关闭。 */
    fun isEnabled(context: Context, id: String): Boolean =
        isMasterEnabled(context) && prefs(context).getBoolean(KEY_PREFIX + id, false)

    fun setEnabled(context: Context, id: String, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_PREFIX + id, enabled).apply()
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
    }
}
