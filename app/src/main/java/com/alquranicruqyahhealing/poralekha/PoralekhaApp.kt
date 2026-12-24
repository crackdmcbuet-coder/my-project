package com.alquranicruqyahhealing.poralekha

import android.app.Application
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import kotlinx.coroutines.launch

class PoralekhaApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        NotificationChannels.ensure(this)
        container.appScope.launch {
            // Start loading the catalog right away and re-arm the daily reminder (alarms do not
            // survive a force stop or an app update).
            container.catalogRepository
            runCatching { container.reminderScheduler.schedule() }
        }
    }
}
