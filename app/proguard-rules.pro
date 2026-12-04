# Xposed API 由 LSPosed 在运行时提供，保持不混淆即可
-keep class de.robv.android.xposed.** { *; }
-keep class com.artk.tool.entry.** { *; }

# 供反射调用的入口类
-keepattributes *Annotation*
