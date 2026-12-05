package com.artk.tool.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.artk.tool.R
import com.artk.tool.core.AppLog
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

/** 日志页：展示应用内运行日志，支持全选复制与清空。 */
class LogFragment : Fragment(R.layout.fragment_log) {

    private lateinit var logView: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        logView = view.findViewById(R.id.tvLog)
        refresh()

        view.findViewById<MaterialButton>(R.id.btnCopyLog).setOnClickListener {
            val text = AppLog.text()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("artk-logs", text))
            Snackbar.make(view, R.string.log_copied, Snackbar.LENGTH_SHORT).show()
        }
        view.findViewById<MaterialButton>(R.id.btnClearLog).setOnClickListener {
            AppLog.clear()
            refresh()
            Snackbar.make(view, R.string.log_cleared, Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::logView.isInitialized) refresh()
    }

    private fun refresh() {
        logView.text = AppLog.text()
    }
}
