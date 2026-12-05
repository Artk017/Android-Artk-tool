package com.artk.tool.ui

import android.content.Context
import android.content.DialogInterface
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.artk.tool.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 液态玻璃风格弹窗工具：替代系统默认单选/消息弹窗。
 * 视觉语言与底栏、卡片统一：半透明玻璃卡片 + 高光描边 + 主题强调色。
 */
object ArtkDialog {

    /** 单选弹窗：选中项用主题色高亮（accentSoft 背景 + accent 文字 + 左侧色条） */
    fun showSingleChoice(
        context: Context,
        title: String,
        items: Array<String>,
        current: Int,
        onPick: (Int) -> Unit
    ) {
        val content = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
        val density = context.resources.displayMetrics.density
        val pad = (10 * density).toInt()
        val accent = resolveAttr(context, R.attr.artkAccent, R.color.accent_blue)
        val accentSoft = resolveAttr(context, R.attr.artkAccentSoft, R.color.accent_blue_soft)
        val text = resolveAttr(context, R.attr.artkText, R.color.text_primary)

        var dialogRef: DialogInterface? = null

        items.forEachIndexed { index, label ->
            val selected = index == current
            val bar = ContextCompat.getDrawable(context, R.drawable.bg_dialog_option)?.mutate()?.apply {
                setTint(if (selected) accent else Color.TRANSPARENT)
            }
            bar?.setBounds(0, 0, (4 * density).toInt(), (20 * density).toInt())

            val row = TextView(context).apply {
                this.text = label
                textSize = 15f
                setTextColor(if (selected) accent else text)
                typeface = if (selected) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
                background = ContextCompat.getDrawable(context, R.drawable.bg_dialog_option)?.mutate()?.apply {
                    setTint(if (selected) accentSoft else Color.TRANSPARENT)
                }
                gravity = Gravity.CENTER_VERTICAL
                compoundDrawablePadding = (12 * density).toInt()
                setCompoundDrawables(bar, null, null, null)
                setPadding((pad + 3 * density).toInt(), pad, pad, pad)
                setOnClickListener {
                    onPick(index)
                    dialogRef?.dismiss()
                }
            }
            content.addView(
                row,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = if (index == 0) 0 else (4 * density).toInt() }
            )
        }

        dialogRef = build(context, title, content)
    }

    /** 普通消息弹窗（标题 + 正文 + 关闭） */
    fun showMessage(context: Context, title: String, message: String) {
        val tv = TextView(context).apply {
            this.text = message
            textSize = 14.5f
            setTextColor(resolveAttr(context, R.attr.artkText2, R.color.text_secondary))
            val p = (2 * context.resources.displayMetrics.density).toInt()
            setPadding(0, 0, 0, p)
        }
        build(context, title, tv)
    }

    /** 确认弹窗（标题 + 正文 + 确认/关闭），玻璃风格，替代系统 MaterialAlertDialog */
    fun showConfirm(
        context: Context,
        title: String,
        message: String,
        confirmLabel: String,
        onConfirm: () -> Unit
    ) {
        val density = context.resources.displayMetrics.density
        val pad = (10 * density).toInt()
        val accent = resolveAttr(context, R.attr.artkAccent, R.color.accent_blue)
        val text = resolveAttr(context, R.attr.artkText, R.color.text_primary)
        val content = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
        val msgView = TextView(context).apply {
            this.text = message
            textSize = 14.5f
            setTextColor(resolveAttr(context, R.attr.artkText2, R.color.text_secondary))
            setPadding(0, 0, 0, (8 * density).toInt())
        }
        content.addView(msgView)
        var dialogRef: DialogInterface? = null
        val confirmView = TextView(context).apply {
            this.text = confirmLabel
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(accent)
            gravity = Gravity.CENTER
            background = ContextCompat.getDrawable(context, R.drawable.bg_dialog_option)?.mutate()?.apply {
                setTint(resolveAttr(context, R.attr.artkAccentSoft, R.color.accent_blue_soft))
            }
            setPadding(pad, pad, pad, pad)
            setOnClickListener {
                onConfirm()
                dialogRef?.dismiss()
            }
        }
        content.addView(confirmView, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = (4 * density).toInt() })
        dialogRef = build(context, title, content)
    }

    /** 正文 + 多个操作按钮（垂直排列，主题色高亮），用于更新等场景 */
    fun showActions(
        context: Context,
        title: String,
        message: String,
        actions: List<Pair<String, () -> Unit>>
    ) {
        val density = context.resources.displayMetrics.density
        val pad = (10 * density).toInt()
        val accent = resolveAttr(context, R.attr.artkAccent, R.color.accent_blue)
        val accentSoft = resolveAttr(context, R.attr.artkAccentSoft, R.color.accent_blue_soft)
        val content = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
        val msgView = TextView(context).apply {
            this.text = message
            textSize = 14f
            setTextColor(resolveAttr(context, R.attr.artkText2, R.color.text_secondary))
            setPadding(0, 0, 0, (8 * density).toInt())
        }
        content.addView(msgView)
        var dialogRef: DialogInterface? = null
        actions.forEach { (label, action) ->
            val btn = TextView(context).apply {
                this.text = label
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(accent)
                gravity = Gravity.CENTER
                background = ContextCompat.getDrawable(context, R.drawable.bg_dialog_option)?.mutate()?.apply {
                    setTint(accentSoft)
                }
                setPadding(pad, pad, pad, pad)
                setOnClickListener {
                    action()
                    dialogRef?.dismiss()
                }
            }
            content.addView(btn, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = (4 * density).toInt() })
        }
        dialogRef = build(context, title, content)
    }

    /** 列表弹窗（无选中态，点按即执行） */
    fun showItems(
        context: Context,
        title: String,
        items: Array<String>,
        onPick: (Int) -> Unit
    ) {
        showItemsInternal(context, title, items, null, null, onPick)
    }

    /**
     * 列表弹窗 + 一个主操作按钮（如「重启」）。
     * 主按钮排在「关闭」左侧，样式为主题色浅底胶囊；未传 actionLabel 时不显示。
     */
    fun showItemsWithAction(
        context: Context,
        title: String,
        items: Array<String>,
        actionLabel: String,
        onAction: () -> Unit,
        onPick: (Int) -> Unit = {}
    ) {
        showItemsInternal(context, title, items, actionLabel, onAction, onPick)
    }

    private fun showItemsInternal(
        context: Context,
        title: String,
        items: Array<String>,
        actionLabel: String?,
        onAction: (() -> Unit)?,
        onPick: (Int) -> Unit
    ) {
        val content = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
        val density = context.resources.displayMetrics.density
        val pad = (10 * density).toInt()
        val text = resolveAttr(context, R.attr.artkText, R.color.text_primary)

        var dialogRef: DialogInterface? = null
        items.forEachIndexed { index, label ->
            val row = TextView(context).apply {
                this.text = label
                textSize = 15f
                setTextColor(text)
                background = ContextCompat.getDrawable(context, R.drawable.bg_row_ripple)
                setPadding((pad + 3 * density).toInt(), pad, pad, pad)
                setOnClickListener {
                    onPick(index)
                    dialogRef?.dismiss()
                }
            }
            content.addView(
                row,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = if (index == 0) 0 else (4 * density).toInt() }
            )
        }
        dialogRef = build(context, title, content, actionLabel, onAction)
    }

    private fun build(
        context: Context,
        title: String,
        content: View,
        actionLabel: String? = null,
        onAction: (() -> Unit)? = null
    ): DialogInterface {
        val view = View.inflate(context, R.layout.dialog_artk_choice, null)
        view.findViewById<TextView>(R.id.tvDialogTitle).text = title
        view.findViewById<LinearLayout>(R.id.optionsContainer).addView(
            content,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        val dialog = MaterialAlertDialogBuilder(context)
            .setView(view)
            .show()
        // 去掉 Material 默认的白色 window 背景，露出自定义玻璃卡片
        dialog.window?.setDimAmount(0.55f)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        // 精致小巧：宽度取屏幕宽 - 48dp，上限 320dp
        val dm = android.util.DisplayMetrics()
        @Suppress("DEPRECATION")
        context.resources.displayMetrics.let { dm.setTo(it) }
        val maxW = (320 * dm.density).toInt()
        val wanted = dm.widthPixels - (48 * dm.density).toInt()
        dialog.window?.setLayout(Math.min(wanted, maxW), android.view.WindowManager.LayoutParams.WRAP_CONTENT)
        view.findViewById<View>(R.id.btnDialogClose).setOnClickListener { dialog.dismiss() }

        val actionView = view.findViewById<TextView>(R.id.btnDialogAction)
        if (actionLabel != null && onAction != null) {
            actionView.text = actionLabel
            actionView.setTextColor(resolveAttr(context, R.attr.artkAccent, R.color.accent_blue))
            actionView.background = ContextCompat.getDrawable(context, R.drawable.bg_pill_soft)
                ?.mutate()?.apply {
                    setTint(resolveAttr(context, R.attr.artkAccentSoft, R.color.accent_blue_soft))
                }
            actionView.visibility = View.VISIBLE
            actionView.setOnClickListener {
                onAction()
                dialog.dismiss()
            }
        } else {
            actionView.visibility = View.GONE
        }
        return dialog
    }

    private fun resolveAttr(context: Context, attr: Int, fallback: Int): Int {
        val a = context.theme.obtainStyledAttributes(intArrayOf(attr))
        return try { a.getColor(0, ContextCompat.getColor(context, fallback)) } finally { a.recycle() }
    }
}
