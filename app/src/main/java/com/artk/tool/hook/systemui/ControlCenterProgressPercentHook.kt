package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.graphics.Canvas
import android.graphics.Rect
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.content.SharedPreferences
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method

/**
 * 功能：控制中心进度条百分比显示（control_center_progress_percent）。
 *
 * 抄自 LuckyTool 1.3.5_beta 的 `EnableControlCenterProgressPercentDisplay`：
 *   hook `com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar.onDraw(Canvas)` after，
 *   读 `getProgress()/getMax()`，在 Canvas 上画 `progress*100/max + "%"`。
 * 亮度条与音量条共用该垂直 SeekBar，因此一个 Hook 覆盖两者。
 * 文字位置不再固定在 1/4 高度：额外读父类 public final `mProgressRect` 得到真实填充矩形，
 * 由 PercentTextDrawer 把百分比画在填充上沿的上方，随进度/拖动动画实时移动。
 *
 * 反编译确认（hooklab/reports/single/com_oplus_systemui_qs_base_seek_OplusQsVerticalSeekBar.java）：
 *   - `onDraw(Canvas)` 第 225 行存在；
 *   - `getBackgroundRect()` 第 189 行 public final，返回 `mBackgroundRect`；
 *   - 类继承 `COUIVerticalSeekBar`（ProgressBar 子类），可直接用 `ProgressBar.progress/max`。
 */
object ControlCenterProgressPercentHook {

    const val FEATURE_ID = "control_center_progress_percent"

    private const val TAG = "ArtkTool"
    private const val CLASS_NAME = "com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_NAME, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_NAME")
            return false
        }
        val target = findMethod(clazz, "onDraw", Canvas::class.java)?.apply { isAccessible = true }
        if (target == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：onDraw(Canvas) 不存在")
            return false
        }
        val rectMethod = runCatching { clazz.getMethod("getBackgroundRect") }.getOrNull()
        // COUIVerticalSeekBar 的 public final mProgressRect：填充矩形，每帧按动画/变形更新
        val progressRectField = runCatching { clazz.getField("mProgressRect") }.getOrNull()

        val registered = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept result
                val view = chain.thisObject as? View ?: return@intercept result
                val bar = view as? ProgressBar ?: return@intercept result
                val canvas = chain.args.getOrNull(0) as? Canvas ?: return@intercept result
                val rect = runCatching { rectMethod?.invoke(view) as? Rect }.getOrNull()
                val fill = runCatching { progressRectField?.get(view) as? Rect }.getOrNull()
                runCatching {
                    PercentTextDrawer.draw(view, canvas, bar.progress, bar.max, bar.min, rect, fill,
                        tag = FEATURE_ID)
                }
                    .onFailure { xp.log(Log.WARN, TAG, "$FEATURE_ID 绘制失败: ${it.message}") }
                result
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_NAME.onDraw(Canvas)")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    /** 沿父类链找方法，兼容不同 SystemUI 版本把 onDraw 放在父类里的情况。 */
    private fun findMethod(clazz: Class<*>, name: String, vararg params: Class<*>): Method? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            val m = runCatching { c.getDeclaredMethod(name, *params) }.getOrNull()
            if (m != null) return m
            c = c.superclass
        }
        return null
    }
}
