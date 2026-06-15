package com.rezzalab.demodata

import android.app.Application
import com.rezzalab.demodata.data.local.AppDatabase
import com.rezzalab.demodata.data.repository.GpsRepository
import com.rezzalab.demodata.data.session.SessionManager

class DemoDataApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }

    val gpsRepository by lazy {
        GpsRepository(
            database.gpsGoogleDao(),
            database.gpsSensorsDao()
        )
    }

    val sessionManager by lazy {
        SessionManager(this)
    }
}