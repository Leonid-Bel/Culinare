plugins {
    id("com.android.application")
    id("com.google.devtools.ksp")
    alias(libs.plugins.builtin.kotlin)
}

android {
    namespace = "com.example.project"
    compileSdk = 34


    defaultConfig {
        applicationId = "com.example.project"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    sourceSets {
        named("main") {
            kotlin.directories.addAll(
                listOf(
                    "build/generated/ksp/main/kotlin",
                    "build/generated/ksp/main/java"
                )
            )
        }
        named("debug") {
            kotlin.directories.addAll(
                listOf(
                    "build/generated/ksp/debug/kotlin",
                    "build/generated/ksp/debug/java"
                )
            )
        }
        named("release") {
            kotlin.directories.addAll(
                listOf(
                    "build/generated/ksp/release/kotlin",
                    "build/generated/ksp/release/java"
                )
            )
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    val roomVersion = "2.8.4"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

}