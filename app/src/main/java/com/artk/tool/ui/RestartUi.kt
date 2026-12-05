package com.artk.tool.ui

import android.content.Context
import android.view.View
import android.widget.Toast
import com.artk.tool.R
import com.artk.tool.core.AppLog
import com.artk.tool.core.RootShell
import com.artk.tool.core.RunGate
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

/**
 * 系统重启入口（首页右上角按钮与分类页电源按钮共用）。
 *
 * 「重启」= 整机冷重启（reboot），需二次确认；
 * 「软重启」= 重启 zygote / system_server，界面重新走开机动画但不断电。
 *
 * 应用不会自行提权：只有用户已主动授权 root（root_verified）时才执行命令，
 * 且命令只由用户点击触发。
 */
object RestartUi {

    fun showOptions(context: Context, anchor: View) {
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.action_restart_hint)
            .setItems(
                arrayOf(
                    context.getString(R.string.restart_option_reboot),
                    context.getString(R.string.restart_option_soft)
                )
            ) { _, which ->
                if (which == 0) confirmReboot(context, anchor)
                else executeSoftReboot(context, anchor)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun confirmReboot(context: Context, anchor: View) {
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.restart_reboot_confirm_title)
            .setMessage(R.string.restart_reboot_confirm_msg)
            .setPositiveButton(R.string.restart_option_reboot) { _, _ ->
                // 与 KernelSU 一致：先走 svc power reboot，失败再回退 reboot
                execute(
                    context,
                    "/system/bin/svc power reboot || /system/bin/reboot",
                    anchor,
                    R.string.restart_do_reboot
                )
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun executeSoftReboot(context: Context, anchor: View) {
        // KernelSU 官方软重启：ksud soft-reboot（重启 framework 但保留 kernel uptime）。
        // 与 KernelSU 管理器调用 libksud.so soft-reboot 行为一致，实测有效。
        // 优先用 ksud 标准路径，回退到 KernelSU 新版 bin 目录。
        val command = "if [ -x /data/adb/ksud ]; then /data/adb/ksud soft-reboot; " +
            "elif [ -x /data/adb/ksu/bin/ksud ]; then /data/adb/ksu/bin/ksud soft-reboot; " +
            "else echo 'ksud not found'; exit 1; fi"
        execute(context, command, anchor, R.string.restart_do_soft)
    }

    private fun execute(context: Context, command: String, anchor: View, pendingMsg: Int) {
        if (!RunGate.isRootGranted(context)) {
            MaterialAlertDialogBuilder(context)
                .setTitle(R.string.root_required_title)
                .setMessage(R.string.root_required_msg)
                .setPositiveButton(R.string.action_close, null)
                .show()
            return
        }

        AppLog.i(AppLog.Category.RESTART, "RestartUi", "执行重启命令: $command")
        Snackbar.make(anchor, pendingMsg, Snackbar.LENGTH_SHORT).show()
        Thread {
            val result = RootShell.exec(command, timeoutSeconds = 4)
            AppLog.i(
                AppLog.Category.RESTART, "RestartUi",
                "重启命令返回: ${result?.take(200) ?: "无输出（可能已重启）"}"
            )
            val appContext = context.applicationContext
            android.os.Handler(android.os.Looper.getMainLooper()).post {
                if (result == null) {
                    Toast.makeText(appContext, R.string.restart_failed, Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }
}
