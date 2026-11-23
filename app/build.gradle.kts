plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.duoc.ayanad"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.duoc.ayanad"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Firma del APK release: la llave está en app/KeysTecmundo.jks
    signingConfigs {
        create("release") {
            storeFile = file("KeysTecmundo.jks")
            storePassword = "ContrasenaTecmundo.2026"   // contraseña del archivo de llaves
            keyAlias = "key0"
            keyPassword = "ContrasenaTecmundo.2026"     // contraseña de la llave (suele ser la misma)
        }
    }

    buildTypes {
        release {
            // Sin optimization/R8: con packageScope borraba clases de androidx que la app usa y se cerraba al abrir
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.work.runtime.ktx)   // avisos de ofertas en segundo plano
    testImplementation(libs.junit)
    testImplementation("io.mockk:mockk:1.13.12")   // mocks de los DAO para probar los repositorios
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material.icons.core)
}