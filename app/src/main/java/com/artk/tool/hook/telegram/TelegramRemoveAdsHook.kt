package com.artk.tool.hook.telegram

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Modifier

/**
 * 移除 Telegram 频道内的赞助消息（Premium 才能关闭的那类广告）。
 *
 * ## 原理
 * Telegram 的频道广告走 TL_messages_getSponsoredMessages 请求，
 * 服务端返回 TL_messages_sponsoredMessages（含 messages 列表）。
 * 客户端解析后把广告插进聊天流 / 视频广告缓存。
 *
 * 本 Hook 在**协议解析层**拦截：
 *  1. hook `TL_messages_getSponsoredMessages.deserializeResponse()` →
 *     直接返回 `TL_messages_sponsoredMessagesEmpty`（空广告列表）
 *  2. 兜底 hook `TL_messages_sponsoredMessages.readParams()` after →
 *     清空响应里的 messages 列表（防止缓存/其它路径绕过）
 *
 * ## 为什么稳
 * `org.telegram.tgnet.TLRPC` 是协议类，R8 不混淆，方法名/字段名跨版本稳定。
 * 13.4.2 实测类结构已确认。
 *
 * ## 局限
 * 频道主自己发的推广文字（普通消息）不属于"赞助消息"，本 Hook 不处理——
 * 那些是正常消息，没有官方"Premium 才能关"的属性。
 */
object TelegramRemoveAdsHook {

    const val FEATURE_ID = "telegram_remove_ads"

    private const val TAG = "ArtkTool"
    private const val GET_SPONSORED = "org.telegram.tgnet.TLRPC\$TL_messages_getSponsoredMessages"
    private const val SPONSORED_EMPTY = "org.telegram.tgnet.TLRPC\$TL_messages_sponsoredMessagesEmpty"
    private const val SPONSORED_RESULT = "org.telegram.tgnet.TLRPC\$TL_messages_sponsoredMessages"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var hooked = false

        // ---- 1. 拦截赞助消息响应解析 → 返回空 ----
        runCatching {
            val reqClazz = Class.forName(GET_SPONSORED, false, classLoader)
            val emptyClazz = Class.forName(SPONSORED_EMPTY, false, classLoader)
            val emptyCtor = emptyClazz.getDeclaredConstructor().apply { isAccessible = true }
            val method = reqClazz.declaredMethods.firstOrNull { m ->
                m.name == "deserializeResponse" && m.parameterTypes.size == 3 &&
                    !Modifier.isStatic(m.modifiers)
            }
            if (method == null) {
                xp.log(Log.WARN, TAG, "移除频道广告：deserializeResponse 未命中")
            } else {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        emptyCtor.newInstance()
                    } else chain.proceed()
                }
                hooked = true
                HookLog.info(xp, TAG, "移除频道广告：赞助消息响应拦截已注册")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除频道广告：响应拦截失败: ${it.message}")
        }

        // ---- 2. 兜底：解析出来的广告列表直接清空 ----
        runCatching {
            val resultClazz = Class.forName(SPONSORED_RESULT, false, classLoader)
            val readParams = resultClazz.declaredMethods.firstOrNull { m ->
                m.name == "readParams" && m.parameterTypes.size == 2 &&
                    m.parameterTypes[1] == java.lang.Boolean.TYPE
            }
            // messages 字段声明在基类 messages_SponsoredMessages 上，沿继承链找
            var messagesField: java.lang.reflect.Field? = null
            var fc: Class<*>? = resultClazz
            while (fc != null && messagesField == null) {
                messagesField = runCatching {
                    fc!!.getDeclaredField("messages").apply { isAccessible = true }
                }.getOrNull()
                fc = fc.superclass
            }
            if (readParams != null && messagesField != null) {
                xp.hook(readParams).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching {
                            @Suppress("UNCHECKED_CAST")
                            (messagesField.get(chain.thisObject) as? MutableList<Any>)?.clear()
                        }
                    }
                    null
                }
                hooked = true
                HookLog.info(xp, TAG, "移除频道广告：广告列表清空兜底已注册")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除频道广告：列表清空兜底失败: ${it.message}")
        }

        if (!hooked) xp.log(Log.WARN, TAG, "移除频道广告：所有 Hook 均未注册")
        return hooked
    }
}
