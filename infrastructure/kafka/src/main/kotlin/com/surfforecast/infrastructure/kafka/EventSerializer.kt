package com.surfforecast.infrastructure.kafka

import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.surfforecast.domain.ForecastSyncRequestEvent

object EventSerializer {
    private val mapper = jacksonObjectMapper()
        .registerModule(JavaTimeModule())
        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)

    fun serialize(event: ForecastSyncRequestEvent): String =
        mapper.writeValueAsString(event)
}
