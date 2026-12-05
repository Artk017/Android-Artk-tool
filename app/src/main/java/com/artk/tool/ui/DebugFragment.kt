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
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 调试页：不依赖模块总开关，始终可见。
 * 全部功能均不需要 root：
 *  - 文件夹跳转：Storage Access Framework（ACTION_OPEN_DOCUMENT_TREE + 初始目录）
 *  - 开发者模式 / USB 调试：只读状态 + 跳转系统开发者选项（写入需签名权限，普通应用改不了）
 *  - 权限监控：跳转系统权限管理器
 *  - 系统进程管理：ActivityManager 列出后台进程并请求结束
 */
class DebugFragment : Fragment(R.layout.fragment_debug) {

    private val devSwitch: MaterialSwitch by lazy { requireView().findViewById(R.id.switchDeveloper) }
    private val usbSwitch: MaterialSwitch by lazy { requireView().findViewById(R.id.switchUsbDebug) }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.rowFolderQQ).setOnClickListener {
            openFolder("QQ", listOf("tencent/MobileQQ", "Android/data/com.tencent.mobileqq/files"))
        }
        view.findViewById<View>(R.id.rowFolderTelegram).setOnClickListener {
            openFolder("Telegram", listOf("Telegram", "Android/data/org.telegram.messenger/files"))
        }

        view.findViewById<View>(R.id.rowDeveloperMode).setOnClickListener {
            openDeveloperOptions()
        }
        view.findViewById<View>(R.id.rowUsbDebugging).setOnClickListener {
            openDeveloperOptions()
        }

        view.findViewById<View>(R.id.rowPermissionMonitor).setOnClickListener {
            showPermissionMonitor()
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
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(label)
            .setItems(options) { _, which ->
                if (which == 0) openWithSaf(candidates.firstOrNull()) else openWithFileManager(candidates)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    /** SAF 目录选择器，尽量把初始位置指向目标文件夹。 */
    private fun openWithSaf(initialPath: String?) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            putExtra("android.provider.extra.SHOW_ADVANCED_OPTIONS", true)
            initialPath?.let { path ->
                runCatching {
                    putExtra(
                        DocumentsContract.EXTRA_INITIAL_URI,
                        DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:$path")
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
            val dir = java.io.File(storage, relative)
            if (!dir.exists()) continue
            val uri = androidx.core.content.FileProvider.getUriForFile(
                requireContext(),
                "${requireContext().packageName}.fileprovider",
                dir
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, DocumentsContract.Document.MIME_TYPE_DIR)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val resolved = intent.resolveActivity(requireContext().packageManager)
            if (resolved != null) {
                runCatching { startActivity(Intent.createChooser(intent, getString(R.string.debug_folder_picker))) }
                return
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
    }

    /** 权限监控：列出本应用已申请的危险权限及授权状态，长按/点击复制包名供排查。 */
    private fun showPermissionMonitor() {
        val pm = requireContext().packageManager
        val pkg = requireContext().packageName
        val requested = runCatching {
            pm.getPackageInfo(pkg, android.content.pm.PackageManager.GET_PERMISSIONS).requestedPermissions
        }.getOrDefault(emptyArray()) ?: emptyArray()

        val lines = requested
            .filter { it.startsWith("android.permission.") }
            .sorted()
            .map { perm ->
                val granted = requireContext().checkSelfPermission(perm) == android.content.pm.PackageManager.PERMISSION_GRANTED
                "${if (granted) "✓" else "✗"} ${perm.removePrefix("android.permission.")}"
            }

        val body = if (lines.isEmpty()) {
            "本应用未申请运行时权限"
        } else {
            lines.joinToString("\n")
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.debug_permission_title)
            .setMessage(body)
            .setPositiveButton(R.string.action_close, null)
            .setNeutralButton("系统设置") { _, _ ->
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", pkg, null)
                }
                runCatching { startActivity(intent) }
            }
            .show()
    }

    /**
     * 系统进程管理：照 LuckyTool「系统快捷入口」的进程管理实现——
     * 扫描 com.android.settings 里名字含 RunningApplicationActivity 的 Activity 并直接跳转。
     * 这样拿到的是系统原生的进程管理页（能结束任意进程），比 ActivityManager 自绘列表可靠。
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

        val intent = Intent().setClassName("com.android.settings", target)
        runCatching { startActivity(intent) }
            .onFailure {
                Snackbar.make(requireView(), R.string.debug_open_failed, Snackbar.LENGTH_SHORT).show()
            }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_FOLDER && resultCode == android.app.Activity.RESULT_OK) {
            val uri = data?.data ?: return
            runCatching {
                requireContext().contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
            }
            val path = uri.toString().substringAfterLast('/')
            Snackbar.make(requireView(), "已选择：$path", Snackbar.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val REQ_FOLDER = 2048
    }
}
