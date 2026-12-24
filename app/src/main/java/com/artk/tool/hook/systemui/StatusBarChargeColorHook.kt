package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能：充电颜色（statusbar_charge_color）—— 自家快充协议时状态栏电池图标紫色，其余保持绿色。
 *
 * 【反编译结论，PJZ110 / ColorOS V17 / SystemUI 17.99.02，全部经 hooklab 确认】
 * - 电池填充色由 `LocationBasedBatteryViewModel.access$updateChargeColor(vm)` 计算，
 *   jadx 反编译第 780~804 行：
 *     heat           → battery_progress_bar_color_heat_state（橙）
 *     SuperVOOC>=100 && voocSpecialColorShow → battery_progress_bar_color_pps（紫 #FFA723FF）
 *     SuperVOOC>=33  && voocSpecialColorShow → battery_progress_bar_color_svooc1（蓝 #FF0080FF）
 *     wirelessVooc   && voocSpecialColorShow → battery_progress_bar_color_svooc1
 *     charging       → battery_progress_bar_color_vooc（绿 #FF00BD13）  ← 截图里的绿
 *     未充电         → 系统 tint（灰）
 *   结果写入 vm 的 public int chargeIconColor 字段。
 * - 紫色资源在系统里仍在（aapt: pps → coui_color_additional_purple = #FFA723FF / 深色 #FFAC33FF），
 *   只是 ColorOS16 那套 ColorOS 私有快充协议色判定在 V17 被 voocSpecialColorShow 关掉/改窄。
 * - `chargeIconColor` 被 `getProgressColor()`(第927行) 与 `drawable.setTint()`(第1045行) 消费。
 *
 * 策略：hook 上述 static 方法，先跑原方法，若开关开且 ChargeStateModel 显示
 * 自家快充（superVoocCharging / wirelessVoocCharging），把 chargeIconColor 覆盖为紫色；
 * 普通充电/未充电完全放行原逻辑（普通充电本就是绿色，不碰）。
 *
 * 不动 VOOC 动画、闪电图标、电量百分比——只改电池填充色本身。
 */
object StatusBarChargeColorHook {

    const val FEATURE_ID = "statusbar_charge_color"

    private const val TAG = "ArtkTool"
    private const val CLASS_VM =
        "com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel"
    private const val CLASS_STATE =
        "com.oplus.systemui.statusbar.pipeline.battery.data.model.ChargeStateModel"

    /** 系统资源里 pps 紫色对应 coui_color_additional_purple（浅色）；反射失败回退此值。 */
    private const val FALLBACK_PURPLE = 0xFFA723FF.toInt()

    private val isFastCache = mutableMapOf<String, Method>()

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val vmClass = runCatching { Class.forName(CLASS_VM, false, classLoader) }.getOrNull()
        if (vmClass == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_VM")
            return false
        }

        // static access$updateChargeColor(LocationBasedBatteryViewModel)V
        val target = vmClass.declaredMethods.firstOrNull {
            it.name == "access\$updateChargeColor" &&
                Modifier.isStatic(it.modifiers) &&
                it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == vmClass &&
                it.returnType == java.lang.Void.TYPE
        }?.apply { isAccessible = true }
        if (target == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：access\$updateChargeColor 不存在")
            return false
        }

        // 预解析字段/方法，避免每次回调反射查找
        val chargeIconColorField = fieldOf(vmClass, "chargeIconColor")
        val chargeStateField = fieldOf(vmClass, "chargeState")
        val contextField = fieldOf(vmClass, "context")
        if (chargeIconColorField == null || chargeStateField == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：chargeIconColor/chargeState 字段不存在")
            return false
        }
        val registered = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept result
                val vm = chain.args.getOrNull(0) ?: return@intercept result
                runCatching {
                    val state = chargeStateField.get(vm) ?: return@runCatching
                    if (isFastCharging(state)) {
                        // 用 vm.context 按资源名解析系统紫色（跟随深浅主题），失败回退常量。
                        // R$color 字段在宿主被 R8 处理可能取不到，故走 getIdentifier。
                        val ctx = contextField?.get(vm) as? Context
                        val purple = runCatching {
                            if (ctx == null) return@runCatching FALLBACK_PURPLE
                            val id = ctx.resources.getIdentifier(
                                "battery_progress_bar_color_pps", "color", "com.android.systemui"
                            )
                            if (id != 0) ctx.getColor(id) else FALLBACK_PURPLE
                        }.getOrDefault(FALLBACK_PURPLE)
                        chargeIconColorField.setInt(vm, purple)
                        HookLog.info(xp, TAG, "$FEATURE_ID 快充命中：电池填充改紫色 ${Integer.toHexString(purple)}")
                    }
                }.onFailure { e ->
                    xp.log(Log.WARN, TAG, "$FEATURE_ID 覆盖失败: ${e.message}")
                }
                result
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_VM.access\$updateChargeColor")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    /** 自家快充：有线 SuperVOOC 或 无线 VOOC。 */
    private fun isFastCharging(state: Any): Boolean {
        val clazz = state.javaClass
        return runCatching {
            boolMethod(clazz, "getSuperVoocCharging")?.invoke(state) as? Boolean == true ||
                boolMethod(clazz, "getWirelessVoocCharging")?.invoke(state) as? Boolean == true
        }.getOrDefault(false)
    }

    private fun boolMethod(clazz: Class<*>, name: String): Method? =
        isFastCache.getOrPut(clazz.name + "#" + name) {
            clazz.declaredMethods.firstOrNull {
                it.name == name && it.parameterTypes.isEmpty() && it.returnType == java.lang.Boolean.TYPE
            }?.apply { isAccessible = true } ?: throw NoSuchMethodException(name)
        }

    private fun fieldOf(clazz: Class<*>, name: String): Field? =
        runCatching {
            clazz.declaredFields.firstOrNull { it.name == name }
                ?.apply { isAccessible = true }
        }.getOrNull()
}
