pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    // No resolutionStrategy needed; versions come from libs.versions.toml
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
    // Gradle 8+ auto-loads gradle/libs.versions.toml
}

rootProject.name = "MyBrowser"
include(":app")