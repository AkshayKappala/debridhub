package com.debridhub.app.data.repository

import com.debridhub.app.data.local.datastore.TokenManager
import com.debridhub.app.data.model.User
import com.debridhub.app.data.remote.RealDebridApiService
import com.debridhub.app.data.remote.RealDebridAuthService
import com.debridhub.app.data.remote.dto.DeviceCodeDto
import com.debridhub.app.data.remote.dto.toDomain
import com.debridhub.app.util.Constants
import com.debridhub.app.util.Result
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException

class AuthRepository(
    private val authService: RealDebridAuthService,
    private val apiService: RealDebridApiService,
    private val tokenManager: TokenManager
) {

    fun isLoggedIn(): Flow<Boolean> = tokenManager.authState.map { it.isAuthenticated }

    suspend fun requestDeviceCode(): Result<DeviceCodeDto> {
        return try {
            val response = authService.getDeviceCode(
                clientId = Constants.CLIENT_ID
            )
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun pollForToken(deviceCode: String): Result<Unit> {
        val startTime = System.currentTimeMillis()
        val timeout = Constants.DEVICE_CODE_TIMEOUT

        return try {
            while (System.currentTimeMillis() - startTime < timeout) {
                try {
                    // Step 1: Get credentials (client_id + client_secret)
                    val credentialsResponse = authService.getCredentials(
                        clientId = Constants.CLIENT_ID,
                        code = deviceCode
                    )

                    // Step 2: Exchange credentials for access token using POST form data
                    val tokenResponse = authService.getToken(
                        clientId = credentialsResponse.clientId,
                        clientSecret = credentialsResponse.clientSecret,
                        code = deviceCode
                    )

                    // Step 3: Save the access token
                    tokenManager.saveToken(
                        accessToken = tokenResponse.accessToken,
                        expiresIn = tokenResponse.expiresIn,
                        refreshToken = tokenResponse.refreshToken
                    )

                    return Result.Success(Unit)
                } catch (e: HttpException) {
                    // HTTP 403 means the device code hasn't been authorized yet
                    // Continue polling until user authorizes or timeout
                    if (e.code() == 403) {
                        delay(Constants.DEVICE_CODE_POLL_INTERVAL)
                        continue
                    } else {
                        return Result.Error(e)
                    }
                } catch (e: Exception) {
                    // Check for authorization_pending in message as fallback
                    if (e.message?.contains("pending", ignoreCase = true) == true ||
                        e.message?.contains("authorization_pending", ignoreCase = true) == true) {
                        delay(Constants.DEVICE_CODE_POLL_INTERVAL)
                        continue
                    } else {
                        return Result.Error(e)
                    }
                }
            }
            Result.Error(Exception("Device code authorization timed out"))
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun getCurrentUser(): Result<User> {
        return try {
            val userDto = apiService.getUser()
            Result.Success(userDto.toDomain())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun logout() {
        tokenManager.clearTokens()
    }
}
