package com.surf_forecast.infrastructure.kafka

import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.surf_forecast.domain.ForecastSyncRequestEvent

object EventSerializer {
    private val mapper = jacksonObjectMapper()
        .registerModule(JavaTimeModule())
        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)

    fun serialize(event: ForecastSyncRequestEvent): String =
        mapper.writeValueAsString(event)
}
