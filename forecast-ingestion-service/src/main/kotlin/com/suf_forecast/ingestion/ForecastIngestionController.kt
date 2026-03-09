package com.suf_forecast.ingestion

import com.surf_forecast.domain.model.ForecastPeriod
import com.surf_forecast.domain.port.IForecastRepository

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
class ForecastIngestionController(
    private val repository: IForecastRepository
) {
    suspend fun ingest(periods: List<ForecastPeriod>) {
        repository.upsert(periods)
    }
}
