import com.android.build.gradle.internal.cxx.configure.gradleLocalProperties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ktfmt)
}

val apiKey: String = gradleLocalProperties(
    project.rootDir,
    providers
).getProperty("cloud.eppo.apiKey")

val testRunnerHost: String = System.getenv("TEST_RUNNER_HOST") ?: "http://10.0.2.2"
val testRunnerPort: String = System.getenv("TEST_RUNNER_PORT")  ?: "3000"

val eppoBaseUrl: String = System.getenv("EPPO_BASE_URL") ?: "http://10.0.2.2:5000/api"


android {
    buildFeatures.buildConfig = true

    namespace = "cloud.eppo.android.sdkrelay"
    compileSdk = 34

    defaultConfig {
        applicationId = "cloud.eppo.android.sdkrelay"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        buildConfigField( "String", "API_KEY", "\"" + apiKey + "\"")
        buildConfigField( "String", "TEST_RUNNER_HOST", "\"" +testRunnerHost+ "\"")
        buildConfigField( "String", "TEST_RUNNER_PORT", "\"" +testRunnerPort+ "\"")
        buildConfigField( "String", "EPPO_BASE_URL", "\"" +eppoBaseUrl+ "\"")
    }

    buildTypes {
        debug {
            enableUnitTestCoverage = true
            enableAndroidTestCoverage = true
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

val sdkVersion = System.getenv("SDK_VERSION")  ?: ""
val sdkRef = System.getenv("SDK_REF")  ?: ""

dependencies {
    implementation(libs.socketio) {
        // Android provides org.json.
        exclude(group = "org.json", module = "json")
    }
    implementation(libs.jackson.databind)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.runtime.livedata)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    if (sdkVersion != "") {
        implementation("cloud.eppo:android-sdk:${sdkVersion}")
    } else if (sdkRef  != "") {
        implementation(project(":android-sdk")) // Requires the repo be cloned prior to building
    } else {
        // Default implementation
        implementation(libs.eppo.android.sdk)
    }

    constraints {
        // socket.io-client 2.1.2 asks for OkHttp 3.12.12, and the Eppo SDK raises it only at run time.
        // Remove this when socket.io-client asks for 4.9.2 or later.
        implementation(libs.okhttp) { because("GHSA-3cqm-mf7h-prrj and Okio GHSA-w33c-445m-f8w7") }
        // The Compose 1.6 UI test library brings Guava 28.1. Remove this when it no longer does.
        androidTestImplementation(libs.guava.android) {
            because("GHSA-5mg8-w23w-74h3, GHSA-7g45-4rm6-3mm3 and GHSA-xxph-c9ww-hj94, fixed in 33.7.2")
        }

        // Android lint and ktfmt have their own classpaths, which the root build file does not reach.
        // Remove a line when the tool asks for the fixed version or later by itself.
        "androidLintTool"(libs.guava) { because("GHSA-xxph-c9ww-hj94, fixed in 33.7.2") }
        "androidLintTool"(libs.commons.lang3) { because("GHSA-j288-q9x7-2f5v, fixed in 3.18.0") }
        "androidLintTool"(libs.httpclient) { because("GHSA-7r82-7xv7-xcpj, fixed in 4.5.13") }
        "androidLintTool"(libs.bouncycastle.bcpkix) { because("GHSA-wg6q-6289-32hp, fixed in 1.84") }
        "androidLintTool"(libs.bouncycastle.bcprov) {
            because("GHSA-9pwp-9qqc-pr26, GHSA-cggx-vw4r-j93f and GHSA-qp49-qgx5-5m26, fixed in 1.85")
        }
        "ktfmt"(libs.guava) { because("GHSA-xxph-c9ww-hj94, fixed in 33.7.2") }
    }
}
