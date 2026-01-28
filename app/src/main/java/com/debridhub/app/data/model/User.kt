package com.debridhub.app.data.model

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val points: Int,
    val locale: String,
    val avatar: String,
    val type: String,
    val premium: Int,
    val expiration: String?
)
