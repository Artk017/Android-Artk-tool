package com.artk.tool.ui

import android.content.Context
import com.artk.tool.R
import com.artk.tool.core.Feature
import com.artk.tool.core.ModulePrefs
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 多选模式功能（feature.isModeFeature）的单选对话框。
 * 选中后回传字符串下标（"0"/"1"/"2"...），与 [Feature.modeOptions] 一一对应。
 */
object ModeDialog {

    fun show(context: Context, feature: Feature, onSelected: (String) -> Unit) {
        val current = ModulePrefs.getMode(context, feature.id, "0").toIntOrNull() ?: 0
        val options = feature.modeOptions.toTypedArray()
        MaterialAlertDialogBuilder(context)
            .setTitle(feature.title)
            .setSingleChoiceItems(options, current) { _, which ->
                onSelected(which.toString())
            }
            .setPositiveButton(R.string.action_close, null)
            .show()
    }
}
