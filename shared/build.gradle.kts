plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.library)
}

kotlin {
    androidTarget()
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain {
            dependencies {
                // Dépendances communes (coroutines, Ktor, etc.) : prochaines étapes.
            }
        }
    }
}

android {
    namespace = "com.fo.uesiliad.shared"
    compileSdk { version = release(36) { minorApiLevel = 1 } }
    defaultConfig {
        minSdk = 24
    }
}
