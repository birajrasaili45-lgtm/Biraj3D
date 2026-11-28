plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.biraj.engine"

    compileSdk = 36

    defaultConfig {
        applicationId = "com.biraj.engine"

        minSdk = 23
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"
    }
}