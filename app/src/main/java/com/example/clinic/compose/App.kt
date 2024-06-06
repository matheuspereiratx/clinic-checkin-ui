package com.example.clinic.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("clinic-checkin-ui", "engine ready=$ok ($message)") }
    }
}
