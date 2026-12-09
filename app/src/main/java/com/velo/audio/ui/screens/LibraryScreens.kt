package com.velo.audio.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.model.VeloMockData
import com.velo.audio.model.VeloTrack
import com.velo.audio.ui.components.*
import com.velo.audio.ui.theme.LocalVeloColors
import com.velo.audio.ui.theme.VeloMotion

data class LibraryCategory(val name: String, val color: Color, val icon: VeloIconType, val sub: String = "")

private val libraryCategories = listOf(
    LibraryCategory("All Songs", Color(0xFF8B62B8), VeloIconType.MUSIC_NOTE),
    LibraryCategory("Folders", Color(0xFF4B7BB8), VeloIconType.FOLDER),
    LibraryCategory("Folders Hierarchy", Color(0xFF4769B0), VeloIconType.FOLDER),
    LibraryCategory("Albums", Color(0xFF5D539C), VeloIconType.DISC),
    LibraryCategory("Artists", Color(0xFF6B5C82), VeloIconType.MIC),
    LibraryCategory("Album Artists", Color(0xFF596A85), VeloIconType.MIC),
    LibraryCategory("Genres", Color(0xFF8C5A7C), VeloIconType.GUITAR),
    LibraryCategory("Years", Color(0xFF4A8C96), VeloIconType.DISC),
    LibraryCategory("Composers", Color(0xFF4F8A68), VeloIconType.MUSIC_NOTE),
    LibraryCategory("Playlists", Color(0xFF8C7154), VeloIconType.PLAYLIST),
    LibraryCategory("Streams", Color(0xFF548A5E), VeloIconType.DISC),
    LibraryCategory("Queue", Color(0xFF878048), VeloIconType.QUEUE, "empty"),
    LibraryCategory("Bookmarks", Color(0xFF4669A8), VeloIconType.PLAYLIST),
    LibraryCategory("Most Played", Color(0xFF7D6CA8), VeloIconType.PLAY),
    LibraryCategory("Top Rated", Color(0xFF5C7D68), VeloIconType.PLAY),
    LibraryCategory("Low Rated", Color(0xFF5C6978), VeloIconType.PLAY),
    LibraryCategory("Recently Played", Color(0xFF5B69A8), VeloIconType.PLAY),
    LibraryCategory("Recently Added", Color(0xFF5C8A6B), VeloIconType.MUSIC_NOTE)
)

@Composable
fun LibraryHomeScreen(
    onOpenCategory: (String) -> Unit
) {
    val colors = LocalVeloColors.current
    val listState = rememberLazyListState()
    val isScrolled by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 60 } }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (colors.isDark) Brush.verticalGradient(listOf(Color(0xFF281938), Color(0xFF0A0B0E), Color(0xFF0A0B0E)))
                else Brush.verticalGradient(listOf(Color(0xFFE6DFF0), colors.background))
            )
    ) {
              LazyColumn(
            state = listState,
            contentPadding = PaddingValues(top = 16.dp, bottom = 140.dp, start = 18.dp, end = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Library", color = colors.textPrimary, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    ThreeDotCircleButton()
                }
            }
            items(libraryCategories, key = { it.name }) { cat ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onOpenCategory(cat.name) }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PastelCutoutBadge(badgeColor = cat.color, iconType = cat.icon, size = 44.dp)
                    Spacer(Modifier.width(16.dp))
                    Text(cat.name, color = colors.textPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    if (cat.sub.isNotEmpty()) {
                        Spacer(Modifier.width(8.dp))
                        Text(cat.sub, color = colors.textSecondary, fontSize = 13.sp)
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = isScrolled,
            modifier = Modifier.align(Alignment.BottomEnd).padding(end = 18.dp, bottom = 148.dp)
        ) {
            ThreeDotCircleButton()
        }
    }
}

@Composable
fun ThreeDotCircleButton() {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0xCC16181F))
            .border(1.dp, Color(0x44FFFFFF), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("⋮", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun FoldersGridScreen(
    onBack: () -> Unit,
    onOpenFolder: (String) -> Unit
) {
    val colors = LocalVeloColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (colors.isDark) Brush.verticalGradient(listOf(Color(0xFF132D36), Color(0xFF0A0B0E)))
                else Brush.verticalGradient(listOf(Color(0xFFD9EEF2), colors.background))
            )
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        SubScreenTopHeader(title = "Folders", badgeColor = Color(0xFF4B7BB8), icon = VeloIconType.FOLDER, onBack = onBack)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 140.dp)
        ) {
            items(VeloMockData.sampleFolders) { folder ->
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.linearGradient(listOf(folder.primaryColor, folder.secondaryColor)))
                        .clickable { onOpenFolder(folder.name) }
                        .padding(10.dp)
                ) {
                    Column(modifier = Modifier.align(Alignment.BottomStart), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        PillBadge(text = folder.name, fontSizeSp = 13f, bold = true)
                        PillBadge(text = folder.storageLabel, fontSizeSp = 10f)
                    }
                }
            }
        }
    }
}
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AllSongsListScreen(
    title: String,
    tracks: List<VeloTrack>,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onBack: () -> Unit,
    onSelectTrack: (VeloTrack) -> Unit
) {
    val colors = LocalVeloColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (colors.isDark) Brush.verticalGradient(listOf(Color(0xFF281938), Color(0xFF0A0B0E)))
                else Brush.verticalGradient(listOf(Color(0xFFE6DFF0), colors.background))
            )
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        SubScreenTopHeader(title = title, badgeColor = Color(0xFF8B62B8), icon = VeloIconType.MUSIC_NOTE, onBack = onBack)
        LazyColumn(
            contentPadding = PaddingValues(top = 12.dp, bottom = 140.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tracks, key = { it.id }) { track ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectTrack(track) }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    with(sharedTransitionScope) {
                        VeloArtworkCard(
                            track = track,
                            cornerRadius = 12.dp,
                            modifier = Modifier
                                .size(58.dp)
                                .sharedElement(
                                    rememberSharedContentState(key = "art_${track.id}"),
                                    animatedVisibilityScope = animatedVisibilityScope,
                                    boundsTransform = { _, _ -> VeloMotion.morphBoundsSpring() }
                                )
                        )
                    }
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text(track.title, color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(track.artist, color = colors.textSecondary, fontSize = 13.sp, maxLines = 1)
                        Text("𝄞 ${track.durationText}  |  ${track.formatBadge}", color = colors.textSecondary, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SubScreenTopHeader(title: String, badgeColor: Color, icon: VeloIconType, onBack: () -> Unit) {
    val colors = LocalVeloColors.current
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(colors.surfacePill)
                .clickable { onBack() }
                .padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            Text("↰  Library", color = colors.textPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            PastelCutoutBadge(badgeColor = badgeColor, iconType = icon, size = 40.dp)
            Spacer(Modifier.width(12.dp))
            Text(title, color = colors.textPrimary, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("🔀", "▶", "🔍", "Select").forEach { label ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(colors.surfacePill)
                            .padding(horizontal = 14.dp, vertical = 7.dp)
                    ) {
                        Text(label, color = colors.textPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            ThreeDotCircleButton()
        }
    }
}
