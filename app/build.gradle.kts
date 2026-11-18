plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.petcare"
    compileSdk {
        version = release(37) {
            minorApiLevel = 0
        }
    }

    defaultConfig {
        applicationId = "com.example.petcare"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "0.7"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.2.1")
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
}
