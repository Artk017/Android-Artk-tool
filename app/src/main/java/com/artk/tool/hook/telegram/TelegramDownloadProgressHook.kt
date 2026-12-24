package com.artk.tool.hook.telegram

import com.artk.tool.core.HookLog
import android.content.Intent
import android.content.SharedPreferences
import android.os.SystemClock
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * Telegram 下载进度 —— Hook 层（在 Telegram 进程）。
 *
 * ## 唯一数据源：ui6.didReceivedNotification
 * Telegram 13.4.2 的下载任务 ui6 监听 mi7.W1（=142）进度事件：
 *   objArr[0] = 文件名（String）
 *   objArr[1] = 已下载字节（Long）
 *   objArr[2] = 总字节（Long）
 * 这是信息最全、且只对「用户主动下载」触发的路径。
 *
 * ## 为什么去掉 dd.n / k85
 *  - dd.n(int)：PhotoViewer 缓存下载也会触发，没有文件名，导致悬浮条乱跳
 *  - k85.h(JJ)：消息 cell 扩展媒体，缓存预加载也触发
 * 两条都无真实文件名，会污染显示 → 全部停用，只用 ui6。
 *
 * ## 速度计算
 * 按文件名分组记录 (字节, 时间)，至少间隔 400ms 才采样，
 * 用真实字节差 / 时间差算 KB/s，避免高频回调导致速度爆表。
 */
object TelegramDownloadProgressHook {

    const val FEATURE_ID = "telegram_show_download_progress"

    private const val TAG = "ArtkTool"
    private const val APP_PACKAGE = "com.artk.tool"
    private const val ACTION = "com.artk.tool.action.DOWNLOAD_PROGRESS"
    private const val EXTRA_NAME = "name"
    private const val EXTRA_PERCENT = "percent"
    private const val EXTRA_SPEED = "speed"
    private const val EXTRA_DONE = "done"

    private const val SAMPLE_INTERVAL_MS = 400L
    private const val BROADCAST_INTERVAL_MS = 200L

    private val TASK_CANDIDATES = listOf("ui6")

    /** 每个文件的速度采样状态：文件名 -> (上次字节, 上次时间, 上次算出的速度KB/s) */
    private data class SpeedSample(var bytes: Long, var time: Long, var speed: Long)
    private val speedSamples = mutableMapOf<String, SpeedSample>()

    private var lastBroadcast = 0L

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true
        var hooked = false

        for (clsName in TASK_CANDIDATES) {
            val clazz = runCatching { Class.forName(clsName, false, classLoader) }.getOrNull() ?: continue
            val method = clazz.declaredMethods.firstOrNull { m ->
                m.name == "didReceivedNotification" && m.parameterTypes.size == 3 &&
                    m.parameterTypes[0] == java.lang.Integer.TYPE &&
                    m.parameterTypes[2].isArray()
            } ?: continue

            // 反射读 mi7 的事件 id：W1=进度, X1/Y1=完成（不硬编码）
            val mi7 = runCatching { Class.forName("mi7", false, classLoader) }.getOrNull() ?: continue
            fun eventId(field: String): Int? = runCatching {
                val f = mi7.getDeclaredField(field)
                f.isAccessible = true
                f.get(null) as Int
            }.getOrNull()
            val progressEventId = eventId("W1")
            val doneEventIds = listOfNotNull(eventId("X1"), eventId("Y1"))
            if (progressEventId == null) continue

            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                chain.proceed()
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept null
                val eventId = runCatching { chain.args[0] as Int }.getOrDefault(-1)
                val args = chain.args[2] as? Array<*> ?: return@intercept null
                if (args.isEmpty()) return@intercept null
                val name = (args[0] as? String)?.takeIf { it.isNotBlank() }
                    ?: return@intercept null   // 无文件名 = 缓存下载，直接忽略

                // 完成事件 X1/Y1：objArr[0]=文件名，直接置 100%
                if (eventId in doneEventIds) {
                    HookLog.info(xp, TAG, "下载完成：$name")
                    lastBroadcast = SystemClock.elapsedRealtime()
                    publish(name, 100, 0L, xp, force = true)
                    speedSamples.remove(name)
                    return@intercept null
                }
                if (eventId != progressEventId || args.size < 3) return@intercept null

                val done = runCatching { args[1] as? Long }.getOrNull() ?: return@intercept null
                val total = runCatching { args[2] as? Long }.getOrNull() ?: return@intercept null
                if (total <= 0) return@intercept null

                val percent = ((done * 100) / total).toInt().coerceIn(0, 100)
                val now = SystemClock.elapsedRealtime()
                val speedKb = calcSpeed(name, done, now)

                if (now - lastBroadcast >= BROADCAST_INTERVAL_MS || percent >= 99) {
                    lastBroadcast = now
                    publish(name, percent, speedKb, xp)
                }
                null
            }
            hooked = true
            HookLog.info(xp, TAG, "下载进度 Hook 已注册 (任务 $clsName, 事件=$progressEventId)")
        }

        if (!hooked) xp.log(Log.WARN, TAG, "下载进度 Hook 未命中")
        return hooked
    }

    /** 按文件分组、至少 400ms 采样一次，用真实字节差算速度 */
    private fun calcSpeed(name: String, done: Long, now: Long): Long {
        val s = speedSamples.getOrPut(name) { SpeedSample(done, now, 0L) }
        val dt = now - s.time
        if (dt >= SAMPLE_INTERVAL_MS && done >= s.bytes) {
            s.speed = (done - s.bytes) * 1000 / 1024 / dt
            s.bytes = done
            s.time = now
        }
        return s.speed
    }

    /** 发广播给 App（通知栏）+ 更新 Telegram 内悬浮按钮 */
    private fun publish(name: String, percent: Int, speedKb: Long, xp: XposedInterface, force: Boolean = false) {
        runCatching {
            val i = Intent(ACTION).setPackage(APP_PACKAGE)
            i.putExtra(EXTRA_NAME, name)
            i.putExtra(EXTRA_PERCENT, percent)
            i.putExtra(EXTRA_SPEED, speedKb)
            i.putExtra(EXTRA_DONE, percent >= 100)
            i.putExtra("token", com.artk.tool.core.HookPrefs.HOST_START_TOKEN)
            currentApplication()?.sendBroadcast(i)

            val app = currentApplication()
            if (app != null) {
                TelegramDownloadOverlay.update(app, name, percent, speedKb)
                if (percent >= 100) TelegramDownloadOverlay.markDone()
            }
        }.onFailure { xp.log(Log.WARN, TAG, "发布进度失败: ${it.message}") }
    }

    private fun currentApplication(): android.content.Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val method = at.getDeclaredMethod("currentApplication")
        method.isAccessible = true
        method.invoke(null) as? android.content.Context
    }.getOrNull()
}
