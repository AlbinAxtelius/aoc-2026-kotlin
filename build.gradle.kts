plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Explicit JUnit 5 artifacts (rather than plain kotlin("test")) so editor test runners find JUnit too
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass = "MainKt"
}

tasks.named<JavaExec>("run") {
    workingDir = rootDir
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
}
