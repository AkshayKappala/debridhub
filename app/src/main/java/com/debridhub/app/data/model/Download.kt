package com.debridhub.app.data.model

data class Download(
    val id: String,
    val filename: String,
    val mimeType: String,
    val filesize: Long,
    val link: String,
    val host: String,
    val chunks: Int,
    val crc: Int?,
    val download: String,
    val streamable: Boolean,
    val generated: String
)

data class UnrestrictedLink(
    val id: String,
    val filename: String,
    val mimeType: String,
    val filesize: Long,
    val link: String,
    val host: String,
    val chunks: Int,
    val crc: Int,
    val download: String,
    val streamable: Int
)
