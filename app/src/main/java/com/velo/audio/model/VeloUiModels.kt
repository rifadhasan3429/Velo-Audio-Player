package com.velo.audio.model

import androidx.compose.ui.graphics.Color

data class VeloTrack(
    val id: String,
    val title: String,
    val artist: String,
    val folder: String,
    val durationText: String,
    val formatBadge: String,
    val audioSpec: String,
    val dominantColor: Color,
    val secondaryColor: Color,
    val waveform: List<Float>
)

data class VeloFolder(
    val name: String,
    val storageLabel: String,
    val trackCount: Int,
    val primaryColor: Color,
    val secondaryColor: Color
)

object VeloMockData {
    val sampleTracks = listOf(
        VeloTrack(
            id = "1",
            title = "Roi (Instrumental)",
            artist = "Unknown artist",
            folder = "Audio",
            durationText = "3:52",
            formatBadge = "mp3",
            audioSpec = "48 KHZ 320 KBPS MP3",
            dominantColor = Color(0xFF9E5A28),
            secondaryColor = Color(0xFF3E2210),
            waveform = List(48) { i -> 0.25f + ((i * 19) % 75) / 100f }
        ),
        VeloTrack(
            id = "2",
            title = "INNA - Bad Boys | Exclusive Online Video",
            artist = "Unknown artist",
            folder = "Bollywood",
            durationText = "3:28",
            formatBadge = "flac",
            audioSpec = "96 KHZ 1411 KBPS FLAC",
            dominantColor = Color(0xFF2B5B6C),
            secondaryColor = Color(0xFF10242C),
            waveform = List(48) { i -> 0.30f + ((i * 29) % 70) / 100f }
        ),
        VeloTrack(
            id = "3",
            title = "\"Hawa Hawa\" (Full Video Song)",
            artist = "Unknown artist",
            folder = "Bollywood",
            durationText = "4:17",
            formatBadge = "mp3",
            audioSpec = "44.1 KHZ 320 KBPS MP3",
            dominantColor = Color(0xFF8C2D46),
            secondaryColor = Color(0xFF2D0D16),
            waveform = List(48) { i -> 0.20f + ((i * 37) % 80) / 100f }
        ),
        VeloTrack(
            id = "4",
            title = "\"Kabhi Toh Pass Mere Aao\" - Slowed",
            artist = "Unknown artist",
            folder = "Music",
            durationText = "4:01",
            formatBadge = "mp3",
            audioSpec = "48 KHZ 320 KBPS MP3",
            dominantColor = Color(0xFF2A4A7A),
            secondaryColor = Color(0xFF0E1B30),
            waveform = List(48) { i -> 0.35f + ((i * 13) % 65) / 100f }
        )
    )

    val sampleFolders = listOf(
        VeloFolder("Audio", "RMX5566", 14, Color(0xFF8E5226), Color(0xFF2C190B)),
        VeloFolder("Bollywood", "RMX5566", 42, Color(0xFF9C6B21), Color(0xFF332109)),
        VeloFolder("Music", "RMX5566", 28, Color(0xFF254878), Color(0xFF0C1829))
    )
}
