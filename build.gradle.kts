plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.dokka)
    alias(libs.plugins.moddev) apply false
}

repositories {
    mavenCentral()
}

buildscript {
    dependencies {
        classpath(libs.dokka.base)
    }
}
