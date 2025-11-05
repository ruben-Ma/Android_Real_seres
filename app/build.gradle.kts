plugins {
    id("com.android.application") // Usamos el ID directo
    id("realm-android") // <-- Esto es correcto y se queda
}

android {
    namespace = "com.rubenm.listadeelementosrecyclerview"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.rubenm.listadeelementosrecyclerview"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ¡IMPORTANTE!
    // TODAS las líneas como 'api("io.realm:...")' o
    // 'implementation("io.realm:...")' han sido eliminadas.
    // El plugin "realm-android" de arriba se encarga de esto.
}

