// Vendor: Termux terminal-view v0.118.3 (Apache-2.0)
plugins {
    id("com.android.library")
}

android {
    namespace = "com.termux.view"
    compileSdk = 34
    defaultConfig { minSdk = 26 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.annotation:annotation:1.9.0")
    api(project(":terminal-emulator"))
}
