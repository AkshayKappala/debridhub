package com.debridhub.app.data.remote

import com.debridhub.app.data.remote.dto.DownloadDto
import com.debridhub.app.data.remote.dto.TorrentDto
import com.debridhub.app.data.remote.dto.UnrestrictedLinkDto
import com.debridhub.app.data.remote.dto.UserDto
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface RealDebridApiService {

    @GET("user")
    suspend fun getUser(): UserDto

    @GET("torrents")
    suspend fun getTorrents(
        @Query("offset") offset: Int? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null
    ): List<TorrentDto>

    @GET("torrents/info/{id}")
    suspend fun getTorrentInfo(@Path("id") id: String): TorrentDto

    @FormUrlEncoded
    @POST("torrents/addMagnet")
    suspend fun addMagnet(@Field("magnet") magnetLink: String): TorrentDto

    @FormUrlEncoded
    @POST("torrents/selectFiles/{id}")
    suspend fun selectFiles(
        @Path("id") id: String,
        @Field("files") fileIds: String
    )

    @DELETE("torrents/delete/{id}")
    suspend fun deleteTorrent(@Path("id") id: String)

    @GET("downloads")
    suspend fun getDownloads(
        @Query("offset") offset: Int? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null
    ): List<DownloadDto>

    @DELETE("downloads/delete/{id}")
    suspend fun deleteDownload(@Path("id") id: String)

    @FormUrlEncoded
    @POST("unrestrict/link")
    suspend fun unrestrictLink(@Field("link") link: String): UnrestrictedLinkDto
}
