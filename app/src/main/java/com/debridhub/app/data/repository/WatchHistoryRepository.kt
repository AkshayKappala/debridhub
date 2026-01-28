package com.debridhub.app.data.repository

import com.debridhub.app.data.local.database.dao.PlaybackProgressDao
import com.debridhub.app.data.local.database.dao.WatchHistoryDao
import com.debridhub.app.data.local.database.entity.PlaybackProgressEntity
import com.debridhub.app.data.local.database.entity.WatchHistoryEntity
import com.debridhub.app.util.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class WatchHistoryRepository(
    private val historyDao: WatchHistoryDao,
    private val progressDao: PlaybackProgressDao
) {

    fun getAllHistory(): Flow<List<WatchHistoryEntity>> = historyDao.getAllHistory()

    fun searchHistory(query: String): Flow<List<WatchHistoryEntity>> = historyDao.searchHistory(query)

    suspend fun addToHistory(history: WatchHistoryEntity) = withContext(Dispatchers.IO) {
        historyDao.insertHistory(history)
    }

    suspend fun deleteHistory(id: String) = withContext(Dispatchers.IO) {
        historyDao.deleteHistory(id)
        progressDao.deleteProgress(id)
    }

    suspend fun clearHistory() = withContext(Dispatchers.IO) {
        historyDao.clearHistory()
    }

    suspend fun getPlaybackProgress(videoId: String): PlaybackProgressEntity? = withContext(Dispatchers.IO) {
        progressDao.getProgress(videoId)
    }

    suspend fun savePlaybackProgress(
        videoId: String,
        position: Long,
        duration: Long
    ) = withContext(Dispatchers.IO) {
        val completed = position.toFloat() / duration >= Constants.PLAYBACK_RESUME_THRESHOLD

        progressDao.insertProgress(
            PlaybackProgressEntity(
                videoId = videoId,
                position = position,
                duration = duration,
                completed = completed,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun clearCompletedProgress() = withContext(Dispatchers.IO) {
        progressDao.clearCompletedProgress()
    }
}
