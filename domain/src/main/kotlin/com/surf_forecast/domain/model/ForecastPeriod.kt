package com.surf_forecast.domain.model

import java.time.Instant

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
data class ForecastPeriod(
    val beachId: String,
    val source: String,
    val latitude: Double,
    val longitude: Double,
    val forecastTime: Instant,
    val sourceUpdatedAt: Instant,

    val windSpeed: Double,
    val windDirection: Int,
    val waveHeight: Double,
    val wavePeriod: Int,
    val airTemperature: Int,
    val forecastText: String?
)
