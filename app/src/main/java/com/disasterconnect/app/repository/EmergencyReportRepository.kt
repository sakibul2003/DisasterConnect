
package com.disasterconnect.app.data.repository

import com.disasterconnect.app.data.local.dao.EmergencyReportDao
import com.disasterconnect.app.data.local.entity.EmergencyReport
import kotlinx.coroutines.flow.Flow

class EmergencyReportRepository(
    private val emergencyReportDao: EmergencyReportDao
) {

    fun getAllReports(): Flow<List<EmergencyReport>> {
        return emergencyReportDao.getAllReports()
    }

    suspend fun insertReport(report: EmergencyReport): Long {
        return emergencyReportDao.insertReport(report)
    }

    suspend fun getReportById(reportId: Int): EmergencyReport? {
        return emergencyReportDao.getReportById(reportId)
    }

    suspend fun updateReport(report: EmergencyReport) {
        emergencyReportDao.updateReport(report)
    }

    suspend fun deleteReport(report: EmergencyReport) {
        emergencyReportDao.deleteReport(report)
    }
}


