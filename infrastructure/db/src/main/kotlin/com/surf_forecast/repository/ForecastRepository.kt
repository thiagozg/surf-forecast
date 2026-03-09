package com.surf_forecast.repository

import com.surf_forecast.db.table.ForecastConditionsTable
import com.surf_forecast.db.table.ForecastPeriodsTable
import com.surf_forecast.domain.model.ForecastPeriod
import com.surf_forecast.domain.port.IForecastRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.time.OffsetDateTime
import java.time.ZoneOffset

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
class ForecastRepository(
    private val dispatcher: CoroutineDispatcher
) : IForecastRepository {

    override suspend fun upsert(periods: List<ForecastPeriod>) {
        newSuspendedTransaction(dispatcher) {
            periods.forEach { period ->
                val conditionId = ForecastConditionsTable.insert {
                    it[ForecastConditionsTable.forecastTime] =
                        OffsetDateTime.ofInstant(period.forecastTime, ZoneOffset.UTC)
                    it[ForecastConditionsTable.sourceUpdatedAt] =
                        OffsetDateTime.ofInstant(period.sourceUpdatedAt, ZoneOffset.UTC)
                    it[ForecastConditionsTable.windSpeed] = period.windSpeed
                    it[ForecastConditionsTable.windDirection] = period.windDirection
                    it[ForecastConditionsTable.waveHeight] = period.waveHeight
                    it[ForecastConditionsTable.wavePeriod] = period.wavePeriod
                    it[ForecastConditionsTable.airTemperature] = period.airTemperature
                    it[ForecastConditionsTable.forecastText] = period.forecastText ?: ""
                } get ForecastConditionsTable.id

                ForecastPeriodsTable.insert {
                    it[beachId] = period.beachId
                    it[ForecastPeriodsTable.latitude] = period.latitude
                    it[ForecastPeriodsTable.longitude] = period.longitude
                    it[ForecastPeriodsTable.forecastSource] = period.source
                    it[ForecastPeriodsTable.conditionId] = conditionId
                }
            }
        }
    }
}
