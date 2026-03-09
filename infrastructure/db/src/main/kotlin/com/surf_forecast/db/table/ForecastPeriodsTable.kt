package com.surf_forecast.db.table

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.timestampWithTimeZone

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
object ForecastPeriodsTable : Table("forecast_periods") {

    // beach names can be repeated across different sources, so we need to use a
    // combination of beachId + source + forecastTime as the primary key
    val beachId = text("beach_id")
    val latitude = double("latitude")
    val longitude = double("longitude")
    val forecastSource = text("source")

    // moved detailed conditions to a separate table (see ForecastConditionsTable)
    val conditionId = reference("condition_id", ForecastConditionsTable.id)

    override val primaryKey =
        PrimaryKey(beachId, latitude, longitude)
}
