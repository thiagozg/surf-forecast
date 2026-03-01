rootProject.name = "surf-forecast"

include(
    "scheduler-service",
    "forecast-ingestion-service",
    "domain",
    "infrastructure:kafka",
    "infrastructure:db",
    "infrastructure:http"
)

plugins {
    // Apply the foojay-resolver plugin to allow automatic download of JDKs
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

