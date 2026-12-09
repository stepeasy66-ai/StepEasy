package uk.ac.tees.mad

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import uk.ac.tees.mad.stepeasy.di.AppModule
import uk.ac.tees.mad.stepeasy.di.AppModuleImpl

class StepEasyApplication : Application(){
    companion object{
        lateinit var appModule : AppModule
    }
    override fun onCreate() {
        super.onCreate()
        appModule = AppModuleImpl(context = this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val counterChannel = NotificationChannel(
                "counter_channel",
                "Counter Channel",
                NotificationManager.IMPORTANCE_LOW
            )

            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(counterChannel)
        }
    }
}