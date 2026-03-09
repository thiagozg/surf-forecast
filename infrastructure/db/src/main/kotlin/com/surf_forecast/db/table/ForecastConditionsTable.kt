package com.surf_forecast.db.table

import org.jetbrains.exposed.dao.id.LongIdTable
import org.jetbrains.exposed.sql.javatime.timestampWithTimeZone

/*
 * Created by Thiago Zagui Giacomini on 04/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
object ForecastConditionsTable : LongIdTable("forecast_conditions") {
    val forecastTime = timestampWithTimeZone("forecast_time")
    val sourceUpdatedAt = timestampWithTimeZone("source_updated_at")

    val windSpeed = double("wind_speed")
    val windDirection = integer("wind_direction")
    val waveHeight = double("wave_height")
    val wavePeriod = integer("wave_period")
    val airTemperature = integer("air_temperature")
    val forecastText = text("forecast_text")
}

