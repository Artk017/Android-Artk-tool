package com.artk.tool.core

import android.content.Context
import android.widget.Toast
import com.artk.tool.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

/**
 * 作用域快捷重启：注入类功能改动后需重启对应宿主进程才生效。
 *
 * - system_server（android）：软重启（ksud soft-reboot），等价重启 framework
 * - 其它 scope：force-stop 对应包；SystemUI 用 killall 更彻底（含子进程）
 */
object ScopeRestart {

    /** 重启指定作用域；返回命令是否提交成功 */
    fun restart(context: Context, scope: ScopeProcess, anchor: android.view.View): Boolean {
        if (!RunGate.isRootGranted(context)) return false
        val command = when (scope) {
            ScopeProcess.SYSTEM_SERVER ->
                "if [ -x /data/adb/ksud ]; then /data/adb/ksud soft-reboot; " +
                    "elif [ -x /data/adb/ksu/bin/ksud ]; then /data/adb/ksu/bin/ksud soft-reboot; " +
                    "else /system/bin/svc power reboot || /system/bin/reboot; fi"
            ScopeProcess.SYSTEM_UI -> "killall com.android.systemui"
            else -> "am force-stop ${scope.packageName}"
        }
        Snackbar.make(anchor, "正在重启 ${scope.label} 作用域…", Snackbar.LENGTH_SHORT).show()
        Thread {
            RootShell.exec(command, timeoutSeconds = 5)
        }.start()
        return true
    }

    /** 弹出作用域选择（用于顶栏快捷按钮） */
    fun showPicker(context: Context, scopes: List<ScopeProcess>, anchor: android.view.View) {
        if (scopes.isEmpty()) {
            Toast.makeText(context, R.string.scope_restart_none, Toast.LENGTH_SHORT).show()
            return
        }
        val unique = scopes.distinct()
        val items = unique.map { "${it.label} (${it.packageName})" }.toTypedArray()
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.scope_restart_title)
            .setItems(items) { _, which ->
                if (!restart(context, unique[which], anchor)) {
                    Toast.makeText(context, R.string.root_required_title, Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }
}
