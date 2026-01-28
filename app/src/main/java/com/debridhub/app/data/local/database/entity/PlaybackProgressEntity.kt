package com.debridhub.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "playback_progress")
data class PlaybackProgressEntity(
    @PrimaryKey val videoId: String,
    val position: Long,
    val duration: Long,
    val completed: Boolean,
    val updatedAt: Long
)
