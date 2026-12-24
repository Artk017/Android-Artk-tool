package com.artk.tool.hook.browser

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 移除「天气 - 生活建议」H5 页面里的全部广告，只保留生活指数核心内容。
 *
 * 页面本质：浏览器 com.heytap.browser 的 WeatherDetailsActivity 通过 WebView 加载在线 H5
 *   （news.heytapdownload.com/weather/ 下的 rain.do / livingindex.do / 天气地图等）。
 * 广告由服务端 JS 动态渲染：
 *   - 视频/图文信息流广告统一用 `heytapad-*` 命名空间；
 *   - OPPO AI 穿搭卡、京东商品推荐、"精彩推荐"信息流用固定文案标识。
 * 天气生活指数核心内容（穿衣/防晒等指数、体感图表）不使用这些特征。
 *
 * 实现：浏览器用自研 WebView 封装（com.heytap.browser.webview.view.BaseWebView），
 *   hook 其 loadUrl / loadUrlEx 系列重载，仅当 URL 是天气 H5 且开关开启时，启动宿主侧循环
 *   （每 2 秒），反射调用 evaluateJavascript 注入清理脚本。宿主侧循环是为了应对
 *   tab 切换/无限滚动时广告异步重新渲染（页面内定时器可能失效）。
 * 只在目标 URL 生效，不影响浏览器其它网页。
 */
object BrowserWeatherAdHook {

    const val FEATURE_ID = "weather_remove_life_advice_ad"

    private const val TAG = "ArtkTool"
    private const val WEATHER_URL_MARK = "news.heytapdownload.com/weather/"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val hooked = runCatching {
            // 已验证：BaseWebView.loadUrl(String, Map) 等重载会携带天气详情页 URL 并命中。
            // hook 所有 loadUrl*/loadUrlEx 重载，命中天气 URL 时延迟注入清理 JS。
            val webViewClass = Class.forName("com.heytap.browser.webview.view.BaseWebView", false, classLoader)
            val candidates = webViewClass.declaredMethods.filter {
                (it.name == "loadUrl" || it.name == "loadUrlEx") &&
                    it.parameterTypes.isNotEmpty() &&
                    it.parameterTypes[0] == String::class.java
            }
            if (candidates.isEmpty()) {
                xp.log(Log.WARN, TAG, "生活建议广告：BaseWebView.loadUrl* 未命中")
                return false
            }
            var hit = false
            for (method in candidates) {
                val ok = runCatching {
                    xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                        val owner = chain.thisObject
                        val url = chain.args[0] as? String
                        val result = chain.proceed()
                        if (owner != null && !url.isNullOrEmpty() && url.contains(WEATHER_URL_MARK) &&
                            HookPrefs.isEnabled(prefs, FEATURE_ID)
                        ) {
                            HookLog.info(xp, TAG, "生活建议广告：命中天气页 ${method.name}，启动持续清理")
                            val ref = java.lang.ref.WeakReference(owner)
                            runCatching {
                                val post = owner.javaClass.getMethod("postDelayed", Runnable::class.java, java.lang.Long.TYPE)
                                // 宿主侧循环注入：每 2 秒重新执行一次清理 JS。
                                // 页面内 setInterval 可能在 tab 切换/导航后失效，宿主侧循环更可靠。
                                val cleaner = object : Runnable {
                                    override fun run() {
                                        val view = ref.get() ?: return
                                        runCatching { inject(view, classLoader, xp) }
                                        runCatching { post.invoke(view, this, 2000L) }
                                    }
                                }
                                post.invoke(owner, cleaner, 1200L)
                            }
                        }
                        result
                    }
                }
                if (ok.isSuccess) hit = true
            }
            HookLog.info(xp, TAG, "生活建议广告：BaseWebView.loadUrl* 注入点已注册 (${candidates.size})")
            hit
        }.getOrDefault(false)

        return hooked
    }

    private fun inject(webView: Any, classLoader: ClassLoader, xp: XposedInterface) {
        val js = """
            (function(){
              function clean(){
                var els=document.querySelectorAll('[class*="heytapad"]');
                for(var i=0;i<els.length;i++) els[i].style.setProperty('display','none','important');
                var MARKS=['AI穿搭建议','立即定制','以上服务由淘宝','以上服务由京东','以上由 OPPO 软件商店提供','精彩推荐','深秋换季穿搭参考','京东','淘宝','次观看'];
                var all=document.querySelectorAll('div,section,article');
                for(var i=0;i<all.length;i++){
                  var e=all[i];
                  if(!e.parentElement || e.getAttribute('data-artk-hide')==='1') continue;
                  var t=e.innerText||'';
                  if(!t || t.length>600) continue;
                  var hit=false;
                  for(var k=0;k<MARKS.length;k++){ if(t.indexOf(MARKS[k])>=0){hit=true;break;} }
                  if(!hit) continue;
                  if(t.indexOf('指数')>=0 || t.indexOf('体感')>=0 || t.indexOf('天气')>=0 ||
                     t.indexOf('温度')>=0 || t.indexOf('湿度')>=0 || t.indexOf('风力')>=0 ||
                     t.indexOf('空气')>=0 || t.indexOf('紫外线')>=0) continue;
                  e.style.setProperty('display','none','important');
                  e.setAttribute('data-artk-hide','1');
                }
              }
              clean();
              if(!window.__artkLifeAdMO){
                window.__artkLifeAdMO=true;
                try{ new MutationObserver(clean).observe(document.documentElement,{childList:true,subtree:true}); }catch(e){}
              }
            })();
        """.trimIndent()
        val method = webView.javaClass.methods.firstOrNull {
            it.name == "evaluateJavascript" && it.parameterTypes.size == 2 &&
                it.parameterTypes[0] == String::class.java
        }
        if (method == null) {
            xp.log(Log.WARN, TAG, "生活建议广告：evaluateJavascript 方法未找到")
            return
        }
        // 循环调用，失败才记录一次，避免每 2 秒刷屏
        runCatching { method.invoke(webView, js, null) }
            .onFailure { xp.log(Log.WARN, TAG, "生活建议广告：注入失败 ${it.message}") }
    }
}
