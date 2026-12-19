pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.namespace == "com.android.build") {
                useVersion("8.4.2")
            }
            if (requested.id.id == "org.jetbrains.kotlin.android") {
                useVersion("1.9.23")
            }
            if (requested.id.id == "com.google.devtools.ksp") {
                useVersion("1.9.23-1.0.14")
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
    // REMOVED: versionCatalogs { ... } block. 
    // Gradle auto-loads gradle/libs.versions.toml as "libs" catalog.
}

rootProject.name = "MyBrowser"
include(":app")