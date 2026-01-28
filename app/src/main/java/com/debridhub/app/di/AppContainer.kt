package com.debridhub.app.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.debridhub.app.data.local.database.AppDatabase
import com.debridhub.app.data.local.datastore.PreferencesManager
import com.debridhub.app.data.local.datastore.TokenManager
import com.debridhub.app.data.remote.RealDebridApiService
import com.debridhub.app.data.remote.RealDebridAuthService
import com.debridhub.app.data.remote.TokenInterceptor
import com.debridhub.app.data.repository.AuthRepository
import com.debridhub.app.data.repository.DownloadRepository
import com.debridhub.app.data.repository.TorrentRepository
import com.debridhub.app.data.repository.UserRepository
import com.debridhub.app.data.repository.WatchHistoryRepository
import com.debridhub.app.util.Constants
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = Constants.DATASTORE_NAME
)

class AppContainer(private val context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
    }

    val tokenManager: TokenManager by lazy {
        TokenManager(context.dataStore)
    }

    private val preferencesManager: PreferencesManager by lazy {
        PreferencesManager(context.dataStore)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val tokenInterceptor = TokenInterceptor(tokenManager)

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .addInterceptor(tokenInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val authOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val apiService: RealDebridApiService by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(RealDebridApiService::class.java)
    }

    val authService: RealDebridAuthService by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.AUTH_URL)
            .client(authOkHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(RealDebridAuthService::class.java)
    }

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()
    }

    val authRepository: AuthRepository by lazy {
        AuthRepository(authService, apiService, tokenManager)
    }

    val torrentRepository: TorrentRepository by lazy {
        TorrentRepository(apiService)
    }

    val downloadRepository: DownloadRepository by lazy {
        DownloadRepository(apiService)
    }

    val userRepository: UserRepository by lazy {
        UserRepository(apiService)
    }

    val watchHistoryRepository: WatchHistoryRepository by lazy {
        WatchHistoryRepository(
            database.watchHistoryDao(),
            database.playbackProgressDao()
        )
    }
}
