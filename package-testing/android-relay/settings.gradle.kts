import java.net.URI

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
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        mavenLocal()
    }
}

rootProject.name = "Eppo SDK Relay"
include(":app")

// build-and-run.sh clones the SDK here. Gradle 9 rejects a project directory that does not exist.
val androidSdkDir = settingsDir.resolve("tmp/eppo")
if (androidSdkDir.isDirectory) {
    include(":android-sdk")
    project(":android-sdk").projectDir = androidSdkDir
}
