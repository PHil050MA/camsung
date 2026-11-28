package android.com.ericswpark.camsung

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class CameraMuteWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val intent = Intent(context, CameraMuteWidget::class.java).setAction(ACTION_ENABLE_MUTE)
        val clickIntent = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        val views = RemoteViews(context.packageName, R.layout.camera_mute_widget)
        views.setOnClickPendingIntent(R.id.camera_mute_button, clickIntent)
        appWidgetManager.updateAppWidget(appWidgetIds, views)
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_ENABLE_MUTE) {
            CameraHelper.enableCameraMuteFromAction(context)
            return
        }
        super.onReceive(context, intent)
    }

    private companion object {
        const val ACTION_ENABLE_MUTE = "android.com.ericswpark.camsung.widget.ENABLE_CAMERA_MUTE"
    }
}
