package com.artk.tool.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.core.DeviceInfo
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ModuleStatus
import com.artk.tool.update.UpdateChecker
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 首页：模块状态卡片 + 设备信息卡片 + 支持开发卡片。
 */
class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        bindModuleState(view)
        bindDevice(view)

        view.findViewById<View>(R.id.cardSupport).setOnClickListener { showSupportDialog() }
    }

    private fun bindModuleState(view: View) {
        val status = ModuleStatus.detect()
        val stateView = view.findViewById<TextView>(R.id.tvModuleState)
        val detailView = view.findViewById<TextView>(R.id.tvModuleDetail)
        val iconView = view.findViewById<ImageView>(R.id.ivModuleState)

        stateView.setText(if (status.active) R.string.module_active else R.string.module_inactive)
        if (status.active) {
            iconView.setColorFilter(ContextCompat.getColor(requireContext(), R.color.accent))
            stateView.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent))
        } else {
            iconView.setColorFilter(ContextCompat.getColor(requireContext(), R.color.text_secondary))
            stateView.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
        }

        val rootLine = if (status.active) {
            "框架版本：LSPosed API ${status.bridgeVersion}"
        } else {
            "未在 LSPosed 中启用，或作用域未勾选本应用"
        }
        detailView.text = buildString {
            appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            appendLine(rootLine)
            append("作用域：${FeatureCatalog.sections.size} 个分类 / 共 ${FeatureCatalog.totalCount()} 项功能")
        }
    }

    private fun bindDevice(view: View) {
        val device = DeviceInfo.read()
        view.findViewById<TextView>(R.id.tvModel).text = "${device.brand} ${device.model}"
        view.findViewById<TextView>(R.id.tvSystem).text =
            "Android ${device.androidRelease} (${device.sdkInt}) · OS ${device.romVersion}"
        view.findViewById<TextView>(R.id.tvBuild).text = device.buildId

        val moreView = view.findViewById<TextView>(R.id.tvMore)
        val arrow = view.findViewById<ImageView>(R.id.ivMore)
        moreView.text = buildString {
            appendLine("ABI：${device.abi}")
            appendLine("指纹：${device.fingerprint}")
            append("充电分支：SDK>=34 ${if (device.sdkSupportedForCharging) "可用" else "不适用"} · " +
                "手电筒分支：SDK>=37 ${if (device.sdkSupportedForFlashlight) "可用" else "不适用"}")
        }
        view.findViewById<View>(R.id.rowMore).setOnClickListener {
            val expand = moreView.visibility != View.VISIBLE
            moreView.visibility = if (expand) View.VISIBLE else View.GONE
            arrow.rotation = if (expand) 180f else 0f
        }

        val enabled = ModulePrefs.enabledCount(requireContext())
        if (enabled > 0) {
            view.findViewById<TextView>(R.id.tvModuleDetail)
                .append("\n已开启 ${enabled} 项开关")
        }
    }

    private fun showSupportDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.home_support)
            .setMessage(
                "${UpdateChecker.GITHUB_REPO}\n\n${UpdateChecker.GITEE_REPO}"
            )
            .setPositiveButton(R.string.update_open_github) { _, _ ->
                openUrl(UpdateChecker.GITHUB_REPO)
            }
            .setNeutralButton(R.string.update_open_gitee) { _, _ ->
                openUrl(UpdateChecker.GITEE_REPO)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun openUrl(url: String) {
        runCatching { startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url))) }
    }
}
