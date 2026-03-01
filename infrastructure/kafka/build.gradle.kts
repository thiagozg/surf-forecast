plugins {
    kotlin("jvm")
}

dependencies {
    implementation(project(":domain"))
    api("org.apache.kafka:kafka-clients:3.9.1")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.16.1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
}
