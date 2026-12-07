import java.util.Properties

plugins {
    id("com.android.application")
}

// Firma fija: todas las versiones se firman con la misma clave para poder
// instalar cada APK nuevo encima del anterior sin desinstalar.
val signingProps = Properties().apply {
    val f = file("signing.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}

android {
    namespace = "es.horasextras.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "es.horasextras.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 17
        versionName = "4.2"
    }

    signingConfigs {
        create("fija") {
            storeFile = file(signingProps.getProperty("storeFile", "horasextras-release.jks"))
            storePassword = signingProps.getProperty("storePassword")
            keyAlias = signingProps.getProperty("keyAlias")
            keyPassword = signingProps.getProperty("keyPassword")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("fija")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
