package com.artk.tool.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.update.UpdateChecker
import com.artk.tool.update.UpdateUi
import com.google.android.material.snackbar.Snackbar

/**
 * 设置页：检查更新、仓库入口与版本信息。
 * 模块总开关已移至首页（与 Root 权限放在同一张卡片，便于门禁提示）。
 */
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvCurrentVersion).text =
            getString(R.string.update_current, BuildConfig.VERSION_NAME)
        view.findViewById<TextView>(R.id.tvAboutVersion).text =
            "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE}) · 目标 Android 17 (SDK 37)"

        view.findViewById<View>(R.id.rowCheckUpdate).setOnClickListener {
            UpdateUi.checkAndShow(requireActivity())
        }
        view.findViewById<View>(R.id.rowUiSettings).setOnClickListener {
            startActivity(Intent(requireContext(), UiSettingsActivity::class.java))
        }
        // 日志页已从底栏移除，改由这里进入独立页面
        view.findViewById<View>(R.id.rowViewLogs).setOnClickListener {
            startActivity(Intent(requireContext(), LogActivity::class.java))
        }
        view.findViewById<View>(R.id.rowGithub).setOnClickListener {
            openUrl(UpdateChecker.GITHUB_REPO)
        }
        view.findViewById<View>(R.id.rowGitee).setOnClickListener {
            openUrl(UpdateChecker.GITEE_REPO)
        }
    }

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
            .onFailure {
                Snackbar.make(requireView(), R.string.update_no_browser, Snackbar.LENGTH_SHORT).show()
            }
    }
}
