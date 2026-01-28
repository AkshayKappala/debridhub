package com.debridhub.app.data.remote

import com.debridhub.app.data.remote.dto.CredentialsDto
import com.debridhub.app.data.remote.dto.DeviceCodeDto
import com.debridhub.app.data.remote.dto.TokenDto
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface RealDebridAuthService {

    @GET("device/code")
    suspend fun getDeviceCode(
        @Query("client_id") clientId: String,
        @Query("new_credentials") newCredentials: String = "yes"
    ): DeviceCodeDto

    @GET("device/credentials")
    suspend fun getCredentials(
        @Query("client_id") clientId: String,
        @Query("code") code: String
    ): CredentialsDto

    @POST("token")
    @FormUrlEncoded
    suspend fun getToken(
        @Field("client_id") clientId: String,
        @Field("client_secret") clientSecret: String,
        @Field("code") code: String,
        @Field("grant_type") grantType: String = "http://oauth.net/grant_type/device/1.0"
    ): TokenDto
}
