package com.debridhub.app.data.repository

import com.debridhub.app.data.model.User
import com.debridhub.app.data.remote.RealDebridApiService
import com.debridhub.app.data.remote.dto.toDomain
import com.debridhub.app.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository(private val apiService: RealDebridApiService) {

    suspend fun getUser(): Result<User> = withContext(Dispatchers.IO) {
        try {
            val user = apiService.getUser()
            Result.Success(user.toDomain())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
