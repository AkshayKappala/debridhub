package com.debridhub.app.ui.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Torrents : Screen("torrents")
    data object TorrentDetail : Screen("torrent/{torrentId}") {
        fun createRoute(torrentId: String) = "torrent/$torrentId"
    }
    data object AddTorrent : Screen("add_torrent")
    data object Downloads : Screen("downloads")
    data object Player : Screen("player/{videoId}/{videoUrl}/{videoTitle}") {
        fun createRoute(videoId: String, videoUrl: String, videoTitle: String): String {
            return "player/${Uri.encode(videoId)}/${Uri.encode(videoUrl)}/${Uri.encode(videoTitle)}"
        }
    }
    data object WatchHistory : Screen("history")
    data object Profile : Screen("profile")
}
