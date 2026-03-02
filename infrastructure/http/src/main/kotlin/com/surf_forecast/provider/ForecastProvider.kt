package com.surf_forecast.provider

import kotlinx.serialization.json.Json

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */

private val json = Json { ignoreUnknownKeys = true }

fun fetchForecast(beachId: String): ForecastData {
    return parseResponse(MOCK_JSON)
}

private fun parseResponse(jsonStr: String): ForecastData {
    return json.decodeFromString(ForecastData.serializer(), jsonStr)
}

// Convert degrees (0-360) to cardinal direction string (e.g., N, NE, E...)
private fun degreesToCompass(deg: Int): String {
    val directions = listOf(
        "N", "NNE", "NE", "ENE",
        "E", "ESE", "SE", "SSE",
        "S", "SSW", "SW", "WSW",
        "W", "WNW", "NW", "NNW"
    )
    val idx = ((deg % 360) / 22.5).toInt() % 16
    return directions[idx]
}

private const val MOCK_JSON = """
{
  "metadata": {
    "source": "NOAA",
    "office": "TBW",
    "gridX": 54,
    "gridY": 76,
    "updated": "2026-03-02T00:00:00Z"
  },
  "location": {
    "beachId": "joaquina",
    "latitude": -27.6305,
    "longitude": -48.4497
  },
  "periods": [
    {
      "forecastTime": "2026-03-02T00:00:00Z",
      "windSpeed": 12.5,
      "windDirection": 145,
      "waveHeight": 1.4,
      "wavePeriod": 9,
      "airTemperature": 24,
      "shortForecast": "Partly cloudy with moderate swell"
    },
    {
      "forecastTime": "2026-03-02T03:00:00Z",
      "windSpeed": 10.2,
      "windDirection": 160,
      "waveHeight": 1.6,
      "wavePeriod": 10,
      "airTemperature": 23,
      "shortForecast": "Increasing swell overnight"
    }
  ]
}
"""
