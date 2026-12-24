package com.artk.tool.core

import android.util.Log
import android.content.Context
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 配置导入导出：把模块开关与界面外观打包成一份 JSON，便于换机/重装后恢复。
 *
 * 数据口径与运行态一致：
 *  - 功能开关取 [ModulePrefs] 当前生效的偏好（RemotePreferences 优先，未连上时本地缓存）；
 *  - 布尔功能写 boolean，多选模式功能写 "0"/"1"/"2" 字符串，与 `feature_<id>` 键的存储类型一致；
 *  - 只导出 [FeatureCatalog.allFeatures] 里存在的功能，导入时忽略未知/废弃 id，避免脏数据；
 *  - `root_verified` 与已生效基线（artk_state_prefs）属于设备状态，不进备份。
 *
 * 导入只写**与当前值不同**的项，走 [ModulePrefs.setEnabled] / [setMode] 以记录变更时间戳，
 * 由既有的「待重启作用域」机制统一提示；免注入功能额外走 [FeatureControllerDispatch] 让
 * controller 真正执行（如 pm revoke/grant），否则只改偏好不会生效。
 */
object ConfigBackup {

    const val SCHEMA = 1
    const val MIME = "application/json"
    private const val APP = "com.artk.tool"
    private const val KEY_PREFIX = "feature_"

    data class Result(val changed: Int, val appearance: Boolean, val message: String)

    fun suggestedFileName(): String =
        "artk-config-" + SimpleDateFormat("yyyyMMdd-HHmm", Locale.getDefault()).format(Date()) + ".json"

    /** 生成可分享的 JSON 文本（缩进 2 空格，便于人工核对）。 */
    fun exportJson(context: Context): String {
        val all = runCatching { ModulePrefs.prefs(context).all }.getOrDefault(emptyMap())
        val features = JSONObject()
        FeatureCatalog.allFeatures.forEach { feature ->
            val key = KEY_PREFIX + feature.id
            val value = all[key]
            features.put(
                feature.id,
                if (feature.isModeFeature) {
                    (value as? String) ?: ModulePrefs.getMode(context, feature.id)
                } else {
                    (value as? Boolean) ?: ModulePrefs.rawEnabled(context, feature.id)
                }
            )
        }
        val appearance = JSONObject().apply {
            put("colorMode", ThemePrefs.colorMode(context))
            put("style", ThemePrefs.style(context))
            put("language", ThemePrefs.language(context))
        }
        return JSONObject().apply {
            put("schema", SCHEMA)
            put("package", APP)
            put("exportedAt", SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.getDefault()).format(Date()))
            put("masterEnabled", ModulePrefs.isMasterEnabled(context))
            put("features", features)
            put("appearance", appearance)
        }.toString(2)
    }

    /**
     * 解析并应用配置。格式错误 / 非本模块配置 / 未来 schema 抛 [IllegalArgumentException]，
     * 由 UI 层提示用户；单项类型不符时跳过该项，不让一份坏文件中断整次导入。
     */
    fun importJson(context: Context, text: String): Result {
        val root = runCatching { JSONObject(text) }
            .getOrElse { throw IllegalArgumentException("不是有效的 JSON 配置文件") }
        if (root.optString("package") != APP) throw IllegalArgumentException("不是 Artk Tool 的配置文件")
        val schema = root.optInt("schema", 0)
        if (schema < 1 || schema > SCHEMA) throw IllegalArgumentException("配置文件版本不兼容（schema=$schema）")

        val byId = FeatureCatalog.allFeatures.associateBy { it.id }
        val obj = root.optJSONObject("features") ?: JSONObject()
        var changed = 0
        val keys = obj.keys()
        while (keys.hasNext()) {
            val id = keys.next()
            val feature = byId[id] ?: continue
            val value = obj.opt(id) ?: continue
            runCatching {
                if (feature.isModeFeature) {
                    val mode = when (value) {
                        is String -> value
                        is Number -> value.toInt().toString()
                        else -> return@runCatching
                    }
                    if (mode != ModulePrefs.getMode(context, id)) {
                        ModulePrefs.setMode(context, id, mode)
                        changed++
                    }
                } else {
                    val enabled = when (value) {
                        is Boolean -> value
                        is Number -> value.toInt() == 1
                        is String -> value == "true" || value == "1"
                        else -> return@runCatching
                    }
                    if (enabled != ModulePrefs.rawEnabled(context, id)) {
                        ModulePrefs.setEnabled(context, id, enabled)
                        FeatureControllerDispatch.onChanged(context, feature, enabled)
                        changed++
                    }
                }
            }.onFailure { Log.w("ConfigBackup", "跳过配置项 $id: ${it.message}") }
        }

        val master = root.optBoolean("masterEnabled", ModulePrefs.isMasterEnabled(context))
        if (master != ModulePrefs.isMasterEnabled(context)) ModulePrefs.setMasterEnabled(context, master)

        // 外观：颜色模式与风格可立即生效；语言只落盘，不主动重启进程打断导入
        var appearance = false
        root.optJSONObject("appearance")?.let { a ->
            if (a.has("colorMode")) {
                val mode = a.optInt("colorMode", ThemePrefs.colorMode(context))
                if (mode != ThemePrefs.colorMode(context)) {
                    ThemePrefs.setColorMode(context, mode.coerceIn(0, ThemePrefs.COLOR_MODES.lastIndex))
                    appearance = true
                }
            }
            if (a.has("style")) {
                val style = a.optInt("style", ThemePrefs.style(context))
                if (style != ThemePrefs.style(context)) {
                    ThemePrefs.setStyle(context, style.coerceIn(0, ThemePrefs.STYLES.lastIndex))
                    appearance = true
                }
            }
            if (a.has("language")) {
                val lang = a.optInt("language", ThemePrefs.language(context))
                if (lang != ThemePrefs.language(context)) {
                    ThemePrefs.setLanguage(context, lang.coerceIn(0, ThemePrefs.LANGUAGES.lastIndex))
                    appearance = true
                }
            }
        }

        val suffix = if (appearance) " · 外观已恢复（语言下次启动生效）" else ""
        return Result(changed, appearance, "已恢复 $changed 项功能配置$suffix")
    }
}
