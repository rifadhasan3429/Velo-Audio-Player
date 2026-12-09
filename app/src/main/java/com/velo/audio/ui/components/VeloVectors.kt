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
            
