package com.surf_forecast.domain

import java.time.Instant
import java.util.UUID

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
data class ForecastSyncCompletedEvent(
    val eventId: UUID,
    val beachId: String,
    val forecastGeneratedAt: Instant,
    val forecastTimestamp: Instant,
    val processedAt: Instant
)
