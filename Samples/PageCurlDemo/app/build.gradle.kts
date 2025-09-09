plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" // 跟你使用的 Kotlin 版本对应
}

android {
    namespace = "com.pgzxc.pagecurldemo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.pgzxc.pagecurldemo"
        minSdk = 25
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        compose = true
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.runtime)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //pagecurl
    implementation(libs.pagecurl)

    // Compose BOM 管理版本
    implementation(platform("androidx.compose:compose-bom:2025.08.01"))

    // Compose UI 基础
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Material 设计组件（推荐 Material3）
    implementation("androidx.compose.material3:material3")

    // 可选 Material2 (如果项目还用旧版)
    // implementation("androidx.compose.material:material")

    // 运行时支持
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.runtime:runtime-livedata")

    // Activity/生命周期支持
    implementation("androidx.activity:activity-compose")
    implementation("androidx.lifecycle:lifecycle-runtime-compose")

    // 调试工具
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    // 测试
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

    //图片-Coil
    implementation("io.coil-kt:coil-compose:2.6.0")

}