plugins {
    id("com.android.application") version "9.5.3" apply false
    // COUI-Kit 17.0.0 以 Kotlin 2.4.20 编译（metadata 2.4.0），编译器须 >= 2.4
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.20" apply false
}
