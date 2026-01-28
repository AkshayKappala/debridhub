package com.debridhub.app.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.debridhub.app.util.PlayerType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PreferencesManager(private val dataStore: DataStore<Preferences>) {

    private val PLAYER_TYPE_KEY = stringPreferencesKey("player_type")
    private val SUBTITLE_LANGUAGE_KEY = stringPreferencesKey("subtitle_language")

    val playerType: Flow<String> = dataStore.data.map { prefs ->
        prefs[PLAYER_TYPE_KEY] ?: PlayerType.EMBEDDED
    }

    val subtitleLanguage: Flow<String> = dataStore.data.map { prefs ->
        prefs[SUBTITLE_LANGUAGE_KEY] ?: "en"
    }

    suspend fun setPlayerType(playerType: String) {
        dataStore.edit { prefs ->
            prefs[PLAYER_TYPE_KEY] = playerType
        }
    }

    suspend fun setSubtitleLanguage(language: String) {
        dataStore.edit { prefs ->
            prefs[SUBTITLE_LANGUAGE_KEY] = language
        }
    }
}
