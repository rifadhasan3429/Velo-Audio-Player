package com.velo.audio.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class VeloIconType {
    LIBRARY_GRID, EQ_BARS, SEARCH, MENU_LINES,
    PLAY, PAUSE, NEXT, PREV, SHUFFLE, REPEAT,
    FOLDER, MUSIC_NOTE, DISC, MIC, GUITAR, PLAYLIST, QUEUE, SETTINGS
}

@Composable
fun PastelCutoutBadge(
    badgeColor: Color,
    iconType: VeloIconType,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(badgeColor),
        contentAlignment = Alignment.Center
    ) {
        VeloVectorIcon(
            type = iconType,
            tint = Color(0xFF0E1015),
            size = size * 0.52f
        )
    }
}

@Composable
fun VeloVectorIcon(
    type: VeloIconType,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = Stroke(width = w * 0.11f, cap = StrokeCap.Round)

        when (type) {
            VeloIconType.LIBRARY_GRID -> {
                val r = w * 0.16f
                drawCircle(tint, r, Offset(w * 0.30f, h * 0.30f))
                drawCircle(tint, r, Offset(w * 0.70f, h * 0.30f))
                drawCircle(tint, r, Offset(w * 0.30f, h * 0.70f))
                drawCircle(tint, r, Offset(w * 0.70f, h * 0.70f))
            }
            VeloIconType.EQ_BARS -> {
                drawRoundRect(tint, Offset(w * 0.18f, h * 0.45f), Size(w * 0.15f, h * 0.40f), CornerRadius(6f))
                drawRoundRect(tint, Offset(w * 0.425f, h * 0.18f), Size(w * 0.15f, h * 0.67f), CornerRadius(6f))
                drawRoundRect(tint, Offset(w * 0.67f, h * 0.34f), Size(w * 0.15f, h * 0.51f), CornerRadius(6f))
            }
                        VeloIconType.SEARCH -> {
                drawCircle(tint, w * 0.28f, Offset(w * 0.44f, h * 0.44f), style = stroke)
                drawLine(tint, Offset(w * 0.65f, h * 0.65f), Offset(w * 0.85f, h * 0.85f), stroke.width, StrokeCap.Round)
            }
            VeloIconType.MENU_LINES -> {
                drawLine(tint, Offset(w * 0.18f, h * 0.28f), Offset(w * 0.82f, h * 0.28f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.18f, h * 0.50f), Offset(w * 0.82f, h * 0.50f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.18f, h * 0.72f), Offset(w * 0.82f, h * 0.72f), stroke.width, StrokeCap.Round)
            }
            VeloIconType.PLAY -> {
                val p = Path().apply {
                    moveTo(w * 0.28f, h * 0.20f)
                    lineTo(w * 0.82f, h * 0.50f)
                    lineTo(w * 0.28f, h * 0.80f)
                    close()
                }
                drawPath(p, tint)
            }
            VeloIconType.PAUSE -> {
                drawRoundRect(tint, Offset(w * 0.26f, h * 0.22f), Size(w * 0.17f, h * 0.56f), CornerRadius(8f))
                drawRoundRect(tint, Offset(w * 0.57f, h * 0.22f), Size(w * 0.17f, h * 0.56f), CornerRadius(8f))
            }
            VeloIconType.NEXT -> {
                val p1 = Path().apply { moveTo(w * 0.18f, h * 0.24f); lineTo(w * 0.54f, h * 0.50f); lineTo(w * 0.18f, h * 0.76f); close() }
                val p2 = Path().apply { moveTo(w * 0.50f, h * 0.24f); lineTo(w * 0.86f, h * 0.50f); lineTo(w * 0.50f, h * 0.76f); close() }
                drawPath(p1, tint); drawPath(p2, tint)
            }
            VeloIconType.PREV -> {
                val p1 = Path().apply { moveTo(w * 0.82f, h * 0.24f); lineTo(w * 0.46f, h * 0.50f); lineTo(w * 0.82f, h * 0.76f); close() }
                val p2 = Path().apply { moveTo(w * 0.50f, h * 0.24f); lineTo(w * 0.14f, h * 0.50f); lineTo(w * 0.50f, h * 0.76f); close() }
                drawPath(p1, tint); drawPath(p2, tint)
            }
            VeloIconType.FOLDER -> {
                val p = Path().apply {
                    moveTo(w * 0.14f, h * 0.28f)
                    lineTo(w * 0.42f, h * 0.28f)
                    lineTo(w * 0.50f, h * 0.36f)
                    lineTo(w * 0.86f, h * 0.36f)
                    lineTo(w * 0.86f, h * 0.76f)
                    lineTo(w * 0.14f, h * 0.76f)
                    close()
                }
                drawPath(p, tint)
            }
            VeloIconType.MUSIC_NOTE, VeloIconType.GUITAR -> {
                drawCircle(tint, w * 0.16f, Offset(w * 0.38f, h * 0.72f))
                drawLine(tint, Offset(w * 0.50f, h * 0.72f), Offset(w * 0.50f, h * 0.22f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.50f, h * 0.22f), Offset(w * 0.74f, h * 0.32f), stroke.width, StrokeCap.Round)
            }
            VeloIconType.DISC -> {
                drawCircle(tint, w * 0.36f, Offset(w * 0.50f, h * 0.50f), style = Stroke(width = w * 0.18f))
                drawCircle(tint, w * 0.08f, Offset(w * 0.50f, h * 0.50f))
            }
            VeloIconType.MIC -> {
                drawRoundRect(tint, Offset(w * 0.36f, h * 0.18f), Size(w * 0.28f, h * 0.42f), CornerRadius(20f))
                drawLine(tint, Offset(w * 0.50f, h * 0.62f), Offset(w * 0.50f, h * 0.82f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.34f, h * 0.82f), Offset(w * 0.66f, h * 0.82f), stroke.width, StrokeCap.Round)
            }
            else -> {
                drawLine(tint, Offset(w * 0.20f, h * 0.32f), Offset(w * 0.80f, h * 0.32f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.20f, h * 0.50f), Offset(w * 0.80f, h * 0.50f), stroke.width, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.20f, h * 0.68f), Offset(w * 0.62f, h * 0.68f), stroke.width, StrokeCap.Round)
            }
        }
    }
}
