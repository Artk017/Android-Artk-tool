package com.artk.tool.core

import android.util.Log
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast

/**
 * 关闭浏览器通知（免注入）：撤销 com.heytap.browser 的 POST_NOTIFICATIONS 运行时权限。
 *
 * 对应浏览器「设置 → 消息管理 → 允许通知」关闭时系统弹出的
 * 「建议你保留重要通知 / 关闭全部通知」，选择「关闭全部通知」的底层效果
 * 就是撤销该权限。撤销后 `appops get com.heytap.browser POST_NOTIFICATION`
 * 显示 `Uid mode: POST_NOTIFICATION: ignore`，权限被系统级拦截，浏览器无法再发通知。
 *
 * 真机核验：OnePlus PJZ110 / Android 17 / OPlusOS V17 / 浏览器 40.10.26.1。
 * 注意 `appops set POST_NOTIFICATION ignore` 在本机 ColorOS 上无效（状态立即回 allow），
 * 必须走 `pm revoke` 才能真正关闭；`pm grant` 可完整恢复，两者幂等。
 *
 * 权限撤销由系统即时生效，无需 force-stop 浏览器；已经发出的通知会被系统一并清除。
 */
object BrowserNotificationController {

    const val FEATURE_ID = "browser_disable_notification"

    private const val PKG = "com.heytap.browser"
    private const val PERMISSION = "android.permission.POST_NOTIFICATIONS"

    private val mainHandler = Handler(Looper.getMainLooper())

    /** 开关切换时由 UI 主动调用，后台线程执行，主线程给结果提示。 */
    fun onToggleChanged(context: Context, enabled: Boolean) {
        Thread {
            val ok = apply(enabled)
            val disabled = readDisabled()
            mainHandler.post {
                Toast.makeText(
                    context.applicationContext,
                    when {
                        !ok -> "写入失败：请确认已授予 root 权限且浏览器已安装"
                        enabled && !disabled -> "关闭失败：系统未接受通知权限撤销"
                        !enabled && disabled -> "恢复失败：系统未接受通知权限恢复"
                        enabled -> "已关闭浏览器通知"
                        else -> "已恢复浏览器通知"
                    },
                    Toast.LENGTH_SHORT
                ).show()
            }
        }.start()
    }

    /**
     * 后台读取系统实际通知状态，同步回模块偏好。
     * 解决浏览器更新后系统通知被重置、但 UI 开关仍显示旧值的不匹配问题。
     * @return 是否发生了修正
     */
    fun syncStateToPrefs(context: Context, onDone: ((Boolean) -> Unit)? = null) {
        Thread {
            val actualDisabled = readDisabled()
            val prefDisabled = runCatching {
                ModulePrefs.rawEnabled(context, FEATURE_ID)
            }.getOrDefault(false)
            val changed = actualDisabled != prefDisabled
            if (changed) {
                runCatching { ModulePrefs.setEnabledQuiet(context, FEATURE_ID, actualDisabled) }
                Log.i("BrowserNotification", "状态已校正: pref=$prefDisabled → system=$actualDisabled")
            }
            mainHandler.post { onDone?.invoke(changed) }
        }.start()
    }

    /** 供简洁模式联动调用：后台执行权限切换，不弹 Toast（避免与简洁模式的提示叠在一起）。 */
    fun applySilently(enabled: Boolean) {
        Thread { apply(enabled) }.start()
    }

    /**
     * enabled=true  → 撤销通知权限（功能生效：关闭通知）
     * enabled=false → 恢复通知权限（功能关闭：通知正常）
     */
    private fun apply(enabled: Boolean): Boolean {
        val command = if (enabled) "pm revoke" else "pm grant"
        return RootShell.exec("$command $PKG $PERMISSION", timeoutSeconds = 10) != null
    }

    /**
     * 读取系统实际状态：appops 输出格式随版本不同，可能是
     * `POST_NOTIFICATION: ignore` 或 `Uid mode: POST_NOTIFICATION: ignore`，
     * 因此只匹配 `POST_NOTIFICATION:` 后的 mode 是否为 ignore。
     */
    fun readDisabled(): Boolean {
        val out = runCatching {
            RootShell.exec("appops get $PKG POST_NOTIFICATION", timeoutSeconds = 8)
        }.getOrNull() ?: return false
        return out.lineSequence().map { it.trim() }.firstOrNull { line ->
            line.contains("POST_NOTIFICATION")
        }?.substringAfter("POST_NOTIFICATION")?.trim()?.trimStart(':')?.trim()
            ?.startsWith("ignore", ignoreCase = true) == true
    }
}
