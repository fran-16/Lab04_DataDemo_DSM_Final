package com.rezzalab.demodata.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.rezzalab.demodata.data.local.entity.AudioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AudioDao {

    @Insert
    suspend fun insert(audio: AudioEntity)

    @Query("SELECT * FROM audio ORDER BY createdAt DESC")
    fun getAll(): Flow<List<AudioEntity>>
}
