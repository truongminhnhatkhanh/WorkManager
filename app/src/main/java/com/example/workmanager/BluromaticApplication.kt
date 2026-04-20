package com.example.workmanager

import android.app.Application
import com.example.workmanager.data.AppContainer
import com.example.workmanager.data.DefaultAppContainer

class BluromaticApplication : Application()  {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}