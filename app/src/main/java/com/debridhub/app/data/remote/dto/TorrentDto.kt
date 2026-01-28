package com.debridhub.app.data.remote.dto

import com.debridhub.app.data.model.Torrent
import com.debridhub.app.data.model.TorrentFile
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TorrentDto(
    @SerialName("id") val id: String,
    @SerialName("filename") val filename: String,
    @SerialName("hash") val hash: String,
    @SerialName("bytes") val bytes: Long,
    @SerialName("status") val status: String,
    @SerialName("added") val added: String,
    @SerialName("files") val files: List<TorrentFileDto> = emptyList(),
    @SerialName("links") val links: List<String> = emptyList(),
    @SerialName("ended") val ended: String? = null,
    @SerialName("speed") val speed: Long? = null,
    @SerialName("seeders") val seeders: Int? = null
)

@Serializable
data class TorrentFileDto(
    @SerialName("id") val id: Int,
    @SerialName("path") val path: String,
    @SerialName("bytes") val bytes: Long,
    @SerialName("selected") val selected: Int
)

fun TorrentDto.toDomain(): Torrent = Torrent(
    id = id,
    filename = filename,
    hash = hash,
    bytes = bytes,
    status = status,
    added = added,
    files = files.map { it.toDomain() },
    links = links,
    ended = ended,
    speed = speed,
    seeders = seeders
)

fun TorrentFileDto.toDomain(): TorrentFile = TorrentFile(
    id = id,
    path = path,
    bytes = bytes,
    selected = selected
)
