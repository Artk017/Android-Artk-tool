package com.artk.tool.hook.systemui

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import android.util.Log
import com.artk.tool.entry.ModulePrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.io.StringReader
import java.lang.reflect.Method
import java.util.Properties

/**
 * 充电信息通知（照抄 LuckyTool `StatusBarBatteryInfoNotify`）：
 *  - 数据源：vendor.oplus.hardware.charger.V1_0.ICharger.getService().queryChargeInfo() → Properties，
 *    这正是 LuckyTool 读取电压/电流/功率/充电状态的方式；
 *  - 触发：hook OplusBatteryController.handleBroadcast(Intent)，每次电池广播刷新一条
 *    ongoing + VISIBILITY_PUBLIC 通知（通知栏/锁屏可见），拔电则取消。
 *
 * libxposed API 102 无 registerReceiver，故用广播方法 hook 代替生命周期注册。
 */
object ChargeInfoNotificationHook {

    const val FEATURE_ID = "charge_info_notification"

    private const val TAG = "ArtkTool"
    private const val CHANNEL_ID = "artk_charge_info"
    private const val NOTIFICATION_ID = 20261205

    private const val CHARGER_CLASS_V1 = "vendor.oplus.hardware.charger.V1_0.ICharger"
    private const val CHARGER_CLASS = "vendor.oplus.hardware.charger.ICharger"

    @Volatile
    private var context: Context? = null

    @Volatile
    private var chargerService: Any? = null

    @Volatile
    private var queryMethodCache: Method? = null

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        context = currentApplication()

        // 初始化 charger 服务（与 LuckyTool MarkwonBuilderImpl(ClassLoader) 一致）
        runCatching { initCharger(classLoader) }
            .onSuccess { xp.log(Log.INFO, TAG, "charger 服务: service=${chargerService != null} method=${queryMethodCache != null}") }
            .onFailure { xp.log(Log.WARN, TAG, "charger 服务不可用: ${it.message}") }

        val clazz = runCatching {
            Class.forName("com.oplusos.systemui.common.battery.OplusBatteryController", false, classLoader)
        }.getOrNull()
        if (clazz == null) {
            xp.log(Log.INFO, TAG, "充电信息通知：未找到 OplusBatteryController")
            return false
        }
        val method = clazz.declaredMethods.firstOrNull {
            it.name == "handleBroadcast" && it.parameterTypes.size == 1 &&
                it.parameterTypes[0].name == "android.content.Intent"
        }
        if (method == null) {
            xp.log(Log.INFO, TAG, "充电信息通知：未找到 handleBroadcast(Intent)")
            return false
        }

        val registered = runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                if (ModulePrefs.isEnabled(prefs, FEATURE_ID)) runCatching { refresh(xp) }
                else cancel()
                result
            }
        }
        if (registered.isSuccess) {
            xp.log(Log.INFO, TAG, "充电信息通知：已 hook OplusBatteryController.handleBroadcast")
        } else {
            xp.log(Log.WARN, TAG, "充电信息通知 hook 失败: ${registered.exceptionOrNull()?.message}")
        }
        return registered.isSuccess
    }

    /** 与 LuckyTool 一致：优先 V1_0.ICharger.getService()，否则 ICharger 静态 getService */
    private fun initCharger(classLoader: ClassLoader) {
        for (name in arrayOf(CHARGER_CLASS_V1, CHARGER_CLASS)) {
            // HIDL 接口在系统 framework jar 里，宿主 classLoader 常常看不到，
            // 依次尝试：宿主 CL → 系统 CL → 线程上下文 CL
            val clazz = runCatching { Class.forName(name, false, classLoader) }.getOrNull()
                ?: runCatching { Class.forName(name) }.getOrNull()
                ?: runCatching {
                    Class.forName(name, false, Thread.currentThread().contextClassLoader)
                }.getOrNull()
                ?: continue
            val service = runCatching {
                clazz.getMethod("getService").invoke(null)
            }.getOrNull() ?: continue
            chargerService = service
            queryMethodCache = clazz.methods.firstOrNull {
                it.name == "queryChargeInfo" && it.parameterTypes.isEmpty()
            }
            return
        }
    }

    private fun queryProperties(): Properties? {
        // 首选 LuckyTool 的 HIDL queryChargeInfo
        val service = chargerService
        val m = queryMethodCache
        if (service != null && m != null) {
            val raw = runCatching { m.invoke(service) as? String }.getOrNull()
            if (!raw.isNullOrBlank()) return Properties().apply { load(StringReader(raw)) }
        }
        // 兜底：解析 dumpsys battery（OPlus 的 Charger voltage/Battery current/PlugType/PhoneTemp）
        return queryFromDumpsys()
    }

    private fun queryFromDumpsys(): Properties? = runCatching {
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
        fun f(vararg keys: String): Int = keys.firstNotNullOfOrNull { map[it] }
            ?.substringBefore(' ')?.toIntOrNull() ?: 0
        val status = f("status")
        val plugged = f("PlugType")
        Properties().apply {
            setProperty("battery_status", status.toString())
            setProperty("battery_capacity", f("level").toString())
            setProperty("battery_voltage_now", (f("Charger voltage") * 1000).toString())
            setProperty("battery_current_now", (f("Battery current") * 1000).toString())
            setProperty("battery_temp", f("PhoneTemp").toString())
            setProperty("chargerAcOnline", if (plugged == 1) "1" else "0")
            setProperty("chargerUSBOnline", if (plugged == 2 || plugged == 3) "1" else "0")
            setProperty("chargerWirelessOnline", if (plugged == 4) "1" else "0")
            setProperty("chargerTechnology", f("ChargerTechnology").toString())
        }
    }.getOrNull()

    private fun refresh(xp: XposedInterface) {
        val ctx = context ?: return
        val p = queryProperties()
        if (p == null) {
            xp.log(Log.WARN, TAG, "queryProperties 为空: service=${chargerService != null} method=${queryMethodCache != null}")
            cancel()
            return
        }

        // 充电状态：LuckyTool 中 2=充电中, 5=充满；其余为未充电
        val status = getInt(p, "battery_status", -1)
        val charging = status == 2 || status == 5
        if (!charging) {
            cancel()
            return
        }

        val plugged = when {
            getBool(p, "chargerAcOnline") -> "AC"
            getBool(p, "chargerUSBOnline") -> "USB"
            getBool(p, "chargerWirelessOnline") -> "WIRELESS"
            else -> "Battery"
        }

        val level = getInt(p, "battery_capacity", -1)
        val temp = getInt(p, "battery_temp", 0) / 10.0

        // 电压：LuckyTool 先 /1000，非 MTK 平台再 /1000
        val isMtk = runCatching {
            val sp = Class.forName("android.os.SystemProperties")
            val get = sp.getMethod("get", String::class.java, String::class.java)
            (get.invoke(null, "ro.board.platform", "unknown") as? String)
                ?.lowercase()?.startsWith("mt") == true
        }.getOrDefault(false)
        var voltage = getInt(p, "battery_voltage_now", 0) / 1000.0
        if (!isMtk) voltage /= 1000.0

        val currentMa = getInt(p, "battery_current_now", 0) / 1000
        val watt = voltage * kotlin.math.abs(currentMa) / 1000.0

        val tech = resolveTech(
            getInt(p, "chargerTechnology", 1),
            getInt(p, "usb_fast_chg_type", 0),
            getInt(p, "battery_ppschg_ing", 0),
            plugged == "WIRELESS"
        )

        val lines = mutableListOf<String>()
        lines += "充电中${if (level >= 0) " · $level%" else ""}"
        if (voltage > 0) lines += "电压：${String.format("%.2f", voltage)} V"
        if (currentMa != 0) lines += "电流：${kotlin.math.abs(currentMa)} mA"
        if (watt > 0) lines += "功率：${String.format("%.1f", watt)} W"
        if (temp > 0) lines += "温度：${String.format("%.1f", temp)} °C"
        lines += "技术：$tech"
        lines += "方式：$plugged"

        createChannel(ctx)
        val text = lines.joinToString("\n")
        val notification = Notification.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("充电信息")
            .setContentText(lines.firstOrNull().orEmpty())
            .setStyle(Notification.BigTextStyle().bigText(text))
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setPriority(Notification.PRIORITY_LOW)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.notify(NOTIFICATION_ID, notification)
        xp.log(Log.INFO, TAG, "充电信息通知已发布: status=$status ${lines[0]}")
    }

    /** 照抄 LuckyTool 的 techStr 映射 */
    private fun resolveTech(tech: Int, usbType: Int, pps: Int, wireless: Boolean): String = when (tech) {
        1 -> when (usbType) { 3 -> "PD"; 4 -> "QC"; else -> "Normal" }
        2 -> if (wireless) "AirVOOC" else "VOOC"
        3 -> when (usbType) {
            5 -> when (pps) { 1 -> "PrivatePPS"; 2 -> "PublicPPS"; else -> "SUPERVOOC" }
            6 -> when (pps) { 3 -> "PublicUFCS"; 4 -> "PrivateUFCS"; else -> "SUPERVOOC" }
            else -> if (wireless) "AirVOOC" else "SUPERVOOC"
        }
        else -> "Normal"
    }

    private fun getInt(p: Properties, key: String, default: Int): Int =
        p.getProperty(key)?.toIntOrNull() ?: default

    private fun getBool(p: Properties, key: String): Boolean {
        val v = p.getProperty(key) ?: return false
        return v.equals("1", ignoreCase = true) || v.equals("true", ignoreCase = true)
    }

    private fun cancel() {
        val ctx = context ?: return
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.cancel(NOTIFICATION_ID)
    }

    private fun createChannel(ctx: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(CHANNEL_ID, "充电信息", NotificationManager.IMPORTANCE_LOW).apply {
            description = "充电时显示电压、电流、功率等信息"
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
