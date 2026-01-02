plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // 新增：Kotlin 注解处理工具 (用于 Room 数据库和 Glide 图片加载)
    id("kotlin-kapt")
    // 新增：序列化插件 (用于页面传参)
    id("kotlin-parcelize")
}

android {
    namespace = "com.appa.what_to_eat"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.appa.what_to_eat"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // 新增：Room 数据库配置导出 Schema (可选，防止编译警告)
        kapt {
            arguments {
                arg("room.schemaLocation", "$projectDir/schemas")
            }
        }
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

    // 🌟 核心设置：开启 ViewBinding
    // 替代 findViewById，是 MVVM 和现代 Android 开发的标配
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // --- 1. 原有基础依赖 (保持不变) ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // --- 2. 架构组件 (MVVM 核心) ---
    val lifecycleVersion = "2.7.0"
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")
    // LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycleVersion")
    // Activity KTX (用于 viewModels() 委托)
    implementation("androidx.activity:activity-ktx:1.8.2")
    // Fragment KTX
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    // --- 3. 导航组件 (Navigation) ---
    val navVersion = "2.7.7"
    implementation("androidx.navigation:navigation-fragment-ktx:$navVersion")
    implementation("androidx.navigation:navigation-ui-ktx:$navVersion")

    // --- 4. Room 数据库 (本地存储) ---
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion") // 支持协程
    kapt("androidx.room:room-compiler:$roomVersion")      // 注解处理器

    // --- 5. 网络请求 (Retrofit + Gson) ---
    val retrofitVersion = "2.9.0"
    implementation("com.squareup.retrofit2:retrofit:$retrofitVersion")
    implementation("com.squareup.retrofit2:converter-gson:$retrofitVersion")
    // 日志拦截器 (调试网络请求用)
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // --- 6. 图片加载 (Glide) ---
    val glideVersion = "4.16.0"
    implementation("com.github.bumptech.glide:glide:$glideVersion")
    kapt("com.github.bumptech.glide:compiler:$glideVersion")

    // --- 7. 协程 (Coroutines - 异步处理) ---
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
}