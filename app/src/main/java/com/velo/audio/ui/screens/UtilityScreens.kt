package com.velo.audio.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.velo.audio.model.VeloMockData
import com.velo.audio.model.VeloTrack
import com.velo.audio.ui.components.*
import com.velo.audio.ui.theme.LocalVeloColors

@Composable
fun VeloSearchScreen(onSelectTrack: (VeloTrack) -> Unit) {
    val colors = LocalVeloColors.current
    var query by remember { mutableStateOf("") }
    var selectedChip by remember { mutableStateOf("All") }
    val chips = listOf("All", "Albums", "Artists", "Album Artists", "Folders")
    val filtered = remember(query) {
        if (query.isBlank()) emptyList()
        else VeloMockData.sampleTracks.filter { it.title.contains(query, true) || it.folder.contains(query, true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (colors.isDark) Brush.verticalGradient(listOf(Color(0xFF161B26), Color(0xFF0A0B0E))) else Brush.verticalGradient(listOf(Color(0xFFE3E8F2), colors.background)))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Search", color = colors.textSecondary) },
            leadingIcon = { VeloVectorIcon(VeloIconType.SEARCH, colors.textPrimary, size = 20.dp) },
            trailingIcon = {
                if (query.isNotEmpty()) Text("✕", color = colors.textPrimary, modifier = Modifier.clickable { query = "" }.padding(8.dp))
            },
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = colors.surfacePill, focusedContainerColor = colors.surfacePill, unfocusedBorderColor = Color.Transparent, focusedBorderColor = Color.Transparent, focusedTextColor = colors.textPrimary, unfocusedTextColor = colors.textPrimary),
            modifier = Modifier.fillMaxWidth()
        )

        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            chips.forEach { chip ->
                val active = selectedChip == chip
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(18.dp)).background(if (active) Color(0xFF333A48) else colors.surfacePill).clickable { selectedChip = chip }.padding(horizontal = 14.dp, vertical = 7.dp)
                ) {
                    Text(chip, color = if (active) Color.White else colors.textSecondary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        val hasResults = filtered.isNotEmpty()
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("🔀", "▶", "Select").forEach { label ->
                    Box(modifier = Modifier.clip(RoundedCornerShape(18.dp)).background(if (hasResults) colors.surfacePill else colors.surfacePillDimmed).padding(horizontal = 14.dp, vertical = 7.dp)) {
                        Text(label, color = if (hasResults) colors.textPrimary else colors.textSecondary.copy(alpha = 0.45f), fontSize = 13.sp)
                    }
                }
            }
            ThreeDotCircleButton()
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 140.dp)) {
            items(filtered) { track ->
                Row(modifier = Modifier.fillMaxWidth().clickable { onSelectTrack(track) }.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    VeloArtworkCard(track = track, cornerRadius = 10.dp, modifier = Modifier.size(50.dp))
                    Column(Modifier.padding(start = 12.dp)) {
                        Text(track.title, color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("𝄞 ${track.durationText} | ${track.formatBadge}", color = colors.textSecondary, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
@Composable
fun VeloSettingsScreen(
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onClose: () -> Unit
) {
    val colors = LocalVeloColors.current
    val itemsList = listOf(
        "Look and Feel" to "Skin, player interface, language, notifications",
        "Audio" to "Crossfade, replay gain, volume, output",
        "Visualization" to "Faded controls opacity, preset duration",
        "Background" to "Blur, details, intensity, saturation",
        "Album Art" to "Download, quality, cache cleanup",
        "Library" to "Rescan, music folders, list, queue options",
        "Headset/Bluetooth" to "Pause/resume on connection, headset buttons",
        "Lock Screen" to "Velo lock screen options",
        "Misc" to "Scrobbling, Android Auto, other tweaks",
        "About" to "Version/changelog, translations info"
    )

    Column(modifier = Modifier.fillMaxSize().background(colors.background).padding(horizontal = 18.dp, vertical = 14.dp)) {
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("←", color = colors.textPrimary, fontSize = 22.sp, modifier = Modifier.clickable { onClose() }.padding(end = 14.dp))
                Text("Settings", color = colors.textPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Text("✕", color = colors.textPrimary, fontSize = 20.sp, modifier = Modifier.clickable { onClose() })
        }

        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(colors.surfacePill).padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Dark / Light Theme", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(if (isDarkTheme) "Obsidian Dark Mode Active" else "Clean Daylight Mode Active", color = colors.textSecondary, fontSize = 12.sp)
            }
            Switch(checked = isDarkTheme, onCheckedChange = onToggleTheme)
        }

        Spacer(Modifier.height(10.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 40.dp)) {
            items(itemsList) { (title, sub) ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(title, color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(sub, color = colors.textSecondary, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun VeloBottomMenuSheet(
    onOpenSettings: () -> Unit,
    onOpenPlayer: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalVeloColors.current
    Box(modifier = Modifier.fillMaxSize().background(Color(0x99000000)).clickable { onDismiss() }, contentAlignment = Alignment.BottomCenter) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .background(if (colors.isDark) Color(0xFF14161D) else Color(0xFFF0F3F8))
                .clickable(enabled = false) {}
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("VELO", color = colors.textPrimary, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 3.sp)
                Text("Hi-Res Audio Engine • v1.0", color = colors.textSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            }
            Row(modifier = Modifier.fillMaxWidth().clickable { onOpenSettings() }, verticalAlignment = Alignment.CenterVertically) {
                Text("⚙", color = colors.textPrimary, fontSize = 20.sp)
                Spacer(Modifier.width(14.dp))
                Text("Settings", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Box(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(colors.surfacePill).clickable { onOpenPlayer() }.padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Text("Player Screen", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            Text("〰   Changelog", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text("?    Help", color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(110.dp))
        }
    }
}
