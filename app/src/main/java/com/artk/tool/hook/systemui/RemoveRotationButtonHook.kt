package com.artk.tool.hook.systemui

import android.content.SharedPreferences
import android.util.Log
import android.view.View
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.HookReflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Executable

/**
 * 功能：移除旋转屏幕按钮（rotation_button_remove）。
 *
 * SystemUI 的 FloatingRotationButton 在 V17 位于 `com.android.systemui.shared.rotation`。
 * 主路径 hook `updateDimensionResources()` after：系统每次旋转 / 尺寸变化重算后，
 * 立刻把 `mKeyButtonView` 设为 GONE；兜底路径 hook 构造函数 after，防止首次创建时漏网。
 * 两者都是同一句 `setVisibility(View.GONE)`，容器仍在但退化成 0×0，视觉上完全消失。
 *
 * 参考：_ref/LuckyTool-功能分析合集-20261205/手势体感两个功能-实现分析.md
 */
object RemoveRotationButtonHook {

    const val FEATURE_ID = "rotation_button_remove"

    private const val TAG = "ArtkTool"
    private val CLASS_CANDIDATES = arrayOf(
        "com.android.systemui.shared.rotation.FloatingRotationButton",
        "com.android.systemui.navigationbar.gestural.FloatingRotationButton",
        "com.android.systemui.statusbar.phone.FloatingRotationButton"
    )

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val classes = CLASS_CANDIDATES.mapNotNull { name ->
            runCatching { Class.forName(name, false, classLoader) }.getOrNull().also {
                if (it == null) xp.log(Log.INFO, TAG, "类不存在，跳过: $name")
            }
        }
        if (classes.isEmpty()) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：三个候选类均未命中")
            return false
        }

        // 主路径：updateDimensionResources() after。V17 只有 shared.rotation 一处有这个方法。
        for (clazz in classes) {
            val method = HookReflect.findMethod(clazz, "updateDimensionResources")
            if (method == null) continue
            if (register(xp, prefs, method, "updateDimensionResources()")) return true
        }

        // 兜底：主方法不存在时 hook 构造函数 after。
        for (clazz in classes) {
            val constructor = clazz.declaredConstructors.firstOrNull() ?: continue
            constructor.isAccessible = true
            if (register(xp, prefs, constructor, "<init>()")) return true
        }

        xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：未找到可 hook 的方法或构造函数")
        return false
    }

    private fun register(
        xp: XposedInterface,
        prefs: SharedPreferences,
        executable: Executable,
        label: String
    ): Boolean {
        val registered = runCatching {
            xp.hook(executable).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                // after 语义：先让系统把尺寸算完，再隐藏，避免下一帧被重新显示出来。
                val result = chain.proceed()
                val owner = chain.thisObject
                if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    runCatching { hideRotationButton(owner) }
                        .onFailure { e ->
                            xp.log(Log.WARN, TAG, "$FEATURE_ID 隐藏失败: ${e.message}")
                        }
                }
                result
            }
        }
        if (registered.isSuccess) {
            xp.log(Log.INFO, TAG, "已 hook ${executable.declaringClass.name}.$label")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook $label 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    private fun hideRotationButton(owner: Any) {
        val view = HookReflect.findField(owner.javaClass, "mKeyButtonView")?.get(owner) as? View
            ?: return
        view.visibility = View.GONE
    }
}
