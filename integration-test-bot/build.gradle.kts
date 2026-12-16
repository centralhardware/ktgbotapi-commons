plugins {
    kotlin("jvm")
    application
}

group = "me.centralhardware.telegram"
version = "1.0-SNAPSHOT"

repositories {
    maven("https://maven.centralhardware.me/public")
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
