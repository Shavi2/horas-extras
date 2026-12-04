plugins {
    id("com.android.application")
}

android {
    namespace = "es.horasextras.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "es.horasextras.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 11
        versionName = "2.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Para publicar en Google Play, configura aquí tu propia firma (signingConfig).
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
