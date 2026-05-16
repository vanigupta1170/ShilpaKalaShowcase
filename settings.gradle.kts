pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        google()
        mavenCentral()

        // 🔥 ADD THIS LINE
        maven("https://jitpack.io")
    }
}

rootProject.name = "ShilpaKalaShowcase"
include(":app")