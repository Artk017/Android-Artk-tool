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
 * 首页。
 *
 * 未获得 root 时：整页只保留 Root 权限卡片，设备信息、模块状态、总开关、支持开发全部隐藏。
 * 获得 root 后：Root 卡片自身隐藏，其余内容显示（含模块总开关）。
 *
 * Root 策略：进页面只做只读探测；只有用户点「检测 root 授权」并二次确认后才发起一次 su。
 */
class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var cardRoot: View
    private lateinit var cardModule: View
    private lateinit var cardMaster: View
    private lateinit var cardDevice: View
    private lateinit var cardSupport: View
    private lateinit var footer: View

    private lateinit var rootStateView: TextView
    private lateinit var rootDetailView: TextView
    private lateinit var verifyButton: MaterialButton
    private lateinit var masterSwitch: MaterialSwitch
    private lateinit var masterHint: TextView

    private var rootEnv: RootChecker.Env = RootChecker.Env.NONE
    private var rootGranted = false
    private var moduleActive = false
    private var verifying = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        cardRoot = view.findViewById(R.id.cardRoot)
        cardModule = view.findViewById(R.id.cardModule)
        cardMaster = view.findViewById(R.id.cardMaster)
        cardDevice = view.findViewById(R.id.cardDevice)
        cardSupport = view.findViewById(R.id.cardSupport)
        footer = view.findViewById(R.id.tvFooter)

        rootStateView = view.findViewById(R.id.tvRootState)
        rootDetailView = view.findViewById(R.id.tvRootDetail)
        verifyButton = view.findViewById(R.id.btnVerifyRoot)
        masterSwitch = view.findViewById(R.id.switchMaster)
        masterHint = view.findViewById(R.id.tvMasterHint)

        applyRootState()
    }

    override fun onResume() {
        super.onResume()
        // root 授权或 LSPosed 激活状态可能在本页之外变化（KernelSU 授权、LSPosed 启用模块），回来重算
        if (!verifying) {
            val granted = RootChecker.detectEnvironment(requireContext()) != RootChecker.Env.NONE &&
                ModulePrefs.isRootVerified(requireContext())
            val active = ModuleStatus.detect().active
            if (granted != rootGranted || active != moduleActive) {
                applyRootState()
            }
        }
    }

    // region 状态判定与视图切换

    private fun computeGranted(): Boolean {
        val context = requireContext()
        rootEnv = RootChecker.detectEnvironment(context)
        if (rootEnv == RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)) {
            ModulePrefs.setRootVerified(context, false)
        }
        return rootEnv != RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)
    }

    private fun applyRootState() {
        rootGranted = computeGranted()
        moduleActive = ModuleStatus.detect().active

        if (rootGranted) {
            cardRoot.visibility = View.GONE
            cardModule.visibility = View.VISIBLE
            // 运行条件：root 已授权 + LSPosed 已启用本模块，二者缺一不显示总开关
            cardMaster.visibility = if (rootGranted && moduleActive) View.VISIBLE else View.GONE
            cardDevice.visibility = View.VISIBLE
            cardSupport.visibility = View.VISIBLE
            footer.visibility = View.VISIBLE

            bindModuleState()
            if (moduleActive) bindMaster()
            bindDevice()
            bindSupport()
        } else {
            cardRoot.visibility = View.VISIBLE
            cardModule.visibility = View.GONE
            cardMaster.visibility = View.GONE
            cardDevice.visibility = View.GONE
            cardSupport.visibility = View.GONE
            footer.visibility = View.GONE

            bindRootCard()
        }
    }

    // endregion

    // region 未授权：Root 卡片

    private fun bindRootCard() {
        val context = requireContext()
        when {
            rootEnv == RootChecker.Env.NONE -> {
                rootStateView.setText(R.string.root_state_none)
                rootStateView.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
                rootDetailView.setText(R.string.root_detail_none)
            }

            else -> {
                rootStateView.text = getString(R.string.root_state_denied, rootEnv.label)
                rootStateView.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
                rootDetailView.text = getString(R.string.root_detail_need_grant, rootEnv.label)
            }
        }

        verifyButton.isEnabled = !verifying
        verifyButton.setText(if (verifying) R.string.root_verifying else R.string.root_verify_button)
        verifyButton.setOnClickListener { confirmVerify() }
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
        bindRootCard()

        Thread {
            val granted = RootChecker.requestVerify()
            if (!isAdded) return@Thread
            activity?.runOnUiThread {
                if (!isAdded) return@runOnUiThread
                verifying = false
                ModulePrefs.setRootVerified(requireContext(), granted)
                if (granted) {
                    // 授权成功：连同底部导航一起重建，切到完整界面
                    requireActivity().recreate()
                } else {
                    bindRootCard()
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle(R.string.root_required_title)
                        .setMessage(R.string.root_verify_fail)
                        .setPositiveButton(R.string.action_close, null)
                        .show()
                }
            }
        }.start()
    }

    // endregion

    // region 已授权：模块状态 / 总开关 / 设备 / 支持

    private fun bindModuleState() {
        val status = ModuleStatus.detect()
        val stateView = requireView().findViewById<TextView>(R.id.tvModuleState)
        val detailView = requireView().findViewById<TextView>(R.id.tvModuleDetail)
        val iconView = requireView().findViewById<ImageView>(R.id.ivModuleState)
        val accent = ContextCompat.getColor(requireContext(), R.color.accent)
        val muted = ContextCompat.getColor(requireContext(), R.color.text_secondary)

        stateView.setText(if (status.active) R.string.module_active else R.string.module_inactive)
        stateView.setTextColor(if (status.active) accent else muted)
        iconView.setColorFilter(if (status.active) accent else muted)

        val frameworkLine = if (status.active) {
            "框架版本：LSPosed API ${status.bridgeVersion}"
        } else {
            "未在 LSPosed 中启用。请在 LSPosed 管理器启用「Artk 工具箱」，\n" +
                "并把 com.artk.tool 一并加入作用域（否则无法自检）"
        }
        detailView.text = buildString {
            appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            appendLine(frameworkLine)
            append("作用域：${FeatureCatalog.sections.size} 个分类 / 共 ${FeatureCatalog.totalCount()} 项功能")
        }
    }

    private fun bindMaster() {
        val context = requireContext()
        masterSwitch.setOnCheckedChangeListener(null)
        masterSwitch.isChecked = ModulePrefs.isMasterEnabled(context)
        masterHint.setText(
            if (masterSwitch.isChecked) R.string.master_unlocked_hint else R.string.master_locked_hint
        )
        masterSwitch.setOnCheckedChangeListener { _, checked ->
            ModulePrefs.setMasterEnabled(context, checked)
            masterHint.setText(
                if (checked) R.string.master_unlocked_hint else R.string.master_locked_hint
            )
            snack(if (checked) R.string.master_on else R.string.master_off)
        }

        requireView().findViewById<View>(R.id.rowMaster).setOnClickListener {
            if (rootGranted) masterSwitch.toggle()
        }
    }

    private fun bindDevice() {
        val device = DeviceInfo.read()
        val v = requireView()
        v.findViewById<TextView>(R.id.tvModel).text = "${device.brand} ${device.model}"
        v.findViewById<TextView>(R.id.tvSystem).text =
            "Android ${device.androidRelease} (${device.sdkInt}) · OS ${device.romVersion}"
        v.findViewById<TextView>(R.id.tvBuild).text = device.buildId

        val moreView = v.findViewById<TextView>(R.id.tvMore)
        val arrow = v.findViewById<ImageView>(R.id.ivMore)
        moreView.text = buildString {
            appendLine("ABI：${device.abi}")
            appendLine("指纹：${device.fingerprint}")
            append("充电分支：SDK>=34 ${if (device.sdkSupportedForCharging) "可用" else "不适用"} · " +
                "手电筒分支：SDK>=37 ${if (device.sdkSupportedForFlashlight) "可用" else "不适用"}")
        }
        v.findViewById<View>(R.id.rowMore).setOnClickListener {
            val expand = moreView.visibility != View.VISIBLE
            moreView.visibility = if (expand) View.VISIBLE else View.GONE
            arrow.rotation = if (expand) 180f else 0f
        }
    }

    private fun bindSupport() {
        requireView().findViewById<View>(R.id.cardSupport).setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.home_support)
                .setMessage("${UpdateChecker.GITHUB_REPO}\n\n${UpdateChecker.GITEE_REPO}")
                .setPositiveButton(R.string.update_open_github) { _, _ -> openUrl(UpdateChecker.GITHUB_REPO) }
                .setNeutralButton(R.string.update_open_gitee) { _, _ -> openUrl(UpdateChecker.GITEE_REPO) }
                .setNegativeButton(R.string.action_close, null)
                .show()
        }
    }

    // endregion

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    private fun snack(resId: Int) {
        Snackbar.make(requireView(), resId, Snackbar.LENGTH_SHORT).show()
    }
}
