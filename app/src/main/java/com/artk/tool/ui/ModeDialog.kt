package com.artk.tool.ui

import android.content.Context
import com.artk.tool.core.Feature
import com.artk.tool.core.ModulePrefs

/**
 * 多选模式功能（feature.isModeFeature）的单选对话框，交互照 LuckyTool 的
 * PrefPageBuilder.list / ChoiceDialogFrame：
 *  - 标题即功能名；
 *  - 单选列表逐项展示 [Feature.modeOptions]；
 *  - 点选任意项立即写入并关闭对话框（无二次确认、无「确定」按钮）；
 *  - 保留「关闭」用于取消（保持当前值不变）。
 *
 * 选中值以下标字符串（"0"/"1"/"2"）回传，与 Hook 侧分派一一对应。
 */
object ModeDialog {

    fun show(context: Context, feature: Feature, onSelected: (String) -> Unit) {
        val current = ModulePrefs.getMode(context, feature.id, "0").toIntOrNull() ?: 0
        // 与设置页统一：液态玻璃单选弹窗
        ArtkDialog.showSingleChoice(context, feature.title, feature.modeOptions.toTypedArray(), current) { which ->
            onSelected(which.toString())
        }
    }
}
