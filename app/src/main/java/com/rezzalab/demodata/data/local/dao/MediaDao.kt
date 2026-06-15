package com.rezzalab.demodata.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.rezzalab.demodata.data.local.entity.MediaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MediaDao {

    @Insert
    suspend fun insert(media: MediaEntity)

    @Query("SELECT * FROM media ORDER BY createdAt DESC")
    fun getAll(): Flow<List<MediaEntity>>
}
