plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.artk.tool"
    compileSdk = 37
    // COUI-Kit 17.0.0 的 AAR metadata 要求 compileSdk >= 37.1
    compileSdkMinor = 1
    buildToolsVersion = "37.0.0"

    defaultConfig {
        applicationId = "com.artk.tool"
        // COUI-Kit 要求 API 31+；本模块只面向 ColorOS 17，不再兼容更低系统
        minSdk = 31
        targetSdk = 37
        versionCode = 21
        versionName = "0.7.4"
    }

    buildFeatures {
        buildConfig = true
        compose = true
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/LICENSE*",
                "META-INF/NOTICE*",
                "META-INF/*.kotlin_module",
                "META-INF/DEPENDENCIES"
            )
        }
    }

    lint {
        abortOnError = false
    }
}

dependencies {
    // libxposed API 102：现代 Xposed API，编译期使用，不打包进 APK。
    // 使用现代 API 可避开 LSPosed 2.2+ 对 legacy nsp 的废弃警告。
    compileOnly("io.github.libxposed:api:102.0.0")
    // service 打进 APK：app 侧通过 XposedServiceHelper 拿到 Binder，
    // 用 RemotePreferences 读写开关（无需 world-readable 偏好文件）。
    implementation("io.github.libxposed:service:102.0.0")

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.google.android.material:material:1.12.0")

    // Compose：仅用于底部液态玻璃胶囊（AGP 9 内置 Kotlin 需显式 compose 编译器插件）
    implementation(platform("androidx.compose:compose-bom:2025.09.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")

    // COUI-Kit：ColorOS 17 凝光视效组件库（唯一 UI 组件来源）
    implementation("io.github.itoseo:coui:17.0.0")
    implementation("io.github.itoseo:coui-icons:17.0.0")
}
