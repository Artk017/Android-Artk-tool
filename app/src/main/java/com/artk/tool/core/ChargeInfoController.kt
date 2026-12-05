package com.artk.tool.core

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
import android.os.Handler
import android.os.Looper
import java.io.StringReader
import java.util.Properties

/**
 * 充电信息通知（照抄 LuckyTool `StatusBarBatteryInfoNotify` 的显示逻辑）：
 *  BATTERY_CHANGED 广播 → 读充电数据 → 充电中发 ongoing + 锁屏可见通知，拔电取消。
 *
 *  跑在 app 进程（无需 SystemUI hook / root / reboot），数据源为 dumpsys battery
 *  暴露的 OPlus 充电字段（Charger voltage / Battery current / PlugType / PhoneTemp）。
 */
object ChargeInfoController {

    private const val TAG = "ChargeInfo"
    private const val CHANNEL_ID = "artk_charge_info"
    private const val NOTIFICATION_ID = 20261205
    /** 功能 id，与 FeatureCatalog 的 `charge_info_notification` 对应（UI 侧据此触发即时切换） */
    const val FEATURE_ID = "charge_info_notification"

    @Volatile
    private var registered = false

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            runCatching { refresh(context) }
                .onFailure { AppLog.e(TAG, "刷新失败: ${it.message}") }
        }
    }

    /** 在 Application.onCreate 调用：注册广播并按当前开关状态立即刷新一次 */
    fun init(context: Context) {
        if (registered) return
        runCatching {
            context.registerReceiver(receiver, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            registered = true
            AppLog.i(TAG, "电池广播已注册")
        }.onFailure { AppLog.e(TAG, "注册电池广播失败: ${it.message}") }
        // 服务连上后再刷新一次（RemotePreferences 就绪）
        ModulePrefs.addOnReadyCallback { refresh(context.applicationContext) }
        refresh(context.applicationContext)
    }

    private fun enabled(context: Context): Boolean =
        runCatching { ModulePrefs.isEnabled(context, FEATURE_ID) }.getOrDefault(false)

    private fun refresh(context: Context) {
        if (!enabled(context)) {
            cancel(context)
            return
        }
        // 用标准 BatteryManager：registerReceiver(null, BATTERY_CHANGED) 拿 sticky 广播，
        // 普通 app 进程可读，不依赖 dumpsys/shell（SELinux 会拦截 app 执行 dumpsys）。
        val sticky = runCatching {
            context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        }.getOrNull()
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as? BatteryManager
        val status = sticky?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        AppLog.i(TAG, "refresh: enabled=${enabled(context)} status=$status")
        val charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL
        if (!charging) {
            cancel(context)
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
        // EXTRA_VOLTAGE 单位 mV；BATTERY_PROPERTY_CURRENT_NOW 单位 μA
        val voltage = (sticky?.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0) ?: 0) / 1000.0
        val currentMicroA = runCatching {
            val m = BatteryManager::class.java.getMethod("getProperty", Int::class.javaPrimitiveType)
            (m.invoke(bm, BatteryManager.BATTERY_PROPERTY_CURRENT_NOW) as? Number)?.toLong() ?: 0L
        }.getOrDefault(0L)
        var currentMa = kotlin.math.abs(currentMicroA / 1000L).toInt()
        // OPlus 常常让标准 CURRENT_NOW 返回 0；用 root 的 dumpsys battery 兜底读电流
        if (currentMa <= 0) {
            currentMa = runCatching {
                val proc = Runtime.getRuntime().exec(arrayOf("su", "-c", "dumpsys battery"))
                val text = proc.inputStream.bufferedReader().use { it.readText() }
                text.lineSequence()
                    .firstOrNull { it.contains("Battery current") }
                    ?.substringAfter(':')?.trim()?.toIntOrNull()?.let { kotlin.math.abs(it) } ?: 0
            }.getOrDefault(0)
        }
        val watt = voltage * currentMa / 1000.0
        val tech = resolveTech(0, plugged == "WIRELESS")

        // 两行布局：第一行 状态 | 电压 | 温度；第二行 电流 | 功率 | 技术 | 方式
        val first = mutableListOf<String>()
        first += "充电中${if (level >= 0) " · $level%" else ""}"
        if (voltage > 0) first += "电压：${String.format("%.2f", voltage)} V"
        if (temp > 0) first += "温度：${String.format("%.1f", temp)} °C"

        val second = mutableListOf<String>()
        if (currentMa > 0) second += "电流：$currentMa mA"
        if (watt > 0) second += "功率：${String.format("%.1f", watt)} W"
        second += "技术：$tech"
        second += "方式：$plugged"

        val text = first.joinToString(" | ") + "\n" + second.joinToString(" | ")
        AppLog.d(TAG, text.replace('\n', ' '))
        post(context, text, first.joinToString(" | "))
    }

    private fun post(context: Context, text: String, titleLine: String) {
        createChannel(context)
        val notification = Notification.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("充电信息")
            .setContentText(titleLine)
            .setStyle(Notification.BigTextStyle().bigText(text))
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setPriority(Notification.PRIORITY_DEFAULT)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()
        (context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.notify(NOTIFICATION_ID, notification)
    }

    private fun cancel(context: Context) {
        (context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.cancel(NOTIFICATION_ID)
    }

    private fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        // 渠道的锁屏可见性一旦创建就不可改；旧版本渠道 mLockscreenVisibility=-1000
        // 会把通知压成锁屏Secret。检测并删除重建（仅一次）。
        val existing = nm.getNotificationChannel(CHANNEL_ID)
        // 只按 importance 判断：ColorOS 会把 lockscreenVisibility 固定返回 -1000，
        // 若把它作为条件会导致每次刷新都删渠道+取消通知，通知反复被清掉。
        if (existing != null && existing.importance == NotificationManager.IMPORTANCE_DEFAULT) return
        val channel = NotificationChannel(CHANNEL_ID, "充电信息", NotificationManager.IMPORTANCE_DEFAULT).apply {
            description = "充电时显示电压、电流、功率等信息"
            setShowBadge(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        nm.createNotificationChannel(channel)
    }

    private fun queryDumpsys(): Properties = runCatching {
        val proc = Runtime.getRuntime().exec(arrayOf("dumpsys", "battery"))
        val text = proc.inputStream.bufferedReader().use { it.readText() }
        val map = mutableMapOf<String, String>()
        text.lineSequence().forEach { line ->
            val idx = line.indexOf(':')
            if (idx > 0) {
                val key = line.substring(0, idx).trim()
                val value = line.substring(idx + 1).trim()
                if (key.isNotEmpty() && value.isNotEmpty()) map[key] = value
            }
        }
        Properties().apply { map.forEach { (k, v) -> setProperty(k, v.substringBefore(' ')) } }
    }.getOrDefault(Properties())

    /** 简化版协议映射：dumpsys 只给 ChargerTechnology 粗分类 */
    private fun resolveTech(tech: Int, wireless: Boolean): String = when (tech) {
        1 -> "Normal"
        2 -> if (wireless) "AirVOOC" else "VOOC"
        3 -> if (wireless) "AirVOOC" else "SUPERVOOC"
        else -> "Normal"
    }

    private fun getInt(p: Properties, key: String, default: Int): Int =
        p.getProperty(key)?.toIntOrNull() ?: default

    /** 开关切换时由 UI 主动调用，立即生效 */
    fun onToggleChanged(context: Context, enabled: Boolean) {
        if (enabled) refresh(context.applicationContext) else cancel(context.applicationContext)
    }
}
