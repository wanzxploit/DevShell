plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.kalinative.app"
    buildFeatures { buildConfig = true }
    lint {
        // targetSdk 28 = sengaja (akses /sdcard penuh utk proot; naikkan perlu
        // rework storage besar) — jangan blokir build rilis karena itu
        checkReleaseBuilds = false
    }
    compileSdk = 34

    defaultConfig {
        // identitas terpisah dari KaliNative — bisa berdampingan di device
        applicationId = "id.devtools.mobile"
        // targetSdk 28 SENGAJA: di atas 29 SELinux W^X memblokir exec dari app data
        // (rootfs Kali). Termux F-Droid & UserLAnd memakai strategi yang sama.
        targetSdk = 28
        minSdk = 26
        versionCode = 110
        versionName = "1.0.0"
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    // wajib: .so (proot) must extract ke nativeLibraryDir supaya bisa dieksekusi
    packagingOptions {
        jniLibs { useLegacyPackaging = true }
    }
    // tar.xz sudah terkompresi maksimal — JANGAN di-deflate ulang; disimpan raw
    aaptOptions {
        noCompress += "xz"
        noCompress += "tar"
    }

    signingConfigs {
        create("rel") {
            // K-1 (audit): APK yang diedarkan tidak boleh build debug.
            // Release ini ditandatangani debug keystore agar signature SAMA
            // dgn APK yang sudah terpasang → update over-install tetap bisa.
            // code106: keystore bisa diarahkan lewat env (GitHub/CI);
            // bila file tidak ada, signing dilewati (unsigned APK).
            val ksFile = file(System.getenv("DEVSHELL_KEYSTORE")
                ?: (System.getProperty("user.home") + "/.android/debug.keystore"))
            if (ksFile.exists()) {
                storeFile = ksFile
                storePassword = System.getenv("DEVSHELL_STORE_PASSWORD") ?: "android"
                keyAlias = System.getenv("DEVSHELL_KEY_ALIAS") ?: "androiddebugkey"
                keyPassword = System.getenv("DEVSHELL_KEY_PASSWORD") ?: "android"
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = if (file(System.getenv("DEVSHELL_KEYSTORE")
                ?: (System.getProperty("user.home") + "/.android/debug.keystore")).exists())
                signingConfigs.getByName("rel") else null
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
}

dependencies {
    // tar + xz streaming extractor (100% Java)
    implementation("org.apache.commons:commons-compress:1.26.2")
    implementation("org.tukaani:xz:1.9")

    // NotificationCompat utk foreground service
    implementation("androidx.core:core-ktx:1.13.1")

    // drawer sesi ala Termux
    implementation("androidx.drawerlayout:drawerlayout:1.2.0")

    // v1.62: Shizuku (opsional) — shell ADB (uid 2000) + auto-grant izin.
    // Library resmi RikkaApps (Maven Central). TIDAK menambah izin manifest.
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")

    // terminal (vendor Termux, Apache-2.0) — module lokal
    implementation(project(":terminal-emulator"))
    implementation(project(":terminal-view"))
}
