plugins {

    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)

 //   alias(libs.plugins.devtools.ksp.android)
    alias(libs.plugins.dagger.hilt.android)
    id ("kotlin-parcelize")
    id("kotlin-kapt")
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")

}

android {
    namespace = "com.ai.learning.quiz.game.english.learning"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.ai.learning.quiz.game.english.learning"
        minSdk = 24
        targetSdk = 34
        versionCode = 4
        versionName = "1.0.4"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        debug {
            //app id
            resValue ("string", "admob_app_id", "ca-app-pub-3940256099942544~3347511713")

            //App Open Splash
            resValue("string", "app_open_splash_id", "ca-app-pub-3940256099942544/9257395921")

            //Interstitial
            resValue ("string", "interstitial_ad_id", "ca-app-pub-3940256099942544/1033173712")

            //Banner
            resValue ("string", "banner_ad_id", "ca-app-pub-3940256099942544/9214589741")


        }
        release {

            //app id
            resValue ("string", "admob_app_id", "ca-app-pub-5830742138865009~7433898774")

            //App Open Splash
            resValue("string", "app_open_splash_id", "ca-app-pub-5830742138865009/5638172192")

            //Interstitial
            resValue ("string", "interstitial_ad_id", "ca-app-pub-5830742138865009/8024925710")

            //Banner
            resValue ("string", "banner_ad_id", "ca-app-pub-5830742138865009/9357091208")

            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures{
        viewBinding = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // SSP,SDP
    implementation (libs.ssp.android)
    implementation (libs.sdp.android)

    // Glide
    implementation(libs.glide)
    kapt (libs.compiler)

    // Hilt
    implementation(libs.dagger.hilt.android)
    implementation(libs.dagger.hilt.android)
    kapt(libs.dagger.hilt.android.compiler)

    // Retrofit
    implementation (libs.retrofit)
    implementation (libs.converter.gson)
    implementation (libs.logging.interceptor)
    implementation (libs.gson)
    implementation (libs.converter.scalars)

    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt (libs.androidx.room.compiler)

    // Preferences DataStore
    implementation (libs.androidx.datastore.preferences)

    //ViewModels Delegation
    implementation (libs.androidx.activity.ktx)

    //Lotti
    implementation (libs.android.lottie)

    //admobAds
    implementation (libs.play.services.ads)

    // Import the Firebase BoM

    implementation(platform("com.google.firebase:firebase-bom:33.4.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation ("com.google.firebase:firebase-analytics-ktx")
    implementation("com.google.firebase:firebase-messaging-ktx:24.0.2")
    implementation("com.google.firebase:firebase-crashlytics-ktx")
    implementation("com.google.firebase:firebase-config-ktx")

    //Google Billing
    implementation("com.android.billingclient:billing:7.1.1")


}