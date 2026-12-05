import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties().apply {
    if (keystorePropertiesFile.exists()) {
        keystorePropertiesFile.inputStream().use { load(it) }
    }
}

android {
    namespace = "com.chantingscheduler.app"
    compileSdk = 36

    defaultConfig {
        // Play Store identity (changed from com.chantingscheduler.app before
        // the first Play upload; code packages and namespace are unchanged).
        applicationId = "com.chantingbuddies.app"
        minSdk = 26
        targetSdk = 36
        versionCode = 12
        versionName = "1.5.1"
    }

    // Distribution flavors (v1.5+): the Play Store is the distribution
    // channel; the github flavor stays source-buildable for sideloaders.
    flavorDimensions += "distribution"
    productFlavors {
        create("play") {
            // Play forbids self-updating outside the store, and external
            // donation links sit in a policy grey area — both are compiled
            // out of the Play build.
            buildConfigField("boolean", "GITHUB_UPDATE_CHECK", "false")
            buildConfigField("boolean", "SHOW_TIP_LINK", "false")
        }
        create("github") {
            buildConfigField("boolean", "GITHUB_UPDATE_CHECK", "true")
            buildConfigField("boolean", "SHOW_TIP_LINK", "true")
        }
    }

    signingConfigs {
        create("release") {
            if (keystorePropertiesFile.exists()) {
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
            }
        }
        // Play App Signing upload key (see docs/PLAY_SIGNING.md). Google
        // re-signs the app for distribution; this key only authenticates
        // uploads to the Console. Unsigned when the properties are absent.
        create("upload") {
            if (keystoreProperties.getProperty("uploadStoreFile") != null) {
                storeFile = file(keystoreProperties.getProperty("uploadStoreFile"))
                storePassword = keystoreProperties.getProperty("uploadStorePassword")
                keyAlias = keystoreProperties.getProperty("uploadKeyAlias")
                keyPassword = keystoreProperties.getProperty("uploadKeyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Flavor-specific signing (release build only in practice: the configs
    // are only attached when their backing properties exist, and unsigned
    // CI builds simply get no config): the github flavor keeps the existing
    // sideload certificate, the play flavor uses the Play upload key.
    if (keystorePropertiesFile.exists()) {
        productFlavors.getByName("github").signingConfig = signingConfigs.getByName("release")
    }
    if (keystoreProperties.getProperty("uploadStoreFile") != null) {
        productFlavors.getByName("play").signingConfig = signingConfigs.getByName("upload")
    }

    // No ABI splits since v1.5: the play flavor ships an AAB (the Play
    // Store generates per-ABI APKs from it — splits are redundant), and
    // AGP refuses to build a bundle when APK splits are on. The github
    // flavor builds a single universal APK for source-builders.
    splits {
        abi {
            isEnable = false
        }
    }

    // Release APKs are additionally COPIED (not renamed) to
    // build/outputs/release-named/ with user-facing names. Only the github
    // flavor ships APKs (source builds; no longer attached to releases
    // since v1.5 — distribution is Google Play). The play flavor ships an
    // AAB (./gradlew bundlePlayRelease, see RELEASING.md).
    afterEvaluate {
        val appVersion = android.defaultConfig.versionName ?: "dev"
        val copyReleaseApks = tasks.register("copyReleaseApks", Copy::class) {
            from(layout.buildDirectory.dir("outputs/apk/github/release")) {
                // No ABI splits since v1.5, so the single output is
                // app-github-release.apk (signed) or
                // app-github-release-unsigned.apk (CI without a keystore).
                // Unsigned APKs can never be installed, so their copies
                // must carry an unmistakable name.
                include("app-github-release*.apk")
                rename { name ->
                    val unsigned = name.removeSuffix(".apk").endsWith("-unsigned")
                    "ChantingBuddy-v$appVersion-universal${if (unsigned) "-UNSIGNED" else ""}.apk"
                }
            }
            into(layout.buildDirectory.dir("outputs/release-named"))
            doFirst {
                // Drop stale named APKs (e.g. a different version built earlier)
                // so release uploads can never include a previous build.
                delete(layout.buildDirectory.dir("outputs/release-named"))
            }
        }
        tasks.matching { it.name == "packageGithubRelease" }
            .configureEach { finalizedBy(copyReleaseApks) }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }

    testOptions {
        // Robolectric Compose tests need merged resources.
        unitTests.isIncludeAndroidResources = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(project(":core:data"))
    implementation(project(":core:scheduling"))
    implementation(project(":core:player"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.glance.appwidget)
    implementation(libs.glance.material3)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    debugImplementation(libs.compose.ui.tooling)
}
