package com.pocketdev.panchang

import android.content.Context
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.time.LocalDate

data class DateOverride(
    val tithiHi: String? = null,
    val tithiEn: String? = null,
    val nakshatraHi: String? = null,
    val nakshatraEn: String? = null,
    val festivalHi: String? = null,
    val festivalEn: String? = null,
    val isHoliday: Boolean? = null
)

object LivePanchangSync {
    private const val OVERRIDE_URL =
        "https://raw.githubusercontent.com/swastikaconnect/Calander-2027/main/panchang_overrides.json"
    private const val PREF_NAME = "panchang_live_cache"
    private const val KEY_JSON = "overrides_json"

    val overrides = mutableMapOf<LocalDate, DateOverride>()

    fun loadCached(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val cached = prefs.getString(KEY_JSON, null) ?: return
        parseJson(cached)
    }

    fun fetchInBackground(context: Context, onUpdated: () -> Unit) {
        Thread {
            try {
                val conn = (URL(OVERRIDE_URL).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 5000
                    readTimeout = 5000
                    requestMethod = "GET"
                }
                if (conn.responseCode == 200) {
                    val body = conn.inputStream.bufferedReader().use { it.readText() }
                    context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                        .edit()
                        .putString(KEY_JSON, body)
                        .apply()
                    parseJson(body)
                    onUpdated()
                }
                conn.disconnect()
            } catch (_: Exception) {
                // Offline or network error: keep using cached/built-in data silently
            }
        }.start()
    }

    private fun parseJson(raw: String) {
        try {
            val root = JSONObject(raw)
            val parsed = mutableMapOf<LocalDate, DateOverride>()
            val keys = root.keys()
            while (keys.hasNext()) {
                val dateStr = keys.next()
                val obj = root.optJSONObject(dateStr) ?: continue
                val date = runCatching { LocalDate.parse(dateStr) }.getOrNull() ?: continue
                parsed[date] = DateOverride(
                    tithiHi = obj.optString("tithiHi").takeIf { it.isNotEmpty() },
                    tithiEn = obj.optString("tithiEn").takeIf { it.isNotEmpty() },
                    nakshatraHi = obj.optString("nakshatraHi").takeIf { it.isNotEmpty() },
                    nakshatraEn = obj.optString("nakshatraEn").takeIf { it.isNotEmpty() },
                    festivalHi = obj.optString("festivalHi").takeIf { it.isNotEmpty() },
                    festivalEn = obj.optString("festivalEn").takeIf { it.isNotEmpty() },
                    isHoliday = if (obj.has("isHoliday")) obj.optBoolean("isHoliday") else null
                )
            }
            overrides.clear()
            overrides.putAll(parsed)
        } catch (_: Exception) {
            // Ignore malformed JSON
        }
    }
}
