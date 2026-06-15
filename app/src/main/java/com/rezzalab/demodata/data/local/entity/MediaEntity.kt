package com.rezzalab.demodata.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "media")
data class MediaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val type: String,

    val filePath: String,

    val createdAt: Long = System.currentTimeMillis()
)