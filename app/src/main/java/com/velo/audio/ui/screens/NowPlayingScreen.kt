package com.velo.audio.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.model.VeloTrack
import com.velo.audio.ui.components.*
import com.velo.audio.ui.theme.VeloMotion
import kotlin.math.abs

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NowPlayingScreen(
    track: VeloTrack,
    isPlaying: Boolean,
    progress: Float,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onTogglePlay: () -> Unit,
    onSeek: (Float) -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onCollapseToMini: () -> Unit,
    onSwipeUpToList: () -> Unit,
    onBottomTabSelect: (Int) -> Unit
) {
    var dragX by remember { mutableFloatStateOf(0f) }
    var dragY by remember { mutableFloatStateOf(0f) }
    val animX by animateFloatAsState(dragX, VeloMotion.colorOsSpring(), label = "dx")
    val animY by animateFloatAsState(dragY, VeloMotion.colorOsSpring(), label = "dy")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(track.dominantColor, track.secondaryColor, Color(0xFF0A0B0E))
                )
            )
            .pointerInput(track.id) {
                detectDragGestures(
                    onDragEnd = {
                        if (abs(dragX) > abs(dragY)) {
                            if (dragX < -110f) onNext() else if (dragX > 110f) onPrev()
                        } else {
                            if (dragY > 130f) onCollapseToMini()
                            else if (dragY < -130f) onSwipeUpToList()
                        }
                        dragX = 0f; dragY = 0f
                    },
                    onDragCancel = { dragX = 0f; dragY = 0f }
                ) { change, amount ->
                    change.consume()
                    dragX += amount.x * 0.65f
                    dragY += amount.y * 0.65f
                }
            }
    ) {
              Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            with(sharedTransitionScope) {
                AnimatedContent(targetState = track, label = "art_morph") { currentTrack ->
                    VeloArtworkCard(
                        track = currentTrack,
                        cornerRadius = 20.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .graphicsLayer {
                                translationX = animX
                                translationY = animY.coerceAtLeast(0f)
                            }
                            .sharedElement(
                                rememberSharedContentState(key = "art_${currentTrack.id}"),
                                animatedVisibilityScope = animatedVisibilityScope,
                                boundsTransform = { _, _ -> VeloMotion.morphBoundsSpring() }
                            )
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PillBadge(text = track.title, fontSizeSp = 17f, bold = true)
                PillBadge(text = track.artist, fontSizeSp = 13f)

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(Color(0xCC16181E)).padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Text("👍", fontSize = 15.sp)
                        Text("👎", fontSize = 15.sp)
                    }
                    CircleControlBtn(size = 38.dp, onClick = {}) {
                        Text("⋮", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                HeroWaveformTransport(
                    waveform = track.waveform,
                    progress = progress,
                    isPlaying = isPlaying,
                    onSeek = onSeek,
                    onPlayPause = onTogglePlay,
                    onNext = onNext,
                    onPrev = onPrev
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    PillBadge(text = "0:03", fontSizeSp = 11f)
                    PillBadge(text = track.durationText, fontSizeSp = 11f)
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                PillBadge(text = track.audioSpec, fontSizeSp = 10f, bold = true)
                VeloBottomNavBar(selectedTab = -1, onTabSelect = onBottomTabSelect)
            }
        }
    }
}
