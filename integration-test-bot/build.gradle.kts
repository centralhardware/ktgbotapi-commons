plugins {
    kotlin("jvm")
    application
}

group = "me.centralhardware.telegram"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://nexus.inmo.dev/repository/maven-releases") }
        filter { includeGroup("dev.inmo") }
    }
    maven("https://jitpack.io")
}

dependencies {
    implementation(project(":ktgbotapi-commons-core"))
    implementation("dev.inmo:tgbotapi:38.0.0")
}

application {
    mainClass.set("me.centralhardware.telegram.MainKt")
}

tasks.test {
    useJUnitPlatform()
}
