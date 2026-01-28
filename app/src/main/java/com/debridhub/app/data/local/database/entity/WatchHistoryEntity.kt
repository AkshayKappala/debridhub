package com.debridhub.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "watch_history")
data class WatchHistoryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val videoUrl: String,
    val thumbnailUrl: String?,
    val duration: Long,
    val lastWatchedAt: Long,
    val downloadId: String?,
    val torrentId: String?
)
