package com.debridhub.app.data.remote.dto

import com.debridhub.app.data.model.User
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName("id") val id: Int,
    @SerialName("username") val username: String,
    @SerialName("email") val email: String,
    @SerialName("points") val points: Int,
    @SerialName("locale") val locale: String,
    @SerialName("avatar") val avatar: String,
    @SerialName("type") val type: String,
    @SerialName("premium") val premium: Int,
    @SerialName("expiration") val expiration: String? = null
)

fun UserDto.toDomain(): User = User(
    id = id,
    username = username,
    email = email,
    points = points,
    locale = locale,
    avatar = avatar,
    type = type,
    premium = premium,
    expiration = expiration
)
