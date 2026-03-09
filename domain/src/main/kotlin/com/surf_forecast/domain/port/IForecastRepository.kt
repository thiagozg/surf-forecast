package com.surf_forecast.domain.port

import com.surf_forecast.domain.model.ForecastPeriod

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
interface IForecastRepository {
    suspend fun upsert(periods: List<ForecastPeriod>)
}
