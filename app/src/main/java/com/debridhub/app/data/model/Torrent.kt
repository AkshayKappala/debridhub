package com.debridhub.app.data.model

data class Torrent(
    val id: String,
    val filename: String,
    val hash: String,
    val bytes: Long,
    val status: String,
    val added: String,
    val files: List<TorrentFile>,
    val links: List<String>,
    val ended: String?,
    val speed: Long?,
    val seeders: Int?
)

data class TorrentFile(
    val id: Int,
    val path: String,
    val bytes: Long,
    val selected: Int
)
