package com.artk.tool.core

import android.content.Context
import android.provider.Settings

/**
 * ColorOS「权限监控」开关显示控制。
 *
 * 逆向结论（Settings.apk → SystemOptimizationPreferenceController.isAvailable()）：
 *  - 开关在中文（非 en）语言下被隐藏，只有英文才显示
 *  - 非 en 时的显示条件：Settings.Secure["system_opt_enable"] == 1
 *  - 设为 1 即可让开关在中文下显示，无需修改系统语言、无需 root
 *
 * 用户只需「显示开关」，不控制其开关状态，因此本类仅负责写 system_opt_enable=1。
 */
object PermissionMonitorController {

    private const val KEY_SYSTEM_OPT = "system_opt_enable"

    /** 当前是否已让开关显示 */
    fun isSwitchVisible(context: Context): Boolean = runCatching {
        Settings.Secure.getInt(context.contentResolver, KEY_SYSTEM_OPT, 0) == 1
    }.getOrDefault(false)

    /** 让开关显示：等价于 [setSwitchVisible] 传 true */
    fun showSwitch(context: Context): Result<Unit> = setSwitchVisible(context, true)

    /**
     * 设置开关显示状态（写 1 / 0）：先 app 直写，失败再借 root 写。
     * 写完都回读校验，避免「写成功但系统没吃到」的假成功。
     */
    fun setSwitchVisible(context: Context, visible: Boolean): Result<Unit> {
        val target = if (visible) 1 else 0
        // 1) app 直写（部分 ROM 允许）
        val direct = runCatching {
            Settings.Secure.putInt(context.contentResolver, KEY_SYSTEM_OPT, target)
            Settings.Secure.getInt(context.contentResolver, KEY_SYSTEM_OPT, -1) == target
        }.getOrDefault(false)
        if (direct) {
            AppLog.i("PermissionMonitor", "app 直写 system_opt_enable=$target 成功")
            return Result.success(Unit)
        }
        // 2) 借 root 写（设备已 root 时无需用户操作）
        val rootOut = RootShell.exec("settings put secure $KEY_SYSTEM_OPT $target")
        val ok = runCatching {
            Settings.Secure.getInt(context.contentResolver, KEY_SYSTEM_OPT, -1) == target
        }.getOrDefault(false)
        if (rootOut != null && ok) {
            AppLog.i("PermissionMonitor", "root 写 system_opt_enable=$target 成功")
            return Result.success(Unit)
        }
        val ex = IllegalStateException("app 与 root 均写入失败（target=$target）")
        AppLog.e("PermissionMonitor", ex.message ?: "")
        return Result.failure(ex)
    }

    /** adb 备用命令（app 无 WRITE_SECURE_SETTINGS 权限且没有 root 时用） */
    fun adbCommand(visible: Boolean = true): String =
        "adb shell settings put secure $KEY_SYSTEM_OPT ${if (visible) 1 else 0}"
}
