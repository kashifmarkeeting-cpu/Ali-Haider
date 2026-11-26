package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.SoloThemeConfig
import com.example.model.ThemeId
import com.example.model.ThemeMotif

object SoloThemes {
    val THEME_ORDER: List<ThemeId> = listOf(
        ThemeId.ROYAL_PURPLE,
        ThemeId.CYBER_BLUE,
        ThemeId.CINEMATIC_RED,
        ThemeId.MATRIX_GREEN
    )

    val THEMES: Map<ThemeId, SoloThemeConfig> = mapOf(
        ThemeId.ROYAL_PURPLE to SoloThemeConfig(
            id = ThemeId.ROYAL_PURPLE,
            name = "Royal Purple",
            subtitle = "Obsidian · Neon Violet · Atmospheric Smoke",
            motif = ThemeMotif.CROWN_SMOKE,
            bg = Color(0xFF07050C),
            surface = Color(0xFF110C1D),
            surfaceElevated = Color(0xFF181129),
            accent = Color(0xFF9333EA),
            accentBright = Color(0xFFC084FC),
            accentMuted = Color(0x299333EA),
            border = Color(0x3DC084FC),
            borderSubtle = Color(0x14F5F3FF),
            glow = Color(0x73A855F7),
            text = Color(0xFFF5F3FF),
            textMuted = Color(0xFFB8AFD1),
            particleColors = listOf(
                Color(0xFFA855F7),
                Color(0xFFC084FC),
                Color(0xFF7E22CE),
                Color(0xFFE9D5FF)
            ),
            smokeColor = Color(0x249333EA),
            harmonicRootHz = 73.42f, // D2
            swatchStart = Color(0xFF4C1D95),
            swatchEnd = Color(0xFFA855F7)
        ),
        ThemeId.CYBER_BLUE to SoloThemeConfig(
            id = ThemeId.CYBER_BLUE,
            name = "Cyber Blue",
            subtitle = "Midnight Navy · Electric Cyan · Precision Grid",
            motif = ThemeMotif.CYBER_GRID,
            bg = Color(0xFF040914),
            surface = Color(0xFF0A1428),
            surfaceElevated = Color(0xFF101F3C),
            accent = Color(0xFF0284C7),
            accentBright = Color(0xFF38BDF8),
            accentMuted = Color(0x290EA5E9),
            border = Color(0x4038BDF8),
            borderSubtle = Color(0x14E0F2FE),
            glow = Color(0x700EA5E9),
            text = Color(0xFFF0F9FF),
            textMuted = Color(0xFFA5C4DE),
            particleColors = listOf(
                Color(0xFF0EA5E9),
                Color(0xFF38BDF8),
                Color(0xFF06B6D4),
                Color(0xFFBAE6FD)
            ),
            smokeColor = Color(0x210EA5E9),
            harmonicRootHz = 82.41f, // E2
            swatchStart = Color(0xFF0C4A6E),
            swatchEnd = Color(0xFF38BDF8)
        ),
        ThemeId.CINEMATIC_RED to SoloThemeConfig(
            id = ThemeId.CINEMATIC_RED,
            name = "Cinematic Red",
            subtitle = "Deep Black · Intense Crimson · Dramatic Rim",
            motif = ThemeMotif.CRIMSON_BEAMS,
            bg = Color(0xFF090405),
            surface = Color(0xFF16080C),
            surfaceElevated = Color(0xFF210D13),
            accent = Color(0xFFE11D48),
            accentBright = Color(0xFFFB7185),
            accentMuted = Color(0x29E11D48),
            border = Color(0x40FB7185),
            borderSubtle = Color(0x14FFF1F2),
            glow = Color(0x73E11D48),
            text = Color(0xFFFFF1F2),
            textMuted = Color(0xFFD6AEB4),
            particleColors = listOf(
                Color(0xFFE11D48),
                Color(0xFFFB7185),
                Color(0xFFEF4444),
                Color(0xFFFECDD3)
            ),
            smokeColor = Color(0x24E11D48),
            harmonicRootHz = 65.41f, // C2
            swatchStart = Color(0xFF881337),
            swatchEnd = Color(0xFFF43F5E)
        ),
        ThemeId.MATRIX_GREEN to SoloThemeConfig(
            id = ThemeId.MATRIX_GREEN,
            name = "Matrix Green",
            subtitle = "Void Black · Neon Lime · Digital Lattice",
            motif = ThemeMotif.MATRIX_RAIN,
            bg = Color(0xFF030905),
            surface = Color(0xFF08140C),
            surfaceElevated = Color(0xFF0F2115),
            accent = Color(0xFF16A34A),
            accentBright = Color(0xFF4ADE80),
            accentMuted = Color(0x2922C55E),
            border = Color(0x3D4ADE80),
            borderSubtle = Color(0x14F0FDF4),
            glow = Color(0x7022C55E),
            text = Color(0xFFF0FDF4),
            textMuted = Color(0xFFA6CBB2),
            particleColors = listOf(
                Color(0xFF22C55E),
                Color(0xFF4ADE80),
                Color(0xFF84CC16),
                Color(0xFFBBF7D0)
            ),
            smokeColor = Color(0x2122C55E),
            harmonicRootHz = 92.50f, // F#2
            swatchStart = Color(0xFF14532D),
            swatchEnd = Color(0xFF4ADE80)
        )
    )

    fun get(id: ThemeId): SoloThemeConfig = THEMES.getValue(id)
}
