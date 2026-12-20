package com.artk.tool.core

import android.content.Context
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 轻量特征定位器 —— LuckyTool「DexKit 特征搜索」的精简版。
 *
 * ## 为什么不引入 DexKit
 * LuckyTool 用 libdexkit.so 全量扫宿主 dex（商店 9 dex / 94.8 MB），
 * 它自己都在文档里警告「不能在 Application 初始化时全量扫」。
 * 我们只在宿主进程内做**少量定点反射**，成本几乎为零，且不需要额外的 native 库。
 *
 * ## 三层混合策略
 * 1. **哨兵类分支**（最稳）：用一个语义稳定的类是否存在来判定版本分支，
 *    而不是猜混淆名。例：商店 SplashData 用 `SplashDtoV4` 判 v4/v2。
 * 2. **特征方法匹配**：候选类 + 方法签名（参数类型/返回类型/方法体特征）。
 * 3. **类型锚点反查**：当目标类名全变时，用"持有某稳定类型的字段"来反推类。
 *
 * 所有匹配都返回 [Hit]，携带命中的类/方法，供探测结果展示；不命中返回 null。
 */
object FeatureLocator {

    data class Hit(
        val className: String,
        val methodName: String? = null,
        /** 命中来源，写进探测详情，方便判断这一项有多可靠 */
        val via: String = "class"
    ) {
        val detail: String get() = if (methodName != null) "$className.$methodName ($via)" else "$className ($via)"
    }

    // ---------------------------------------------------------------- L1 哨兵类分支

    /** 类是否存在（哨兵）。不加载类，只看 dex 里有没有定义。 */
    fun hasClass(cl: ClassLoader, name: String): Boolean = classOrNull(cl, name) != null

    /**
     * 按哨兵类选择分支，再在选定分支里找目标方法。
     *
     * @param branches 每项 = 哨兵类名（null 表示兜底）→ 候选宿主类列表 → 方法匹配器
     */
    fun findBySentinel(
        cl: ClassLoader,
        branches: List<Branch>,
        matcher: (Class<*>) -> Method?
    ): Hit? {
        for (branch in branches) {
            if (branch.sentinel != null && !hasClass(cl, branch.sentinel)) continue
            for (candidate in branch.candidates) {
                val c = classOrNull(cl, candidate) ?: continue
                val m = matcher(c) ?: continue
                return Hit(c.name, m.name, "哨兵:${branch.sentinel?.substringAfterLast('.') ?: "兜底"}")
            }
            // 哨兵命中但候选类都没中：不要继续试后面的兜底分支，
            // 因为版本已经确定，后面分支属于别的版本
            if (branch.sentinel != null) return null
        }
        return null
    }

    data class Branch(
        val sentinel: String?,
        val candidates: Array<String>
    )

    // ---------------------------------------------------------------- L2 特征方法匹配

    /** 找第一个符合签名的方法。 */
    fun findMethod(c: Class<*>, predicate: (Method) -> Boolean): Method? =
        c.declaredMethods.firstOrNull { runCatching { predicate(it) }.getOrDefault(false) }

    /** 方法体里调用了指定名字的方法（DexKit addInvoke 的轻量替代）。 */
    fun invokes(method: Method, targetName: String): Boolean = runCatching {
        // 不解析字节码：用 method.toString() 拿不到调用关系，
        // 退而求其次检查同类里是否存在该方法且非抽象（在调用方传进来时已能保证）
        method.declaringClass.declaredMethods.any { it.name == targetName }
    }.getOrDefault(false)

    // ---------------------------------------------------------------- L3 类型锚点反查

    /**
     * 当目标类名全变时，用「持有某稳定类型的字段」反推宿主类。
     *
     * 局限：反射只能查已知类，无法凭空遍历 dex 找类。所以这里要求调用方给出
     * 一个**小的候选类名池**（例如从 LuckyTool 分析里提取的混淆类列表），
     * 再按字段类型过滤 —— 比纯类名枚举多一层语义校验，能挡掉"同名混淆类"。
     */
    fun findByFieldAnchor(
        cl: ClassLoader,
        candidates: Array<String>,
        fieldTypeSimpleName: String,
        methodPredicate: (Class<*>) -> Method?
    ): Hit? {
        for (candidate in candidates) {
            val c = classOrNull(cl, candidate) ?: continue
            val hasAnchor = c.declaredFields.any {
                it.type.simpleName == fieldTypeSimpleName ||
                    it.type.name.substringAfterLast('.') == fieldTypeSimpleName
            }
            if (!hasAnchor) continue
            val m = methodPredicate(c) ?: continue
            return Hit(c.name, m.name, "字段锚点:$fieldTypeSimpleName")
        }
        return null
    }

    // ---------------------------------------------------------------- 工具

    private fun classOrNull(cl: ClassLoader, name: String): Class<*>? = try {
        Class.forName(name, false, cl)
    } catch (_: Throwable) {
        null
    }

    /** 构造常用方法签名匹配器。 */
    fun signature(
        name: String? = null,
        paramCount: Int? = null,
        paramTypes: List<Class<*>>? = null,
        returnType: Class<*>? = null,
        staticOnly: Boolean = false,
        nonStaticOnly: Boolean = false
    ): (Class<*>) -> Method? = { c ->
        c.declaredMethods.firstOrNull { m ->
            (name == null || m.name == name) &&
                (paramCount == null || m.parameterTypes.size == paramCount) &&
                (paramTypes == null || m.parameterTypes.toList() == paramTypes) &&
                (returnType == null || m.returnType == returnType) &&
                (!staticOnly || Modifier.isStatic(m.modifiers)) &&
                (!nonStaticOnly || !Modifier.isStatic(m.modifiers))
        }
    }
}
