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
import com.artk.tool.core.LsposedState
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RootChecker
import com.artk.tool.update.UpdateChecker
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 首页。
 *
 * 模块状态通过读取 LSPosed 配置库判断（`LsposedState`），不再用 XposedBridge 自检——
 * LSPosed 不允许把模块自身加入作用域，自检必然误报未激活。
 *
 * 未获得 root：整页只保留 Root 权限卡片。
 * 已获得 root：显示模块状态 / 设备信息 / 支持开发；「模块总开关」仅在模块已启用时出现。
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
    private lateinit var moduleStateView: TextView
    private lateinit var moduleDetailView: TextView
    private lateinit var moduleStateIcon: ImageView
    private lateinit var openLsposedButton: MaterialButton
    private lateinit var masterSwitch: MaterialSwitch
    private lateinit var masterHint: TextView

    private var rootEnv: RootChecker.Env = RootChecker.Env.NONE
    private var rootGranted = false
    private var verifying = false
    private var checkingModule = false
    private var lspState: LsposedState.State? = null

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
        moduleStateView = view.findViewById(R.id.tvModuleState)
        moduleDetailView = view.findViewById(R.id.tvModuleDetail)
        moduleStateIcon = view.findViewById(R.id.ivModuleState)
        openLsposedButton = view.findViewById(R.id.btnOpenLsposed)
        masterSwitch = view.findViewById(R.id.switchMaster)
        masterHint = view.findViewById(R.id.tvMasterHint)

        lspState = LsposedState.cached()
        applyVisibility()

        verifyButton.setOnClickListener { confirmVerify() }
        openLsposedButton.setOnClickListener { openLsposedManager() }

        refreshModuleState(force = false)
    }

    override fun onResume() {
        super.onResume()
        if (!verifying) {
            applyVisibility()
            refreshModuleState(force = false)
        }
    }

    // region 模块状态（读 LSPosed 配置库）

    private fun refreshModuleState(force: Boolean) {
        if (checkingModule) return
        checkingModule = true

        val appContext = requireContext().applicationContext
        Thread {
            val state = LsposedState.detect(appContext, force)
            if (!isAdded) return@Thread
            activity?.runOnUiThread {
                if (!isAdded) return@runOnUiThread
                checkingModule = false
                lspState = state
                applyVisibility()
            }
        }.start()
    }

    private fun bindModuleCard() {
        val state = lspState
        val accent = ContextCompat.getColor(requireContext(), R.color.accent)
        val muted = ContextCompat.getColor(requireContext(), R.color.text_secondary)

        when {
            state == null -> {
                moduleStateView.setText(R.string.module_checking)
                moduleStateView.setTextColor(muted)
                moduleStateIcon.setColorFilter(muted)
                moduleDetailView.text = buildString {
                    appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                    append("正在读取 LSPosed 配置…")
                }
                openLsposedButton.visibility = View.GONE
            }

            !state.detected -> {
                moduleStateView.setText(R.string.module_unknown)
                moduleStateView.setTextColor(muted)
                moduleStateIcon.setColorFilter(muted)
                moduleDetailView.text = buildString {
                    appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                    append(state.reason ?: "未检测到 LSPosed")
                }
                openLsposedButton.visibility = View.VISIBLE
            }

            state.enabled -> {
                moduleStateView.setText(R.string.module_enabled)
                moduleStateView.setTextColor(accent)
                moduleStateIcon.setColorFilter(accent)
                moduleDetailView.text = buildString {
                    appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                    appendLine(getString(R.string.module_scopes_fmt, state.scopeCount))
                    val missing = state.missingKeyScopes
                    if (missing.isNotEmpty()) {
                        append(getString(R.string.module_missing_scopes_fmt, missing.joinToString(" / ")))
                    } else {
                        append("作用域已覆盖主要进程")
                    }
                }
                openLsposedButton.visibility = View.VISIBLE
            }

            else -> {
                moduleStateView.setText(R.string.module_disabled)
                moduleStateView.setTextColor(muted)
                moduleStateIcon.setColorFilter(muted)
                moduleDetailView.text = buildString {
                    appendLine("版本：${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                    appendLine("LSPosed 已安装，但本模块处于关闭状态")
                    append(getString(R.string.module_enable_hint))
                }
                openLsposedButton.visibility = View.VISIBLE
            }
        }
    }

    private fun openLsposedManager() {
        val launched = runCatching {
            packageManagerLaunch("org.lsposed.manager")
        }.getOrDefault(false)

        if (!launched) {
            Snackbar.make(requireView(), "未找到 LSPosed 管理器", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun packageManagerLaunch(pkg: String): Boolean {
        val intent = requireContext().packageManager.getLaunchIntentForPackage(pkg) ?: return false
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return runCatching {
            startActivity(intent)
            true
        }.getOrDefault(false)
    }

    // endregion

    // region Root 与总开关

    private fun computeRootGranted(): Boolean {
        val context = requireContext()
        rootEnv = RootChecker.detectEnvironment(context)
        if (rootEnv == RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)) {
            ModulePrefs.setRootVerified(context, false)
        }
        return rootEnv != RootChecker.Env.NONE && ModulePrefs.isRootVerified(context)
    }

    private fun applyVisibility() {
        rootGranted = computeRootGranted()

        if (!rootGranted) {
            cardRoot.visibility = View.VISIBLE
            cardModule.visibility = View.GONE
            cardMaster.visibility = View.GONE
            cardDevice.visibility = View.GONE
            cardSupport.visibility = View.GONE
            footer.visibility = View.GONE
            bindRootCard()
            return
        }

        cardRoot.visibility = View.GONE
        cardModule.visibility = View.VISIBLE
        cardDevice.visibility = View.VISIBLE
        cardSupport.visibility = View.VISIBLE
        footer.visibility = View.VISIBLE

        // 运行条件：root 已授权 + LSPosed 已启用本模块，二者缺一不显示总开关
        val ready = lspState?.enabled == true
        cardMaster.visibility = if (ready) View.VISIBLE else View.GONE

        bindModuleCard()
        if (ready) bindMaster()
        bindDevice()
        bindSupport()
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
                    applyVisibility()
                    refreshModuleState(force = true)
                    snack(R.string.root_verify_ok)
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

    // region 设备信息与支持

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

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    private fun snack(resId: Int) {
        Snackbar.make(requireView(), resId, Snackbar.LENGTH_SHORT).show()
    }

    // endregion
}
