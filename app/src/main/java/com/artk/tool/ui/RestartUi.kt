package com.artk.tool.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.View
import com.artk.tool.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

/**
 * 重启指引弹窗（首页右上角按钮与分类页电源按钮共用）。
 *
 * 应用不主动申请 root，因此重启只给出可操作的指引和命令，
 * 是否执行完全由用户在系统/管理器侧决定。
 */
object RestartUi {

    /** 右上角按钮：两个选项，重启需要二次确认，软重启直接进入指引 */
    fun showOptions(context: Context, packages: List<String>, anchor: View) {
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.action_restart_hint)
            .setItems(
                arrayOf(
                    context.getString(R.string.restart_option_reboot),
                    context.getString(R.string.restart_option_soft)
                )
            ) { _, which ->
                if (which == 0) confirmReboot(context, packages, anchor)
                else showGuide(context, packages, anchor)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun confirmReboot(context: Context, packages: List<String>, anchor: View) {
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.restart_reboot_confirm_title)
            .setMessage(R.string.restart_reboot_confirm_msg)
            .setPositiveButton(R.string.restart_option_reboot) { _, _ ->
                showGuide(context, packages, anchor)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    /** 与分类页电源按钮完全一致的重启指引 */
    fun showGuide(context: Context, packages: List<String>, anchor: View) {
        val command = packages.distinct().joinToString("\n") {
            "adb shell su -c \"killall $it\""
        }

        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.action_restart_hint)
            .setMessage(
                "开关改动后需要让宿主进程重新加载模块。\n\n" +
                    "本应用不申请 root 权限，请用下面任一方式重启：\n" +
                    "1) 重启手机（最稳）\n" +
                    "2) 在 LSPosed 管理器中对本模块点「软重启」\n" +
                    "3) 电脑执行：\n$command"
            )
            .setPositiveButton(R.string.restart_copy_command) { _, _ ->
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("artk-restart", command))
                Snackbar.make(anchor, R.string.restart_copied, Snackbar.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }
}
