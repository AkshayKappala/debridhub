package com.debridhub.app.data.repository

import com.debridhub.app.data.model.Download
import com.debridhub.app.data.model.UnrestrictedLink
import com.debridhub.app.data.remote.RealDebridApiService
import com.debridhub.app.data.remote.dto.toDomain
import com.debridhub.app.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DownloadRepository(private val apiService: RealDebridApiService) {

    suspend fun getDownloads(): Result<List<Download>> = withContext(Dispatchers.IO) {
        try {
            val downloads = apiService.getDownloads()
            Result.Success(downloads.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun unrestrictLink(link: String): Result<UnrestrictedLink> = withContext(Dispatchers.IO) {
        try {
            val unrestrictedLink = apiService.unrestrictLink(link)
            Result.Success(unrestrictedLink.toDomain())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun deleteDownload(downloadId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            apiService.deleteDownload(downloadId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
