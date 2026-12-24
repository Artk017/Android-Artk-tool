package com.artk.tool.ui.coui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Section
import com.artk.tool.ui.coui.ArtkIcons
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.DebugMarks
import com.artk.tool.ui.coui.FeatureSwitchRow
import com.artk.tool.ui.coui.NavRow
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.Screen
import com.artk.tool.ui.coui.runFeatureTest
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.textfield.TextField

/** 一条命中：功能 + 它所属的分类 + 匹配优先级。 */
private data class Hit(val feature: Feature, val section: Section, val rank: Int)

/**
 * 搜索页：多字段 + 多关键词，结果带所属分类，长按任意结果跳到该功能所在的分类页。
 *
 * 匹配范围：功能名、说明、Hook 点、功能 ID、分类名、作用域标签；空格分词后按 AND 匹配。
 * 排序：标题完整命中 > 标题分词命中 > 分类名命中 > 其它，同级保持功能清单顺序。
 */
@Composable
fun SearchScreen(padding: PaddingValues, nav: NavState, tick: MutableIntState) {
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    val rowIcon = ArtkIcons.Tune
    val resultIcon = ArtkIcons.Search
    val q = query.trim()
    val terms = q.split(Regex("\\s+")).filter { it.isNotEmpty() }
    val order = FeatureCatalog.allFeatures.mapIndexed { i, f -> f.id to i }.toMap()
    val results: List<Hit> = if (terms.isEmpty()) emptyList() else
        FeatureCatalog.sections.flatMap { section ->
            section.features.mapNotNull { feature ->
                val fields = listOf(
                    feature.title, feature.summary, feature.hookPoint,
                    feature.id, section.title, feature.scope.label
                )
                if (!terms.all { term -> fields.any { it.contains(term, ignoreCase = true) } }) return@mapNotNull null
                val rank = when {
                    feature.title.contains(q, ignoreCase = true) -> 0
                    terms.all { feature.title.contains(it, ignoreCase = true) } -> 1
                    terms.all { section.title.contains(it, ignoreCase = true) } -> 2
                    else -> 3
                }
                Hit(feature, section, rank)
            }
        }.sortedWith(compareBy<Hit> { it.rank }.thenBy { order[it.feature.id] ?: Int.MAX_VALUE })

    CouiPage(padding) {
        Group(colors = CouiPageDefaults.themeColors()) {
            TextField(
                value = query,
                onValueChange = { query = it },
                placeholder = "搜索功能、分类、作用域或 Hook 点"
            )
        }
        if (terms.isNotEmpty()) {
            CouiGroup(title = "搜索结果 · ${results.size} 项") {
                if (results.isEmpty()) {
                    Item {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "未找到相关功能，换个关键词试试"),
                            kind = CouiTextKind.ItemSummary,
                            color = CouiPageDefaults.themeColors().summary)
                    }
                }
                results.forEachIndexed { index, hit ->
                    if (index > 0) CouiDivider()
                    val feature = hit.feature
                    val section = hit.section
                    val base = if (feature.implemented || feature.forceInteractive) feature.summary
                        else "待开发 · 暂不可用"
                    val summary = "${section.title} · $base"
                    if (!feature.isAction && !feature.isModeFeature) {
                        FeatureSwitchRow(
                            feature = feature,
                            tick = tick,
                            icon = rowIcon,
                            summary = summary,
                            onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } }
                        )
                    } else {
                        NavRow(feature.title, summary, icon = resultIcon,
                            debugCode = DebugMarks.featureCode(feature.id),
                            debugTag = DebugMarks.featureTag(feature),
                            onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } },
                            onClick = { nav.open(Screen.Category(section.title)) })
                    }
                }
            }
        }
    }
}

