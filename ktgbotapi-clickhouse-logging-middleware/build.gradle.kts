plugins {
    kotlin("jvm")
    `maven-publish`
}

group = "me.centralhardware.telegram.middleware"

dependencies {
    implementation("dev.inmo:tgbotapi:37.1.0")
    implementation("dev.inmo:kslog:3.0.0")
    implementation("com.clickhouse:clickhouse-jdbc:0.11.3")
    implementation("org.apache.httpcomponents.client5:httpclient5:5.6.6")

    testImplementation(kotlin("test"))
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.11.0")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            artifactId = "clickhouse-logging-middleware"
        }
    }
}
