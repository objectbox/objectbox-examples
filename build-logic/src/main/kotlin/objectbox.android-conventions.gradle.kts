import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension

// Sets the Android SDK versions shared by all Android example projects.
// Has to be applied in addition to the Android application or library plugin.

val sharedCompileSdk = 37 // Android 17 (CINNAMON_BUN)
val sharedTargetSdk = 33 // Android 13 (TIRAMISU)

pluginManager.withPlugin("com.android.application") {
    extensions.configure<ApplicationExtension> {
        compileSdk = sharedCompileSdk
        defaultConfig.targetSdk = sharedTargetSdk
    }
}

// Libraries have no target SDK, it is defined by the application using them.
pluginManager.withPlugin("com.android.library") {
    extensions.configure<LibraryExtension> {
        compileSdk = sharedCompileSdk
    }
}
