package uk.ac.tees.mad.stepeasy.data.repository

import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import uk.ac.tees.mad.stepeasy.foreground_service.StepTrackerService

class StepServiceController(
    private val context: Context
) {

    @RequiresApi(Build.VERSION_CODES.O)
    fun start() {
        val intent = Intent(context, StepTrackerService::class.java)
        intent.action = "start"
        context.startForegroundService(intent)
    }

    fun stop() {
        val intent = Intent(context, StepTrackerService::class.java)
        intent.action = "stop"
        context.startService(intent)
    }

    fun save() {
        val intent = Intent(context, StepTrackerService::class.java)
        intent.action = "save"
        context.startService(intent)
    }
}