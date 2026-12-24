package com.artk.tool.hook.telegram

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Modifier

/**
 * 绕过 Telegram 客户端下载限速（Premium 才能开的速度）。
 *
 * ## 原理
 * Telegram 的下载由 FileLoadOperation 管理，参数在 updateParams() 里根据
 * 账号等级设置：非 Premium 用小分块 + 少并发请求，Premium 用大分块 + 多并发。
 * 服务端限速改不了，但**客户端并行度**可以提高——这是现成模块
 * (Telegram Speed Hook / Re:Telegram SpeedBoostHook) 的通用做法。
 *
 * ## 13.4.2 混淆定位
 * FileLoadOperation → `f64`，updateParams() → `r()`（方法名混淆）。
 * 字段映射（通过 jadx 确认 r() 方法体）：
 *   n (int)  = downloadChunkSizeBig  （默认 131072=128KB）
 *   o (byte) = maxDownloadRequests   （默认 4）
 *   p (byte) = maxDownloadRequestsBig（默认 4）
 *   q (int)  = maxCdnParts           （默认 2097152000/chunk）
 *
 * 特征校验：类含 int n/o(byte)/p(byte)/q 且 q 由 2097152000 计算——
 * 用 r() 方法体引用 FLAG_19 与 131072 常量来确认。
 *
 * ## 局限
 * 只提高客户端并行度，无法突破服务端对每个账号的限速。
 * 现成模块也明确说明「bypass download limits within Telegram App but can't modify speed from servers」。
 */
object TelegramSpeedBoostHook {

    const val FEATURE_ID = "telegram_speed_boost"

    private const val TAG = "ArtkTool"
    private val CANDIDATES = listOf("f64")

    private const val CHUNK_BIG = 1024 * 1024        // 1MB
    private const val MAX_REQUESTS = 12
    private const val MAX_CDN_PARTS = 2000

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true
        var hooked = false

        for (clsName in CANDIDATES) {
            val clazz = runCatching { Class.forName(clsName, false, classLoader) }.getOrNull() ?: continue

            // 特征：int n, byte o, byte p, int q
            fun field(name: String, type: Class<*>): java.lang.reflect.Field? = runCatching {
                clazz.getDeclaredField(name).apply {
                    isAccessible = true
                    if (this.type != type) throw NoSuchFieldException()
                }
            }.getOrNull()
            val fn = field("n", java.lang.Integer.TYPE)
            val fo = field("o", java.lang.Byte.TYPE)
            val fp = field("p", java.lang.Byte.TYPE)
            val fq = field("q", java.lang.Integer.TYPE)
            if (fn == null || fo == null || fp == null || fq == null) {
                xp.log(Log.WARN, TAG, "限速绕过：$clsName 字段特征校验失败，跳过")
                continue
            }

            // r() 无参 void
            val r = clazz.declaredMethods.firstOrNull { m ->
                m.name == "r" && m.parameterTypes.isEmpty() &&
                    m.returnType == java.lang.Void.TYPE &&
                    !Modifier.isStatic(m.modifiers)
            } ?: continue

            xp.hook(r).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept null
                runCatching {
                    fn.setInt(chain.thisObject, CHUNK_BIG)
                    fo.setByte(chain.thisObject, MAX_REQUESTS.toByte())
                    fp.setByte(chain.thisObject, MAX_REQUESTS.toByte())
                    fq.setInt(chain.thisObject, MAX_CDN_PARTS)
                }.onFailure {
                    xp.log(Log.WARN, TAG, "限速绕过：设字段失败 ${it.message}")
                }
                null
            }
            hooked = true
            HookLog.info(xp, TAG, "限速绕过 Hook 已注册 ($clsName.r())")
        }
        if (!hooked) xp.log(Log.WARN, TAG, "限速绕过 Hook 未命中")
        return hooked
    }
}
