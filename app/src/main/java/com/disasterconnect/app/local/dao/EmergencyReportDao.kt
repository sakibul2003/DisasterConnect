
package com.disasterconnect.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.disasterconnect.app.data.local.entity.EmergencyReport
import kotlinx.coroutines.flow.Flow

@Dao
interface EmergencyReportDao {

    @Insert
    suspend fun insertReport(report: EmergencyReport): Long

    @Query("SELECT * FROM emergency_reports ORDER BY createdAt DESC")
    fun getAllReports(): Flow<List<EmergencyReport>>

    @Query("SELECT * FROM emergency_reports WHERE id = :reportId")
    suspend fun getReportById(reportId: Int): EmergencyReport?

    @Update
    suspend fun updateReport(report: EmergencyReport)

    @Delete
    suspend fun deleteReport(report: EmergencyReport)

    @Query("DELETE FROM emergency_reports")
    suspend fun deleteAllReports()
}
