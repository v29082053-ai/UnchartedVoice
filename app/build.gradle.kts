plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ru.bedrockvoice.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.bedrockvoice.app"
        minSdk = 26
        targetSdk = 28
        versionCode = 1
        versionName = "0.1.0"
    }
}
