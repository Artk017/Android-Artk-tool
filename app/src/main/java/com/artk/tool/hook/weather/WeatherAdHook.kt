package com.artk.tool.hook.weather

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 移除「天气」应用首页的两处广告（com.coloros.weather2 17.13.4 / ColorOS V17）：
 *
 *  1. 首页顶部运营轮播卡片（operations_banner，多页自动轮播）：其中一页是 SDK 广告
 *     （滴滴打车「打车骑车顺风车订火车票」，带「广告×」角标）。该页是一个 BannerItem，
 *     其 getAdUid() != null；其它正常页（空气/穿衣/生活指数等）adUid 为 null。
 *     轮播数据最终经 BannerController.setBannerData(List, int, boolean, boolean) 交给 ViewPager。
 *     开关开启时从源头 OperationsCardAdManager.getOperationsCardAd() 返回空列表（阻止广告页
 *     被创建），并在 setBannerData 出口剔除所有 adUid != null 的 BannerItem 双保险 —— 只移除
 *     广告页，其余正常页及顺序原样保留。
 *
 *  2. 首页信息流里的大广告卡片（快手等，带「广告 ×」角标）：由
 *     OPPOFeedAdItemCreator.create() 返回 BindingItem 插入首页 RecyclerView。
 *     开关开启时直接返回 null，宿主拿到 null 不插入该卡片。
 */
object WeatherAdHook {

    const val FEATURE_ID = "weather_remove_ad"

    private const val TAG = "ArtkTool"
    /** 运营轮播广告 uid 数据源：List<String> getOperationsCardAd() */
    private const val OPERATIONS_AD_MANAGER = "com.oplus.weather.ad.OperationsCardAdManager"
    /** 轮播最终数据出口：BannerController.setBannerData(List, int, boolean, boolean) */
    private const val BANNER_CONTROLLER = "com.oplus.weather.indexoperations.BannerController"
    /** 信息流大广告卡片创建点 */
    private const val FEED_AD_CREATOR = "com.oplus.weather.main.view.itemview.OPPOFeedAdItemCreator"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var bannerHooked = false
        var feedHooked = false

        // ---- 1a. 源头：运营轮播广告 uid 列表返回空，阻止广告页被创建 ----
        runCatching {
            val clazz = Class.forName(OPERATIONS_AD_MANAGER, false, classLoader)
            val getAds = clazz.declaredMethods.firstOrNull {
                it.name == "getOperationsCardAd" && it.parameterTypes.isEmpty() &&
                    it.returnType == List::class.java
            }
            if (getAds != null) {
                xp.hook(getAds).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) emptyList<String>() else chain.proceed()
                }
                bannerHooked = true
            } else {
                xp.log(Log.WARN, TAG, "天气移除广告：getOperationsCardAd 未命中")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "天气移除广告：getOperationsCardAd Hook 失败: ${it.message}")
        }

        // ---- 1b. 最终出口：BannerController.setBannerData() 里剔除广告页 ----
        // 广告页是 BannerItem 且 getAdUid()!=null；其余页 adUid 为 null，全部保留。
        runCatching {
            val clazz = Class.forName(BANNER_CONTROLLER, false, classLoader)
            val setBannerData = clazz.declaredMethods.firstOrNull {
                it.name == "setBannerData" && it.parameterTypes.size == 4 &&
                    it.parameterTypes[0] == List::class.java
            }
            if (setBannerData != null) {
                xp.hook(setBannerData).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val dataList = chain.args[0]
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID) && dataList is MutableList<*>) {
                        val before = dataList.size
                        stripAdPages(dataList)
                        val removed = before - dataList.size
                        if (removed > 0) {
                            HookLog.info(xp, TAG, "天气移除广告：轮播已剔除 $removed 个广告页 ($before -> ${dataList.size})")
                        }
                    }
                    chain.proceed()
                }
                bannerHooked = true
            } else {
                xp.log(Log.WARN, TAG, "天气移除广告：setBannerData 未命中")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "天气移除广告：setBannerData Hook 失败: ${it.message}")
        }

        // ---- 2. 信息流大广告卡片：create() 返回 null 阻止插入 ----
        runCatching {
            val clazz = Class.forName(FEED_AD_CREATOR, false, classLoader)
            val createMethods = clazz.declaredMethods.filter {
                it.name == "create" && it.parameterTypes.size == 3
            }
            if (createMethods.isNotEmpty()) {
                createMethods.forEach { create ->
                    xp.hook(create).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                        if (HookPrefs.isEnabled(prefs, FEATURE_ID)) null else chain.proceed()
                    }
                }
                feedHooked = true
            } else {
                xp.log(Log.WARN, TAG, "天气移除广告：FeedAdCreator.create 未命中")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "天气移除广告：FeedAdCreator Hook 失败: ${it.message}")
        }

        if (bannerHooked || feedHooked) {
            HookLog.info(xp, TAG, "天气移除广告 Hook 已注册 (轮播=$bannerHooked, 信息流=$feedHooked)")
            return true
        }
        xp.log(Log.WARN, TAG, "天气移除广告 Hook 全部未命中")
        return false
    }

    /**
     * 从轮播页列表中移除广告页。判定依据：BannerItem.getAdUid() != null 即为广告页。
     * 正常页（天气/空气/生活指数等）adUid 为 null，全部保留。
     */
    private fun stripAdPages(list: MutableList<*>) {
        val iterator = list.iterator()
        while (iterator.hasNext()) {
            val item = iterator.next() ?: continue
            val adUid = runCatching {
                item.javaClass.methods.firstOrNull {
                    it.name == "getAdUid" && it.parameterTypes.isEmpty()
                }?.invoke(item) as? String
            }.getOrNull()
            if (!adUid.isNullOrEmpty()) {
                iterator.remove()
            }
        }
    }
}
