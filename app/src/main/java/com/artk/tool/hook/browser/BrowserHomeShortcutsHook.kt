package com.artk.tool.hook.browser

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import android.view.View
import com.artk.tool.core.BrowserSimpleModeController
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.ref.WeakReference

/**
 * 移除简洁模式主页搜索栏下方的四个快捷入口：
 * 网址导航 / 百度 / 小游戏 / 主页书签。
 *
 * 核验版本：com.heytap.browser 40.10.26.1 / OPlusOS V17。
 *
 * 这四个入口由 `SimpleHotsContainer`（R.id.simple_home_hots_container / epg）
 * 内部的 `SimpleHotsGridContainer`（GridLayoutManager 4 列）渲染。
 * 有两处会把容器设为 VISIBLE：
 *  1. inflater 结束后的默认状态；
 *  2. `pv1.h.y0(h, boolean)`（home 状态切换时执行 `setVisibility(!z ? 0 : 8)`）。
 * 因此两处都挂钩：inflate 时隐藏并缓存实例，状态切换后再补一次。
 */
object BrowserHomeShortcutsHook {

    const val FEATURE_ID = "browser_remove_home_shortcuts"

    private const val TAG = "ArtkTool"
    private const val HOTS_CONTAINER = "com.heytap.browser.browser_navi.simple.ui.SimpleHotsContainer"
    private const val HOME_CONTROLLER = "pv1.h"

    @Volatile
    private var applied = false

    @Volatile
    private var hotsViewRef: WeakReference<View>? = null

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val clazz = runCatching { Class.forName(HOTS_CONTAINER, false, classLoader) }.getOrNull()
            ?: run {
                xp.log(Log.WARN, TAG, "移除主页快捷入口：SimpleHotsContainer 不存在")
                return false
            }
        val inflate = clazz.declaredMethods.firstOrNull {
            it.name == "onFinishInflate" && it.parameterTypes.isEmpty()
        } ?: run {
            xp.log(Log.WARN, TAG, "移除主页快捷入口：onFinishInflate 签名未命中")
            return false
        }

        return runCatching {
            xp.hook(inflate).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                chain.proceed()
                val view = chain.thisObject as? View
                if (view != null) hotsViewRef = WeakReference(view)
                if (enabled(prefs)) hide(view)
            }

            // 宿主在首页状态变化时会重新把容器设为 VISIBLE，这里兜底。
            val controller = runCatching { Class.forName(HOME_CONTROLLER, false, classLoader) }.getOrNull()
            val reset = controller?.declaredMethods?.firstOrNull { m ->
                m.name == "y0" && m.parameterTypes.size == 2 &&
                    m.parameterTypes[1] == java.lang.Boolean.TYPE
            }
            if (reset != null) {
                xp.hook(reset).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (enabled(prefs)) {
                        val view = hotsViewRef?.get()
                        if (view == null) {
                            // 实例还没缓存到：从 y0 的宿主控制器参数里取 SimpleFrame。
                            val hidden = runCatching {
                                val owner = chain.args[0]
                                val frameField = owner.javaClass.declaredFields.firstOrNull {
                                    it.type.name == "com.heytap.browser.main.home.simple.ui.SimpleFrame"
                                }?.apply { isAccessible = true }
                                val frame = frameField?.get(owner)
                                val getter = frame?.javaClass?.methods?.firstOrNull {
                                    it.returnType.name == HOTS_CONTAINER && it.parameterTypes.isEmpty()
                                }
                                val v = getter?.invoke(frame) as? View
                                if (v != null) hotsViewRef = WeakReference(v)
                                hide(v)
                                v != null
                            }.getOrDefault(false)
                            if (!hidden) Log.w(TAG, "快捷入口兜底：未找到容器实例")
                        } else {
                            hide(view)
                        }
                    }
                }
            } else {
                xp.log(Log.WARN, TAG, "移除主页快捷入口：pv1.h.y0 未命中，仅 inflate 时隐藏")
            }

            // 兜底 2：宿主在 inflate 之后可能再次 setVisibility(VISIBLE)。
            // 直接 hook 容器自身的 setVisibility(int)（方法来自 View 父类，签名稳定），
            // 开关打开时强制改成 GONE —— 不依赖任何混淆方法名。
            var visHooked = false
            runCatching {
                // setVisibility 声明在 View 父类，getDeclaredMethod 找不到，需要沿继承链找
                var setVis: java.lang.reflect.Method? = null
                var c: Class<*>? = clazz
                while (c != null && setVis == null) {
                    setVis = runCatching {
                        c!!.getDeclaredMethod("setVisibility", java.lang.Integer.TYPE)
                    }.getOrNull()
                    c = c.superclass
                }
                if (setVis == null) throw NoSuchMethodException("setVisibility(int) in hierarchy")
                xp.hook(setVis).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    // ⚠️ setVisibility 是 View 的方法，hook 会影响所有 View！
                    // 必须严格判断 thisObject 就是 SimpleHotsContainer 实例，
                    // 否则会把整个界面所有控件强制 GONE（黑屏）。
                    if (enabled(prefs) && clazz.isInstance(chain.thisObject)) {
                        val vis = chain.getArg(0) as? Int ?: View.GONE
                        if (vis != View.GONE) chain.proceed(arrayOf<Any?>(View.GONE))
                        else chain.proceed()
                    } else chain.proceed()
                }
                visHooked = true
            }.onFailure { xp.log(Log.WARN, TAG, "快捷入口 setVisibility 兜底失败: ${it.message}") }

            HookLog.info(xp, TAG, "移除主页快捷入口 Hook 已注册 (inflate + setVisibility=$visHooked)")
            true
        }.getOrElse {
            xp.log(Log.WARN, TAG, "移除主页快捷入口 Hook 注册失败: ${it.message}")
            false
        }
    }

    private fun enabled(prefs: SharedPreferences): Boolean =
        HookPrefs.isEnabled(prefs, FEATURE_ID) &&
            HookPrefs.isEnabled(prefs, BrowserSimpleModeController.FEATURE_ID)

    private fun hide(target: Any?) {
        val view = target as? View ?: return
        if (view.visibility == View.GONE) return
        view.visibility = View.GONE
        Log.i(TAG, "快捷入口已隐藏: ${view.javaClass.simpleName}")
    }
}
