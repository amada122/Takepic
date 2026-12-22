plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.amad.rainshotx"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.amad.rainshotx"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("androidx.activity:activity-ktx:1.9.3")
}
