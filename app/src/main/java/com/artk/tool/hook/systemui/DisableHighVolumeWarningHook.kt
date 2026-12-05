package com.artk.tool.hook.systemui

import android.content.BroadcastReceiver
import android.content.Context
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import com.artk.tool.entry.HookPrefs
import java.lang.reflect.Field
import java.lang.reflect.Modifier

/**
 * 功能：禁用高音量警告通知（statusbar_mute_volume_warning）。
 *
 * 实现照 `_ref/LuckyTool-功能分析合集-20261205/三个功能-实现分析.md` 第 2 节复刻：
 *  - hook `OplusPowerUI.start()` after（双类名兜底）；
 *  - 反射找 VolumeReceiver 类型字段 + Context 类型字段；
 *  - `context.unregisterReceiver(receiver)` 注销"高音量提醒"广播接收器。
 *
 * 原理：OPlus 把"音量过大提醒"做成一个监听音量广播的 BroadcastReceiver，
 * 在 start() 里完成注册；模块在注册完成后直接注销它 → 广播进不来 → 通知不发。
 * 这是"拆触发器"，不受通知渠道 / 免打扰影响。
 *
 * 副作用：注销的是整个 VolumeReceiver（若它还兼管其他音量类通知会一并失效），
 * 与 LuckyTool 一致，不做细粒度过滤。
 */
object DisableHighVolumeWarningHook {

    /** 对应 FeatureCatalog 里的功能 id。 */
    const val FEATURE_ID = "statusbar_mute_volume_warning"

    private const val TAG = "ArtkTool"

    private val POWER_UI_CLASSES = arrayOf(
        "com.oplusos.systemui.notification.power.OplusPowerUI",
        "com.oplus.systemui.statusbar.notification.power.OplusPowerUI"
    )

    fun apply(classLoader: ClassLoader): Boolean {
        for (className in POWER_UI_CLASSES) {
            val clazz = runCatching { XposedHelpers.findClass(className, classLoader) }.getOrNull()
            if (clazz == null) {
                log("类不存在，跳过: $className")
                continue
            }
            val start = clazz.declaredMethods.firstOrNull { it.name == "start" && it.parameterTypes.isEmpty() }
            if (start == null) {
                log("类存在但无 start() 无参方法: $className")
                continue
            }
            val registered = runCatching { XposedBridge.hookMethod(start, afterStart) }
            if (registered.isSuccess) {
                log("已 hook $className.start()")
                return true
            }
            log("hook 注册失败: $className.start() → ${registered.exceptionOrNull()}")
        }
        log("statusbar_mute_volume_warning 未生效：两个候选类均未命中")
        return false
    }

    private val afterStart = object : XC_MethodHook() {
        override fun afterHookedMethod(param: MethodHookParam) {
            val owner = param.thisObject ?: return
            if (!HookPrefs.isEnabled(FEATURE_ID)) return
            runCatching { unregisterVolumeReceiver(owner) }.onFailure {
                log("高音量通知 hook 执行失败: $it")
            }
        }
    }

    private fun unregisterVolumeReceiver(owner: Any) {
        val receiver = findFieldByType(owner.javaClass, "VolumeReceiver")?.get(owner) as? BroadcastReceiver
            ?: return
        val context = findFieldByType(owner.javaClass, "Context")?.get(owner) as? Context
            ?: return
        // receiver 若因版本差异未注册会抛 IllegalArgumentException，吞掉即可（分析文档明确此风险）
        runCatching { context.unregisterReceiver(receiver) }
    }

    /** 按字段类型名在类及父类链中查找（字段名可能因版本不同而变化）。 */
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

    private fun log(message: String) {
        XposedBridge.log("[$TAG] $message")
    }
}
