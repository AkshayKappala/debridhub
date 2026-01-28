package com.debridhub.app.data.remote.dto

import com.debridhub.app.data.model.Download
import com.debridhub.app.data.model.UnrestrictedLink
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DownloadDto(
    @SerialName("id") val id: String,
    @SerialName("filename") val filename: String,
    @SerialName("mimeType") val mimeType: String = "",
    @SerialName("filesize") val filesize: Long,
    @SerialName("link") val link: String,
    @SerialName("host") val host: String,
    @SerialName("host_icon") val hostIcon: String? = null,
    @SerialName("chunks") val chunks: Int,
    @SerialName("crc") val crc: Int? = null,
    @SerialName("download") val download: String,
    @SerialName("streamable") val streamable: Int? = null,
    @SerialName("generated") val generated: String
)

@Serializable
data class UnrestrictedLinkDto(
    @SerialName("id") val id: String,
    @SerialName("filename") val filename: String,
    @SerialName("mimeType") val mimeType: String = "",
    @SerialName("filesize") val filesize: Long,
    @SerialName("link") val link: String,
    @SerialName("host") val host: String,
    @SerialName("chunks") val chunks: Int,
    @SerialName("crc") val crc: Int,
    @SerialName("download") val download: String,
    @SerialName("streamable") val streamable: Int
)

fun DownloadDto.toDomain(): Download = Download(
    id = id,
    filename = filename,
    mimeType = mimeType,
    filesize = filesize,
    link = link,
    host = host,
    chunks = chunks,
    crc = crc,
    download = download,
    streamable = streamable == 1,
    generated = generated
)

fun UnrestrictedLinkDto.toDomain(): UnrestrictedLink = UnrestrictedLink(
    id = id,
    filename = filename,
    mimeType = mimeType,
    filesize = filesize,
    link = link,
    host = host,
    chunks = chunks,
    crc = crc,
    download = download,
    streamable = streamable
)
