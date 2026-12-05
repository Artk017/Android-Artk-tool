package com.artk.tool.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.core.ThemePrefs
import com.artk.tool.update.UpdateChecker
import com.artk.tool.update.UpdateUi
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

/**
 * 设置页：更新、工具（界面设置 / 查看日志）、外观（主题颜色 / 语言 / 主题风格）、
 * 关于与支持开发。
 */
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvCurrentVersion).text =
            getString(R.string.update_current, BuildConfig.VERSION_NAME)
        view.findViewById<TextView>(R.id.tvAboutVersion).text =
            "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE}) · 目标 Android 17 (SDK 37)"

        bindThemeLabels()

        view.findViewById<View>(R.id.rowCheckUpdate).setOnClickListener {
            UpdateUi.checkAndShow(requireActivity())
        }
        view.findViewById<View>(R.id.rowUiSettings).setOnClickListener {
            startActivity(Intent(requireContext(), UiSettingsActivity::class.java))
        }
        view.findViewById<View>(R.id.rowViewLogs).setOnClickListener {
            startActivity(Intent(requireContext(), LogActivity::class.java))
        }

        view.findViewById<View>(R.id.rowThemeColor).setOnClickListener {
            singleChoice(
                R.string.theme_color,
                ThemePrefs.COLOR_MODES,
                ThemePrefs.colorMode(requireContext())
            ) { which ->
                ThemePrefs.setColorMode(requireContext(), which)
                bindThemeLabels()
                requireActivity().recreate()
            }
        }
        view.findViewById<View>(R.id.rowLanguage).setOnClickListener {
            singleChoice(
                R.string.language,
                ThemePrefs.LANGUAGES,
                ThemePrefs.language(requireContext())
            ) { which ->
                ThemePrefs.setLanguage(requireContext(), which)
                bindThemeLabels()
                view.post { ThemeActivity.applyLanguage(requireContext()) }
            }
        }
        view.findViewById<View>(R.id.rowThemeStyle).setOnClickListener {
            singleChoice(
                R.string.theme_style,
                ThemePrefs.STYLES,
                ThemePrefs.style(requireContext())
            ) { which ->
                ThemePrefs.setStyle(requireContext(), which)
                bindThemeLabels()
                requireActivity().recreate()
            }
        }

        view.findViewById<View>(R.id.rowGithub).setOnClickListener {
            openUrl(UpdateChecker.GITHUB_REPO)
        }
        view.findViewById<View>(R.id.rowGitee).setOnClickListener {
            openUrl(UpdateChecker.GITEE_REPO)
        }
        view.findViewById<View>(R.id.rowSupportDev).setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.home_support)
                .setMessage("${UpdateChecker.GITHUB_REPO}\n\n${UpdateChecker.GITEE_REPO}")
                .setPositiveButton(R.string.update_open_github) { _, _ -> openUrl(UpdateChecker.GITHUB_REPO) }
                .setNeutralButton(R.string.update_open_gitee) { _, _ -> openUrl(UpdateChecker.GITEE_REPO) }
                .setNegativeButton(R.string.action_close, null)
                .show()
        }
    }

    private fun bindThemeLabels() {
        val c = requireContext()
        view?.findViewById<TextView>(R.id.tvThemeColor)?.text =
            ThemePrefs.COLOR_MODES.getOrNull(ThemePrefs.colorMode(c)).orEmpty()
        view?.findViewById<TextView>(R.id.tvLanguage)?.text =
            ThemePrefs.LANGUAGES.getOrNull(ThemePrefs.language(c)).orEmpty()
        view?.findViewById<TextView>(R.id.tvThemeStyle)?.text =
            ThemePrefs.STYLES.getOrNull(ThemePrefs.style(c)).orEmpty()
    }

    /** 统一单选弹窗：选中即写入并关闭，样式由全局主题决定 */
    private fun singleChoice(titleRes: Int, items: Array<String>, current: Int, onPick: (Int) -> Unit) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(titleRes)
            .setSingleChoiceItems(items, current) { dialog, which ->
                onPick(which)
                dialog.dismiss()
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
            .onFailure {
                Snackbar.make(requireView(), R.string.update_no_browser, Snackbar.LENGTH_SHORT).show()
            }
    }
}
