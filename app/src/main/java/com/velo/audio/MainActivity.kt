package com.velo.audio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.velo.audio.model.VeloMockData
import com.velo.audio.ui.components.VeloBottomNavBar
import com.velo.audio.ui.components.VeloMiniPlayerCard
import com.velo.audio.ui.screens.*
import com.velo.audio.ui.theme.VeloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by remember { mutableStateOf(true) }
            VeloTheme(darkTheme = isDarkTheme) {
                VeloRootApp(isDarkTheme = isDarkTheme, onToggleTheme = { isDarkTheme = it })
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun VeloRootApp(isDarkTheme: Boolean, onToggleTheme: (Boolean) -> Unit) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var isPlaying by remember { mutableStateOf(true) }
    var progress by remember { mutableFloatStateOf(0.18f) }
    var isPlayerExpanded by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var librarySubScreen by remember { mutableStateOf<String?>(null) }
    var showMenuSheet by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }

    val currentTrack = VeloMockData.sampleTracks[currentIndex]

    BackHandler(enabled = showSettings || showMenuSheet || isPlayerExpanded || librarySubScreen != null) {
        when {
            showSettings -> showSettings = false
            showMenuSheet -> showMenuSheet = false
            isPlayerExpanded -> isPlayerExpanded = false
            librarySubScreen != null -> librarySubScreen = null
        }
    }

    SharedTransitionLayout {
        Box(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(targetState = isPlayerExpanded, label = "player_morph") { expanded ->
                if (expanded) {
                    NowPlayingScreen(
                        track = currentTrack,
                        isPlaying = isPlaying,
                        progress = progress,
                        sharedTransitionScope = this@SharedTransitionLayout,
                        animatedVisibilityScope = this,
                        onTogglePlay = { isPlaying = !isPlaying },
                        onSeek = { progress = it },
                        onNext = { currentIndex = (currentIndex + 1) % VeloMockData.sampleTracks.size },
                        onPrev = { currentIndex = (currentIndex - 1 + VeloMockData.sampleTracks.size) % VeloMockData.sampleTracks.size },
                        onCollapseToMini = { isPlayerExpanded = false },
                        onSwipeUpToList = { isPlayerExpanded = false; selectedTab = 0; librarySubScreen = "All Songs" },
                        onBottomTabSelect = { tab ->
                            isPlayerExpanded = false
                            if (tab == 3) showMenuSheet = true else selectedTab = tab
                        }
                    )
                } else {
                    Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                        when (selectedTab) {
                            0 -> when (librarySubScreen) {
                                null -> LibraryHomeScreen(onOpenCategory = { librarySubScreen = it })
                                "Folders" -> FoldersGridScreen(onBack = { librarySubScreen = null }, onOpenFolder = { librarySubScreen = it })
                                else -> AllSongsListScreen(
                                    title = librarySubScreen ?: "All Songs",
                                    tracks = VeloMockData.sampleTracks,
                                    sharedTransitionScope = this@SharedTransitionLayout,
                                    animatedVisibilityScope = this@AnimatedContent,
                                    onBack = { librarySubScreen = null },
                                    onSelectTrack = { t -> currentIndex = VeloMockData.sampleTracks.indexOf(t); isPlaying = true; isPlayerExpanded = true }
                                )
                            }
                            1 -> EqualizerScreen()
                            2 -> VeloSearchScreen(onSelectTrack = { t -> currentIndex = VeloMockData.sampleTracks.indexOf(t); isPlayerExpanded = true })
                        }

                        if (showMenuSheet) VeloBottomMenuSheet(onOpenSettings = { showMenuSheet = false; showSettings = true }, onOpenPlayer = { showMenuSheet = false; isPlayerExpanded = true }, onDismiss = { showMenuSheet = false })

                        Column(modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding()) {
                            VeloMiniPlayerCard(track = currentTrack, isPlaying = isPlaying, progress = progress, sharedTransitionScope = this@SharedTransitionLayout, animatedVisibilityScope = this@AnimatedContent, onExpandPlayer = { isPlayerExpanded = true }, onTogglePlay = { isPlaying = !isPlaying })
                            VeloBottomNavBar(selectedTab = if (showMenuSheet) 3 else selectedTab, onTabSelect = { if (it == 3) showMenuSheet = !showMenuSheet else { showMenuSheet = false; selectedTab = it } })
                        }
                    }
                }
            }
            if (showSettings) VeloSettingsScreen(isDarkTheme = isDarkTheme, onToggleTheme = onToggleTheme, onClose = { showSettings = false })
        }
    }
}
