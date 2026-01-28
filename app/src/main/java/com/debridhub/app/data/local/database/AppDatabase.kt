package com.debridhub.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.debridhub.app.data.local.database.dao.PlaybackProgressDao
import com.debridhub.app.data.local.database.dao.WatchHistoryDao
import com.debridhub.app.data.local.database.entity.PlaybackProgressEntity
import com.debridhub.app.data.local.database.entity.WatchHistoryEntity

@Database(
    entities = [WatchHistoryEntity::class, PlaybackProgressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun watchHistoryDao(): WatchHistoryDao
    abstract fun playbackProgressDao(): PlaybackProgressDao
}
