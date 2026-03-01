/*
 * Created by Thiago Zagui Giacomini on 28/02/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
package com.surfforecast.scheduler

import com.surfforecast.domain.com.surfforecast.domain.ForecastSyncRequestEvent
import com.surfforecast.infrastructure.kafka.com.surfforecast.infrastructure.kafka.EventSerializer
import org.apache.kafka.clients.producer.KafkaProducer
import org.apache.kafka.clients.producer.ProducerRecord
import org.apache.kafka.clients.producer.ProducerConfig
import org.apache.kafka.common.serialization.StringSerializer
import java.util.Properties

fun main() {
    try {
        sendForecastSyncRequest()
    } catch (e: Exception) {
        println("Error in main: ${e.message}")
    }
}

fun sendForecastSyncRequest() {
    val props = Properties().apply {
        put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
        put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer::class.java.name)
        put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer::class.java.name)
        put(ProducerConfig.ACKS_CONFIG, "all")
        put(ProducerConfig.RETRIES_CONFIG, 3)
        put(ProducerConfig.LINGER_MS_CONFIG, 5)
    }

    val producer = KafkaProducer<String, String>(props)

    val event = ForecastSyncRequestEvent(
        beachId = "joaquina" // TODO: change for dynamic beachId, e.g., from list of beaches
    )

    val record = ProducerRecord(
        "forecast.sync.request",
        event.beachId, // key
        EventSerializer.serialize(event)
    )

    producer.send(record) { metadata, exception ->
        if (exception != null) {
            println("Error sending the message: ${exception.message}")
        } else {
            println(
                "Message sent → partition=${metadata.partition()} " +
                        "offset=${metadata.offset()}"
            )
        }
    }

    producer.flush()
    producer.close()
}

