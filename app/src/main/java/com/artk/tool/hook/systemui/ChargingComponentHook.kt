package com.artk.tool.hook.systemui

import android.content.SharedPreferences
import android.util.Log
import android.view.View
import android.widget.TextView
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.entry.ModulePrefs
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 锁屏充电组件：强制显示瓦数。
 *
 * V17 参考结论（_ref/V17-可行性确认.md）：
 *  - 主目标 `com.oplus.charge.view.FrameChargeLevelAndLogoView`（高刷帧充电，字段未变）；
 *  - 兼容目标 `com.oplus.charge.view.ChargeLevelAndLogoView`（普通屏，V17 部分字段改名）；
 *  - 两者都有 `updateChargeAnim(OplusChargeInfo)V`，唯一参数即数据载体；
 *  - textLogo / chargeWattageLayout 只在 Frame 版本存在，普通屏退化为 chargeWattage；
 *
 * Hook 时机：updateChargeAnim 之后读取 this 上的 TextView，写入文本并确保可见。
 * 开关从 RemotePreferences 现读，改开关无需重启 SystemUI。
 */
object ChargingComponentHook {

    const val FEATURE_WATTAGE = "charge_force_wattage"

    private const val TAG = "ArtkTool"

    private val VIEW_CLASSES = arrayOf(
        "com.oplus.charge.view.FrameChargeLevelAndLogoView",
        "com.oplus.charge.view.ChargeLevelAndLogoView"
    )

    @Volatile
    private var lastWattage: Int = -1

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        var anyHooked = false
        for (className in VIEW_CLASSES) {
            val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
            if (clazz == null) {
                xp.log(Log.INFO, TAG, "充电类不存在，跳过: $className")
                continue
            }
            val target = clazz.declaredMethods.firstOrNull {
                it.name == "updateChargeAnim" && it.parameterTypes.size == 1 &&
                    it.parameterTypes[0].name.contains("ChargeInfo")
            }
            if (target == null) {
                xp.log(Log.INFO, TAG, "未找到 updateChargeAnim(ChargeInfo): $className")
                continue
            }

            val registered = runCatching {
                xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val owner = chain.thisObject
                    val chargeInfo = chain.args.getOrNull(0)
                    val showWattage = ModulePrefs.isEnabled(prefs, FEATURE_WATTAGE)
                    if (owner != null && showWattage && chargeInfo != null) {
                        runCatching {
                            applyCharging(owner, chargeInfo, showWattage)
                        }.onFailure { e ->
                            xp.log(Log.WARN, TAG, "充电 hook 失败: ${e.message}")
                        }
                    }
                    chain.proceed()
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                xp.log(
                    Log.INFO, TAG,
                    "已 hook $className.updateChargeAnim(${target.parameterTypes.first().simpleName})"
                )
            } else {
                xp.log(Log.WARN, TAG, "充电 hook 注册失败: ${registered.exceptionOrNull()?.message}")
            }
        }
        if (!anyHooked) xp.log(Log.WARN, TAG, "充电功能未生效：两个候选类均未命中")
        return anyHooked
    }

    /** 在 updateChargeAnim 之后改视图：瓦数 + 去掉丑陋的 "Normal" 技术名。 */
    private fun applyCharging(owner: Any, chargeInfo: Any, showWattage: Boolean) {
        if (!showWattage) return

        // 1) 把 textLogo 的 "Normal"/"VOOC" 等技术名替换成 "%"，对齐 LuckyTool 观感
        findField(owner.javaClass, "textLogo", "TextView")?.let { field ->
            (field.get(owner) as? TextView)?.let { logo ->
                if (logo.text?.toString()?.isNotBlank() == true) {
                    logo.text = "%"
                }
            }
        }

        // 2) 瓦数：优先用系统 updateChargeAnim 已算好的文本，自己的解析只作兜底。
        //    系统算出 " 2W" 但可能因"不支持显示"把布局设为 GONE，这里只负责强制显示。
        val wattLayout = findField(owner.javaClass, "chargeWattageLayout", null)
            ?.get(owner) as? View
        val wattView = findField(owner.javaClass, "chargeWattage", "TextView")
            ?.get(owner) as? TextView
        val systemText = wattView?.text?.toString().orEmpty()
        val watt = resolveWattage(chargeInfo)
        if (watt > 0) lastWattage = watt
        val text = when {
            systemText.contains("W") -> systemText.trim()
            watt > 0 -> "${watt}W"
            lastWattage > 0 -> "${lastWattage}W"
            else -> null
        }
        if (text != null) {
            wattLayout?.visibility = View.VISIBLE
            wattView?.text = text
            wattView?.visibility = View.VISIBLE
        }
    }

    /** 瓦数：getChargeWattage(String) 优先，其次 getChargeWattageOrigin()。 */
    private fun resolveWattage(info: Any): Int {
        val str = runCatching {
            val m = findMethod(info.javaClass, "getChargeWattage") ?: return@runCatching null
            m.isAccessible = true
            m.invoke(info) as? String
        }.getOrNull()
        if (!str.isNullOrBlank()) {
            val num = str.filter { it.isDigit() }.toIntOrNull()
            if (num != null && num > 0) return num
        }
        return callInt(info, "getChargeWattageOrigin") ?: -1
    }

    private fun callInt(target: Any, name: String): Int? = runCatching {
        val m = findMethod(target.javaClass, name) ?: return@runCatching null
        m.isAccessible = true
        (m.invoke(target) as? Number)?.toInt()
    }.getOrNull()

    private fun findMethod(clazz: Class<*>, name: String): Method? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            c.declaredMethods.firstOrNull { it.name == name && it.parameterTypes.isEmpty() }?.let { return it }
            c = c.superclass
        }
        return null
    }

    private fun findField(clazz: Class<*>, name: String, typeHint: String?): Field? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            for (f in c.declaredFields) {
                if (f.name == name && (typeHint == null || f.type.name.contains(typeHint))) {
                    f.isAccessible = true
                    return f
                }
            }
            c = c.superclass
        }
        // 退化：按类型名找第一个非静态字段
        if (typeHint != null) {
            c = clazz
            while (c != null && c != Any::class.java) {
                for (f in c.declaredFields) {
                    if (!Modifier.isStatic(f.modifiers) && f.type.name.contains(typeHint)) {
                        f.isAccessible = true
                        return f
                    }
                }
                c = c.superclass
            }
        }
        return null
    }
}
