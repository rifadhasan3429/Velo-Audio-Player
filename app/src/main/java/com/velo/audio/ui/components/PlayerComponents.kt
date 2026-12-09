package com.velo.audio.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.model.VeloTrack

@Composable
fun VeloArtworkCard(
    track: VeloTrack,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    iconScale: Float = 0.36f
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                Brush.linearGradient(
                    colors = listOf(track.dominantColor, track.secondaryColor, Color(0xFF111318))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        BoxWithConstraints(contentAlignment = Alignment.Center) {
            val iconSize = maxWidth * iconScale
            VeloVectorIcon(
                type = VeloIconType.MUSIC_NOTE,
                tint = Color.White.copy(alpha = 0.85f),
                size = iconSize
            )
        }
    }
}

@Composable
fun PillBadge(
    text: String,
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 12f,
    bold: Boolean = false
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xD9111216))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = fontSizeSp.sp,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1
        )
    }
}
@Composable
fun HeroWaveformTransport(
    waveform: List<Float>,
    progress: Float,
    isPlaying: Boolean,
    onSeek: (Float) -> Unit,
    onPlayPause: () -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(84.dp)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    onSeek((offset.x / size.width).coerceIn(0f, 1f))
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures { change, _ ->
                    change.consume()
                    onSeek((change.position.x / size.width).coerceIn(0f, 1f))
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp)) {
            val count = waveform.size
            val gap = 4.dp.toPx()
            val barWidth = ((size.width - gap * (count - 1)) / count).coerceAtLeast(2f)
            waveform.forEachIndexed { idx, amp ->
                val ratio = idx.toFloat() / count
                val barHeight = size.height * amp.coerceIn(0.18f, 0.92f)
                val barColor = if (ratio <= progress) Color.White else Color.White.copy(alpha = 0.28f)
                drawRoundRect(
                    color = barColor,
                    topLeft = Offset(idx * (barWidth + gap), (size.height - barHeight) / 2f),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(barWidth / 2f)
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            CircleControlBtn(size = 48.dp, onClick = onPrev) {
                VeloVectorIcon(VeloIconType.PREV, Color.White, size = 20.dp)
            }
            CircleControlBtn(size = 68.dp, onClick = onPlayPause) {
                VeloVectorIcon(
                    if (isPlaying) VeloIconType.PAUSE else VeloIconType.PLAY,
                    Color.White,
                    size = 28.dp
                )
            }
            CircleControlBtn(size = 48.dp, onClick = onNext) {
                VeloVectorIcon(VeloIconType.NEXT, Color.White, size = 20.dp)
            }
        }
    }
}

@Composable
fun CircleControlBtn(
    size: Dp,
    onClick: () -> Unit,
    bgColor: Color = Color(0xE614161B),
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(bgColor)
            .pointerInput(Unit) { detectTapGestures { onClick() } },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
@Composable
fun ThreeDotCircleButton() {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0xCC16181F)),
        contentAlignment = Alignment.Center
    ) {
        Text("⋮", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}
