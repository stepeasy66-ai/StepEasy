package uk.ac.tees.mad.stepeasy.foreground_service

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.MainActivity
import uk.ac.tees.mad.stepeasy.R
import uk.ac.tees.mad.stepeasy.data.repository.StepRepositoryInternal

class StepTrackerService (): Service() {
    private val serviceScope = CoroutineScope(Dispatchers.Default + Job())
    private lateinit var notificationManager: NotificationManager
    private lateinit var stepTrackerManager : StepTrackerManager
    private var stepJob: Job? = null

    companion object {
        const val NOTIFICATION_ID = 1
        const val CHANNEL_ID = "counter_channel"
    }

    override fun onCreate() {
        super.onCreate()
        stepTrackerManager = StepTrackerManager(this)
        notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    }

    override fun onBind(intent: Intent?): IBinder? {
       return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        when(intent?.action){
            "start" -> start()
            "stop" -> stop()
            "save" -> save()
        }


        return super.onStartCommand(intent, flags, startId)
    }


    private fun start() {
        if (stepJob != null) return
        startForeground(NOTIFICATION_ID, buildNotification(0))
        StepRepositoryInternal.setTrackingState(true)
        stepTrackerManager.start()
        stepJob = serviceScope.launch {
            stepTrackerManager.steps.collect { steps ->
                StepRepositoryInternal.updateSteps(steps)
                notificationManager.notify(
                    NOTIFICATION_ID,
                    buildNotification(steps)
                )
            }
        }
    }


    private fun stop() {
        stepJob?.cancel()
        stepJob = null
        stepTrackerManager.stop()
        StepRepositoryInternal.updateSteps(0)
        stopForeground(true)
        StepRepositoryInternal.setTrackingState(false)
        stopSelf()
    }

    private fun save() {
        StepRepositoryInternal.triggerSave()
        StepRepositoryInternal.setTrackingState(false)
        stop()
    }


    private fun buildNotification(stepCount: Int): Notification {

        val openIntent = Intent(this, MainActivity::class.java)
        val openPendingIntent = PendingIntent.getActivity(
            this, 0, openIntent, PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = Intent(this, StepTrackerService::class.java).apply {
            action = "stop"
        }

        val stopPendingIntent = PendingIntent.getService(
            this, 1, stopIntent, PendingIntent.FLAG_IMMUTABLE
        )

        val savePendingIntent = PendingIntent.getService(
            this ,
            2 ,
            Intent(
                this ,
                StepTrackerService::class.java
            ).apply {
                action = "save"
            } ,
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.baseline_notifications_active_24)
            .setContentTitle("Step Counter")
            .setContentText("Steps: $stepCount")
            .setContentIntent(openPendingIntent)
            .addAction(R.drawable.baseline_stop_circle_24, "Stop", stopPendingIntent)
            .addAction(R.drawable.outline_save_24 , "Save" ,savePendingIntent)
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
    }
}