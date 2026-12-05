package com.artk.tool.update

import android.app.Activity
import android.widget.Toast
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.ui.ArtkDialog

/**
 * 更新检查的界面层：后台线程取版本，回主线程弹窗。
 * 只展示一个源的日志（优先带 APK 的源），发现新版本时可直接应用内下载安装。
 */
object UpdateUi {

    private var checking = false

    fun checkAndShow(activity: Activity) {
        if (checking) return
        checking = true
        Toast.makeText(activity, R.string.update_checking, Toast.LENGTH_SHORT).show()

        Thread {
            val releases = UpdateChecker.fetchAll()
            activity.runOnUiThread {
                checking = false
                if (activity.isFinishing || activity.isDestroyed) return@runOnUiThread
                show(activity, releases)
            }
        }.start()
    }

    private fun show(activity: Activity, releases: List<ReleaseInfo>) {
        val preferred = UpdateChecker.preferred(releases)
        if (preferred == null) {
            ArtkDialog.showMessage(activity,
                activity.getString(R.string.update_title),
                activity.getString(R.string.update_failed))
            return
        }
        val hasUpdate = UpdateChecker.compareVersion(preferred.version, BuildConfig.VERSION_NAME) > 0
        UpdateDialog.show(activity, preferred, hasUpdate, UpdateChecker.apkUrls(releases))
    }
}
