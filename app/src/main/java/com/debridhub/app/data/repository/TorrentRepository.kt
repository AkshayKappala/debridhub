package com.debridhub.app.data.repository

import com.debridhub.app.data.model.Torrent
import com.debridhub.app.data.remote.RealDebridApiService
import com.debridhub.app.data.remote.dto.toDomain
import com.debridhub.app.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TorrentRepository(private val apiService: RealDebridApiService) {

    suspend fun getTorrents(): Result<List<Torrent>> = withContext(Dispatchers.IO) {
        try {
            val torrents = apiService.getTorrents()
            Result.Success(torrents.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun getTorrentInfo(id: String): Result<Torrent> = withContext(Dispatchers.IO) {
        try {
            val torrent = apiService.getTorrentInfo(id)
            Result.Success(torrent.toDomain())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun addMagnet(magnetLink: String): Result<Torrent> = withContext(Dispatchers.IO) {
        try {
            val torrent = apiService.addMagnet(magnetLink)
            Result.Success(torrent.toDomain())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun selectFiles(torrentId: String, fileIds: List<Int>): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val fileIdsString = fileIds.joinToString(",")
            apiService.selectFiles(torrentId, fileIdsString)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun deleteTorrent(torrentId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            apiService.deleteTorrent(torrentId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
