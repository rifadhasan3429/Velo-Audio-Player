package com.velo.audio.ui.components

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.model.VeloTrack
import com.velo.audio.ui.theme.LocalVeloColors
import com.velo.audio.ui.theme.VeloMotion

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun VeloMiniPlayerCard(
    track: VeloTrack,
    isPlaying: Boolean,
    progress: Float,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onExpandPlayer: () -> Unit,
    onTogglePlay: () -> Unit
) {
    val colors = LocalVeloColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
            .background(if (colors.isDark) Color(0xFF14161C) else Color(0xFFE7EBF2))
            .clickable { onExpandPlayer() }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            with(sharedTransitionScope) {
                VeloArtworkCard(
                    track = track,
                    cornerRadius = 10.dp,
                    modifier = Modifier
                        .size(44.dp)
                        .sharedElement(
                            rememberSharedContentState(key = "art_${track.id}"),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = { _, _ -> VeloMotion.morphBoundsSpring() }
                        )
                )
            }
            Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(track.title, color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(track.artist, color = colors.textSecondary, fontSize = 12.sp, maxLines = 1)
            }
            CircleControlBtn(size = 38.dp, bgColor = Color.Transparent, onClick = onTogglePlay) {
                VeloVectorIcon(if (isPlaying) VeloIconType.PAUSE else VeloIconType.PLAY, colors.textPrimary, size = 22.dp)
            }
        }
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(3.dp).clip(RoundedCornerShape(2.dp)),
            color = colors.textPrimary,
            trackColor = colors.textSecondary.copy(alpha = 0.25f)
        )
    }
}

@Composable
fun VeloBottomNavBar(selectedTab: Int, onTabSelect: (Int) -> Unit) {
    val tabs = listOf(VeloIconType.LIBRARY_GRID, VeloIconType.EQ_BARS, VeloIconType.SEARCH, VeloIconType.MENU_LINES)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xE6121419))
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        tabs.forEachIndexed { index, icon ->
            val tint = if (selectedTab == index) Color.White else Color(0xFF6B7280)
            Box(modifier = Modifier.clickable { onTabSelect(index) }.padding(8.dp)) {
                VeloVectorIcon(type = icon, tint = tint, size = 24.dp)
            }
        }
    }
}
