plugins {
    kotlin("jvm") version "2.1.10"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.xerial:sqlite-jdbc:3.45.3.0")
    implementation("io.github.ollama4j:ollama4j:1.1.0")
}

application {
    mainClass.set("MainKt") // change to your main class
}