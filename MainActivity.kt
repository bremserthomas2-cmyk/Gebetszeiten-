package de.izaachen.bilal

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import java.time.format.DateTimeFormatter

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (22 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(pad,pad,pad,pad); setBackgroundColor(Color.rgb(247,248,246)) }
        val title = TextView(this).apply { text = "Bilal Moschee · Aachen"; textSize = 22f; setTextColor(Color.rgb(21,61,53)) }
        root.addView(title)
        val date = TextView(this).apply { text = java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, dd.MM.yyyy")); textSize=14f; setPadding(0,pad/3,0,pad) }
        root.addView(date)
        PrayerData.all(this).firstOrNull { it.date == java.time.LocalDate.now() }?.let { day ->
            listOf("Fajr","Zuhr","Assr","Maghrib","Ishaa").forEach { key ->
                val row = TextView(this).apply { text = "${PrayerData.label(key)}     ${day.times[key]}"; textSize=19f; setTextColor(Color.DKGRAY); setPadding(0,pad/3,0,pad/3) }
                root.addView(row)
            }
        } ?: root.addView(TextView(this).apply { text = "Für heute sind keine Zeiten in der importierten Jahresdatei vorhanden." })
        val button = Button(this).apply { text = "IZA Gebetszeiten öffnen"; setOnClickListener { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://app.izaachen.de/"))) } }
        root.addView(button)
        setContentView(root)
    }
}
