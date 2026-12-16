plugins {
    kotlin("jvm") version "2.5.0" apply false
}

subprojects {
    version = "1.0-SNAPSHOT"

    repositories {
        mavenCentral()
        exclusiveContent {
            forRepository { maven("https://nexus.inmo.dev/repository/maven-releases") }
            filter { includeGroup("dev.inmo") }
        }
        maven("https://jitpack.io")
    }
}
