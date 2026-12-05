package com.artk.tool.hook.systemui

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.os.BatteryManager
import android.os.Build
import android.util.Log
import com.artk.tool.entry.ModulePrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 锁屏充电信息通知 —— 照抄 LuckyTool 的关键点：以 SystemUI 身份发通知，锁屏主界面直接可见。
 *
 * LuckyTool 用 AppLifecycle.registerReceiver(BATTERY_CHANGED) → initInfo() → initSend(context)，
 * context 是 SystemUI 的 Context，因此通知 uid=system，标题显示「系统界面」，锁屏可见。
 *
 * libxposed 102 无 AppLifecycle API，改为在 hook 时用 SystemUI Context 直接 registerReceiver。
 * 数据源用标准 BatteryManager（HIDL ICharger 在 SystemUI classloader 下取不到）。
 *
 * 与 app 侧 ChargeInfoController 并行：
 *  - app 侧通知（uid=com.artk.tool）：下拉通知面板可见，标题 Artk Tool
 *  - 本 Hook 通知（uid=system）：锁屏主界面可见，标题「系统界面」
 */
object ChargeInfoNotificationHook {

    const val FEATURE_ID = "charge_info_notification"

    private const val TAG = "ArtkTool"
    private const val CHANNEL_ID = "artk_charge_info_sysui"
    private const val NOTIFICATION_ID = 20261206

    @Volatile
    private var registered = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (registered) return true

        val context = currentApplication()
        if (context == null) {
            xp.log(Log.WARN, TAG, "锁屏充电通知: 取不到 SystemUI Context")
            return false
        }

        // 照抄 LuckyTool：注册 BATTERY_CHANGED 接收器
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context, intent: Intent) {
                runCatching {
                    if (ModulePrefs.isEnabled(prefs, FEATURE_ID)) refresh(ctx, xp)
                    else cancel(ctx)
                }.onFailure { xp.log(Log.WARN, TAG, "锁屏充电通知刷新失败: ${it.message}") }
            }
        }
        val ok = runCatching {
            context.registerReceiver(receiver, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        }.isSuccess

        if (ok) {
            registered = true
            // BATTERY_CHANGED 是 sticky，注册后主动触发一次
            runCatching {
                val sticky = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
                if (sticky != null) refresh(context, xp, sticky)
            }
            xp.log(Log.INFO, TAG, "锁屏充电通知: 已注册 BATTERY_CHANGED（SystemUI 身份）")
            return true
        }

        // 注册失败兜底：hook OplusBatteryController.handleBroadcast
        return hookFallback(xp, classLoader, prefs, context)
    }

    private fun hookFallback(
        xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences, context: Context
    ): Boolean {
        val clazz = runCatching {
            Class.forName("com.oplusos.systemui.common.battery.OplusBatteryController", false, classLoader)
        }.getOrNull() ?: return false
        val method = clazz.declaredMethods.firstOrNull {
            it.name == "handleBroadcast" && it.parameterTypes.size == 1 &&
                it.parameterTypes[0].name == "android.content.Intent"
        } ?: return false
        val hooked = runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                val intent = chain.args.getOrNull(0) as? Intent
                if (intent != null && ModulePrefs.isEnabled(prefs, FEATURE_ID)) {
                    runCatching { refresh(context, xp, intent) }
                } else cancel(context)
                result
            }
        }
        if (hooked.isSuccess) xp.log(Log.INFO, TAG, "锁屏充电通知: 已 hook handleBroadcast")
        return hooked.isSuccess
    }

    private fun refresh(ctx: Context, xp: XposedInterface, intentOverride: Intent? = null) {
        val sticky = intentOverride ?: runCatching {
            ctx.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        }.getOrNull()
        val status = sticky?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        if (status != BatteryManager.BATTERY_STATUS_CHARGING &&
            status != BatteryManager.BATTERY_STATUS_FULL) {
            cancel(ctx)
            return
        }

        val plugType = sticky?.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) ?: 0
        val plugged = when (plugType) {
            BatteryManager.BATTERY_PLUGGED_AC -> "AC"
            BatteryManager.BATTERY_PLUGGED_USB -> "USB"
            BatteryManager.BATTERY_PLUGGED_WIRELESS -> "WIRELESS"
            else -> "Battery"
        }
        val level = sticky?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val temp = (sticky?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) ?: 0) / 10.0
        val voltage = (sticky?.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0) ?: 0) / 1000.0

        val bm = ctx.getSystemService(Context.BATTERY_SERVICE) as? BatteryManager
        var currentMa = runCatching {
            val m = BatteryManager::class.java.getMethod("getProperty", Int::class.javaPrimitiveType)
            kotlin.math.abs((m.invoke(bm, BatteryManager.BATTERY_PROPERTY_CURRENT_NOW) as? Number)?.toLong() ?: 0L).toInt() / 1000
        }.getOrDefault(0)
        if (currentMa <= 0) {
            currentMa = runCatching {
                val proc = Runtime.getRuntime().exec(arrayOf("su", "-c", "dumpsys battery"))
                val text = proc.inputStream.bufferedReader().use { it.readText() }
                text.lineSequence()
                    .firstOrNull { it.contains("Battery current") }
                    ?.substringAfter(':')?.trim()?.toIntOrNull()
                    ?.let { kotlin.math.abs(it) } ?: 0
            }.getOrDefault(0)
        }
        val watt = voltage * currentMa / 1000.0

        val first = mutableListOf<String>()
        first += "充电中${if (level >= 0) " · $level%" else ""}"
        if (voltage > 0) first += "电压：${String.format("%.2f", voltage)} V"
        if (temp > 0) first += "温度：${String.format("%.1f", temp)} °C"
        val second = mutableListOf<String>()
        if (currentMa > 0) second += "电流：$currentMa mA"
        if (watt > 0) second += "功率：${String.format("%.1f", watt)} W"
        second += "方式：$plugged"

        val text = first.joinToString(" | ") + "\n" + second.joinToString(" | ")
        createChannel(ctx)
        val notification = Notification.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("充电信息")
            .setContentText(first.joinToString(" | "))
            .setStyle(Notification.BigTextStyle().bigText(text))
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setPriority(Notification.PRIORITY_DEFAULT)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.notify(NOTIFICATION_ID, notification)
        xp.log(Log.INFO, TAG, "锁屏充电通知已发布: ${first.joinToString(" | ")}")
    }

    private fun cancel(ctx: Context) {
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.cancel(NOTIFICATION_ID)
    }

    private fun createChannel(ctx: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(CHANNEL_ID, "充电信息", NotificationManager.IMPORTANCE_DEFAULT).apply {
            description = "锁屏充电信息"
            setShowBadge(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        nm.createNotificationChannel(channel)
    }

    private fun currentApplication(): Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val m = at.getDeclaredMethod("currentApplication")
        m.isAccessible = true
        m.invoke(null) as? Context
    }.getOrNull()
}
