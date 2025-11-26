plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.kapt)
//    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.metered.kotlinpractice"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.metered.kotlinpractice"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    flavorDimensions += "default"

    productFlavors {
        create("development_Naveen") {
            dimension = "default"
            applicationId = "com.juuride.customerdev"
            resValue("string", "app_name", "JUURide_customer_Dev")
            buildConfigField("String", "ENDPOINT_BASE_URL", "\"https://dev.juuride.com/\"")
            buildConfigField("String", "TRACKING_URL", "\"https://dev.tracking.juuride.com/ride/tracker/\"")
        }

        create("production_Priya") {
            dimension = "default"
            applicationId = "com.juuride.customer"
            resValue("string", "app_name", "JUURide_customer")
            buildConfigField("String", "ENDPOINT_BASE_URL", "\"https://app.prod.juuride.com\"")
            buildConfigField("String", "TRACKING_URL", "\"https://tracking.juuride.com/ride/tracker/\"")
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

    buildFeatures {
        compose = true
        buildConfig = true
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

    implementation(libs.androidx.navigation.fragment.ktx)
    implementation("androidx.navigation:navigation-ui-ktx:2.9.5")
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.runtime)
    implementation(libs.play.services.location)
    implementation(libs.ads.mobile.sdk)
    val retrofit_version = "2.9.0"
    val lifecycle_version = "2.6.2"

    // Android + Compose
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Accompanist Pager
    implementation("com.google.accompanist:accompanist-pager:0.35.1-alpha")
    implementation("com.google.accompanist:accompanist-pager-indicators:0.35.1-alpha")
    implementation(libs.androidx.navigation.compose.v100alpha10)
    // Coil (images & GIF)
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Retrofit + Gson + OkHttp
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:$retrofit_version")
    implementation("com.squareup.retrofit2:converter-gson:$retrofit_version")
    implementation("com.squareup.retrofit2:adapter-rxjava2:$retrofit_version")

    // RxJava
    implementation("io.reactivex.rxjava2:rxjava:2.2.21")
    implementation("io.reactivex.rxjava2:rxandroid:2.1.1")

    // Lifecycle ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")

    // Paging
    implementation("androidx.paging:paging-runtime:3.2.1")
    implementation("androidx.paging:paging-compose:3.2.1")

//    implementation("com.google.dagger:dagger:2.51")
    kapt("com.google.dagger:dagger-compiler:2.51")

    implementation("com.google.dagger:dagger-android:2.51")
    implementation("com.google.dagger:dagger-android-support:2.51")
    kapt("com.google.dagger:dagger-android-processor:2.51")

    //location service
    implementation("com.google.android.gms:play-services-location:21.3.0")
    implementation("androidx.compose.runtime:runtime-livedata:1.9.4")

    //Navigation x
    implementation("androidx.navigation:navigation-common:2.9.6")


    /* // ✅ Hilt (Dagger already included internally)
     implementation("com.google.dagger:hilt-android:2.52")
     kapt("com.google.dagger:hilt-compiler:2.52")
     implementation("androidx.hilt:hilt-navigation-compose:1.2.0")*/
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
