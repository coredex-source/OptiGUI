pluginManagement {
    repositories {
        maven("https://maven.neoforged.net/releases") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie" }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

stonecutter {
    create("OptiGUI") {
        version("1.21.1", "1.21.1")
        version("26.1", "26.1.2")
        version("26.2", "26.2")
        version("26.3", "26.3")
        version("26.4", "26.4.1")

        vcsVersion = "26.3"
    }
}
