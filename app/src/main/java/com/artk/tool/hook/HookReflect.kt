package com.artk.tool.hook

import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/** Hook 侧共用的轻量反射工具：只读宿主私有成员，不做任何缓存。 */
object HookReflect {

    /** 沿类继承链按名字找字段（含private/final），找到就设置可访问。 */
    fun findField(clazz: Class<*>, name: String): Field? {
        var current: Class<*>? = clazz
        while (current != null && current != Any::class.java) {
            val field = current.declaredFields.firstOrNull { it.name == name }
            if (field != null) {
                field.isAccessible = true
                return field
            }
            current = current.superclass
        }
        return null
    }

    /** 在当前类声明的方法里按名字 + 精确参数列表查找。 */
    fun findMethod(clazz: Class<*>, name: String, vararg parameterTypes: Class<*>): Method? =
        clazz.declaredMethods.firstOrNull {
            it.name == name && it.parameterTypes.contentEquals(parameterTypes)
        }?.apply { isAccessible = true }

    /** 静态单参 Context 方法（OplusScreenOffTorchHelper.getInstance 用）。 */
    fun findStaticContextMethod(clazz: Class<*>, name: String, contextClass: Class<*>): Method? =
        clazz.declaredMethods.firstOrNull {
            it.name == name &&
                Modifier.isStatic(it.modifiers) &&
                it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == contextClass
        }?.apply { isAccessible = true }
}
