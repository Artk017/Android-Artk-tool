package com.artk.tool.hook.browser

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import android.view.View
import android.widget.TextView
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 移除浏览器搜索页输入法上方的快捷栏目（保留「无痕模式」）：
 *  - 无光标态（第一栏 `com.heytap.browser.search.assist.g`）：
 *    bg_/bga/bgb/bgc = www. / m. / https:// / 最常访问，bgd = 无痕模式。
 *  - 光标态（第二栏 `com.heytap.browser.search.assist.InputCursorBar`）：
 *    dlu/dlv/dlw/dlx = 前四项，dly = 无痕模式（onClick 中 dly 触发 inputAssistantListener）。
 *
 * 两栏均有 5 个 TextView（字段 textView0..textView4），最后一项是「无痕模式」必须保留。
 * 实现：hook 构造 / onFinishInflate 后，把前 4 个 TextView 设为 GONE；
 * 由于宿主可能随后改回 VISIBLE，另 hook 显示切换方法 f.M()/f.O() 兜底再次隐藏。
 *
 * 核验版本：com.heytap.browser 40.10.26.1 / OPlusOS V17。
 */
object BrowserSearchAssistHook {

    const val FEATURE_ID = "browser_remove_search_assist"

    private const val TAG = "ArtkTool"
    private const val NORMAL_BAR = "com.heytap.browser.search.assist.g"
    private const val CURSOR_BAR = "com.heytap.browser.search.assist.InputCursorBar"
    private const val ASSIST_F = "com.heytap.browser.search.assist.f"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var hooked = false

        // ---- 1. 第一栏 g(ConstraintLayout)：构造函数拿到 5 个 TextView ----
        runCatching {
            val clazz = Class.forName(NORMAL_BAR, false, classLoader)
            val ctor = clazz.declaredConstructors.firstOrNull { it.parameterTypes.size == 1 }
            if (ctor != null) {
                xp.hook(ctor).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        hideFirstFour(clazz, chain.thisObject, "第一栏")
                    }
                    null
                }
                hooked = true
            } else {
                xp.log(Log.WARN, TAG, "移除输入助手栏：g 构造函数未命中")
            }

            // I() 会从配置重新填充前三项文字，填充后再隐藏一次
            val refresh = clazz.declaredMethods.firstOrNull { it.name == "I" && it.parameterTypes.isEmpty() }
            if (refresh != null) {
                xp.hook(refresh).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        hideFirstFour(clazz, chain.thisObject, "第一栏刷新")
                    }
                    null
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除输入助手栏：第一栏 Hook 失败: ${it.message}")
        }

        // ---- 2. 第二栏 InputCursorBar：onFinishInflate 绑定 5 个 TextView ----
        runCatching {
            val clazz = Class.forName(CURSOR_BAR, false, classLoader)
            val inflate = clazz.declaredMethods.firstOrNull {
                it.name == "onFinishInflate" && it.parameterTypes.isEmpty()
            }
            if (inflate != null) {
                xp.hook(inflate).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        hideFirstFour(clazz, chain.thisObject, "第二栏")
                    }
                    null
                }
                hooked = true
            } else {
                xp.log(Log.WARN, TAG, "移除输入助手栏：InputCursorBar.onFinishInflate 未命中")
            }

            // 光标态切换方法每次都会重新布局/改可见性，兜底再次隐藏
            for (name in listOf("Z2", "X3", "o3", "S3")) {
                val m = clazz.declaredMethods.firstOrNull {
                    it.name == name && it.parameterTypes.isEmpty()
                } ?: continue
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        hideFirstFour(clazz, chain.thisObject, "第二栏$name")
                    }
                    null
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除输入助手栏：第二栏 Hook 失败: ${it.message}")
        }

        // ---- 3. 兜底：f.M() 切到光标态、f.O() 切回普通态时，再隐藏两栏前四项 ----
        runCatching {
            val fClazz = Class.forName(ASSIST_F, false, classLoader)
            val gClazz = Class.forName(NORMAL_BAR, false, classLoader)
            val cursorClazz = Class.forName(CURSOR_BAR, false, classLoader)
            for (name in listOf("M", "O")) {
                val m = fClazz.declaredMethods.firstOrNull {
                    it.name == name && it.parameterTypes.isEmpty()
                } ?: continue
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        hideFirstFour(gClazz, getFieldAny(chain.thisObject, fClazz, "inputNormalBar"), "兜底第一栏")
                        hideFirstFour(cursorClazz, getFieldAny(chain.thisObject, fClazz, "inputCursorBar"), "兜底第二栏")
                    }
                    null
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除输入助手栏：f 兜底 Hook 失败: ${it.message}")
        }

        if (hooked) {
            HookLog.info(xp, TAG, "移除输入助手栏 Hook 已注册")
            return true
        }
        xp.log(Log.WARN, TAG, "移除输入助手栏 Hook 全部未命中")
        return false
    }

    /**
     * 隐藏前 4 个 TextView，保留第 5 个（无痕模式）。
     * 字段名在 DEX 中是混淆的（JADX 显示 textView0..4，真实名是 b/c/d/e/f），
     * 因此按「类型恰好是 TextView」过滤并按声明顺序排列。
     */
    private fun hideFirstFour(clazz: Class<*>, instance: Any?, tag: String) {
        if (instance == null) return
        val views = runCatching {
            clazz.declaredFields
                .filter { it.type == TextView::class.java }
                .mapNotNull { field ->
                    field.isAccessible = true
                    field.get(instance) as? TextView
                }
        }.getOrNull() ?: emptyList()
        if (views.size >= 5) {
            views.take(4).forEach { it.visibility = View.GONE }
            // 第 5 个（无痕模式）必须保持可见
            views[4].visibility = View.VISIBLE
        } else {
            xpLogWarn("$tag 只命中 ${views.size} 个 TextView（期望 5）")
        }
    }

    private fun getFieldAny(instance: Any, clazz: Class<*>, name: String): Any? = runCatching {
        clazz.declaredFields.firstOrNull { it.name == name }
            ?.apply { isAccessible = true }
            ?.get(instance)
    }.getOrNull()

    private fun xpLogWarn(msg: String) {
        Log.w(TAG, "移除输入助手栏：$msg")
    }
}
