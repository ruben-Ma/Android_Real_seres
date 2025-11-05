pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }

    // --- BLOQUE AÑADIDO ---
    // Aquí es donde se define la versión del plugin de Realm
    // para solucionar el error de 16KB.
    plugins {
        // ¡LÍNEA CORREGIDA! Se usa el ID directo en lugar del alias.
        id("com.android.application") version "8.5.1" apply false
        // ¡ESTA ES LA LÍNEA IMPORTANTE!
        // Actualizado a 10.18.0 como último intento
        id("realm-android") version "10.18.0" apply false
    }
    // --- FIN DEL BLOQUE AÑADIDO ---
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Lista de Elementos (RecyclerView)"
include(":app")

