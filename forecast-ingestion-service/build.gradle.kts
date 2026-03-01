plugins {
    application
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":infrastructure:kafka"))
    implementation(project(":infrastructure:db"))
    implementation(project(":infrastructure:http"))
    implementation("org.apache.kafka:kafka-clients:3.9.1")
}

application {
    mainClass.set("com.sufforecast.ingestion.MainKt")
}
