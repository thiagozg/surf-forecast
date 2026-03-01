package com.surf_forecast.domain

import java.time.Instant
import java.util.UUID

data class ForecastSyncRequestEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val beachId: String,
    val requestedAt: Instant = Instant.now()
)
