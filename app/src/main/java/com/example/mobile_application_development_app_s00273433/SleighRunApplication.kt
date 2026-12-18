package com.example.mobile_application_development_app_s00273433

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner


class SleighRunApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)

        ProcessLifecycleOwner.get().lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onStart(owner: LifecycleOwner) = container.sound.startMusic()
            override fun onStop(owner: LifecycleOwner) = container.sound.pauseMusic()
        })

        //container.cleanupScheduler.schedulePeriodic()
    }
}