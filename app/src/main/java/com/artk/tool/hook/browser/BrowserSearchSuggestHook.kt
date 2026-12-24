package com.artk.tool.hook.browser

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import android.view.View
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.ref.WeakReference

/**
 * 移除浏览器搜索栏内容推荐：
 *  1. 首页搜索栏里滚动展示的热词（`TitleBarHome` 的 currSearchText / lastSearchText）；
 *  2. 点进搜索页后搜索框下方的双列热词（`DarkWordCard` 的 tvLeft / tvRight）。
 *
 * 核验版本：com.heytap.browser 40.10.26.1 / OPlusOS V17。
 *
 * 拦截点说明：
 *  - `TitleBarHome.i0()` 是宿主自身「是否展示搜索栏热词」的判定：
 *    `n1(AppHost, DarkWordScene, String, DarkWordItem)` 开头 `if (!i0()) return false`，
 *    宿主原生关闭路径。开关开启时让它恒返回 false，搜索栏只保留初始 `l(null)` 的默认提示，
 *    不做任何 View 层 hack，避免破坏滚动动画状态。
 *  - `DarkWordCard.setVisible(boolean)` 是搜索页双列热词卡片 `card` 的可见性入口：
 *    `DarkWordCardItem.C()` 在 `DarkWordState.pendingShow == false` 时调用 `setVisible(true)`。
 *    开关开启时强制 false；同时在 `r()`（ViewStub inflate）后把 card 直接 GONE 作兜底，
 *    防止宿主其他地方直接改 card 可见性。
 */
object BrowserSearchSuggestHook {

    const val FEATURE_ID = "browser_remove_search_suggest"

    private const val TAG = "ArtkTool"
    private const val DARK_WORD_CARD = "com.heytap.browser.search.suggest.card.viewholder.DarkWordCard"
    /** 搜索页输入框：d2(TextView, DarkWordItem) 把热词写进 EditText.hint */
    private const val INPUT_COMBO = "com.heytap.browser.search.input.BrowserInputComboView"

    /** TitleBarHome.i0() 是抽象方法，必须 hook 具体实现子类；覆盖简洁/普通/导航各页 */
    private val TITLE_SUBCLASSES = listOf(
        "com.heytap.browser.main.home.simple.navi.SimpleNaviTitleView",
        "com.heytap.browser.home.NaviTitleView",
        "com.heytap.browser.main.browser_grid.GridTitleView",
        "com.heytap.browser.main.home.normal.major.MajorPageTitleView",
        "com.heytap.browser.main.home.normal.share.SharePageTitleView",
        "com.heytap.browser.main.home.normal.video.VideoPageTitleView"
    )

    @Volatile
    private var applied = false

    /** 防止清空 hint 时再次进入 setHint hook 造成递归卡顿（问题1根因）。 */
    private val clearingHint = ThreadLocal.withInitial { false }

    /** DarkWordCard 实例缓存，setVisible 兜底时补刀用 */
    @Volatile
    private var cardRef: WeakReference<View>? = null

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var titleBarHooked = false
        var cardHooked = false

        // ---- 1. 首页搜索栏热词：让宿主「是否展示热词」判定恒 false ----
        // 🔑 特征定位，不硬编码方法名：
        //    该方法在 TitleBarHome 里是 abstract boolean 无参（宿主 if(!xxx()) 判定热词），
        //    方法名随版本变（i0→j0...），但「父类抽象方法 + boolean + 无参」这个特征不变。
        //    运行时从父类反射拿到方法名，再对每个实现子类 hook 同名方法。
        runCatching {
            val base = Class.forName("com.heytap.browser.home.TitleBarHome", false, classLoader)
            val toggleNames = base.declaredMethods
                .filter {
                    java.lang.reflect.Modifier.isAbstract(it.modifiers) &&
                        it.parameterTypes.isEmpty() &&
                        it.returnType == java.lang.Boolean.TYPE
                }
                .map { it.name }
                .distinct()

            if (toggleNames.isEmpty()) {
                xp.log(Log.WARN, TAG, "移除搜索栏推荐：TitleBarHome 未找到 abstract boolean 方法")
            } else {
                HookLog.info(xp, TAG, "移除搜索栏推荐：特征定位到热词判定方法 $toggleNames")
                for (className in TITLE_SUBCLASSES) {
                    runCatching {
                        val clazz = Class.forName(className, false, classLoader)
                        for (name in toggleNames) {
                            val m = clazz.declaredMethods.firstOrNull {
                                it.name == name && it.parameterTypes.isEmpty() &&
                                    it.returnType == java.lang.Boolean.TYPE
                            } ?: continue
                            xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                                if (HookPrefs.isEnabled(prefs, FEATURE_ID)) false else chain.proceed()
                            }
                            titleBarHooked = true
                        }
                    }
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除搜索栏推荐：特征定位失败 ${it.message}")
        }
        if (!titleBarHooked) {
            xp.log(Log.WARN, TAG, "移除搜索栏推荐：TitleBarHome 热词判定方法全部未命中")
        }

        // ---- 2. 搜索页双列热词：强制隐藏 DarkWordCard ----
        // DarkWordCard 有两个独立的可见性入口，必须都 hook：
        //  - setVisible(boolean)：进入搜索页时 DarkWordCardItem.C() 走这里
        //  - A(boolean)：覆写 AbsCardViewHolder.A()，切换无痕/退出无痕时基类调度走这里
        // 只 hook setVisible 会导致切换无痕后推荐词复活（退出搜索页重进又走 setVisible 才消失）。
        runCatching {
            val clazz = Class.forName(DARK_WORD_CARD, false, classLoader)

            // chain.args 是不可变 List，不能 set；直接跳过宿主设 VISIBLE 并强制 GONE。
            var visibilityHooked = false
            for (methodName in listOf("setVisible", "A")) {
                val m = clazz.declaredMethods.firstOrNull {
                    it.name == methodName && it.parameterTypes.size == 1 &&
                        it.parameterTypes[0] == java.lang.Boolean.TYPE
                } ?: continue
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        chain.proceed()
                    } else {
                        val target = findCardView(clazz, chain.thisObject)
                        if (target != null) {
                            cardRef = WeakReference(target)
                            target.visibility = View.GONE
                        }
                        null
                    }
                }
                visibilityHooked = true
            }
            if (visibilityHooked) cardHooked = true
            else xp.log(Log.WARN, TAG, "移除搜索栏推荐：DarkWordCard setVisible/A() 均未命中")

            // 兜底：inflate 完成后直接把 card 设为 GONE，并缓存实例
            val inflate = clazz.declaredMethods.firstOrNull {
                (it.name == "r" || it.name == "onBind") && it.parameterTypes.isEmpty()
            }
            if (inflate != null) {
                xp.hook(inflate).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    chain.proceed()
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        val card = findCardView(clazz, chain.thisObject)
                        if (card != null) {
                            cardRef = WeakReference(card)
                            card.visibility = View.GONE
                        }
                    }
                }
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除搜索栏推荐：DarkWordCard Hook 失败: ${it.message}")
        }

        // ---- 3. 搜索页输入框 hint 热词：拦截 BrowserInputComboView 的 hint 写入方法 ----
        // 🔑 特征定位（版本无关）：方法签名 void(TextView, DarkWordItem) 稳定，
        //    方法名随版本变（40.10.26.x=d2，40.10.23.9.1=V1）。
        //    这个方法把热词 darkWordItem.getWord() 写进 TextView.setHint()。
        runCatching {
            val clazz = Class.forName(INPUT_COMBO, false, classLoader)
            val darkWordClass = runCatching {
                Class.forName("com.heytap.browser.api.search.darkword.bean.DarkWordItem", false, classLoader)
            }.getOrNull()
            val hintMethods = clazz.declaredMethods.filter { m ->
                m.parameterTypes.size == 2 &&
                    m.parameterTypes[0] == android.widget.TextView::class.java &&
                    (darkWordClass != null && m.parameterTypes[1] == darkWordClass)
            }
            if (hintMethods.isEmpty()) {
                xp.log(Log.WARN, TAG, "移除搜索栏推荐：输入框 hint 热词方法未命中")
            } else {
                hintMethods.forEach { m ->
                    xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                        // m 形如 V1(TextView, DarkWordItem)：让宿主先写 hint，再强制清空。
                        // 不能 skip（返回 null）了事——V1 只是其中一条路径，其它路径
                        // 会直接调 helper.s(hint) 写入口，skip V1 挡不住。
                        val result = chain.proceed()
                        if (HookPrefs.isEnabled(prefs, FEATURE_ID) && clearingHint.get() != true) {
                            val tv = chain.args.firstOrNull { it is android.widget.TextView } as? android.widget.TextView
                            if (tv != null && !tv.hint.isNullOrEmpty()) {
                                clearingHint.set(true)
                                try { tv.hint = "" } finally { clearingHint.set(false) }
                            }
                        }
                        result
                    }
                }
                HookLog.info(xp, TAG, "移除搜索栏推荐：输入框 hint 热词 Hook 已注册 (${hintMethods.map { it.name }})")
            }

            // 真正的 hint 写入口是 helper.s(CharSequence)，但它是接口/抽象方法不能直接 hook，
            // 且实现类名随版本变。改成 hook View 基类的 setHint：判断 thisObject 的
            // 父容器链里是否包含 BrowserInputComboView，是则清空 hint。
            // ⚠️ 必须严格判断归属，否则会影响所有 TextView 的 hint（同 View.setVisibility 坑）。
            val comboClazz = Class.forName(INPUT_COMBO, false, classLoader)
            var setHint: java.lang.reflect.Method? = null
            var c: Class<*>? = android.widget.TextView::class.java
            while (c != null && setHint == null) {
                setHint = runCatching {
                    c!!.getDeclaredMethod("setHint", CharSequence::class.java)
                }.getOrNull()
                c = c.superclass
            }
            if (setHint != null) {
                xp.hook(setHint).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    // 递归保护：clearHint 内部再次 setHint 时直接放过，避免无限递归卡顿
                    if (clearingHint.get() == true) return@intercept result
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        val view = chain.thisObject as? android.widget.TextView
                        if (view != null && !view.hint.isNullOrEmpty()) {
                            // 沿 parent 链找 BrowserInputComboView，只处理搜索框
                            var p = view.parent
                            var belongs = false
                            while (p != null) {
                                if (comboClazz.isInstance(p)) { belongs = true; break }
                                p = (p as? android.view.ViewParent)?.parent
                            }
                            if (belongs) {
                                clearingHint.set(true)
                                try { view.hint = "" } finally { clearingHint.set(false) }
                            }
                        }
                    }
                    result
                }
                HookLog.info(xp, TAG, "移除搜索栏推荐：输入框 hint 拦截已注册 (setHint + parent 校验)")
            } else {
                xp.log(Log.WARN, TAG, "移除搜索栏推荐：setHint 方法未命中")
            }
        }.onFailure {
            xp.log(Log.WARN, TAG, "移除搜索栏推荐：输入框 hint Hook 失败: ${it.message}")
        }

        if (titleBarHooked || cardHooked) {
            HookLog.info(xp, TAG, "移除搜索栏推荐 Hook 已注册 (titleBar=$titleBarHooked, card=$cardHooked)")
            return true
        }
        xp.log(Log.WARN, TAG, "移除搜索栏推荐 Hook 全部未命中")
        return false
    }

    /**
     * 取 DarkWordCard 的 `card` 字段（DEX 中真实名是混淆后的 `i`，JADX 才显示为 card）。
     * 用「类型恰好是 View」来定位，避开 cardViewStub(ViewStub)、tvLeft/tvRight(TextView)。
     */
    private fun findCardView(clazz: Class<*>, instance: Any): View? = runCatching {
        clazz.declaredFields.firstOrNull { it.type == View::class.java }
            ?.apply { isAccessible = true }
            ?.get(instance) as? View
    }.getOrNull()

    private fun enabled(prefs: SharedPreferences): Boolean =
        HookPrefs.isEnabled(prefs, FEATURE_ID)
}
