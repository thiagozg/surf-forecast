plugins {
    application
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":infrastructure:kafka"))
}

application {
    mainClass.set("com.surfforecast.scheduler.MainKt")
}
