package com.artk.tool.hook.wechat

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 微信长消息显示全文（wechat_show_full_message）：阻止聊天里长文本被折叠成「全文」。
 *
 * 8.0.81 smali 实证（hooklab/reports/wx_apktool/smali_classes17/com/tencent/mm/ui/chatting/viewitems/mg.smali，
 * `m0` 方法 3430 起、折叠分支 3715-3770）：
 *   `com.tencent.mm.ui.chatting.viewitems.mg.m0(dg, int, t0, d, x, s0)` 的首参 `dg` 的字段 `k`
 *   是 holder `com.tencent.mm.ui.chatting.viewitems.ig`：
 *     `e` = MMNeat7extView（消息正文）、`f` = TextView（「全文」按钮，string/m79 = 0x7f100987）、
 *     `g` = LinearLayout（内容容器）。
 *   行数 > 5 时宿主调 `NeatTextView.setMaxLines(5 - …)` 折叠正文，并把 `f` 设为 VISIBLE、
 *   `setText(全文)`、`setClickable(true)`，同时把 `g` 的 gravity 改成 0x30；
 *   行数 <= 5 时把 `f` 设为 GONE、gravity 保持 0x10。
 *
 * 注意 `mg` 有 `j0/k0/l0/m0` **四个完全同签名**的绑定方法（8.0.81 smali 1629/2522/2782/3430），
 * 折叠逻辑只在 `m0`；只挂第一个会命中 `j0` 而无效。故按签名 hook 全部，
 * `expand()` 是幂等的（holder 缺字段时直接跳过），多余调用无害且不怕混淆名变化。
 *
 * 在 `m0` after 把正文 maxLines 放大、隐藏「全文」按钮并复位容器 gravity，
 * 等价于强制走宿主的「不折叠」分支。所有操作用反射 + runCatching，异常不冒泡到宿主。
 *
 * 混淆类名按当前版本 DEX 定位，找不到时安全跳过。
 */
object ShowFullMessageHook {

    const val FEATURE_ID = "wechat_show_full_message"

    private const val TAG = "ArtkTool"
    private const val CLASS_ITEM = "com.tencent.mm.ui.chatting.viewitems.mg"

    /** 放大后的最大行数：只是上限，不会把短消息撑高。 */
    private const val UNLIMITED_LINES = 1000

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_ITEM, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_ITEM")
            return false
        }
        // 按签名特征定位：void(dg, int, t0, d, x, s0)。同名签名有 4 个（j0/k0/l0/m0），
        // 混淆名随版本变，故全部挂上而不是只取第一个。
        val methods = clazz.declaredMethods.filter { m ->
            m.returnType == java.lang.Void.TYPE &&
                m.parameterTypes.size == 6 &&
                m.parameterTypes[0].name == "com.tencent.mm.ui.chatting.viewitems.dg" &&
                m.parameterTypes[1] == java.lang.Integer.TYPE
        }.onEach { it.isAccessible = true }
        if (methods.isEmpty()) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：void(dg, int, …) 绑定方法均未命中")
            return false
        }

        var hooked = 0
        for (method in methods) {
            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching { expand(chain.args.getOrNull(0)) }
                            .onFailure { xp.log(Log.WARN, TAG, "$FEATURE_ID 展开失败: ${it.message}") }
                    }
                    result
                }
            }
            if (registered.isSuccess) hooked++
            else xp.log(Log.WARN, TAG, "$FEATURE_ID hook ${method.name} 失败: ${registered.exceptionOrNull()?.message}")
        }
        if (hooked == 0) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败：${methods.size} 个方法全部注册失败")
            return false
        }
        HookLog.info(xp, TAG, "$FEATURE_ID 已 hook ${clazz.simpleName} 的 $hooked/${methods.size} 个绑定方法 " +
            "(${methods.joinToString { it.name }})")
        return true
    }

    private fun expand(dg: Any?) {
        val holder = field(dg ?: return, "k") ?: return
        val text = field(holder, "e") ?: return

        // NeatTextView.setMaxLines(int)：沿父类链找，兼容 MMNeat7extView 子类
        var c: Class<*>? = text.javaClass
        while (c != null && c != Any::class.java) {
            val m = runCatching { c!!.getDeclaredMethod("setMaxLines", java.lang.Integer.TYPE) }.getOrNull()
            if (m != null) {
                m.isAccessible = true
                m.invoke(text, UNLIMITED_LINES)
                break
            }
            c = c.superclass
        }

        (field(holder, "f") as? View)?.visibility = View.GONE

        // 折叠分支把容器 gravity 设成 0x30，这里复位成宿主「不折叠」分支的 0x10
        val container = field(holder, "g") as? LinearLayout
        val lp = container?.layoutParams as? LinearLayout.LayoutParams
        if (container != null && lp != null) {
            lp.gravity = Gravity.CENTER_VERTICAL
            container.layoutParams = lp
        }
    }

    private fun field(target: Any, name: String): Any? {
        var c: Class<*>? = target.javaClass
        while (c != null && c != Any::class.java) {
            val f = runCatching { c!!.getDeclaredField(name) }.getOrNull()
            if (f != null) {
                f.isAccessible = true
                return f.get(target)
            }
            c = c.superclass
        }
        return null
    }
}
