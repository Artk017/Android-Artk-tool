package com.artk.tool.hook.systemui

import android.content.SharedPreferences
import android.util.Log
import android.view.View
import android.widget.TextView
import android.graphics.Typeface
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
                    // 必须先跑原方法：系统会在 updateChargeAnim 内部把 isShowWattage 重算为 false、
                    // 把 textLogo 写成 "Normal"。之后我们再覆盖，否则会被原方法冲掉。
                    val result = chain.proceed()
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
                    result
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                xp.log(
                    Log.INFO, TAG,
                    "已 hook $className.updateChargeAnim(${target.parameterTypes.first().simpleName})"
                )
                // updateAllIconAndBg 会在 updateChargeAnim 之后重设样式，必须再 hook 一次，
                // 在系统改完后重新套上我们的液态玻璃样式（LuckyTool 同理）。
                val allIcon = clazz.declaredMethods.firstOrNull {
                    it.name == "updateAllIconAndBg" && it.parameterTypes.isEmpty()
                }
                if (allIcon != null) {
                    runCatching {
                        xp.hook(allIcon).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                            val result = chain.proceed()
                            val owner = chain.thisObject
                            if (owner != null && ModulePrefs.isEnabled(prefs, FEATURE_WATTAGE)) {
                                runCatching { styleWattage(owner) }
                            }
                            result
                        }
                    }
                }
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
        // 3) 关键：ChargeLevelAndLogoView 有 isShowWattage 开关，系统据此决定是否显示瓦数。
        //    必须强制置 true，否则下一帧又把布局隐藏（LuckyTool 老版本同款做法）。
        runCatching {
            val f = findField(owner.javaClass, "isShowWattage", null)
            f?.isAccessible = true
            f?.setBoolean(owner, true)
        }
        // 普通屏版本的瓦数布局字段
        listOf("iconTechWattageLayout", "iconTechWattageSubLayout", "techWattageLayout").forEach { name ->
            findField(owner.javaClass, name, null)?.let { field ->
                (field.get(owner) as? View)?.visibility = View.VISIBLE
            }
        }

        if (text != null) {
            lastWattText = text
            styleWattage(owner)
        }
    }

    @Volatile
    private var lastWattText: String? = null

    /** 套用 Artk 液态玻璃样式（updateChargeAnim / updateAllIconAndBg 共用） */
    private fun styleWattage(owner: Any) {
        val text = lastWattText ?: return
        val wattLayout = findField(owner.javaClass, "chargeWattageLayout", null)
            ?.get(owner) as? View
        val wattView = findField(owner.javaClass, "chargeWattage", "TextView")
            ?.get(owner) as? TextView
        wattLayout?.visibility = View.VISIBLE
        wattView?.let { v ->
            v.visibility = View.VISIBLE
            val density = v.resources.displayMetrics.density
            v.text = text
            v.gravity = android.view.Gravity.CENTER
            v.setPadding((10 * density).toInt(), (4 * density).toInt(),
                (10 * density).toInt(), (4 * density).toInt())
            v.background = buildGlassCapsule(density)
            v.setTextColor(android.graphics.Color.WHITE)
            v.textSize = 13f
            v.typeface = Typeface.DEFAULT_BOLD
            v.setShadowLayer(2 * density, 0f, 0.6f * density,
                android.graphics.Color.argb(160, 0, 0, 0))
            v.setLayerType(View.LAYER_TYPE_SOFTWARE, null)
            val lp = v.layoutParams
            if (lp != null) {
                lp.width = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
                lp.height = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
                v.layoutParams = lp
            }
        }
    }

    /**
     * 瓦数：多来源兜底。
     *  - getChargeWattage() String（可能是 "2"、"2W"、" 2W"）
     *  - chargeWattage 字段（同上）
     *  - getChargeWattageOrigin() int
     *  - chargeWattageOrigin 字段
     *  - 直接读 dumpsys battery 的 PowerSurge/Wattage（最后兜底）
     */
    private fun resolveWattage(info: Any): Int {
        val candidates = mutableListOf<Int>()
        // 1) getChargeWattage() 字符串
        runCatching {
            val m = findMethod(info.javaClass, "getChargeWattage") ?: return@runCatching
            m.isAccessible = true
            (m.invoke(info) as? String)?.let { s ->
                s.filter { it.isDigit() }.toIntOrNull()?.let { candidates.add(it) }
            }
        }
        // 2) chargeWattage 字段
        runCatching {
            val f = findField(info.javaClass, "chargeWattage", null) ?: return@runCatching
            (f.get(info) as? String)?.let { s ->
                s.filter { it.isDigit() }.toIntOrNull()?.let { candidates.add(it) }
            }
        }
        // 3) getChargeWattageOrigin() / 字段
        callInt(info, "getChargeWattageOrigin")?.let { candidates.add(it) }
        runCatching {
            val f = findField(info.javaClass, "chargeWattageOrigin", null) ?: return@runCatching
            (f.get(info) as? Number)?.toInt()?.let { candidates.add(it) }
        }
        return candidates.firstOrNull { it > 0 } ?: -1
    }

    /**
     * Artk 液态玻璃胶囊背景：双层叠加——
     *  底层深色半透明渐变玻璃，上层半透明白高光描边，营造悬浮玻璃质感。
     */
    private fun buildGlassCapsule(density: Float): android.graphics.drawable.Drawable {
        val radius = 11 * density
        val body = android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.RECTANGLE
            cornerRadius = radius
            orientation = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            colors = intArrayOf(
                android.graphics.Color.argb(215, 40, 44, 60),  // 顶部：玻璃反光
                android.graphics.Color.argb(235, 16, 18, 30)   // 底部：深玻璃
            )
        }
        // 顶部内高光：模拟玻璃材质受光面的反光条
        val highlight = android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.RECTANGLE
            cornerRadius = radius
            orientation = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            colors = intArrayOf(
                android.graphics.Color.argb(110, 255, 255, 255),
                android.graphics.Color.argb(0, 255, 255, 255)
            )
        }
        val highlightInset = android.graphics.drawable.InsetDrawable(
            highlight, 0, 0, 0, (6 * density).toInt()
        )
        val border = android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.RECTANGLE
            cornerRadius = radius
            setStroke((1 * density).toInt().coerceAtLeast(1),
                android.graphics.Color.argb(190, 255, 255, 255))
            setColor(android.graphics.Color.TRANSPARENT)
        }
        // 层级：底(深玻璃) → 高光 → 描边
        return android.graphics.drawable.LayerDrawable(
            arrayOf(body, highlightInset, border)
        )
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
