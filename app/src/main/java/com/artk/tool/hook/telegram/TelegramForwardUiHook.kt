package com.artk.tool.hook.telegram

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 解除转发限制 —— UI 判定层（可即时开关，不污染数据）。
 *
 * ## 为什么需要这一层
 * 清 TLRPC.Message.noforwards 字段的方案，消息一旦落库到 cache4.db，
 * 关掉开关后从 db 加载不走 readParams，限制不会恢复——「关不掉」。
 *
 * 这一层直接 hook「能否转发」的 UI 判定：
 *  - `MessageObject.w()`（13.4.2 混淆名）：返回 false 表示禁止转发
 *  - 开关开 → 强制返回 true；开关关 → proceed（原逻辑）
 *
 * ## 定位方式（特征 + 混淆名候选）
 * MessageObject 是混淆类（13.4.2=jz6），但可以用特征确认：
 *  - 构造器第一个参数是 int、第二个是 TLRPC$Message
 *  - 含多个无参 boolean 方法，其中一个方法体读 noforwards
 * 用 fast_dex 预先确认当前版本的方法名，代码里按候选名逐个尝试。
 */
object TelegramForwardUiHook {

    const val FEATURE_ID = "telegram_remove_forward_limit"  // 与数据层共用开关

    private const val TAG = "ArtkTool"
    // 13.4.2: MessageObject=jz6, 判定方法=w()
    private val MESSAGE_OBJECT_CANDIDATES = listOf("jz6")
    private val CAN_FORWARD_METHODS = listOf("w")

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true
        var hooked = false

        for (clsName in MESSAGE_OBJECT_CANDIDATES) {
            val clazz = runCatching { Class.forName(clsName, false, classLoader) }.getOrNull() ?: continue
            // 特征校验：构造器第二个参数必须是 TLRPC$Message，避免误 hook 其它类
            val isMessageObject = clazz.declaredConstructors.any { c ->
                c.parameterTypes.size >= 2 &&
                    c.parameterTypes[0] == java.lang.Integer.TYPE &&
                    c.parameterTypes[1].name == "org.telegram.tgnet.TLRPC\$Message"
            }
            if (!isMessageObject) {
                xp.log(Log.WARN, TAG, "转发判定 UI Hook：$clsName 特征校验失败，跳过")
                continue
            }
            for (mName in CAN_FORWARD_METHODS) {
                val m = clazz.declaredMethods.firstOrNull { method ->
                    method.name == mName && method.parameterTypes.isEmpty() &&
                        method.returnType == java.lang.Boolean.TYPE &&
                        !java.lang.reflect.Modifier.isStatic(method.modifiers)
                } ?: continue
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) true
                    else chain.proceed()
                }
                hooked = true
                HookLog.info(xp, TAG, "转发判定 UI Hook 已注册 ($clsName.$mName)")
            }
        }
        if (!hooked) xp.log(Log.WARN, TAG, "转发判定 UI Hook 未命中")
        return hooked
    }
}
