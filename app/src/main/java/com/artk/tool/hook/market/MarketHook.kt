package com.artk.tool.hook.market

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 软件商店五项功能：
 *  - 移除启动页应用推荐
 *  - 移除更新下载页推荐
 *  - 移除「我的」页面推荐
 *  - 默认展开更新列表
 *  - 移除搜索页应用推荐
 *
 * 核验版本：com.heytap.market 26.13.2_CN（兼容 26.11.3_CN）/ OPlusOS V17。
 * 26.13.2_CN 起 processData 链路在更新页消失，更新页改用两个 Adapter 的未混淆 addDataAndNotifyChanged(List)；
 * 「我的」页数据回调按 void(ViewLayerWrapDto, Z) 签名特征定位，不依赖随版本变的混淆方法名。
 * 应用管理是 ViewPager 三页：0=AppUpdateFragment（更新）、1=DownloadManageFragment（下载管理）、2=卸载，
 * 「我的」→下载管理则直接起 DownloadManageActivity 但复用同一 Fragment；两页推荐卡分别由
 * UpdateListAdapter/ExpUpdateListAdapter 与 DownloadManagerAdapter 装配，需分别过滤。
 * 类名/方法名按当前版本 DEX 定位，均带失败保护，找不到时安全跳过。
 */
object MarketHook {

    const val FEATURE_SPLASH = "market_remove_splash_ads"
    const val FEATURE_UPDATE_ADS = "market_remove_update_ads"
    const val FEATURE_MINE_ADS = "market_remove_mine_ads"
    const val FEATURE_EXPAND_LIST = "market_expand_update_list"
    const val FEATURE_SEARCH_ADS = "market_remove_search_ads"

    private const val TAG = "ArtkTool"

    // 搜索页推荐：5001=人气热搜/精品推荐（按标题区分），100004=热门APP合集，100203=大家正在搜
    private const val CODE_SEARCH_HOT_APPS = 100004
    private const val CODE_SEARCH_TRENDING = 100203
    private val SEARCH_RECOMMEND_TITLES = setOf("人气热搜", "精品推荐")

    // 更新页推荐卡（26.11.3_CN 实测 code 分布）：
    //   40065 / 40071 = BannerCardDto 广告横幅（两种）
    //   7002          = 推荐应用卡（「已是最新版本」下方那排"安装"推荐，实测 7~20 个连排）
    //   100019        = AppListCardDto（旧版应用推荐列表）
    // 未纳入：7006 / 100211（语义未确认，可能是非可见元数据卡，避免误伤真实待更新项）
    private const val CODE_UPDATE_BANNER = 40065
    private const val CODE_UPDATE_BANNER2 = 40071
    private const val CODE_UPDATE_APP_LIST = 100019
    private const val CODE_UPDATE_APP_RECOMMEND = 7002

    /** 更新页里需要剔除的推荐卡 code 集合。 */
    private val AD_CARD_CODES = setOf(
        CODE_UPDATE_BANNER,
        CODE_UPDATE_BANNER2,
        CODE_UPDATE_APP_LIST,
        CODE_UPDATE_APP_RECOMMEND
    )

    // 「我的」页推荐卡：100011=在这里继续探索，155=点击即可预约
    private const val CODE_MINE_APP_LIST = 100011
    private const val CODE_MINE_BOOKING_LIST = 155

    @Volatile
    private var applied = false

    /** 诊断计数：打印一次更新页卡片 code 分布，用于版本升级后校正 AD_CARD_CODES。 */
    private var updateDiagCount = 0
    private var mineDiagCount = 0
    private var downloadDiagCount = 0

    /** CardDto 基类缓存，用于运行时识别下载管理页的推荐卡列表。 */
    @Volatile
    private var cardDtoClass: Class<*>? = null

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        hookSplash(xp, classLoader, prefs)
        hookUpdateAds(xp, classLoader, prefs)
        hookDownloadManagerAds(xp, classLoader, prefs)
        hookMineAds(xp, classLoader, prefs)
        hookExpandUpdateList(xp, classLoader, prefs)
        hookSearchAds(xp, classLoader, prefs)
        hookSearchNoMoreFooter(xp, classLoader, prefs)
        hookSearchLoading(xp, classLoader, prefs)

        HookLog.info(xp, TAG, "软件商店 Hook 已注册（5 项）")
        return true
    }

    /**
     * 启动图数据校验：返回 false 即走无闪屏分支。
     *
     * 定位方式：类名是混淆的且随版本变化，故按「static boolean (SplashDtoV4)」签名在候选类里找。
     *   26.11.3_CN：`a.a.a.f64.Ϳ(SplashDtoV4)Z`（实测）
     *   旧版本：`a.a.a.a84`
     */
    private fun hookSplash(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences) {
        val candidates = arrayOf("a.a.a.f64", "a.a.a.a84")
        for (name in candidates) {
            val clazz = runCatching { Class.forName(name, false, classLoader) }.getOrNull()
                ?: continue
            val method = clazz.declaredMethods.firstOrNull {
                java.lang.reflect.Modifier.isStatic(it.modifiers) &&
                    it.returnType == java.lang.Boolean.TYPE &&
                    it.parameterTypes.size == 1 &&
                    it.parameterTypes[0].name == "com.heytap.cdo.splash.domain.dto.v4.SplashDtoV4"
            } ?: continue

            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_SPLASH)) {
                        HookLog.info(xp, TAG, "已移除启动页应用推荐")
                        false
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                HookLog.info(xp, TAG, "已 hook $name.${method.name}（启动页推荐）")
                return
            }
            xp.log(Log.WARN, TAG, "启动页 Hook $name 注册失败: ${registered.exceptionOrNull()?.message}")
        }
        logMiss("启动页推荐：候选 ${candidates.joinToString()} 均未命中 static boolean(SplashDtoV4)")
    }

    /**
     * 更新页推荐：在数据进入 UI 的最后一步过滤推荐卡。
     *
     * 26.11.3_CN 定位链路（反编译确认）：
     *   AppUpdateActivity → AppUpdateFragment.mo13743(List<CardDto>)
     *     → UpdateListAdapter.mo15485(List<CardDto>)
     *        → zp2.ԭ().processData(result, 0, ...)      // page 固定 0
     *        → addDataAndNotifyChanged(List)            // ← 数据真正进 UI
     *
     * 早期 hook 的 `a.a.a.xp2`（旧版 processData 实现）在 26.11.3_CN 已不存在/不再被调用，
     * 故改为 hook adapter 的 `addDataAndNotifyChanged(List)`：
     * 方法名未混淆、两个 adapter 都有、且是 UI 前的最后一道，过滤最可靠。
     * 用 `chain.proceed(arrayOf(filtered))` 传过滤后的列表，不破坏原流程。
     */
    private fun hookUpdateAds(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences) {
        // 主路径：a.a.a.no2.processData（实测被 UpdateListAdapter.mo15485 → zp2.ԭ().processData 调用，
        // 26.11.3_CN 日志已确认命中并拿到 code 分布）。类名随版本变，保留旧版候选。
        var hooked = hookProcessData(xp, classLoader, prefs)

        // 补充路径：adapter 的 addDataAndNotifyChanged(List)（方法名未混淆，UI 前最后一道）
        val adapterClasses = arrayOf(
            "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.UpdateListAdapter",
            "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.ExpUpdateListAdapter"
        )
        for (className in adapterClasses) {
            val clazz = runCatching { Class.forName(className, false, classLoader) }
                .getOrNull() ?: continue
            val method = clazz.declaredMethods.firstOrNull {
                it.name == "addDataAndNotifyChanged" &&
                    it.parameterTypes.size == 1 &&
                    List::class.java.isAssignableFrom(it.parameterTypes[0])
            } ?: continue

            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!HookPrefs.isEnabled(prefs, FEATURE_UPDATE_ADS)) return@intercept chain.proceed()
                    val list = chain.getArg(0) as? List<*> ?: return@intercept chain.proceed()
                    // 诊断：版本升级后 code 会变，打印实际分布用于校正 AD_CARD_CODES
                    if (updateDiagCount < 3 && list.isNotEmpty()) {
                        updateDiagCount++
                        HookLog.info(xp, TAG, "更新页卡片code分布(adapter): ${list.mapNotNull { cardCode(it) }.take(24)}")
                    }
                    val kept = list.filter { cardCode(it) !in AD_CARD_CODES }
                    if (kept.size != list.size) {
                        HookLog.info(xp, TAG, "已过滤更新页推荐卡 ${list.size - kept.size} 个（adapter）")
                        chain.proceed(arrayOf<Any?>(ArrayList(kept)))
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                hooked = true
                HookLog.info(xp, TAG, "已 hook ${clazz.simpleName}.addDataAndNotifyChanged（更新页推荐过滤）")
            }
        }
        if (!hooked) logMiss("更新页推荐：processData / addDataAndNotifyChanged 均未命中")
    }

    /**
     * 下载管理页（= 应用管理 ViewPager 的「下载」页 /「我的」→下载管理）推荐卡：
     * 「下载更多美好」「大家正在玩」「近期预约推荐」。
     *
     * 26.13.2_CN 反编译链路：
     *   DownloadManageFragment.mo79848(List<CardDto>) → adapter.m79965(List)  // 头部推荐 → f71632
     *   DownloadManageFragment.mo79847(List<CardDto>) → adapter.m79966(List)  // 尾部推荐 → f71633
     *   m7996x → qr2.processData(result,0,…) → f71632/f71633 → m79941() 追加到真实下载项之后
     *
     * 两个入口的方法名是混淆的且随版本变，泛型擦除后反射也分不出 List<CardDto>；
     * 故 hook 该 Adapter 全部非静态 void(List) 入口，在拦截时按元素是否为 CardDto 判定，
     * 命中就把参数换成空列表，从源头不注入推荐卡，真实下载项（LocalDownloadInfo/w65）不受影响。
     */
    private fun hookDownloadManagerAds(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ) {
        val clazz = runCatching {
            Class.forName(
                "com.heytap.market.appmanage.core.download.downloadmgr.DownloadManagerAdapter",
                false, classLoader
            )
        }.getOrNull() ?: return logMiss("下载管理页推荐：DownloadManagerAdapter 不存在")

        cardDtoClass = runCatching {
            Class.forName("com.heytap.cdo.card.domain.dto.CardDto", false, classLoader)
        }.getOrNull()

        val feedMethods = clazz.declaredMethods.filter { m ->
            !java.lang.reflect.Modifier.isStatic(m.modifiers) &&
                !java.lang.reflect.Modifier.isAbstract(m.modifiers) &&
                m.returnType == java.lang.Void.TYPE &&
                m.parameterTypes.size == 1 &&
                List::class.java.isAssignableFrom(m.parameterTypes[0])
        }
        if (feedMethods.isEmpty()) return logMiss("下载管理页推荐：void(List) 数据入口未命中")

        var hooked = 0
        for (method in feedMethods) {
            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!HookPrefs.isEnabled(prefs, FEATURE_UPDATE_ADS)) return@intercept chain.proceed()
                    val list = chain.getArg(0) as? List<*> ?: return@intercept chain.proceed()
                    if (list.isEmpty() || !isCardDtoList(list)) return@intercept chain.proceed()
                    if (downloadDiagCount < 3) {
                        downloadDiagCount++
                        HookLog.info(
                            xp, TAG,
                            "下载管理页推荐卡code分布(${method.name}): ${list.mapNotNull { cardCode(it) }.take(30)}"
                        )
                    }
                    HookLog.info(xp, TAG, "已移除下载管理页推荐卡 ${list.size} 个（${method.name}）")
                    chain.proceed(arrayOf<Any?>(ArrayList<Any?>()))
                }
            }
            if (registered.isSuccess) hooked++
            else xp.log(Log.WARN, TAG, "下载管理页 ${method.name} Hook 注册失败: ${registered.exceptionOrNull()?.message}")
        }
        HookLog.info(xp, TAG, "已 hook DownloadManagerAdapter 的 $hooked 个 void(List) 入口（下载管理页推荐过滤）")
    }

    private fun isCardDtoList(list: List<*>): Boolean {
        val base = cardDtoClass ?: return false
        return list.all { it != null && base.isAssignableFrom(it.javaClass) }
    }

    /** 过滤 processData 返回值里的推荐卡（26.11.3_CN 主路径）。 */
    private fun hookProcessData(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ): Boolean {
        val candidates = arrayOf("a.a.a.no2", "a.a.a.xp2", "a.a.a.ky7")
        for (name in candidates) {
            val clazz = runCatching { Class.forName(name, false, classLoader) }.getOrNull()
                ?: continue
            val method = clazz.declaredMethods.firstOrNull { m ->
                m.name == "processData" &&
                    m.parameterTypes.size == 4 &&
                    List::class.java.isAssignableFrom(m.parameterTypes[0]) &&
                    m.parameterTypes[1] == java.lang.Integer.TYPE &&
                    List::class.java.isAssignableFrom(m.returnType) &&
                    !java.lang.reflect.Modifier.isAbstract(m.modifiers)
            } ?: continue

            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    if (!HookPrefs.isEnabled(prefs, FEATURE_UPDATE_ADS)) return@intercept result
                    val list = result as? List<*> ?: return@intercept result
                    if (updateDiagCount < 3 && list.isNotEmpty()) {
                        updateDiagCount++
                        val codes = list.mapNotNull { cardCode(it) }.take(24)
                        HookLog.info(xp, TAG, "更新页卡片 code 分布: $codes")
                    }
                    val kept = list.filter { cardCode(it) !in AD_CARD_CODES }
                    if (kept.size != list.size) {
                        HookLog.info(xp, TAG, "已过滤更新页推荐卡 ${list.size - kept.size} 个")
                        return@intercept ArrayList(kept)
                    }
                    result
                }
            }
            if (registered.isSuccess) {
                HookLog.info(xp, TAG, "已 hook $name.processData（更新页推荐过滤）")
                return true
            }
            xp.log(Log.WARN, TAG, "更新页推荐 hook $name 失败: ${registered.exceptionOrNull()?.message}")
        }
        return false
    }

    /** 「我的」页数据回调：从 cards 中剔除探索推荐卡。 */
    private fun hookMineAds(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences) {
        val clazz = runCatching {
            Class.forName("com.heytap.market.mine.MineFragment", false, classLoader)
        }.getOrNull() ?: return logMiss("我的页推荐：MineFragment 不存在")
        // 特征定位（版本无关）：数据回调是 void(ViewLayerWrapDto, boolean)。
        // 混淆方法名随版本变：26.11.3_CN 为 \u08AF，26.13.2_CN 为 \u08B0，硬编码名字必然失效。
        val method = clazz.declaredMethods.firstOrNull {
            it.returnType == java.lang.Void.TYPE &&
                it.parameterTypes.size == 2 &&
                it.parameterTypes[0].name == "com.heytap.cdo.card.domain.dto.ViewLayerWrapDto" &&
                it.parameterTypes[1] == java.lang.Boolean.TYPE &&
                !java.lang.reflect.Modifier.isStatic(it.modifiers)
        } ?: return logMiss("我的页推荐：void(ViewLayerWrapDto, Z) 回调未命中")

        runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (HookPrefs.isEnabled(prefs, FEATURE_MINE_ADS)) {
                    val result = chain.args.firstOrNull()
                    val cards = callNoArg(result, "getCards") as? MutableList<*>
                    // 版本升级后推荐卡 code 可能变化，打印实际分布用于校正
                    if (mineDiagCount < 3 && !cards.isNullOrEmpty()) {
                        mineDiagCount++
                        HookLog.info(xp, TAG, "我的页卡片code分布: ${cards.mapNotNull { cardCode(it) }.take(30)}")
                    }
                    val before = cards?.size ?: 0
                    cards?.removeAll { card ->
                        val code = cardCode(card)
                        code == CODE_MINE_APP_LIST || code == CODE_MINE_BOOKING_LIST
                    }
                    if (before != (cards?.size ?: 0)) {
                        HookLog.info(xp, TAG, "已移除「我的」页面推荐卡")
                    }
                }
                chain.proceed()
            }
            HookLog.info(xp, TAG, "已 hook MineFragment.${method.name}（我的页推荐过滤）")
        }.onFailure { xp.log(Log.WARN, TAG, "我的页推荐 Hook 注册失败: ${it.message}") }
    }

    /** 更新列表：在列表装配前把展开标记置 true，原逻辑会据此放入全部应用。 */
    private fun hookExpandUpdateList(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ) {
        // 🔑 特征定位（版本无关）：
        //  1. 展开标记 = Adapter 里「唯一的非静态 boolean 字段」
        //     （26.8.60_CN 是 f69242；旧版 \u08BA/\u08C0，名字随版本变）
        //  2. 列表装配方法 = 父类 AbstractUpdateListBaseAdapter 的 abstract void(List) 方法
        //     （26.8.60_CN 是 mo77508/mo77514；旧版 \u0784）
        //  用特征找出来，不再硬编码任何混淆名。
        val adapterNames = arrayOf(
            "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.UpdateListAdapter",
            "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.ExpUpdateListAdapter"
        )
        var totalHooked = 0
        for (className in adapterNames) {
            val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
                ?: continue

            // 特征 1：唯一 boolean 字段作为展开标记
            val expandField = clazz.declaredFields.firstOrNull { f ->
                f.type == java.lang.Boolean.TYPE && !java.lang.reflect.Modifier.isStatic(f.modifiers)
            }?.apply { isAccessible = true }
            if (expandField == null) {
                xp.log(Log.WARN, TAG, "展开更新列表：${clazz.simpleName} 未找到 boolean 展开标记")
                continue
            }

            // 特征 2：父类声明的 abstract void(List) 方法 → 子类对应实现
            val feedMethods = runCatching {
                val base = clazz.superclass
                base.declaredMethods
                    .filter {
                        java.lang.reflect.Modifier.isAbstract(it.modifiers) &&
                            it.returnType == java.lang.Void.TYPE &&
                            it.parameterTypes.size == 1 &&
                            List::class.java.isAssignableFrom(it.parameterTypes[0])
                    }
                    .mapNotNull { abstract ->
                        runCatching { clazz.getDeclaredMethod(abstract.name, *abstract.parameterTypes) }.getOrNull()
                    }
            }.getOrNull().orEmpty()

            if (feedMethods.isEmpty()) {
                xp.log(Log.WARN, TAG, "展开更新列表：${clazz.simpleName} 未找到 List 装配方法")
                continue
            }

            HookLog.info(xp, TAG, "展开更新列表：特征定位 → ${clazz.simpleName}.${expandField.name} + ${feedMethods.map { it.name }}")

            for (method in feedMethods) {
                val ok = runCatching {
                    xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                        if (HookPrefs.isEnabled(prefs, FEATURE_EXPAND_LIST)) {
                            runCatching { expandField.setBoolean(chain.thisObject, true) }
                                .onFailure { xp.log(Log.WARN, TAG, "展开更新列表失败: ${it.message}") }
                        }
                        chain.proceed()
                    }
                }
                if (ok.isSuccess) totalHooked++
            }
        }
        if (totalHooked == 0) xp.log(Log.WARN, TAG, "展开更新列表：所有 Adapter 均未命中")
    }

    /**
     * 搜索首页：在卡片交给适配器前剔除四个推荐模块。
     * 人气热搜与精品推荐同为 5001，按卡片标题区分；历史搜索词卡片保留。
     */
    private fun hookSearchAds(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ) {
        val clazz = runCatching {
            Class.forName(
                "com.heytap.market.search.core.fragment.home.SearchHomeCardAdapterPresenter",
                false, classLoader
            )
        }.getOrNull() ?: return logMiss("搜索页推荐：Presenter 不存在")

        clazz.declaredMethods.filter {
            it.parameterTypes.size == 2 && List::class.java.isAssignableFrom(it.parameterTypes[1])
        }.forEach { method ->
            runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_SEARCH_ADS)) {
                        val cards = chain.args.getOrNull(1)
                        if (cards is MutableList<*>) {
                            @Suppress("UNCHECKED_CAST")
                            val mutable = cards as MutableList<Any?>
                            val before = mutable.size
                            mutable.removeAll { card -> isSearchRecommendCard(card) }
                            if (before != mutable.size) {
                                Log.d(TAG, "搜索页推荐已移除：$before → ${mutable.size}")
                                HookLog.info(xp, TAG, "已移除搜索页四个推荐模块")
                            }
                        }
                    }
                    chain.proceed()
                }
            }.onFailure { xp.log(Log.WARN, TAG, "搜索页推荐 Hook 注册失败: ${it.message}") }
        }
    }

    /**
     * 搜索页移除推荐后，列表进入「无更多内容」空状态；
     * 同一个开关下把 FooterLoadingView 的 no_more_root 一并隐藏。
     */
    private fun hookSearchNoMoreFooter(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ) {
        val clazz = runCatching {
            Class.forName("com.nearme.uikit.widget.FooterLoadingView", false, classLoader)
        }.getOrNull() ?: return logMiss("搜索页空状态：FooterLoadingView 不存在")
        val method = runCatching { clazz.getDeclaredMethod("showNoMoreRoot") }.getOrNull()
            ?: return logMiss("搜索页空状态：showNoMoreRoot 未命中")

        runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (HookPrefs.isEnabled(prefs, FEATURE_SEARCH_ADS) &&
                    isSearchActivityContext(chain.thisObject)
                ) {
                    runCatching { callNoArg(chain.thisObject, "HideNoMoreContent") }
                        .onFailure { xp.log(Log.WARN, TAG, "隐藏空状态失败: ${it.message}") }
                    null
                } else {
                    chain.proceed()
                }
            }
        }.onFailure { xp.log(Log.WARN, TAG, "搜索页空状态 Hook 注册失败: ${it.message}") }
    }

    /**
     * 搜索页移除推荐后数据为空，宿主仍会显示「正在加载」转圈。
     * 开启开关时拦截 onUIStartLoad：不调用宿主（跳过加载动画显示），
     * 计数器 f62937 仅用于日志/分页统计，跳过不影响搜索功能。
     */
    private fun hookSearchLoading(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences
    ) {
        val clazz = runCatching {
            Class.forName(
                "com.heytap.market.search.core.fragment.home.SearchHomePagingLoadingViewPresenter",
                false, classLoader
            )
        }.getOrNull() ?: return logMiss("搜索页加载动画：Presenter 不存在")

        // 特征定位：void(d, e<ViewLayerWrapDto>) —— onUIStartLoad
        clazz.declaredMethods.filter { m ->
            m.parameterTypes.size == 2 &&
                m.parameterTypes[0].name.contains("paging.d") &&
                m.parameterTypes[1].name.contains("paging.e")
        }.forEach { method ->
            runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_SEARCH_ADS)) null
                    else chain.proceed()
                }
                HookLog.info(xp, TAG, "搜索页加载动画 Hook 已注册: ${method.name}")
            }.onFailure { xp.log(Log.WARN, TAG, "搜索页加载动画 Hook 失败: ${it.message}") }
        }
    }

    private fun isSearchActivityContext(view: Any?): Boolean {
        var context = runCatching { callNoArg(view, "getContext") }.getOrNull()
        while (context != null) {
            if (context.javaClass.name.contains("SearchActivity")) return true
            context = runCatching { callNoArg(context, "getBaseContext") }.getOrNull()
        }
        return false
    }

    private fun isSearchRecommendCard(card: Any?): Boolean {
        val code = cardCode(card) ?: return false
        if (code == CODE_SEARCH_HOT_APPS || code == CODE_SEARCH_TRENDING) return true
        if (code != 5001) return false
        val title = runCatching { callNoArg(card, "getTitle") }.getOrNull() as? String
        return title in SEARCH_RECOMMEND_TITLES
    }

    private fun logMiss(message: String) {
        Log.w(TAG, message)
    }

    private fun cardCode(card: Any?): Int? {
        if (card == null) return null
        val value = runCatching { callNoArg(card, "getCode") }.getOrNull()
        return (value as? Number)?.toInt()
    }

    private fun callNoArg(target: Any?, name: String): Any? {
        if (target == null) return null
        var clazz: Class<*>? = target.javaClass
        while (clazz != null && clazz != Any::class.java) {
            val method = clazz.declaredMethods.firstOrNull {
                it.name == name && it.parameterTypes.isEmpty()
            }
            if (method != null) {
                method.isAccessible = true
                return method.invoke(target)
            }
            clazz = clazz.superclass
        }
        return null
    }
}
