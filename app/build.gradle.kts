import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// Release signing is read from a properties file outside the repository, whose
// path comes from the Gradle property `sbbg.signing.properties` (set it in
// ~/.gradle/gradle.properties). The file holds storeFile, storePassword,
// keyAlias and keyPassword. Without it, release builds are simply left
// unsigned, so anyone can still clone and build.
val releaseSigning: Properties? = providers.gradleProperty("sbbg.signing.properties")
    .orNull
    ?.let { file(it) }
    ?.takeIf { it.isFile }
    ?.let { f -> Properties().apply { f.inputStream().use { load(it) } } }

android {
    namespace = "dev.module.statusbarbrightnessgesture"
    compileSdk = 35
    defaultConfig {
        applicationId = "dev.module.statusbarbrightnessgesture"
        minSdk = 33
        targetSdk = 35
        versionCode = 8
        versionName = "1.7.0-fork.1"
    }
    signingConfigs {
        if (releaseSigning != null) {
            create("release") {
                storeFile = file(releaseSigning.getProperty("storeFile"))
                storePassword = releaseSigning.getProperty("storePassword")
                keyAlias = releaseSigning.getProperty("keyAlias")
                keyPassword = releaseSigning.getProperty("keyPassword")
            }
        }
    }
    buildTypes {
        release {
            if (releaseSigning != null) {
                signingConfig = signingConfigs.getByName("release")
            }
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
dependencies {
    compileOnly(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
}