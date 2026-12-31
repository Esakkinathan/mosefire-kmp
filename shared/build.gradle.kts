plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

group = "com.mosefire.platform"
version = "0.1.0"

kotlin {
    // A KMP module needs at least one target to compile commonMain.
    // JVM is the lightest one; add android/iOS/js targets here later.
    jvm()

    sourceSets {
        commonMain.dependencies {
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
