package com.artk.tool.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import com.artk.tool.R
import com.artk.tool.core.UiPrefs
import com.artk.tool.ui.compose.BottomTab
import com.artk.tool.ui.compose.LiquidGlassBottomBar
import com.google.android.material.slider.Slider

/**
 * 界面设置：底栏选中高光的四角弧度、底栏整体缩放。
 * 改动实时写入 prefs，主界面通过 SharedPreferences 监听即时生效，无需重启。
 */
class UiSettingsActivity : AppCompatActivity() {

    private var barCornerPercent by mutableIntStateOf(UiPrefs.DEFAULT_BAR_CORNER)
    private var cornerPercent by mutableIntStateOf(UiPrefs.DEFAULT_CORNER)
    private var barScale by mutableStateOf(UiPrefs.DEFAULT_SCALE)

    private lateinit var barCornerValue: TextView
    private lateinit var cornerValue: TextView
    private lateinit var scaleValue: TextView

    private val previewTabs = listOf(
        BottomTab(R.id.navHome, "首页", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
        BottomTab(R.id.navFeatures, "功能", R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = false),
        BottomTab(R.id.navSearch, "搜索", R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = false),
        BottomTab(R.id.navSettings, "设置", R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ui_settings)

        barCornerPercent = UiPrefs.barCornerPercent(this)
        cornerPercent = UiPrefs.cornerPercent(this)
        barScale = UiPrefs.barScale(this)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        barCornerValue = findViewById(R.id.tvBarCornerValue)
        cornerValue = findViewById(R.id.tvCornerValue)
        scaleValue = findViewById(R.id.tvScaleValue)

        findViewById<ComposeView>(R.id.previewBar).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    LiquidGlassBottomBar(
                        tabs = previewTabs,
                        granted = true,
                        selectedId = R.id.navHome,
                        indicatorCornerPercent = cornerPercent,
                        barCornerPercent = barCornerPercent,
                        barScale = barScale,
                        onSelect = {}
                    )
                    }
                }
            }
        }

        findViewById<Slider>(R.id.sliderBarCorner).apply {
            value = barCornerPercent.toFloat()
            addOnChangeListener { _, value, fromUser ->
                if (!fromUser) return@addOnChangeListener
                barCornerPercent = value.toInt()
                UiPrefs.setBarCornerPercent(this@UiSettingsActivity, barCornerPercent)
                renderLabels()
            }
        }

        findViewById<Slider>(R.id.sliderCorner).apply {
            value = cornerPercent.toFloat()
            addOnChangeListener { _, value, fromUser ->
                if (!fromUser) return@addOnChangeListener
                cornerPercent = value.toInt()
                UiPrefs.setCornerPercent(this@UiSettingsActivity, cornerPercent)
                renderLabels()
            }
        }

        findViewById<Slider>(R.id.sliderScale).apply {
            value = (barScale * 100f).coerceIn(80f, 120f)
            addOnChangeListener { _, value, fromUser ->
                if (!fromUser) return@addOnChangeListener
                barScale = value / 100f
                UiPrefs.setBarScale(this@UiSettingsActivity, barScale)
                renderLabels()
            }
        }

        renderLabels()
    }

    private fun renderLabels() {
        barCornerValue.text = "$barCornerPercent%"
        cornerValue.text = "$cornerPercent%"
        scaleValue.text = "${(barScale * 100).toInt()}%"
    }
}
