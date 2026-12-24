package com.artk.tool.hook.telegram

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Modifier

/**
 * 解除 Telegram 频道「禁止拷贝/转发」限制。
 *
 * ## 原理
 * Telegram 频道的「禁止转发」在两个层面生效：
 *  1. **消息级**：每条消息的 `TLRPC.Message.noforwards` 标志（flag 位 FLAG_27）。
 *     UI 层（MessageObject.w()、PhotoViewer 等）读这个字段决定是否显示复制/转发菜单。
 *  2. **频道级**：`MessagesController.E2(chatId)` 读 `TLRPC.ChatFull.noforwards`。
 *
 * 本 Hook 在**源头**处理：hook `TLRPC$TL_message.readParams(InputSerializedData, boolean)`，
 * 在 protobuf 解析完成后把 `noforwards` 字段强制设为 false。
 * 这样所有下游 UI 检查拿到的都是「允许」——不用逐个 hook 混淆后的 UI 方法。
 *
 * ## 为什么稳
 * `org.telegram.tgnet.TLRPC` 是协议类，R8 混淆不碰它（ Telegram 官方保持协议类可读），
 * 所以 `readParams` 方法名和 `noforwards` 字段名跨版本稳定。
 * 13.4.2 实测：TLRPC$TL_message.readParams(InputSerializedData, Z) 存在。
 */
object TelegramNoForwardLimitHook {

    const val FEATURE_ID = "telegram_remove_forward_limit"

    private const val TAG = "ArtkTool"
    private const val TLRPC_MESSAGE = "org.telegram.tgnet.TLRPC\$TL_message"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var hooked = false

        // ---- 1. 消息级：TLRPC$TL_message.readParams after → noforwards = false ----
        runCatching {
            val clazz = Class.forName(TLRPC_MESSAGE, false, classLoader)
            // noforwards 声明在父类 TLRPC$Message 上（TL_message extends Message），
            // getDeclaredField 找不到，必须沿继承链找。
            var noforwardField: java.lang.reflect.Field? = null
            var fc: Class<*>? = clazz
            while (fc != null && noforwardField == null) {
                noforwardField = runCatching {
                    fc!!.getDeclaredField("noforwards").apply { isAccessible = true }
                }.getOrNull()
                fc = fc.superclass
            }
            if (noforwardField == null || noforwardField.type != java.lang.Boolean.TYPE) {
                xp.log(Log.WARN, TAG, "解除转发限制：TLRPC.Message.noforwards 字段未找到")
            } else {
                val readParams = clazz.declaredMethods.firstOrNull { m ->
                    m.name == "readParams" && m.parameterTypes.size == 2 &&
                        m.parameterTypes[0].name == "org.telegram.tgnet.InputSerializedData" &&
                        m.parameterTypes[1] == java.lang.Boolean.TYPE &&
                        !Modifier.isStatic(m.modifiers)
                }
                if (readParams == null) {
                    xp.log(Log.WARN, TAG, "解除转发限制：TL_message.readParams 未命中")
                } else {
                    xp.hook(readParams).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                        chain.proceed()
                        val on = HookPrefs.isEnabled(prefs, FEATURE_ID)
                        if (on) {
                            runCatching { noforwardField.setBoolean(chain.thisObject, false) }
                        }
                        null
                    }
                    hooked = true
                    HookLog.info(xp, TAG, "解除转发限制：TL_message.readParams Hook 已注册")
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "解除转发限制：消息级 Hook 失败: ${it.message}")
        }

        // ---- 2. 频道级：TLRPC.ChatFull.noforwards 同样清掉 ----
        // 遍历所有声明了 noforwards 字段的 TLRPC$TL_*Full 类，
        // hook 它们的 readParams，清字段。用特征定位，不写死类名。
        runCatching {
            var cleared = 0
            val tlrpcClasses = mutableListOf<Class<*>>()
            // 常见 Full 类（协议类名稳定，不用混淆名）
            for (name in listOf(
                "org.telegram.tgnet.TLRPC\$TL_channelFull",
                "org.telegram.tgnet.TLRPC\$TL_chatFull",
                "org.telegram.tgnet.TLRPC\$TL_channel"
            )) {
                runCatching { tlrpcClasses.add(Class.forName(name, false, classLoader)) }
            }
            for (clazz in tlrpcClasses) {
                var field: java.lang.reflect.Field? = null
                var fc: Class<*>? = clazz
                while (fc != null && field == null) {
                    field = runCatching {
                        fc!!.getDeclaredField("noforwards").apply { isAccessible = true }
                    }.getOrNull()
                    fc = fc.superclass
                }
                field ?: continue
                val rp = clazz.declaredMethods.firstOrNull { m ->
                    m.name == "readParams" && m.parameterTypes.size == 2 &&
                        m.parameterTypes[1] == java.lang.Boolean.TYPE
                } ?: continue
                xp.hook(rp).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching { field.setBoolean(chain.thisObject, false) }
                    }
                    null
                }
                cleared++
            }
            if (cleared > 0) {
                hooked = true
                HookLog.info(xp, TAG, "解除转发限制：频道级 Hook 已注册 ($cleared 类)")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "解除转发限制：频道级 Hook 失败: ${it.message}")
        }

        if (!hooked) xp.log(Log.WARN, TAG, "解除转发限制：所有 Hook 均未注册")
        return hooked
    }
}
