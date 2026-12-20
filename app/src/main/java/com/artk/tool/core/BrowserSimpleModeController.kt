package com.artk.tool.core

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast

/**
 * 浏览器简洁模式（免注入）：直接改写 com.heytap.browser 的 SharedPreferences。
 *
 * 真机核验：OnePlus PJZ110 / Android 17 / OPlusOS V17 / 浏览器 40.10.26.1。
 * 键名：pref_setting_simple_mode（另同步 pref_setting_simple_mode_clicked），
 * 文件：/data/data/com.heytap.browser/shared_prefs/com.heytap.browser_preferences.xml。
 *
 * 每条 su 命令保持单一职责：实测 `su -c` 执行带 if/fi 的长单行脚本会返回失败，
 * 拆成 grep / sed / cat 独立命令后稳定。原地覆写保持 inode 与 SELinux 标签。
 */
object BrowserSimpleModeController {

    const val FEATURE_ID = "browser_simple_mode"

    private const val PKG = "com.heytap.browser"
    private const val PREF =
        "/data/data/com.heytap.browser/shared_prefs/com.heytap.browser_preferences.xml"
    private const val TMP = "/data/local/tmp/artk_browser_pref.tmp"
    private const val KEY = "pref_setting_simple_mode"
    private const val KEY_CLICKED = "pref_setting_simple_mode_clicked"

    private val mainHandler = Handler(Looper.getMainLooper())

    /**
     * 开启简洁模式时联动默认打开的 5 个依赖开关。
     * 用字符串字面量而非 hook 侧常量，避免 core 反向依赖 hook 包。
     */
    private val AUTO_ENABLE_IDS = arrayOf(
        BrowserNotificationController.FEATURE_ID,
        "browser_remove_search_assist",
        "browser_remove_search_suggest",
        "browser_remove_exit_button",
        "browser_remove_home_shortcuts"
    )

    /**
     * 开关切换时由 UI 主动调用。
     * 5 个依赖开关与简洁模式完全绑定：开→全部置 true，关→全部置 false
     * （关闭后它们因 requireFeatureId 自动隐藏）。偏好写入即时，UI 立即刷新。
     * 之后后台改写浏览器 pref。
     */
    fun onToggleChanged(context: Context, enabled: Boolean) {
        AUTO_ENABLE_IDS.forEach { ModulePrefs.setEnabled(context, it, enabled) }
        // 关闭浏览器通知是免注入 root 功能，光写偏好不生效，需真正撤销/恢复权限
        BrowserNotificationController.applySilently(enabled)
        Thread {
            val ok = apply(enabled)
            mainHandler.post {
                Toast.makeText(
                    context.applicationContext,
                    if (ok) {
                        if (enabled) "已开启浏览器简洁模式，重新打开浏览器生效"
                        else "已关闭浏览器简洁模式，重新打开浏览器生效"
                    } else {
                        "写入失败：请确认已授予 root 权限且浏览器已安装"
                    },
                    Toast.LENGTH_SHORT
                ).show()
            }
        }.start()
    }

    private fun apply(enabled: Boolean): Boolean {
        val value = if (enabled) "true" else "false"

        RootShell.exec("am force-stop $PKG", mountMaster = true) ?: return false
        RootShell.exec("cp '$PREF' '$PREF.artk.bak'", mountMaster = true) ?: return false

        // 键不存在时先补一个默认 false 的节点（浏览器从未进入过该设置页的情况）
        for (key in arrayOf(KEY, KEY_CLICKED)) {
            val exists = RootShell.exec(
                "grep -q 'name=\"$key\"' '$PREF' && echo y || echo n",
                mountMaster = true
            )?.trim() == "y"
            if (!exists) {
                RootShell.exec(
                    "sed -E 's#</map>#<boolean name=\"$key\" value=\"false\" /></map>#' " +
                        "'$PREF' > '$TMP' && cat '$TMP' > '$PREF'",
                    mountMaster = true
                ) ?: return false
            }
        }

        val sedScript =
            "sed -E " +
                "-e 's/(<boolean name=\"$KEY\" value=\")[^\"]*(\")/\\1$value\\2/' " +
                "-e 's/(<boolean name=\"$KEY_CLICKED\" value=\")[^\"]*(\")/\\1$value\\2/' " +
                "'$PREF' > '$TMP' && cat '$TMP' > '$PREF' && rm -f '$TMP'"
        RootShell.exec(sedScript, 12, mountMaster = true) ?: return false

        val verify = RootShell.exec(
            "grep -o '<boolean name=\"$KEY\" value=\"[^\"]*\"' '$PREF'",
            mountMaster = true
        ) ?: return false
        return verify.contains("value=\"$value\"")
    }
}
