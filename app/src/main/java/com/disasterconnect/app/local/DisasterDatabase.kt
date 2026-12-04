
package com.disasterconnect.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.disasterconnect.app.data.local.dao.EmergencyReportDao
import com.disasterconnect.app.data.local.entity.EmergencyReport

@Database(
    entities = [EmergencyReport::class],
    version = 1,
    exportSchema = true
)
abstract class DisasterDatabase : RoomDatabase() {

    abstract fun emergencyReportDao(): EmergencyReportDao

    companion object {

        @Volatile
        private var INSTANCE: DisasterDatabase? = null

        fun getDatabase(context: Context): DisasterDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DisasterDatabase::class.java,
                    "disaster_connect_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
