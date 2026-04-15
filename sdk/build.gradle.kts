plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.sorv2k.utilsdk"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            // Libraries must NOT self-minify — the consuming app's ProGuard pass handles that.
            // consumer-rules.pro (bundled in the AAR) will be applied automatically.
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        // No BuildConfig needed for a utility library
        buildConfig = false
    }

    publishing {
        // Expose the release variant for JitPack — generates a proper Maven POM with sources
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    // Only external dep: ContextCompat for PermissionUtils (API 24+ safe, universally available)
    implementation("androidx.core:core-ktx:1.12.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
}
