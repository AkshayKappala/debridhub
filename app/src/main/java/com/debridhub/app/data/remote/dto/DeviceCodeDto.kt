package com.debridhub.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DeviceCodeDto(
    @SerialName("device_code") val deviceCode: String,
    @SerialName("user_code") val userCode: String,
    @SerialName("interval") val interval: Int,
    @SerialName("expires_in") val expiresIn: Int,
    @SerialName("verification_url") val verificationUrl: String,
    @SerialName("direct_verification_url") val directVerificationUrl: String
)

@Serializable
data class CredentialsDto(
    @SerialName("client_id") val clientId: String,
    @SerialName("client_secret") val clientSecret: String
)

@Serializable
data class TokenDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("expires_in") val expiresIn: Int,
    @SerialName("token_type") val tokenType: String,
    @SerialName("refresh_token") val refreshToken: String
)

@Serializable
data class ErrorDto(
    @SerialName("error") val error: String,
    @SerialName("error_description") val errorDescription: String? = null
)
