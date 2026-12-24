package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.graphics.Canvas
import android.graphics.Rect
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method

/**
 * 功能：音量条百分比显示（volume_bar_percent_display），非控制中心那条。
 *
 * 抄自 LuckyTool 1.3.5_beta 的 `EnableVolumeBarPercentDisplay` + `VolumeBarPercentKt`：
 *   hook `com.oplus.systemui.volume.OplusVolumeSeekBar.drawActiveTrack(Canvas)` after，
 *   读 `getProgress()/getMax()` 与 `mBackgroundRect`，在 Canvas 上画百分比。
 * 文字位置额外读父类 public final `mProgressRect`（真实填充矩形），
 * 由 PercentTextDrawer 画在填充上沿的上方，随进度/拖动动画实时移动。
 *
 * 反编译确认（hooklab/reports/single/com_oplus_systemui_volume_OplusVolumeSeekBar.java）：
 *   - `drawActiveTrack(Canvas)` 第 384 行 public final；
 *   - `copyBackgroundRect(Rect)` 第 353 行 public final，内部 `rect.set(mBackgroundRect)`，
 *     比直接反射父类私有字段更稳；
 *   - 类继承 `COUIVerticalSeekBar`（ProgressBar 子类），可直接用 `ProgressBar.progress/max`。
 */
object VolumeBarPercentHook {

    const val FEATURE_ID = "volume_bar_percent_display"

    private const val TAG = "ArtkTool"
    private const val CLASS_NAME = "com.oplus.systemui.volume.OplusVolumeSeekBar"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_NAME, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_NAME")
            return false
        }
        val target = findMethod(clazz, "drawActiveTrack", Canvas::class.java)?.apply { isAccessible = true }
        if (target == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：drawActiveTrack(Canvas) 不存在")
            return false
        }
        val copyRectMethod = findMethod(clazz, "copyBackgroundRect", Rect::class.java)?.apply { isAccessible = true }
        // COUIVerticalSeekBar 的 public final mProgressRect：填充矩形，每帧按动画/变形更新
        val progressRectField = runCatching { clazz.getField("mProgressRect") }.getOrNull()

        val registered = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept result
                val view = chain.thisObject as? View ?: return@intercept result
                val bar = view as? ProgressBar ?: return@intercept result
                val canvas = chain.args.getOrNull(0) as? Canvas ?: return@intercept result
                val rect = copyRectMethod?.let { m ->
                    runCatching {
                        val r = Rect()
                        m.invoke(view, r)
                        r.takeIf { !it.isEmpty }
                    }.getOrNull()
                }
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
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_NAME.drawActiveTrack(Canvas)")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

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
