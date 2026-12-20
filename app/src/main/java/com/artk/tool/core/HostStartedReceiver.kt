package com.artk.tool.core

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 接收宿主进程注入完成后的通知：
 *  1. [HookPrefs.ACTION_HOST_STARTED] —— 启动戳，用于收敛「待重启」状态；
 *  2. [HookPrefs.ACTION_PROBE_RESULT] —— 功能可用性探测结果，落盘给「功能测试」页展示。
 *
 * RemotePreferences 对宿主进程是只读的，没法让 Hook 侧直接写，故统一走广播。
 */
class HostStartedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) return
        // 只接受带正确 token 的广播，避免任意应用伪造
        if (intent.getStringExtra("token") != HookPrefs.HOST_START_TOKEN) return

        when (intent.action) {
            HookPrefs.ACTION_HOST_STARTED -> onHostStarted(context, intent)
            HookPrefs.ACTION_PROBE_RESULT -> onProbeResult(context, intent)
            com.artk.tool.hook.telegram.ChatListHook.ACTION_CHAT_LIST -> onChatList(context, intent)
            DownloadProgressNotifier.ACTION -> onDownloadProgress(context, intent)
        }
    }

    private fun onHostStarted(context: Context, intent: Intent) {
        val packageName = intent.getStringExtra(HookPrefs.EXTRA_HOST_PACKAGE) ?: return
        // 只信任清单里声明过的作用域，避免任意应用伪造通知清掉待重启状态
        if (FeatureCatalog.allFeatures.none { it.scope.packageName == packageName }) return
        ModulePrefs.markHostStarted(context.applicationContext, packageName)
    }

    private fun onProbeResult(context: Context, intent: Intent) {
        val packageName = intent.getStringExtra(HookPrefs.EXTRA_HOST_PACKAGE) ?: return
        if (FeatureCatalog.allFeatures.none { it.scope.packageName == packageName }) return

        val lines = intent.getStringArrayListExtra(HookPrefs.EXTRA_PROBE_LINES) ?: return
        if (lines.isEmpty()) return
        val at = intent.getLongExtra(HookPrefs.EXTRA_PROBE_TIME, System.currentTimeMillis())
        FeatureProbe.save(context.applicationContext, packageName, lines, at)
    }

    private fun onDownloadProgress(context: Context, intent: Intent) {
        val name = intent.getStringExtra(DownloadProgressNotifier.EXTRA_NAME) ?: "下载中"
        val percent = intent.getIntExtra(DownloadProgressNotifier.EXTRA_PERCENT, 0)
        val speed = intent.getLongExtra(DownloadProgressNotifier.EXTRA_SPEED, 0)
        val done = intent.getBooleanExtra(DownloadProgressNotifier.EXTRA_DONE, false)
        if (done) DownloadProgressNotifier.finish(context.applicationContext, name)
        else DownloadProgressNotifier.show(context.applicationContext, name, percent, speed)
    }

    private fun onChatList(context: Context, intent: Intent) {
        val lines = intent.getStringArrayListExtra(
            com.artk.tool.hook.telegram.ChatListHook.EXTRA_CHAT_LINES
        ) ?: return
        if (lines.isEmpty()) return
        val at = intent.getLongExtra(
            com.artk.tool.hook.telegram.ChatListHook.EXTRA_CHAT_TIME,
            System.currentTimeMillis()
        )
        ChatListStore.save(context.applicationContext, lines, at)
    }
}
