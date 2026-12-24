package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.core.HookPrefs
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能：未连接蓝牙时隐藏状态栏蓝牙图标（statusbar_hide_bt_icon）。
 *
 * hook `OplusPhoneStatusBarPolicyExImpl` 里名含 updateBluetooth 的方法（V17 为 updateBluetooth$1()V），
 * before 阶段读 bluetoothController.mEnabled / .mConnectionState；
 * 蓝牙已开但未连接（state != 2）时调 setIconVisibility(slotBluetooth, false) 并短路原方法。
 *
 * libxposed 版：hook(m).intercept { chain -> ...; chain.proceed() }，
 * 开关从 RemotePreferences 现读，改开关无需重启 SystemUI。
 */
object StatusBarBluetoothIconHook {

    const val FEATURE_ID = "statusbar_hide_bt_icon"

    private const val TAG = "ArtkTool"
    private const val CLASS_PRIMARY = "com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl"
    private const val CLASS_FALLBACK = "com.oplusos.systemui.statusbar.phone.PhoneStatusBarPolicyEx"
    private const val STATE_CONNECTED = 2

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        for (className in arrayOf(CLASS_PRIMARY, CLASS_FALLBACK)) {
            val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
            if (clazz == null) {
                HookLog.info(xp, TAG, "类不存在，跳过: $className")
                continue
            }
            val target = findUpdateMethod(clazz)
            if (target == null) {
                HookLog.info(xp, TAG, "类存在但未找到 updateBluetooth* 方法: $className")
                continue
            }
            val registered = runCatching {
                xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val owner = chain.thisObject
                    var handled = false
                    if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        handled = runCatching { hideIfDisconnected(owner) }
                            .onFailure { xp.log(Log.WARN, TAG, "蓝牙图标 hook 失败: ${it.message}") }
                            .getOrDefault(false)
                    }
                    if (handled) null else chain.proceed()
                }
            }
            if (registered.isSuccess) {
                HookLog.info(
                    xp, TAG,
                    "已 hook $className.${target.name}(${target.parameterTypes.joinToString(",") { it.simpleName }})"
                )
                return true
            }
            xp.log(Log.WARN, TAG, "hook 注册失败: $className.${target.name} → ${registered.exceptionOrNull()?.message}")
        }
        xp.log(Log.WARN, TAG, "statusbar_hide_bt_icon 未生效：两个候选类均未命中")
        return false
    }

    /** 名含 updateBluetooth 取目标方法；同名单冲突时优先无参版本（V17 的 updateBluetooth$1 为 ()V）。 */
    private fun findUpdateMethod(clazz: Class<*>): Method? =
        clazz.declaredMethods
            .filter { !it.isSynthetic && it.name.contains("updateBluetooth") }
            .maxByOrNull { if (it.parameterTypes.isEmpty()) 1 else 0 }

    /** 返回 true 表示本轮已把图标掐掉、应短路原方法。 */
    private fun hideIfDisconnected(owner: Any): Boolean {
        val controller = findField(owner.javaClass, "bluetoothController", "BluetoothController")
            ?.get(owner) ?: return false
        val enabledField = findField(controller.javaClass, "mEnabled", null) ?: return false
        val stateField = findField(controller.javaClass, "mConnectionState", null) ?: return false
        val enabled = enabledField.getBoolean(controller)
        val connectionState = stateField.getInt(controller)
        if (!enabled || connectionState == STATE_CONNECTED) return false

        val iconController = findField(owner.javaClass, "statusBarIconController", "StatusBarIconController")
            ?.get(owner) ?: return false
        val slot = findField(owner.javaClass, "slotBluetooth", null)?.get(owner) as? String ?: return false
        setIconVisibility(iconController, slot, false)
        return true
    }

    private fun findField(clazz: Class<*>, name: String, typeNameHint: String?): Field? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            for (f in c.declaredFields) {
                if (f.name == name && (typeNameHint == null || f.type.name.contains(typeNameHint))) {
                    f.isAccessible = true
                    return f
                }
            }
            c = c.superclass
        }
        if (typeNameHint != null) {
            var c2: Class<*>? = clazz
            while (c2 != null && c2 != Any::class.java) {
                for (f in c2.declaredFields) {
                    if (!Modifier.isStatic(f.modifiers) && f.type.name.contains(typeNameHint)) {
                        f.isAccessible = true
                        return f
                    }
                }
                c2 = c2.superclass
            }
        }
        return null
    }

    private fun setIconVisibility(iconController: Any, slot: String, visible: Boolean) {
        val candidates = iconController.javaClass.methods + iconController.javaClass.declaredMethods
        for (m in candidates) {
            if (m.name == "setIconVisibility" && m.parameterTypes.size == 2 &&
                m.parameterTypes[0] == String::class.java &&
                m.parameterTypes[1] == Boolean::class.javaPrimitiveType
            ) {
                m.isAccessible = true
                m.invoke(iconController, slot, visible)
                return
            }
        }
        throw NoSuchMethodException("setIconVisibility(String, boolean) on ${iconController.javaClass.name}")
    }
}
