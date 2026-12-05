package com.artk.tool.ui

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.artk.tool.R

/** 日志页宿主：从设置页「查看日志」进入，全屏展示 LogFragment。 */
class LogActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log)
        findViewById<ImageView>(R.id.btnLogBack).setOnClickListener { finish() }
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.logContainer, LogFragment())
                .commit()
        }
    }
}
