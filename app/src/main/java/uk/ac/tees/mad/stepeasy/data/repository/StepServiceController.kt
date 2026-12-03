package uk.ac.tees.mad.stepeasy.data.repository

import android.content.Context
import android.content.Intent
import android.os.Build
import uk.ac.tees.mad.stepeasy.foreground_service.StepTrackerService

class StepServiceController(
    private val context: Context
) {

    fun start() {
        val intent = Intent(context, StepTrackerService::class.java).apply {
            action = "start"
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }

    fun stop() {
        val intent = Intent(context, StepTrackerService::class.java).apply {
            action = "stop"
        }
        context.startService(intent)
    }

    fun save() {
        val intent = Intent(context, StepTrackerService::class.java).apply {
            action = "save"
        }
        context.startService(intent)
    }
}
