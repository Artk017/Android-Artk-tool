package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.core.HookPrefs
import java.lang.reflect.Field
import java.lang.reflect.Modifier

/**
 * 功能：禁用高音量警告通知（statusbar_mute_volume_warning）。
 *
 * hook `OplusPowerUI.start()` after：反射拿 VolumeReceiver + Context 字段，
 * `context.unregisterReceiver(receiver)` 注销"音量过大提醒"广播接收器。
 * 这是"拆触发器"，不受通知渠道 / 免打扰影响。
 *
 * libxposed 版：intercept 里先 chain.proceed()（等价于 after），再做注销。
 */
object DisableHighVolumeWarningHook {

    const val FEATURE_ID = "statusbar_mute_volume_warning"

    private const val TAG = "ArtkTool"
    private val POWER_UI_CLASSES = arrayOf(
        "com.oplusos.systemui.notification.power.OplusPowerUI",
        "com.oplus.systemui.statusbar.notification.power.OplusPowerUI"
    )

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        for (className in POWER_UI_CLASSES) {
            val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
            if (clazz == null) {
                HookLog.info(xp, TAG, "类不存在，跳过: $className")
                continue
            }
            val start = clazz.declaredMethods.firstOrNull { it.name == "start" && it.parameterTypes.isEmpty() }
            if (start == null) {
                HookLog.info(xp, TAG, "类存在但无 start() 无参方法: $className")
                continue
            }
            val registered = runCatching {
                xp.hook(start).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed() // after 语义：原方法先执行完成
                    val owner = chain.thisObject
                    if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching { unregisterVolumeReceiver(owner) }
                            .onFailure { xp.log(Log.WARN, TAG, "高音量通知 hook 失败: ${it.message}") }
                    }
                    result
                }
            }
            if (registered.isSuccess) {
                HookLog.info(xp, TAG, "已 hook $className.start()")
                return true
            }
            xp.log(Log.WARN, TAG, "hook 注册失败: $className.start() → ${registered.exceptionOrNull()?.message}")
        }
        xp.log(Log.WARN, TAG, "statusbar_mute_volume_warning 未生效：两个候选类均未命中")
        return false
    }

    private fun unregisterVolumeReceiver(owner: Any) {
        val receiver = findFieldByType(owner.javaClass, "VolumeReceiver")?.get(owner) as? BroadcastReceiver
            ?: return
        val context = findFieldByType(owner.javaClass, "Context")?.get(owner) as? Context
            ?: return
        // 版本差异可能导致 receiver 未注册，吞掉即可
        runCatching { context.unregisterReceiver(receiver) }
    }

    private fun findFieldByType(clazz: Class<*>, typeName: String): Field? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            for (f in c.declaredFields) {
                if (!Modifier.isStatic(f.modifiers) && f.type.name.contains(typeName)) {
                    f.isAccessible = true
                    return f
                }
            }
            c = c.superclass
        }
        return null
    }
}
