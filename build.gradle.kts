plugins {
    alias(libs.plugins.android.application)
}

// 兼容 Android Studio 同步：IDE 会在每个模块请求此任务以解析 Kotlin DSL 脚本模型。
// 纯 Java 模块（未应用 Kotlin 插件）在该任务缺失时会报 "Multiple build operations failed"。
tasks.register("prepareKotlinBuildScriptModel")

android {
    namespace = "com.example.helloworld"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.helloworld"
        minSdk = 34
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}