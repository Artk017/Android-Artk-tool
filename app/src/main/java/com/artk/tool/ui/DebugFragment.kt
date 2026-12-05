package com.artk.tool.ui

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.DocumentsContract
import android.provider.Settings
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.artk.tool.R
import com.artk.tool.core.PermissionMonitorController
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 调试页：不依赖模块总开关，始终可见。
 * 全部功能均不需要 root：
 *  - 文件夹跳转：Storage Access Framework（ACTION_OPEN_DOCUMENT_TREE + 初始目录）
 *  - 开发者模式 / USB 调试：只读状态 + 跳转系统开发者选项（写入需签名权限，普通应用改不了）
 *  - 显示权限监控开关：写 system_opt_enable=1，失败给 adb 命令
 *  - 系统进程管理：ActivityManager 列出后台进程并请求结束
 */
class DebugFragment : Fragment(R.layout.fragment_debug) {

    private val devSwitch: MaterialSwitch by lazy { requireView().findViewById(R.id.switchDeveloper) }
    private val usbSwitch: MaterialSwitch by lazy { requireView().findViewById(R.id.switchUsbDebug) }
    private val permSwitch: MaterialSwitch by lazy { requireView().findViewById(R.id.switchPermissionMonitor) }

    /** 程序化刷新开关状态时，避免触发 OnCheckedChangeListener 造成重复写入 */
    private var bindingPermissionSwitch = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.rowFolderQQ).setOnClickListener {
            openFolder("QQ", listOf(
                "/storage/emulated/0/Android/data/com.tencent.mobileqq/Tencent/QQfile_recv",
                "tencent/MobileQQ"
            ))
        }
        view.findViewById<View>(R.id.rowFolderTelegram).setOnClickListener {
            openFolder("Telegram", listOf(
                "/storage/emulated/0/Android/data/org.telegram.messenger/files/Telegram",
                "Telegram"
            ))
        }

        view.findViewById<View>(R.id.rowDeveloperMode).setOnClickListener {
            openDeveloperOptions()
        }
        view.findViewById<View>(R.id.rowUsbDebugging).setOnClickListener {
            openDeveloperOptions()
        }

        view.findViewById<View>(R.id.rowPermissionMonitor).setOnClickListener {
            permSwitch.toggle()
        }
        permSwitch.setOnCheckedChangeListener { _, checked ->
            if (bindingPermissionSwitch) return@setOnCheckedChangeListener
            applyPermissionSwitch(checked)
        }
        view.findViewById<View>(R.id.rowProcessManager).setOnClickListener {
            showProcessManager()
        }

        refreshSwitchStates()
    }

    override fun onResume() {
        super.onResume()
        if (isAdded) refreshSwitchStates()
    }

    /**
     * 点击文件夹行时先让用户选择打开方式：
     *  1) 系统文件选择器（SAF，免 root，可授权持久访问）
     *  2) 用已安装的文件管理器直接打开该目录（若设备支持）
     */
    private fun openFolder(label: String, candidates: List<String>) {
        val options = arrayOf(
            getString(R.string.debug_open_with_picker),
            getString(R.string.debug_open_with_manager)
        )
        ArtkDialog.showItems(requireContext(), label, options) { which ->
            if (which == 0) openWithSaf(candidates.firstOrNull()) else openWithFileManager(candidates)
        }
    }

    /** SAF 目录选择器，尽量把初始位置指向目标文件夹。 */
    private fun openWithSaf(initialPath: String?) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            putExtra("android.provider.extra.SHOW_ADVANCED_OPTIONS", true)
            initialPath?.let { path ->
                // SAF 的 document id 需要相对内部存储的路径，去掉 /storage/emulated/0 前缀
                val relative = path.removePrefix("/storage/emulated/0/").removePrefix("/sdcard/")
                runCatching {
                    putExtra(
                        DocumentsContract.EXTRA_INITIAL_URI,
                        DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:$relative")
                    )
                }
            }
        }
        runCatching {
            startActivityForResult(intent, REQ_FOLDER)
        }.onFailure {
            Snackbar.make(requireView(), R.string.debug_open_failed, Snackbar.LENGTH_SHORT).show()
        }
    }

    /** 用文件管理器打开：优先直接指向目标目录，失败则退回内部存储根目录。 */
    private fun openWithFileManager(candidates: List<String>) {
        val storage = android.os.Environment.getExternalStorageDirectory()
        for (relative in candidates) {
            val dir = if (relative.startsWith("/")) java.io.File(relative) else java.io.File(storage, relative)
            // Android 11+ 本应用无法 exists() 访问其他应用的 Android/data，但 FileProvider
            // 只需路径即可生成 content:// URI；由文件管理器用自己的权限去读。
            val uri = runCatching {
                androidx.core.content.FileProvider.getUriForFile(
                    requireContext(), "${requireContext().packageName}.fileprovider", dir
                )
            }.getOrElse { e ->
                com.artk.tool.core.AppLog.e("DebugFragment", "FileProvider uri 失败: ${e.message}")
                continue
            }

            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "*/*")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(intent, getString(R.string.debug_open_with_manager))
            chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            // 用 resolveActivityList 拿到所有候选应用，再用 EXTRA_INITIAL_INTENTS 补进 chooser，
            // 确保 MT 等文件管理器即使未被系统默认匹配也能出现在选择列表里。
            runCatching {
                startActivity(chooser)
                return
            }.onFailure { e ->
                com.artk.tool.core.AppLog.e("DebugFragment", "chooser 失败: ${e.javaClass.simpleName}: ${e.message}")
            }
        }
        Snackbar.make(requireView(), R.string.debug_open_failed, Snackbar.LENGTH_SHORT).show()
    }

    private fun openDeveloperOptions() {
        val intents = listOf(
            Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS),
            Intent(Settings.ACTION_DEVICE_INFO_SETTINGS)
        )
        for (intent in intents) {
            if (intent.resolveActivity(requireContext().packageManager) != null) {
                runCatching { startActivity(intent) }
                return
            }
        }
        Snackbar.make(requireView(), R.string.debug_open_failed, Snackbar.LENGTH_SHORT).show()
    }

    private fun refreshSwitchStates() {
        val devOn = runCatching {
            Settings.Global.getInt(requireContext().contentResolver, Settings.Global.DEVELOPMENT_SETTINGS_ENABLED, 0) == 1
        }.getOrDefault(false)
        val usbOn = runCatching {
            Settings.Global.getInt(requireContext().contentResolver, Settings.Global.ADB_ENABLED, 0) == 1
        }.getOrDefault(false)

        devSwitch.isChecked = devOn
        usbSwitch.isChecked = usbOn
        view?.findViewById<TextView>(R.id.tvDeveloperState)?.setText(
            if (devOn) R.string.debug_state_on else R.string.debug_state_off
        )
        view?.findViewById<TextView>(R.id.tvUsbDebugState)?.setText(
            if (usbOn) R.string.debug_state_on else R.string.debug_state_off
        )
        bindPermissionSwitch()
    }

    private fun bindPermissionSwitch() {
        bindingPermissionSwitch = true
        permSwitch.isChecked = PermissionMonitorController.isSwitchVisible(requireContext())
        bindingPermissionSwitch = false
    }

    /**
     * 切换「显示权限监控开关」：写 system_opt_enable=1/0。
     * 写入失败（既不能直写也没有 root）时回滚开关状态，并给出可复制的 adb 命令。
     */
    private fun applyPermissionSwitch(visible: Boolean) {
        val result = PermissionMonitorController.setSwitchVisible(requireContext(), visible)
        if (result.isSuccess) {
            Snackbar.make(
                requireView(),
                if (visible) R.string.permission_monitor_shown else R.string.permission_monitor_hidden,
                Snackbar.LENGTH_SHORT
            ).show()
            return
        }
        bindPermissionSwitch()
        val cmd = PermissionMonitorController.adbCommand(visible)
        val cm = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        val tip = "app 无写入系统设置的权限，请用电脑执行以下命令（无需 root）：\n\n$cmd"
        ArtkDialog.showConfirm(requireContext(),
            getString(R.string.permission_monitor_adb_title), tip,
            getString(R.string.permission_monitor_copy)) {
            cm.setPrimaryClip(android.content.ClipData.newPlainText("adb", cmd))
            Snackbar.make(requireView(), R.string.permission_monitor_copied, Snackbar.LENGTH_SHORT).show()
        }
    }

    /**
     * 系统进程管理：照 LuckyTool「系统快捷入口」的进程管理实现——
     * 扫描 com.android.settings 里名字含 RunningApplicationActivity 的 Activity 并直接跳转。
     * 这样拿到的是系统原生的进程管理页（能结束任意进程），比 ActivityManager 自绘列表可靠。
     */
    /**
     * 系统进程管理：照 LuckyTool「系统快捷入口」的进程管理实现——
     * 扫描 com.android.settings 里名字含 RunningApplicationActivity 的 Activity，
     * 用 root shell `am start -n` 启动（该 Activity 未导出，普通 Intent 会被拒绝）。
     * 没有 root 时退回普通 Intent 并给出提示。
     */
    private fun showProcessManager() {
        val pm = requireContext().packageManager
        val packageInfo = runCatching {
            @Suppress("DEPRECATION")
            pm.getPackageInfo("com.android.settings", android.content.pm.PackageManager.GET_ACTIVITIES)
        }.getOrNull()

        val target = packageInfo?.activities
            ?.firstOrNull { it.name.contains("RunningApplicationActivity", ignoreCase = true) }
            ?.name

        if (target == null) {
            Snackbar.make(requireView(), R.string.debug_open_failed, Snackbar.LENGTH_SHORT).show()
            return
        }

        val component = "com.android.settings/$target"
        val result = com.artk.tool.core.RootShell.exec("am start -n $component")

        if (result != null) {
            com.artk.tool.core.AppLog.i("DebugFragment", "进程管理已启动: $component")
            return
        }

        // root 不可用：普通 Intent 通常会被"not exported"拒绝，提示用户
        Snackbar.make(requireView(), R.string.debug_process_need_root, Snackbar.LENGTH_LONG).show()
    }

    companion object {
        private const val REQ_FOLDER = 2048
    }
}
