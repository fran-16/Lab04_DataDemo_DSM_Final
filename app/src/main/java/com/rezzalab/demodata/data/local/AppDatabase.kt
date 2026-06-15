package com.rezzalab.demodata.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.rezzalab.demodata.data.local.dao.GpsGoogleDao
import com.rezzalab.demodata.data.local.dao.GpsSensorsDao
import com.rezzalab.demodata.data.local.entity.GpsGoogleEntity
import com.rezzalab.demodata.data.local.entity.GpsSensorsEntity
import com.rezzalab.demodata.data.local.dao.MediaDao
import com.rezzalab.demodata.data.local.dao.AudioDao
import com.rezzalab.demodata.data.local.entity.MediaEntity
import com.rezzalab.demodata.data.local.entity.AudioEntity

@Database(
    entities = [
        GpsGoogleEntity::class,
        GpsSensorsEntity::class,
        MediaEntity::class,
        AudioEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun gpsGoogleDao(): GpsGoogleDao
    abstract fun gpsSensorsDao(): GpsSensorsDao

    abstract fun mediaDao(): MediaDao
    abstract fun audioDao(): AudioDao



    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "demo_data_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
