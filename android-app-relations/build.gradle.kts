plugins {
    alias(libs.plugins.android.application)
    id("objectbox.android-conventions")
    alias(libs.plugins.objectbox)
}

android {
    namespace = "io.objectbox.example.relation"

    compileOptions {
        // While ObjectBox only requires Java 8, this is deprecated and
        // new Android projects should use 11.
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "io.objectbox.example.relation"
        minSdk = 21
        versionCode = 1
        versionName = "1.0"
    }
}
