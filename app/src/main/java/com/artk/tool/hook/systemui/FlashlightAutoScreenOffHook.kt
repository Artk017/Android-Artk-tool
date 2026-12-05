package com.artk.tool.hook.systemui

import android.content.Context
import android.content.SharedPreferences
import android.os.PowerManager
import android.os.SystemClock
import android.util.Log
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.HookReflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 功能：开关手电筒自动息屏（flashlight_auto_screen_off）。
 *
 * V17（OPlusOS 37）参考 _ref/LuckyTool-功能分析合集-20261205/锁屏充电组件与手电筒-实现分析.md：
 * SystemUI 的 `OplusFlashlightQuickAffordanceConfig.onTriggered(Expandable)` 先由系统完成
 * 手电筒开/关，再从实例继承链上取 `context`，调用 `PowerManager.goToSleep(uptimeMillis)` 立刻灭屏。
 *
 * goToSleep 是隐藏 API，但本 Hook 跑在 SystemUI 进程，它持有 DEVICE_POWER 权限，
 * 反射调用不会触发 SecurityException。开关从 RemotePreferences 现读，无需重启 SystemUI。
 */
object FlashlightAutoScreenOffHook {

    const val FEATURE_ID = "flashlight_auto_screen_off"

    private const val TAG = "ArtkTool"
    private const val CLASS_CONFIG =
        "com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_CONFIG, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_CONFIG")
            return false
        }

        val target = clazz.declaredMethods.firstOrNull {
            it.name == "onTriggered" && it.parameterTypes.size == 1
        }
        if (target == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：$CLASS_CONFIG 无 onTriggered(Expandable)")
            return false
        }

        val registered = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                // after 语义：必须让系统先把灯开/关，否则会出现「屏灭了但灯没动」。
                val result = chain.proceed()
                val owner = chain.thisObject
                if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    runCatching { closeScreen(owner) }
                        .onFailure { e ->
                            xp.log(Log.WARN, TAG, "$FEATURE_ID 息屏失败: ${e.message}")
                        }
                }
                result
            }
        }

        if (registered.isSuccess) {
            xp.log(
                Log.INFO, TAG,
                "已 hook $CLASS_CONFIG.onTriggered(${target.parameterTypes.first().simpleName})"
            )
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 注册失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    private fun closeScreen(owner: Any) {
        val context = HookReflect.findField(owner.javaClass, "context")?.get(owner) as? Context
            ?: throw NoSuchFieldException("context on ${owner.javaClass.name}")
        val powerManager = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
            ?: throw IllegalStateException("PowerManager unavailable")
        val goToSleep = PowerManager::class.java.declaredMethods.firstOrNull {
            it.name == "goToSleep" &&
                it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == Long::class.javaPrimitiveType
        } ?: throw NoSuchMethodException("PowerManager.goToSleep(long)")
        goToSleep.isAccessible = true
        goToSleep.invoke(powerManager, SystemClock.uptimeMillis())
    }
}
