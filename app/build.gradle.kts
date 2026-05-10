plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.a77304.chessgame"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.a77304.chessgame"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("release") {
            storeFile = file("../chessgame.keystore")
            storePassword = "chess2026"
            keyAlias = "chessgame"
            keyPassword = "chess2026"
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.annotation:annotation:1.7.1")
    implementation("com.google.android.material:material:1.11.0")
}
