
package com.disasterconnect.app

import android.app.Application
import com.disasterconnect.app.data.local.DisasterDatabase
import com.disasterconnect.app.data.repository.EmergencyReportRepository

class DisasterConnectApplication : Application() {

    val database by lazy {
        DisasterDatabase.getDatabase(this)
    }

    val emergencyReportRepository by lazy {
        EmergencyReportRepository(
            database.emergencyReportDao()
        )
    }
}








