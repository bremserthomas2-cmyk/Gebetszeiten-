package de.izaachen.bilal

import android.content.Context
import java.time.LocalDate
import java.time.LocalTime

data class PrayerDay(val date: LocalDate, val times: Map<String, LocalTime>)

object PrayerData {
    val prayers = listOf("Fajr", "Zuhr", "Assr", "Maghrib", "Ishaa")
    private val labels = mapOf("Fajr" to "Fajr", "Zuhr" to "Dhuhr", "Assr" to "Asr", "Maghrib" to "Maghrib", "Ishaa" to "Isha")

    fun all(context: Context): List<PrayerDay> {
        return context.assets.open("Aachen.csv").bufferedReader().useLines { lines ->
            lines.drop(1).mapNotNull { line ->
                val p = line.split(",")
                if (p.size < 10) null else try {
                    val date = LocalDate.parse(p[2].trim())
                    val times = mapOf(
                        "Fajr" to p[4], "Zuhr" to p[6], "Assr" to p[7],
                        "Maghrib" to p[8], "Ishaa" to p[9]
                    ).mapValues { LocalTime.parse(it.value.trim()) }
                    PrayerDay(date, times)
                } catch (_: Exception) { null }
            }.toList()
        }
    }

    fun next(context: Context): Pair<String, LocalTime>? {
        val now = LocalTime.now()
        val today = all(context).firstOrNull { it.date == LocalDate.now() }
        today?.let { day ->
            prayers.forEach { name -> day.times[name]?.let { if (it.isAfter(now)) return name to it } }
        }
        val tomorrow = all(context).firstOrNull { it.date == LocalDate.now().plusDays(1) }
        return tomorrow?.let { prayers.firstOrNull()?.let { name -> name to it.times.getValue(name) } }
    }

    fun label(name: String) = labels[name] ?: name
}
