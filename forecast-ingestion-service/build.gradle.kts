plugins {
    application
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":infrastructure:kafka"))
    implementation(project(":infrastructure:db"))
    implementation(project(":infrastructure:http"))
}

application {
    mainClass.set("MainKt")
}
