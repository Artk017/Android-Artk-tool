package com.artk.tool.hook.telegram

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView

/**
 * Telegram 内悬浮「下载」按钮 + 点击弹窗（实时更新）。
 *
 *  - 有真实下载（ui6 任务，带文件名）时显示一个小按钮
 *  - 点击按钮弹出对话框，显示文件名 / 百分比 / 速度
 *  - 下载过程中 info 每次更新，若弹窗正开着，主动刷新它的 message TextView
 *  - 下载完成后按钮变成 ✓，保留最后状态供查看
 *
 * 状态由 Hook 层的 ui6 主路径写入（唯一数据源），避免缓存下载污染。
 */
object TelegramDownloadOverlay {

    data class Info(val name: String, val percent: Int, val speedKb: Long)

    @Volatile
    private var info: Info? = null

    @Volatile
    private var button: TextView? = null

    @Volatile
    private var activeDialog: AlertDialog? = null

    fun update(context: Context, name: String, percent: Int, speedKb: Long) {
        info = Info(name, percent, speedKb)
        refreshDialog()   // 弹窗开着时实时刷新内容

        val activity = currentActivity() ?: return
        val decor = activity.window?.decorView as? FrameLayout ?: return

        if (button == null || button?.parent == null) {
            val btn = TextView(context).apply {
                text = "↓"
                textSize = 16f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                background = GradientDrawable().apply {
                    setColor(Color.parseColor("#E62B7DE9"))
                    cornerRadius = 20f
                }
                isClickable = true
                // ⚠️ 必须用 Activity Context 弹窗；Application Context 会抛 BadTokenException
                setOnClickListener {
                    android.util.Log.i("ArtkTool", "下载按钮被点击")
                    val act = currentActivity()
                    if (act != null && !act.isFinishing) showDialog(act)
                    else android.util.Log.w("ArtkTool", "下载按钮点击：拿不到可用 Activity")
                }
            }
            val lp = FrameLayout.LayoutParams(dp(context, 40), dp(context, 40)).apply {
                gravity = Gravity.TOP or Gravity.END
                topMargin = dp(context, 60)
                rightMargin = dp(context, 16)
            }
            runCatching { decor.addView(btn, lp) }
            button = btn
        } else {
            button?.text = if (percent >= 100) "✓" else "↓"
        }
    }

    /** 下载完成：按钮变勾，不隐藏（保留最后状态供查看） */
    fun markDone() {
        button?.text = "✓"
        refreshDialog()
    }

    fun hide() {
        button?.let { btn ->
            runCatching { (btn.parent as? ViewGroup)?.removeView(btn) }
        }
        button = null
        info = null
        runCatching { activeDialog?.dismiss() }
        activeDialog = null
    }

    /** 弹窗正开着时，把最新进度写进它的 message TextView */
    private fun refreshDialog() {
        val dlg = activeDialog
        if (dlg == null || !dlg.isShowing) return
        val cur = info ?: return
        runCatching {
            val msg = dlg.window?.decorView?.findViewById<TextView>(android.R.id.message)
            if (msg != null) msg.text = formatBody(cur)
        }
    }

    private fun formatBody(cur: Info): String {
        val speedText = when {
            cur.speedKb >= 1024 -> "%.1f MB/s".format(cur.speedKb / 1024f)
            cur.speedKb > 0 -> "${cur.speedKb} KB/s"
            else -> "计算中"
        }
        return if (cur.percent >= 100) {
            "${cur.name}\n\n已完成 100%"
        } else {
            "${cur.name}\n\n${cur.percent}%   ·   $speedText"
        }
    }

    private fun showDialog(context: Context) {
        val cur = info ?: return
        runCatching {
            val dlg = AlertDialog.Builder(context)
                .setTitle("Telegram 下载")
                .setMessage(formatBody(cur))
                .setPositiveButton("关闭", null)
                .setOnDismissListener { activeDialog = null }
                .show()
            activeDialog = dlg
        }.onFailure {
            android.util.Log.w("ArtkTool", "下载弹窗失败: ${it.message}")
        }
    }

    private fun dp(c: Context, v: Int): Int =
        (v * c.resources.displayMetrics.density).toInt()

    private fun currentActivity(): Activity? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val m = at.getDeclaredMethod("currentActivityThread")
        m.isAccessible = true
        val atObj = m.invoke(null) ?: return null
        val f = atObj.javaClass.getDeclaredField("mActivities")
        f.isAccessible = true
        val map = f.get(atObj) as? Map<*, *> ?: return null
        for (r in map.values) {
            if (r == null) continue
            val af = r.javaClass.getDeclaredField("activity")
            af.isAccessible = true
            val a = af.get(r) as? Activity
            if (a != null && !a.isFinishing) return a
        }
        null
    }.getOrNull()
}
