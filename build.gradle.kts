// build.gradle.kts (Nivel de PROYECTO)

buildscript {
    repositories {
        google()       // <-- ¡AÑADE ESTA LÍNEA!
        mavenCentral()
    }
    dependencies {
        // Esta línea necesita google() para ser encontrada
        classpath("com.android.tools.build:gradle:8.0.2")

        // Esta línea necesita mavenCentral() para ser encontrada (esta ya la tenías bien)
        classpath ("io.realm:realm-gradle-plugin:10.17.0")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
}