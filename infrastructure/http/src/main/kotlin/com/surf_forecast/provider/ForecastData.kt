package com.surf_forecast.provider

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
@Serializable
data class Metadata(
    val source: String,
    val office: String,
    val gridX: Int,
    val gridY: Int,
    // when this forecast was generated/updated by the source (e.g., NOAA)
    @SerialName("updated")
    val sourceUpdatedAt: String
)

@Serializable
data class Location(
    val beachId: String,
    val latitude: Double,
    val longitude: Double
)

@Serializable
data class Period(
    val forecastTime: String,
    val windSpeed: Double,
    val windDirection: Int,
    val waveHeight: Double,
    val wavePeriod: Int,
    val airTemperature: Int,
    val shortForecast: String
)

@Serializable
data class ForecastData(
    val metadata: Metadata,
    val location: Location,
    val periods: List<Period>
)
