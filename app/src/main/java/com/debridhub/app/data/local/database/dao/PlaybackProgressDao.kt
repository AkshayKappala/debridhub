package com.debridhub.app.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.debridhub.app.data.local.database.entity.PlaybackProgressEntity

@Dao
interface PlaybackProgressDao {

    @Query("SELECT * FROM playback_progress WHERE videoId = :videoId")
    suspend fun getProgress(videoId: String): PlaybackProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: PlaybackProgressEntity)

    @Query("DELETE FROM playback_progress WHERE videoId = :videoId")
    suspend fun deleteProgress(videoId: String)

    @Query("DELETE FROM playback_progress WHERE completed = 1")
    suspend fun clearCompletedProgress()

    @Query("DELETE FROM playback_progress")
    suspend fun clearAllProgress()
}
