# 经验速查（只记反复踩的坑）

> 原则：**只记会让人卡很久、且下次还会遇到的**。琐碎过程不记，避免干扰判断。
> 想看完整背景去 `../.workbuddy/memory/2026-12-06.md`。

---

## 🔥 高频坑（必读）

### 1. hook 父类方法必须检查实例

```kotlin
// ❌ 黑屏：View.setVisibility 会影响所有 View
xp.hook(viewSetVisibility).intercept { chain -> ... }

// ✅ 必须判断归属
xp.hook(viewSetVisibility).intercept { chain ->
    if (clazz.isInstance(chain.thisObject)) { /* 处理 */ }
    chain.proceed()
}
```

**踩过**：hook `SimpleHotsContainer.setVisibility`，沿继承链拿到的是 `View.setVisibility`，整个浏览器所有 View 被 GONE → 黑屏。

**同样适用**：`TextView.setHint`、`ViewGroup.addView` 等所有从父类找的方法。

---

### 2. 接口/抽象方法不能直接 hook

```
Cannot hook abstract methods: ...x.s(java.lang.CharSequence)
```

**解决**：hook 具体实现，或 hook 最终落地的方法（如 `TextView.setHint` 而不是接口的 `s()`）。

---

### 3. app 用 root 读其它应用私有目录必须 `su -M`

app 有 isolated mount namespace，普通 `su -c` 里看不到别的 app 的 `/data/data`，`cat` 返回 1 且**无任何输出**。

```kotlin
RootShell.exec(cmd, mountMaster = true)   // 即 su -M -c
```

---

### 4. 不要直接改 SharedPreferences XML

UI 开关走 RemotePreferences Binder 缓存，直接写文件：

- UI 不认（读到旧值）
- 可能让功能整片灰显

要改开关走 UI 或 XposedService 接口。

---

### 5. 系统应用不能装低版本

```
INSTALL_FAILED_VERSION_DOWNGRADE: System app: xxx cannot be downgraded
to older than its preloaded version on the system image.
```

`pm install -d` 也绕不过，CorePatch 的 `checkDowngrade` hook 也覆盖不到这条。
**系统应用的多版本验证只能静态分析 dex，别折腾装机。**

---

### 6. 日志进程名是 `system` 不是 `android`

验证 system_server 注入时搜 `(system)`：

```bash
grep -a "(system).*ArtkTool" /data/adb/lspd/log/modules_*.log
```

搜 `(android)` 会一无所获，误判成"框架不注入 system_server"。

---

### 7. LSPosed 改 scope 后要 kill lspd

改数据库 `scope` 表后 LSPosed 有缓存，必须：

```bash
kill -9 $(pidof lspd)
ksud soft-reboot     # 安全，保留系统应用更新
```

**绝对不要真机 reboot** —— 会把 /data/app 里的系统应用更新全清掉，回退到基线版本。

---

### 8. Gitee 更新文件用 PUT，新建才用 POST

Gitee Contents API：POST 已存在文件会报「文件名已存在」，**更新必须 PUT 且带 sha**（sha 从 GET 拿）。
另外 Gitee 的 `access_token` 必须放 **query 参数**，放 body 里 POST 报 `40001 登录失效`。
Gitee raw 访问会 302，客户端要 `instanceFollowRedirects=true`；CDN 有缓存，破缓存加 `?t=<时间戳>`。

---

### 9. 逆向新功能的通用套路（Telegram 解除转发限制案例）

需求：解除 Telegram 频道「禁止拷贝/转发」。

套路：
1. **反编译** APK 到 `reports/`（用 jadx）
2. **grep 关键字**找标志位：`grep -rn "noforwards" reports/xxx/sources/org/` → 找到 `TLRPC.Message.noforwards` 是 FLAG_27
3. **找 UI 检查点**：`grep -rn "\.noforwards" org/telegram/ui/` → 看到 MessageObject.w()、PhotoViewer 都读它
4. **优先改源头**：hook `TLRPC$TL_message.readParams` after → 清 `noforwards=false`，比逐个 hook UI 方法稳
5. **协议类不混淆**：Telegram 的 `org.telegram.tgnet.TLRPC` R8 不碰，跨版本稳定
6. **⚠️ 字段可能在父类**：`noforwards` 声明在 `TLRPC$Message`，`TL_message` 子类 `getDeclaredField` 找不到 → **沿继承链找字段**
7. 实机验证：进受限频道长按消息 → 出现多选+转发按钮 = 生效

**通用结论**：逆向新功能时，先找「标志位在哪解析」，hook 解析入口清标志，比 hook 所有 UI 检查点省事得多。

---

### 10. 拦截"服务端下发内容"的最优层：协议解析层

移除 Telegram 频道广告（Premium 才隐藏的赞助消息）时：

- 广告走 `TL_messages_getSponsoredMessages` 请求 → `deserializeResponse()` 解析
- **最优拦截点**：hook `deserializeResponse()` 直接返回空响应类 `TL_messages_sponsoredMessagesEmpty`
  - 比逐个 hook UI 展示点稳得多
  - 比拦截网络请求干净（请求照发，只是解析成空）
- 兜底：hook `TL_messages_sponsoredMessages.readParams()` after 清空 messages 列表

**通用结论**：要移除 App 里"服务端下发的内容"（广告、推荐、运营位），
优先找协议层的 `deserializeResponse` / `readParams`，在那里返回空/清空，
比在 UI 层 hide View 更彻底（不会有残留缓存、占位空白）。

**注意区分**：官方赞助消息（Premium 可关）≠ 频道主自己发的推广文字（普通消息）。
后者没有官方"广告"属性，协议层拦截不到，需要按内容特征过滤。

---

### 11. ⚠️ 改"数据标志"的 Hook 关不掉——必须配一层 UI 判定 Hook

现象：Telegram 解除转发限制开关关掉后，仍然能复制转发；广告关掉后也没回来。

**根因**：`readParams` after 清 `noforwards=false` 这类"改数据"方案，
消息一旦落库到 `cache4.db`，之后从 db 加载**不走 readParams**，
所以开关关了也读不到恢复逻辑——污染是持久的，Hook 撤不回来。

**正解**：数据层清标志 + **UI 判定层 Hook** 双管齐下：
- hook `MessageObject.w()`（13.4.2=jz6.w，无参 boolean，构造器第二参数是 TLRPC$Message 做特征校验）
- 开关开 → 强制 true；开关关 → `chain.proceed()` 走原逻辑
- 这样开关即时生效，且不污染落库数据

**通用结论**：凡是"清标志/改数据"的 Hook，都要问一句
**"关掉开关后，已缓存的数据怎么恢复？"**
答不上来就必须加一层 UI/判定层 Hook 兜底，否则功能关不掉。

---

### 12. COUI-Kit 接入（ColorOS 17 UI 全面替换）的硬约束

把整个 UI 换成 `io.github.itoseo:coui:17.0.0`（含 `coui-icons`）时踩到的点：

- **Kotlin 元数据版本**：COUI 17.0.0 以 Kotlin 2.4.20 编译（metadata 2.4.0），
  项目编译器必须 >= 2.4，否则报 `Incompatible classes were found in dependencies` +
  大量 `Unresolved reference 'any'/'trim'/'apply'`（其实都是 stdlib 读不了）。
  需把 `org.jetbrains.kotlin.plugin.compose` 升到 2.4.20。
- **compileSdk 37.1**：AAR metadata 要求 >= 37.1。用 `compileSdk = 37` + `compileSdkMinor = 1`，
  AGP 会自动下载 android-37.1 平台。minSdk 必须 >= 31。
- **ComposeView.setContent**：`androidx.compose.ui.platform.setContent` 有 internal 重载，
  Activity 里要用 `androidx.activity.compose.setContent`（需 `activity-compose` 依赖）；
  ComposeView 上直接调成员函数即可，别 import 那个 extension。
- **COUI Text/Group/Item 参数**：`Text` 第一个位置参数是 `modifier`，必须具名
  `text = ..., kind = ...`；`Group.title/footer` 是 `String?`，`TopAppBar.title` 才是 composable slot。
- **弹窗常驻**：`Dialog`/`SingleChoiceDialog` 传 `visible`，禁止外包 `if (visible)`。
  常驻意味着 `visible=false` 时参数也会被校验——`SingleChoiceDialog.title` 不可为空，
  写 `target?.title ?: ""` 会直接 `IllegalArgumentException: 单选弹窗标题不能为空` 崩掉。
- **NavigationBar 是浮动胶囊**（API 34+）：不占 `Scaffold` 的 `contentPadding`，
  正文末尾必须自己加约 88.dp 留白，否则最后几行被胶囊遮住。
- **COUI Dialog 从非 Compose 上下文调用**：把 `ComposeView` 挂到 `android.R.id.content`，
  `setContent { CouiTheme { Dialog(...) } }`，关闭后用 post 轮询移除承载视图。
- **底栏选中高亮**：`NavigationBar` 默认 `selectedColor` 与 `unselectedColor` 只是
  黑色 alpha 230/255 vs 184/255，几乎看不出区别。要显式传
  `selectedColor = CouiPageDefaults.themeColors().accent`、灰色 `unselectedColor`，
  并给 `CouiNavigationItem` 配 `Outlined`/`Filled` 两个不同图标。
- **CouiIcons 的 getter 是 @Composable**（`couiIconResource` 内部 `remember`）：
  不能在普通函数里返回 `ImageVector`（会报 "Functions which invoke @Composable..."），
  映射函数要标 `@Composable`；在 `forEach` 循环里最好在循环外一次性取值再传值，
  并用 `key(id)` 稳定组合位置。
- **`CouiDialogAction` 用尾随 lambda 会错**：尾随 lambda 落到最后一个 `colors` 参数，
  必须具名 `text = ..., onClick = { ... }`。
- **`SingleChoiceDialog` 常驻时 items 也不能为空**：`visible=false` 仍会校验
  "至少一个选项且 value 唯一"，关闭状态要传一个 dummy 选项，否则一点选择就崩。
- **主题风格真正生效**：`CouiTheme(darkTheme = ..., colorScheme = CouiPresets.Light/Dark.copy(accent = ...))`，
  偏好一变 tick 重组即可立即换色，不用 `recreate()`（还能保住当前导航位置）。
- **真实应用图标**：`Drawable` → `toBitmap()` → `asImageBitmap()` → Compose `Image`；
  Compose 1.13 没有公开的 `DrawablePainter`。
- **深色状态栏文字看不见**：COUI 主题与 AppCompat 主题是两套，必须显式同步系统栏：
  `WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !dark`，
  并把 `window.statusBarColor` 设成 COUI 页面背景色。
- **顶栏返回按钮按用户偏好用 `TopAppBarButton`**（浮动圆形材质，ColorOS 原生样式）。
  曾换成无底 `IconButton`，用户明确要求改回圆形样式，别再反复改。
- **设置项改了但预览/全局颜色不变**：UI 设置页必须同时推进 ArtkRoot 的 tick，
  否则 CouiTheme 的 colorScheme 不会随偏好重组；只改页面自己的 state 没用。
- **COUI `Button` 尾随 lambda 同样会落到 `colors` 参数**（与 CouiDialogAction 一样），
  必须具名 `onClick = { ... }`。
- **页面切换动画中间态会两页叠加半透明**，截图验证时等动画结束再截，别误判为渲染 bug。
- **同步网络请求绝不能在主线程调用（NetworkOnMainThreadException 静默失败）**：
  Compose `LaunchedEffect { }` 默认在主线程，`remember { 同步网络函数() }` 也在主线程。
  适配数据页曾因 compat 网络请求跑主线程一直失败、永远读旧缓存（更新时间停在 12-07），
  表象是「更新时间不准」。修：初次组合只读本地缓存（零网络），刷新用
  `withContext(Dispatchers.IO) { ... }`。**遇到"数据不更新/读旧缓存"先查是否主线程网络被静默吞掉。**
- **COUI `Menu` 的 `couiMenuAnchor` 定位是左对齐触点，做不出右对齐下拉菜单**：
  LuckyTool 的做法是自定义 `PopupPositionProvider`（`CouiOverflowMenuPosition`，
  右边缘对齐锚点右边缘，空间不足时翻到上方）+ 自绘菜单内容（Popup + Column 圆角卡片 + 勾选图标）。
  照抄此方案，见 `CouiCommon.RightAlignedMenuPosition` + `ModeSelectRow`。
  **菜单外观必须照抄 LuckyTool 的 COUI 材质**（反编译 `SheetToolbarKt$$ExternalSyntheticLambda8`）：
  `CouiPageDefaults.shape` 圆角 + `Modifier.shadow(8.dp, menuShape)` + `clip(menuShape)` +
  `background(CouiTheme.colorScheme.menuSurface)` + 8dp padding，否则自绘菜单很丑。
  菜单内容必须给固定宽度（如 `Modifier.width(240.dp)`），不能用 `weight(1f)`，
  否则在 Popup 里会撑满整个屏幕宽度。
  本 Compose 版本 `PopupPositionProvider.calculatePosition` 签名是
  `(anchorBounds, windowSize, layoutDirection, popupContentSize)`，`Popup` 参数名 `popupPositionProvider`；
  COUI `Text` 必须传 `kind`、没有 `fontSize` 参数。
- **COUI `Switch` 传 `onCheckedChange = null` 表示「整行拥有点击与语义」**，
  此时必须给外层 `Item` 传 `onClick`，否则开关和整行都点不动；
  `onDragCheckedChange` 可单独传给同一个业务 owner 处理拖动，不会与整行点击双触发。

---

## 📌 判断规则

| 现象 | 先看哪里 |
|---|---|
| 功能失效但 Hook 日志说"已注册" | 看有没有"未命中"/"失败"日志；方法名可能变了 |
| 静态检测说可用但功能不生效 | **静态锚点命中 ≠ Hook 生效**（字符串在，方法可能改名了） |
| 整个界面黑屏 | 是不是 hook 了父类 View 方法没判断实例 |
| 功能全灰 | 是不是动了 prefs / root 授权状态 |
| 版本回退到基线 | 是不是执行了真机 reboot |

---

## 更多

完整踩坑记录（含时间线、诊断过程）在 `../.workbuddy/memory/2026-12-06.md`。
**但别在那堆记录里找通用结论——上面的列表已经筛过了。**
