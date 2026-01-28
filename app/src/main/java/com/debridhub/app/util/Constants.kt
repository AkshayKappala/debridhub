package com.debridhub.app.util

object Constants {
    const val BASE_URL = "https://api.real-debrid.com/rest/1.0/"
    const val AUTH_URL = "https://api.real-debrid.com/oauth/v2/"

    const val CLIENT_ID = "X245A4XAIBGVM"

    const val DEVICE_CODE_POLL_INTERVAL = 5000L
    const val DEVICE_CODE_TIMEOUT = 300000L

    const val DATABASE_NAME = "real_debrid_db"
    const val DATASTORE_NAME = "real_debrid_prefs"

    const val PLAYBACK_RESUME_THRESHOLD = 0.9f
    const val PLAYBACK_SAVE_INTERVAL = 5000L
}

object PlayerType {
    const val EMBEDDED = "embedded"
    const val EXTERNAL_VLC = "vlc"
    const val EXTERNAL_MX = "mx_player"
    const val EXTERNAL_CHOOSER = "chooser"
}
