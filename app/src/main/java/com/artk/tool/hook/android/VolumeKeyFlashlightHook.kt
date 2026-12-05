package com.artk.tool.hook.android

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.HookReflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 功能：息屏状态下音量键控制手电筒（flashlight_volume_key）。
 *
 * 作用域是 system_server（包名 `android`），不是 SystemUI。
 * OPlus 的 `OplusScreenOffTorchHelper` 已实现完整的息屏音量键状态机，但
 * `getInstance(Context)` 会因为机型 / 地区 / 系统开关返回 null，直接掐断整条链路。
 * 这里在 after 阶段补一个实例，等价于「放行系统自己的实现」，不接管按键事件。
 *
 * 参考：_ref/LuckyTool-功能分析合集-20261205/手势体感两个功能-实现分析.md
 */
object VolumeKeyFlashlightHook {

    const val FEATURE_ID = "flashlight_volume_key"

    private const val TAG = "ArtkTool"
    private const val CLASS_HELPER = "com.android.server.power.OplusScreenOffTorchHelper"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_HELPER, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_HELPER")
            return false
        }

        val getInstance = HookReflect.findStaticContextMethod(clazz, "getInstance", Context::class.java)
        if (getInstance == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：$CLASS_HELPER 无 getInstance(Context)")
            return false
        }

        val constructor = clazz.declaredConstructors.firstOrNull {
            it.parameterTypes.size == 1 && it.parameterTypes[0] == Context::class.java
        }?.apply { isAccessible = true }
        if (constructor == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：$CLASS_HELPER 无 (Context) 构造函数")
            return false
        }

        val registered = runCatching {
            xp.hook(getInstance).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val original = chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID) || original != null) {
                    return@intercept original
                }
                val context = chain.getArg(0) as? Context ?: return@intercept original
                runCatching { constructor.newInstance(context) }
                    .onFailure { e ->
                        xp.log(Log.WARN, TAG, "$FEATURE_ID 构造实例失败: ${e.message}")
                    }
                    .getOrNull() ?: original
            }
        }

        if (registered.isSuccess) {
            xp.log(Log.INFO, TAG, "已 hook $CLASS_HELPER.getInstance(Context)")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 注册失败: ${registered.exceptionOrNull()?.message}")
        return false
    }
}
