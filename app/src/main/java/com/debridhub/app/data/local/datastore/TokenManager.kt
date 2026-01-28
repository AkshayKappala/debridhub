package com.debridhub.app.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class AuthState(
    val accessToken: String? = null,
    val expiresAt: Long? = null,
    val refreshToken: String? = null
) {
    val isAuthenticated: Boolean
        get() = accessToken != null

    val isExpired: Boolean
        get() = expiresAt?.let { it < System.currentTimeMillis() } ?: true
}

class TokenManager(private val dataStore: DataStore<Preferences>) {

    private val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
    private val EXPIRES_AT_KEY = longPreferencesKey("expires_at")
    private val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token")

    val authState: Flow<AuthState> = dataStore.data.map { prefs ->
        AuthState(
            accessToken = prefs[ACCESS_TOKEN_KEY],
            expiresAt = prefs[EXPIRES_AT_KEY],
            refreshToken = prefs[REFRESH_TOKEN_KEY]
        )
    }

    suspend fun saveToken(accessToken: String, expiresIn: Int, refreshToken: String? = null) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN_KEY] = accessToken
            prefs[EXPIRES_AT_KEY] = System.currentTimeMillis() + (expiresIn * 1000L)
            refreshToken?.let { prefs[REFRESH_TOKEN_KEY] = it }
        }
    }

    suspend fun clearTokens() {
        dataStore.edit { prefs ->
            prefs.remove(ACCESS_TOKEN_KEY)
            prefs.remove(EXPIRES_AT_KEY)
            prefs.remove(REFRESH_TOKEN_KEY)
        }
    }
}
