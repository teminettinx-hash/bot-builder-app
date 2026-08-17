plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.botbuilder.app"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.botbuilder.app"
        minSdk = 26
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    // View Binding intentionally NOT enabled: it routes layout processing
    // through the Data Binding compiler internally, which has a known AAPT2
    // resource-linking bug that fails to resolve library-defined custom
    // attributes (app:layout_behavior, app:tint, app:menu, etc.) — exactly
    // the errors this project was hitting. Nothing here uses generated
    // binding classes (findViewById is used throughout), so this costs
    // nothing to leave off.
    buildFeatures {
        viewBinding = false
    }
    packaging {
        resources {
            excludes += setOf(
                "META-INF/DEPENDENCIES",
                "META-INF/LICENSE",
                "META-INF/LICENSE.txt",
                "META-INF/NOTICE",
                "META-INF/NOTICE.txt",
                "META-INF/*.kotlin_module"
            )
        }
    }
}

// Pinned explicitly: without this, Gradle's default "highest version wins"
// conflict resolution was silently pulling in androidx.activity:activity(-ktx)
// version 1.8.0 from somewhere in the dependency graph, which requires
// compileSdk 34+ — overriding the 1.7.2 declared below and preventing
// compileSdk 33 from actually being exercised end-to-end.
configurations.all {
    resolutionStrategy {
        force("androidx.activity:activity:1.7.2")
        force("androidx.activity:activity-ktx:1.7.2")
        force("com.google.android.material:material:1.10.0")
        force("androidx.coordinatorlayout:coordinatorlayout:1.2.0")
        force("androidx.appcompat:appcompat:1.6.1")
        force("androidx.appcompat:appcompat-resources:1.6.1")
    }
}

dependencies {
    // UI-only for now — Room, Retrofit, Play Billing, Supabase, and the
    // encrypted-storage dependency are intentionally left out until the
    // core app zip (business logic) is added back in. Add them back then
    // (and re-add the KSP plugin — id("com.google.devtools.ksp") — matched
    // to Kotlin 1.9.10, e.g. version "1.9.10-1.0.13" — to the top-level
    // build.gradle.kts and to this module's plugins block):
    //
    // implementation("androidx.room:room-runtime:2.6.1")
    // implementation("androidx.room:room-ktx:2.6.1")
    // ksp("androidx.room:room-compiler:2.6.1")
    // implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // implementation("androidx.security:security-crypto:1.1.0-alpha06")
    // implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    // implementation("com.android.billingclient:billing-ktx:8.0.0")

    implementation("androidx.core:core-ktx:1.10.1")
    implementation("androidx.activity:activity-ktx:1.7.2")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.2.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.recyclerview:recyclerview:1.3.1")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

    testImplementation("junit:junit:4.13.2")
}
