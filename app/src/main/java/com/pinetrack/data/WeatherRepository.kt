package com.pinetrack.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.roundToInt

data class WeatherInfo(
    val condition: String,
    val currentTempC: Int,
    val minTempC: Int,
    val maxTempC: Int,
    val detailText: String,
    val weatherCategory: WeatherCategory = WeatherCategory.PARTLY_CLOUDY,
    val isNight: Boolean = false
)

enum class WeatherCategory {
    SUNNY,
    PARTLY_CLOUDY,
    CLOUDY,
    RAIN,
    STORM
}

object WeatherRepository {
    // Kode wilayah Kel. Bengkalis Kota, Kec. Bengkalis, Kab. Bengkalis, Riau
    private const val BMKG_BENGKALIS_URL =
        "https://api.bmkg.go.id/publik/prakiraan-cuaca?adm4=14.03.01.1001"

    // Koordinat Bengkalis, Riau (fallback Open-Meteo)
    private const val OPEN_METEO_BENGKALIS_URL =
        "https://api.open-meteo.com/v1/forecast?latitude=1.4804&longitude=102.1112&current=temperature_2m,relative_humidity_2m,is_day,weather_code&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max&timezone=Asia%2FJakarta"

    fun isNightNow(): Boolean {
        val cal = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"))
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return hour >= 18 || hour < 6
    }

    fun defaultBengkalisWeather(): WeatherInfo {
        val night = isNightNow()
        val temp = if (night) 26 else 29
        return WeatherInfo(
            condition = "Cerah Berawan",
            currentTempC = temp,
            minTempC = 25,
            maxTempC = 32,
            detailText = if (night) {
                "Malam 26° · Siang 32° · Lembap 82%"
            } else {
                "Pagi 25° · Siang 32° · Lembap 78%"
            },
            weatherCategory = WeatherCategory.PARTLY_CLOUDY,
            isNight = night
        )
    }

    suspend fun fetchBengkalisWeather(): WeatherInfo = withContext(Dispatchers.IO) {
        fetchFromBmkg() ?: fetchFromOpenMeteo() ?: defaultBengkalisWeather()
    }

    private fun fetchFromBmkg(): WeatherInfo? {
        return try {
            val jsonStr = httpGet(BMKG_BENGKALIS_URL) ?: return null
            val root = JSONObject(jsonStr)
            val dataArray = root.optJSONArray("data") ?: return null
            if (dataArray.length() == 0) return null

            val firstData = dataArray.getJSONObject(0)
            val cuacaRoot = firstData.optJSONArray("cuaca") ?: return null
            val slots = flattenCuacaSlots(cuacaRoot)
            if (slots.isEmpty()) return null

            val wibTz = TimeZone.getTimeZone("Asia/Jakarta")
            val nowMs = System.currentTimeMillis()
            val parser = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).apply {
                timeZone = wibTz
            }
            val todayPrefix = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                timeZone = wibTz
            }.format(Date(nowMs))

            var closestSlot = slots.first()
            var minDiff = Long.MAX_VALUE
            val todayTemps = mutableListOf<Int>()

            for (slot in slots) {
                val localDt = slot.optString("local_datetime", "")
                val t = slot.optInt("t", Int.MIN_VALUE)
                if (t != Int.MIN_VALUE && localDt.startsWith(todayPrefix)) {
                    todayTemps.add(t)
                }
                val parsedMs = runCatching { parser.parse(localDt)?.time }.getOrNull()
                if (parsedMs != null) {
                    val diff = abs(parsedMs - nowMs)
                    if (diff < minDiff) {
                        minDiff = diff
                        closestSlot = slot
                    }
                }
            }

            val night = isNightNow()
            val currentTemp = closestSlot.optInt("t", if (night) 26 else 29)
            val humidity = closestSlot.optInt("hu", if (night) 82 else 78)
            val rawDesc = closestSlot.optString("weather_desc", "Cerah Berawan").ifBlank { "Cerah Berawan" }
            val desc = if (night && rawDesc.equals("Cerah", ignoreCase = true)) "Cerah Malam" else rawDesc
            val minT = todayTemps.minOrNull() ?: (currentTemp - 2)
            val maxT = todayTemps.maxOrNull() ?: (currentTemp + 3)

            WeatherInfo(
                condition = desc,
                currentTempC = currentTemp,
                minTempC = minT,
                maxTempC = maxT,
                detailText = if (night) {
                    "Malam ${currentTemp}° · Siang ${maxT}° · Lembap ${humidity}%"
                } else {
                    "Pagi ${minT}° · Siang ${maxT}° · Lembap ${humidity}%"
                },
                weatherCategory = categorizeIndonesianDesc(rawDesc),
                isNight = night
            )
        } catch (_: Exception) {
            null
        }
    }

    private fun fetchFromOpenMeteo(): WeatherInfo? {
        return try {
            val jsonStr = httpGet(OPEN_METEO_BENGKALIS_URL) ?: return null
            val root = JSONObject(jsonStr)
            val current = root.optJSONObject("current") ?: return null
            val daily = root.optJSONObject("daily")

            val night = current.optInt("is_day", if (isNightNow()) 0 else 1) == 0
            val temp = current.optDouble("temperature_2m", if (night) 26.0 else 29.0).roundToInt()
            val humidity = current.optInt("relative_humidity_2m", if (night) 82 else 78)
            val code = current.optInt("weather_code", 2)

            val minT = daily?.optJSONArray("temperature_2m_min")?.optDouble(0, temp - 2.0)?.roundToInt()
                ?: (temp - 2)
            val maxT = daily?.optJSONArray("temperature_2m_max")?.optDouble(0, temp + 3.0)?.roundToInt()
                ?: (temp + 3)
            val rainProb = daily?.optJSONArray("precipitation_probability_max")?.optInt(0, 20) ?: 20

            val (desc, cat) = mapWmoCode(code, night)
            WeatherInfo(
                condition = desc,
                currentTempC = temp,
                minTempC = minT,
                maxTempC = maxT,
                detailText = if (night) {
                    "Malam ${temp}° · Lembap ${humidity}% · Hujan ${rainProb}%"
                } else {
                    "Pagi ${minT}° · Siang ${maxT}° · Hujan ${rainProb}%"
                },
                weatherCategory = cat,
                isNight = night
            )
        } catch (_: Exception) {
            null
        }
    }

    private fun flattenCuacaSlots(cuacaArray: JSONArray): List<JSONObject> {
        val result = mutableListOf<JSONObject>()
        for (i in 0 until cuacaArray.length()) {
            val elem = cuacaArray.opt(i)
            when (elem) {
                is JSONObject -> result.add(elem)
                is JSONArray -> {
                    for (j in 0 until elem.length()) {
                        elem.optJSONObject(j)?.let { result.add(it) }
                    }
                }
            }
        }
        return result
    }

    private fun categorizeIndonesianDesc(desc: String): WeatherCategory {
        val lower = desc.lowercase(Locale.ROOT)
        return when {
            "petir" in lower || "kilat" in lower -> WeatherCategory.STORM
            "hujan" in lower -> WeatherCategory.RAIN
            "cerah berawan" in lower -> WeatherCategory.PARTLY_CLOUDY
            "berawan" in lower || "mendung" in lower || "kabut" in lower -> WeatherCategory.CLOUDY
            "cerah" in lower -> WeatherCategory.SUNNY
            else -> WeatherCategory.PARTLY_CLOUDY
        }
    }

    private fun mapWmoCode(code: Int, isNight: Boolean): Pair<String, WeatherCategory> = when (code) {
        0 -> (if (isNight) "Cerah Malam" else "Cerah") to WeatherCategory.SUNNY
        1, 2 -> "Cerah Berawan" to WeatherCategory.PARTLY_CLOUDY
        3, 45, 48 -> "Berawan" to WeatherCategory.CLOUDY
        51, 53, 55, 61, 80 -> "Hujan Ringan" to WeatherCategory.RAIN
        63, 65, 81, 82 -> "Hujan Lebat" to WeatherCategory.RAIN
        95, 96, 99 -> "Hujan Petir" to WeatherCategory.STORM
        else -> "Cerah Berawan" to WeatherCategory.PARTLY_CLOUDY
    }

    private fun httpGet(urlStr: String): String? {
        var conn: HttpURLConnection? = null
        return try {
            val url = URL(urlStr)
            conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 8000
                readTimeout = 8000
                setRequestProperty("Accept", "application/json")
                setRequestProperty("User-Agent", "PineTrack-Android/1.0")
            }
            if (conn.responseCode in 200..299) {
                conn.inputStream.bufferedReader().use { it.readText() }
            } else {
                null
            }
        } catch (_: Exception) {
            null
        } finally {
            conn?.disconnect()
        }
    }
}
