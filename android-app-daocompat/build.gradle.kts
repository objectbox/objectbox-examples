plugins {
    alias(libs.plugins.android.application)
    id("objectbox.android-conventions")
    alias(libs.plugins.objectbox)
}

android {
    namespace = "io.objectbox.example.daocompat"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "io.objectbox.example.daocompat"
        minSdk = 21
        versionCode = 1
        versionName = "1.0"

        javaCompileOptions {
            annotationProcessorOptions {
                arguments += mapOf("objectbox.daoCompat" to "true")
            }
        }
    }

    compileOptions {
        // While ObjectBox only requires Java 8, this is deprecated and
        // new Android projects should use 11.
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.objectbox.daocompat)
}
