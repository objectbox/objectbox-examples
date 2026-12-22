plugins {
    alias(libs.plugins.android.application)
    id("objectbox.android-conventions")
    alias(libs.plugins.objectbox)
}

android {
    namespace = "io.objectbox.example"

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
        applicationId = "io.objectbox.example"
        minSdk = 21
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    // For ObjectBox: optionally add Android database library with Admin (for debug builds only)
    // https://docs.objectbox.io/data-browser
    debugImplementation(libs.objectbox.android.admin)
    releaseImplementation(libs.objectbox.android)

    testImplementation(libs.junit)
}
