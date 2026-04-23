plugins {
    kotlin("jvm")
    application
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
}

dependencies {
    implementation(project(":shared"))

    // Compose
    implementation(compose.desktop.currentOs)

    // Ktor client
    implementation("io.ktor:ktor-client-core:3.4.2")
    implementation("io.ktor:ktor-client-cio:3.4.2")
    implementation("io.ktor:ktor-client-websockets:3.4.2")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
}