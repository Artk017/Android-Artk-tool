package com.artk.tool.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.core.ModulePrefs
import com.artk.tool.update.UpdateChecker
import com.artk.tool.update.UpdateUi
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 设置页：总开关、检查更新、仓库入口与版本信息。
 */
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val masterSwitch = view.findViewById<MaterialSwitch>(R.id.switchMaster)
        masterSwitch.isChecked = ModulePrefs.isMasterEnabled(requireContext())
        masterSwitch.setOnCheckedChangeListener { _, checked ->
            ModulePrefs.setMasterEnabled(requireContext(), checked)
            Snackbar.make(view, if (checked) R.string.master_on else R.string.master_off, Snackbar.LENGTH_SHORT).show()
        }

        view.findViewById<TextView>(R.id.tvCurrentVersion).text =
            getString(R.string.update_current, BuildConfig.VERSION_NAME)
        view.findViewById<TextView>(R.id.tvAboutVersion).text =
            "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE}) · 目标 Android 17 (SDK 37)"

        view.findViewById<View>(R.id.rowCheckUpdate).setOnClickListener {
            UpdateUi.checkAndShow(requireActivity())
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
