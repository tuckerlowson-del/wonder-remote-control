plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "studio.wonder.remote"
    compileSdk = 35
    defaultConfig {
        applicationId = "studio.wonder.remote"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
    flavorDimensions += "role"
    productFlavors {
        create("controller") {
            dimension = "role"
            applicationIdSuffix = ".controller"
            resValue("string", "app_name", "Wonder Controller")
            buildConfigField("String", "APP_ROLE", "\"controller\"")
        }
        create("companion") {
            dimension = "role"
            applicationIdSuffix = ".companion"
            resValue("string", "app_name", "Wonder Companion")
            buildConfigField("String", "APP_ROLE", "\"companion\"")
        }
    }
    buildFeatures { compose = true; buildConfig = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
