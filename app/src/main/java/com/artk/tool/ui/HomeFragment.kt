package com.artk.tool.ui

import android.content.Intent
import android.net.Uri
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
import com.artk.tool.core.RootChecker
import com.artk.tool.update.UpdateChecker
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 首页：模块状态 + Root 权限 + 模块总开关 + 设备信息 + 支持开发。
 *
 * Root 策略（硬约束）：
 *  - 进入页面只做**只读探测**（su 文件 / root 管理器包名），绝不执行 su；
 *  - 只有用户点「检测 root 授权」、或弹窗里点「立即检测」，才会发起一次 su 请求，
 *    授权与否由系统 / KernelSU / Magisk 弹窗交给用户决定；
 *  - 未获得授权时，模块总开关禁用且不可被打开。
 */
class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var rootStateView: TextView
    private lateinit var rootDetailView: TextView
    private lateinit var verifyButton: MaterialButton
    private lateinit var masterSwitch: MaterialSwitch
    private lateinit var masterHint: TextView

    private var rootEnv: RootChecker.Env = RootChecker.Env.NONE
    private var rootGranted = false
    private var verifying = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rootStateView = view.findViewById(R.id.tvRootState)
        rootDetailView = view.findViewById(R.id.tvRootDetail)
        verifyButton = view.findViewById(R.id.btnVerifyRoot)
        masterSwitch = view.findViewById(R.id.switchMaster)
        masterHint = view.findViewById(R.id.tvMasterHint)

        bindModuleState(view)
        bindRootCard()
        bindDevice(view)

        verifyButton.setOnClickListener { confirmVerify() }
        view.findViewById<View>(R.id.rowMaster).setOnClickListener { showRootRequiredDialog() }
        view.findViewById<View>(R.id.cardSupport).setOnClickListener { showSupportDialog() }
    }

    // region 模块状态与设备信息

    private fun bindModuleState(view: View) {
        val status = ModuleStatus.detect()
        val stateView = view.findViewById<TextView>(R.id.tvModuleState)
        val detailView = view.findViewById<TextView>(R.id.tvModuleDetail)
        val iconView = view.findViewById<ImageView>(R.id.ivModuleState)
        val accent = ContextCompat.getColor(requireContext(), R.color.accent)
        val muted = ContextCompat.getColor(requireContext(), R.color.text_secondary)

        stateView.setText(if (status.active) R.string.module_active else R.string.module_inactive)
        stateView.setTextColor(if (status.active) accent else muted)
        iconView.setColorFilter(if (status.active) accent else muted)

        val frameworkLine = if (status.active) {
            "框架版本：LSPosed API ${status.bridgeVersion}"
        } else {
            "未在 LSPosed 中启用，或作用域未勾选本应用"
        }
        detailView.text = buildString {
            appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            appendLine(frameworkLine)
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
    }

    // endregion

    // region Root 与总开关

    private fun bindRootCard() {
        val context = requireContext()
        rootEnv = RootChecker.detectEnvironment(context)

        // 探测不到 root 环境时作废历史授权，避免卸载 root 后仍显示已授权
        if (rootEnv == RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)) {
            ModulePrefs.setRootVerified(context, false)
        }
        rootGranted = rootEnv != RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)
        renderRootCard()
    }

    private fun renderRootCard() {
        val context = requireContext()

        when {
            rootEnv == RootChecker.Env.NONE -> {
                rootStateView.setText(R.string.root_state_none)
                rootStateView.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
                rootDetailView.setText(R.string.root_detail_none)
            }

            rootGranted -> {
                rootStateView.text = getString(R.string.root_state_granted, rootEnv.label)
                rootStateView.setTextColor(ContextCompat.getColor(context, R.color.accent))
                rootDetailView.setText(R.string.root_detail_verified)
            }

            else -> {
                rootStateView.text = getString(R.string.root_state_denied, rootEnv.label)
                rootStateView.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
                rootDetailView.text = getString(R.string.root_detail_need_grant, rootEnv.label)
            }
        }

        verifyButton.isEnabled = !verifying
        verifyButton.setText(if (verifying) R.string.root_verifying else R.string.root_verify_button)

        masterSwitch.setOnCheckedChangeListener(null)
        if (rootGranted) {
            masterSwitch.isEnabled = true
            masterSwitch.alpha = 1f
            masterSwitch.isChecked = ModulePrefs.isMasterEnabled(context)
            masterHint.setText(
                if (masterSwitch.isChecked) R.string.master_unlocked_hint else R.string.master_locked_hint
            )
        } else {
            masterSwitch.isChecked = false
            masterSwitch.isEnabled = false
            masterSwitch.alpha = 0.38f
            masterHint.setText(R.string.master_locked_hint)
        }
        masterSwitch.setOnCheckedChangeListener { _, checked -> onMasterToggled(checked) }
    }

    private fun onMasterToggled(checked: Boolean) {
        if (!rootGranted) {
            masterSwitch.setOnCheckedChangeListener(null)
            masterSwitch.isChecked = false
            masterSwitch.setOnCheckedChangeListener { _, c -> onMasterToggled(c) }
            showRootRequiredDialog()
            return
        }
        ModulePrefs.setMasterEnabled(requireContext(), checked)
        masterHint.setText(if (checked) R.string.master_unlocked_hint else R.string.master_locked_hint)
        snack(if (checked) R.string.master_on else R.string.master_off)
    }

    private fun confirmVerify() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.root_required_title)
            .setMessage(R.string.root_required_msg)
            .setPositiveButton(R.string.action_verify_now) { _, _ -> startVerify() }
            .setNegativeButton(R.string.action_later, null)
            .show()
    }

    private fun startVerify() {
        if (verifying) return
        verifying = true
        renderRootCard()

        Thread {
            val granted = RootChecker.requestVerify()
            if (!isAdded) return@Thread
            activity?.runOnUiThread {
                if (!isAdded) return@runOnUiThread
                verifying = false
                ModulePrefs.setRootVerified(requireContext(), granted)
                rootGranted = granted
                renderRootCard()
                if (granted) {
                    snack(R.string.root_verify_ok)
                } else {
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle(R.string.root_required_title)
                        .setMessage(R.string.root_verify_fail)
                        .setPositiveButton(R.string.action_close, null)
                        .show()
                }
            }
        }.start()
    }

    private fun showRootRequiredDialog() {
        if (!isAdded) return
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.root_required_title)
            .setMessage(R.string.root_required_msg)
            .setPositiveButton(R.string.action_verify_now) { _, _ -> startVerify() }
            .setNegativeButton(R.string.action_later, null)
            .show()
    }

    // endregion

    private fun showSupportDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.home_support)
            .setMessage("${UpdateChecker.GITHUB_REPO}\n\n${UpdateChecker.GITEE_REPO}")
            .setPositiveButton(R.string.update_open_github) { _, _ -> openUrl(UpdateChecker.GITHUB_REPO) }
            .setNeutralButton(R.string.update_open_gitee) { _, _ -> openUrl(UpdateChecker.GITEE_REPO) }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    private fun snack(resId: Int) {
        Snackbar.make(requireView(), resId, Snackbar.LENGTH_SHORT).show()
    }
}
