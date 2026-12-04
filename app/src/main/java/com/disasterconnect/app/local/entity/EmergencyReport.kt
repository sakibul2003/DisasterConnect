
package com.disasterconnect.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "emergency_reports")
data class EmergencyReport(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val category: String,

    val location: String,

    val description: String,

    val status: String = "PENDING",

    val latitude: Double? = null,

    val longitude: Double? = null,

    val createdAt: Long = System.currentTimeMillis()
)
