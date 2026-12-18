package de.izaachen.bilal

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class PrayerWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.widget_prayer)
            val next = PrayerData.next(context)
            if (next != null) {
                views.setTextViewText(R.id.prayer_name, PrayerData.label(next.first))
                views.setTextViewText(R.id.prayer_time, next.second.toString())
                views.setTextViewText(R.id.prayer_caption, "Nächstes Gebet")
            } else {
                views.setTextViewText(R.id.prayer_name, "Keine Daten")
                views.setTextViewText(R.id.prayer_time, "--:--")
                views.setTextViewText(R.id.prayer_caption, "Gebetszeiten")
            }
            val intent = Intent(context, MainActivity::class.java)
            val pi = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            views.setOnClickPendingIntent(R.id.widget_root, pi)
            manager.updateAppWidget(id, views)
        }
    }
}
