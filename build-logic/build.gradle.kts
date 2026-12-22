plugins {
    `kotlin-dsl`
}

dependencies {
    // Only compile against the Android plugin: at runtime the Android plugin applied by a
    // project is used.
    compileOnly(libs.buildLogic.android)
}
