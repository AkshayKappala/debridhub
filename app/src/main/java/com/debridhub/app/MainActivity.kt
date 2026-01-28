package com.debridhub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.debridhub.app.di.AppContainer
import com.debridhub.app.ui.navigation.Screen
import com.debridhub.app.ui.screens.downloads.DownloadsScreen
import com.debridhub.app.ui.screens.downloads.DownloadsViewModel
import com.debridhub.app.ui.screens.login.LoginScreen
import com.debridhub.app.ui.screens.login.LoginViewModel
import com.debridhub.app.ui.screens.profile.ProfileScreen
import com.debridhub.app.ui.screens.profile.ProfileViewModel
import com.debridhub.app.ui.screens.torrents.TorrentsScreen
import com.debridhub.app.ui.screens.torrents.TorrentsViewModel
import com.debridhub.app.ui.theme.DebridHubTheme

val LocalAppContainer = compositionLocalOf<AppContainer?> { null }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val container = (applicationContext as RealDebridApp).container
            DebridHubTheme {
                CompositionLocalProvider(LocalAppContainer provides container) {
                    MyApplicationApp()
                }
            }
        }
    }
}

@Composable
fun MyApplicationApp() {
    val container = LocalAppContainer.current ?: return
    val navController = rememberNavController()
    val isLoggedIn by container.authRepository.isLoggedIn().collectAsState(initial = false)
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.TORRENTS) }

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            navController.navigate(Screen.Torrents.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        } else {
            navController.navigate(Screen.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            if (isLoggedIn) {
                AppDestinations.entries.forEach {
                    item(
                        icon = {
                            Icon(
                                it.icon,
                                contentDescription = it.label
                            )
                        },
                        label = { Text(it.label) },
                        selected = it == currentDestination,
                        onClick = {
                            currentDestination = it
                            navController.navigate(it.route) {
                                popUpTo(Screen.Torrents.route)
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    viewModel = viewModel { LoginViewModel(container.authRepository) },
                    onLoginSuccess = {
                        navController.navigate(Screen.Torrents.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Torrents.route) {
                currentDestination = AppDestinations.TORRENTS
                TorrentsScreen(
                    viewModel = viewModel { TorrentsViewModel(container.torrentRepository) },
                    onNavigateToDetail = { torrentId ->
                        navController.navigate(Screen.TorrentDetail.createRoute(torrentId))
                    },
                    onNavigateToAddTorrent = {
                        navController.navigate(Screen.AddTorrent.route)
                    }
                )
            }

            composable(Screen.Downloads.route) {
                currentDestination = AppDestinations.DOWNLOADS
                DownloadsScreen(
                    viewModel = viewModel { DownloadsViewModel(container.downloadRepository) },
                    onPlayVideo = { videoId, videoUrl, videoTitle ->
                        navController.navigate(Screen.Player.createRoute(videoId, videoUrl, videoTitle))
                    }
                )
            }

            composable(Screen.Profile.route) {
                currentDestination = AppDestinations.PROFILE
                ProfileScreen(
                    viewModel = viewModel { ProfileViewModel(container.userRepository, container.authRepository) },
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
    val route: String
) {
    TORRENTS("Torrents", Icons.Default.Home, "torrents"),
    DOWNLOADS("Downloads", Icons.Default.Favorite, "downloads"),
    PROFILE("Profile", Icons.Default.AccountBox, "profile"),
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AppNavigationPreview() {
    DebridHubTheme {
        var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.TORRENTS) }

        NavigationSuiteScaffold(
            navigationSuiteItems = {
                AppDestinations.entries.forEach {
                    item(
                        icon = {
                            Icon(
                                it.icon,
                                contentDescription = it.label
                            )
                        },
                        label = { Text(it.label) },
                        selected = it == currentDestination,
                        onClick = { currentDestination = it }
                    )
                }
            }
        ) {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(
                        text = "${currentDestination.label} Screen",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }
        }
    }
}