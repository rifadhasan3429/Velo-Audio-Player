package com.velo.audio.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.ui.components.PillBadge
import com.velo.audio.ui.components.ThreeDotCircleButton
import com.velo.audio.ui.components.VeloIconType
import com.velo.audio.ui.components.VeloVectorIcon
import com.velo.audio.ui.theme.LocalVeloColors
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun EqualizerScreen() {
    val colors = LocalVeloColors.current
    val bands = listOf("31", "62", "125", "250", "500", "1K", "2K", "4K", "8K", "16K")
    val bandValues = remember { mutableStateListOf(0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f) }
    var preamp by remember { mutableFloatStateOf(0.5f) }
    var eqEnabled by remember { mutableStateOf(true) }
    var toneEnabled by remember { mutableStateOf(true) }
    var limitEnabled by remember { mutableStateOf(true) }
    var bassValue by remember { mutableFloatStateOf(0.25f) }
    var trebleValue by remember { mutableFloatStateOf(0.25f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (colors.isDark) Brush.verticalGradient(listOf(Color(0xFF15292E), Color(0xFF0A0B0E), Color(0xFF0A0B0E)))
                else Brush.verticalGradient(listOf(Color(0xFFDCEBF0), colors.background))
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(colors.surfacePill).padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            VeloVectorIcon(VeloIconType.EQ_BARS, colors.textPrimary, size = 22.dp)
            VeloVectorIcon(VeloIconType.DISC, colors.textSecondary, size = 22.dp)
            VeloVectorIcon(VeloIconType.MUSIC_NOTE, colors.textSecondary, size = 22.dp)
        }

        Row(modifier = Modifier.fillMaxWidth().height(235.dp), verticalAlignment = Alignment.CenterVertically) {
            EqNeonSliderColumn(label = "Preamp", value = preamp, isPreamp = true, onValueChange = { preamp = it })
            Spacer(Modifier.width(10.dp))
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                bands.forEachIndexed { idx, freq ->
                    EqNeonSliderColumn(label = freq, value = bandValues[idx], isPreamp = false, onValueChange = { bandValues[idx] = it })
                }
            }
        }
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PillBadge(text = "NO DVC  ${if (eqEnabled) "EQ 10" else "EQ OFF"}  ${if (toneEnabled) "TON" else ""}  ${if (limitEnabled) "LMT" else ""}", fontSizeSp = 10f, bold = true)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                EqTogglePill("Equ", eqEnabled) { eqEnabled = !eqEnabled }
                Box(modifier = Modifier.weight(1f).padding(horizontal = 12.dp).clip(RoundedCornerShape(20.dp)).background(colors.surfacePill).padding(vertical = 9.dp), contentAlignment = Alignment.Center) {
                    Text("Preset", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                ThreeDotCircleButton()
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                EqTogglePill("Tone", toneEnabled) { toneEnabled = !toneEnabled }
                EqTogglePill("Limit", limitEnabled) { limitEnabled = !limitEnabled }
            }
            RotaryToneKnob(label = "Bass", value = bassValue, onChange = { bassValue = it })
            RotaryToneKnob(label = "Treble", value = trebleValue, onChange = { trebleValue = it })
        }
    }
}

@Composable
private fun EqNeonSliderColumn(label: String, value: Float, isPreamp: Boolean, onValueChange: (Float) -> Unit) {
    val colors = LocalVeloColors.current
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(42.dp)) {
        Box(
            modifier = Modifier.width(34.dp).height(180.dp).pointerInput(Unit) {
                detectVerticalDragGestures { change, _ ->
                    change.consume()
                    onValueChange((1f - (change.position.y / size.height)).coerceIn(0f, 1f))
                }
            },
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val thumbY = size.height * (1f - value)
                drawLine(Color(0xFF2B313B), Offset(size.width / 2f, 12f), Offset(size.width / 2f, thumbY), 6f, StrokeCap.Round)
                drawLine(if (isPreamp) Color(0xFF556070) else Color(0xFF00FF66), Offset(size.width / 2f, thumbY), Offset(size.width / 2f, size.height - 12f), if (isPreamp) 6f else 10f, StrokeCap.Round)
                drawRoundRect(Color(0xFF1A1D24), Offset(4f, thumbY - 14f), androidx.compose.ui.geometry.Size(size.width - 8f, 28f), androidx.compose.ui.geometry.CornerRadius(14f))
                drawLine(Color.White, Offset(size.width * 0.35f, thumbY), Offset(size.width * 0.65f, thumbY), 4f, StrokeCap.Round)
            }
        }
        Text(label, color = colors.textPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text(String.format("%.1f", (value - 0.5f) * 30f), color = colors.textSecondary, fontSize = 10.sp)
    }
}

@Composable
private fun EqTogglePill(label: String, active: Boolean, onClick: () -> Unit) {
    val colors = LocalVeloColors.current
    Box(
        modifier = Modifier.clip(RoundedCornerShape(18.dp)).background(if (active) colors.surfacePill else colors.surfacePillDimmed).clickable { onClick() }.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(label, color = if (active) colors.textPrimary else colors.textSecondary, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}

@Composable
private fun RotaryToneKnob(label: String, value: Float, onChange: (Float) -> Unit) {
    val colors = LocalVeloColors.current
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(horizontalAlignment = Alignment.End) {
            Text(label, color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text("${(value * 100).toInt()}%", color = colors.textSecondary, fontSize = 11.sp)
        }
        Box(
            modifier = Modifier.size(68.dp).clip(CircleShape).background(Color(0xFF15181F)).pointerInput(Unit) {
                detectVerticalDragGestures { change, drag ->
                    change.consume()
                    onChange((value - drag / 220f).coerceIn(0f, 1f))
                }
            },
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val angle = Math.toRadians((135.0 + value * 270.0))
                val r = size.minDimension * 0.32f
                drawLine(Color.White, center, Offset(center.x + (r * cos(angle)).toFloat(), center.y + (r * sin(angle)).toFloat()), 6f, StrokeCap.Round)
            }
        }
    }
}
