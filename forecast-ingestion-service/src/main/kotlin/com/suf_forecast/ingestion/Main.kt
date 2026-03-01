package com.suf_forecast.ingestion

import org.apache.kafka.clients.consumer.ConsumerConfig.*
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer
import java.time.Duration
import java.util.Properties
import kotlin.jvm.java

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
fun main() {
    val props = Properties().apply {
        put(BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
        put(GROUP_ID_CONFIG, "forecast-ingestion-v1")
        put(KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java.name)
        put(VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java.name)
        put(AUTO_OFFSET_RESET_CONFIG, "earliest")
        put(ENABLE_AUTO_COMMIT_CONFIG, "false")
    }

    val consumer = KafkaConsumer<String, String>(props)
    consumer.subscribe(listOf("forecast.sync.request"))
    println("🚀 Forecast Ingestion Consumer started...")

    while (true) {
        val records = consumer.poll(Duration.ofSeconds(1))
        records.forEach { record ->
            println(
                """
                📩 Received:
                key=${record.key()}
                value=${record.value()}
                partition=${record.partition()}
                offset=${record.offset()}
                """.trimIndent()
            )
            // Here you would add your logic to process the message and trigger the forecast sync
        }
        consumer.commitSync()
    }
}
