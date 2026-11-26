package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SoloThemes
import com.example.model.SoundPreferences
import com.example.model.ThemeId
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioDrawerSheet(
    open: Boolean,
    themeId: ThemeId,
    autoRotate: Boolean,
    rotationIntervalSec: Int,
    secondsRemaining: Int,
    soundPrefs: SoundPreferences,
    localTime: String,
    onDismiss: () -> Unit,
    onSelectTheme: (ThemeId) -> Unit,
    onToggleAutoRotate: () -> Unit,
    onSetRotationInterval: (Int) -> Unit,
    onToggleMasterSound: () -> Unit,
    onToggleAmbient: () -> Unit,
    onToggleSfx: () -> Unit,
    onSetAmbientVolume: (Float) -> Unit,
    onSetSfxVolume: (Float) -> Unit
) {
    if (!open) return
    val palette = LocalSoloPalette.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = palette.surface,
        contentColor = palette.text,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = null,
                        tint = palette.accentBright,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Atmosphere & Sound",
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        color = palette.text
                    )
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("studio_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close studio panel",
                        tint = palette.textMuted
                    )
                }
            }

            HorizontalDivider(color = palette.borderSubtle)

            // Color Identity Section
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Palette,
                            contentDescription = null,
                            tint = palette.accentBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Color Identity",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = palette.text
                        )
                    }
                    Text(
                        text = palette.name,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }

                SoloThemes.THEME_ORDER.forEach { id ->
                    val cfg = SoloThemes.get(id)
                    val active = id == themeId
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectTheme(id) }
                            .testTag("studio_theme_${id.storageKey}"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (active) palette.surfaceElevated else palette.bg,
                        border = BorderStroke(
                            1.dp,
                            if (active) cfg.accentBright else palette.borderSubtle
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            Brush.linearGradient(
                                                listOf(cfg.swatchStart, cfg.swatchEnd)
                                            )
                                        )
                                        .border(
                                            1.dp,
                                            Color.White.copy(alpha = 0.16f),
                                            RoundedCornerShape(8.dp)
                                        )
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = cfg.name,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 14.sp,
                                        color = palette.text,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = cfg.subtitle,
                                        fontSize = 11.sp,
                                        color = palette.textMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (active) "Active" else "Select",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (active) cfg.accentBright else palette.textMuted
                            )
                        }
                    }
                }

                // Auto-rotation card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = palette.bg,
                    border = BorderStroke(1.dp, palette.borderSubtle)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (autoRotate) Icons.Default.Refresh else Icons.Default.Lock,
                                        contentDescription = null,
                                        tint = if (autoRotate) palette.accentBright else palette.textMuted,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (autoRotate) "Auto-Rotation Active" else "Manual Theme Lock",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text
                                    )
                                }
                                Text(
                                    text = if (autoRotate) {
                                        "Next transition in ${secondsRemaining}s"
                                    } else {
                                        "Selected theme stays locked across visits"
                                    },
                                    fontSize = 11.sp,
                                    color = palette.textMuted
                                )
                            }

                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable(onClick = onToggleAutoRotate)
                                    .testTag("auto_rotate_toggle"),
                                shape = RoundedCornerShape(10.dp),
                                color = if (autoRotate) palette.accent else palette.surfaceElevated,
                                border = BorderStroke(
                                    1.dp,
                                    if (autoRotate) palette.accentBright else palette.borderSubtle
                                )
                            ) {
                                Text(
                                    text = if (autoRotate) "Lock Manual" else "Auto Rotate",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (autoRotate) Color.White else palette.text,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }

                        if (autoRotate) {
                            HorizontalDivider(color = palette.borderSubtle)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Rotation Cadence",
                                        fontSize = 12.sp,
                                        color = palette.textMuted
                                    )
                                    Text(
                                        text = "${rotationIntervalSec}s",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        color = palette.text
                                    )
                                }
                                Slider(
                                    value = rotationIntervalSec.toFloat(),
                                    onValueChange = { onSetRotationInterval(it.roundToInt()) },
                                    valueRange = 30f..60f,
                                    steps = 5,
                                    colors = SliderDefaults.colors(
                                        thumbColor = palette.accentBright,
                                        activeTrackColor = palette.accent,
                                        inactiveTrackColor = palette.surfaceElevated
                                    )
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = palette.borderSubtle)

            // Sound System Controls
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (soundPrefs.masterEnabled) {
                                Icons.AutoMirrored.Filled.VolumeUp
                            } else {
                                Icons.AutoMirrored.Filled.VolumeOff
                            },
                            contentDescription = null,
                            tint = if (soundPrefs.masterEnabled) palette.accentBright else palette.textMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Audio Environment",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = palette.text
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onToggleMasterSound)
                            .testTag("studio_master_sound_toggle"),
                        shape = RoundedCornerShape(10.dp),
                        color = if (soundPrefs.masterEnabled) palette.accent else palette.bg,
                        border = BorderStroke(
                            1.dp,
                            if (soundPrefs.masterEnabled) palette.accentBright else palette.borderSubtle
                        )
                    ) {
                        Text(
                            text = if (soundPrefs.masterEnabled) "Sound On" else "Sound Off",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (soundPrefs.masterEnabled) Color.White else palette.textMuted,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = palette.bg,
                    border = BorderStroke(1.dp, palette.borderSubtle)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Ambient channel
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MusicNote,
                                        contentDescription = null,
                                        tint = palette.textMuted,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "Ambient Soundscape",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text
                                    )
                                }
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable(onClick = onToggleAmbient)
                                        .testTag("studio_ambient_toggle"),
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color.Transparent,
                                    border = BorderStroke(1.dp, palette.borderSubtle)
                                ) {
                                    Text(
                                        text = if (soundPrefs.ambientEnabled) "Active" else "Muted",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Slider(
                                    modifier = Modifier.weight(1f),
                                    value = soundPrefs.ambientVolume,
                                    onValueChange = onSetAmbientVolume,
                                    colors = SliderDefaults.colors(
                                        thumbColor = palette.accentBright,
                                        activeTrackColor = palette.accent,
                                        inactiveTrackColor = palette.surfaceElevated
                                    )
                                )
                                Text(
                                    text = "${(soundPrefs.ambientVolume * 100).roundToInt()}%",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = palette.textMuted
                                )
                            }
                        }

                        HorizontalDivider(color = palette.borderSubtle)

                        // SFX channel
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Interface Sound Effects",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = palette.text
                                )
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable(onClick = onToggleSfx)
                                        .testTag("studio_sfx_toggle"),
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color.Transparent,
                                    border = BorderStroke(1.dp, palette.borderSubtle)
                                ) {
                                    Text(
                                        text = if (soundPrefs.sfxEnabled) "Active" else "Muted",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Slider(
                                    modifier = Modifier.weight(1f),
                                    value = soundPrefs.sfxVolume,
                                    onValueChange = onSetSfxVolume,
                                    colors = SliderDefaults.colors(
                                        thumbColor = palette.accentBright,
                                        activeTrackColor = palette.accent,
                                        inactiveTrackColor = palette.surfaceElevated
                                    )
                                )
                                Text(
                                    text = "${(soundPrefs.sfxVolume * 100).roundToInt()}%",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = palette.textMuted
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = palette.borderSubtle)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = palette.textMuted,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "Local Time",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }
                Text(
                    text = localTime,
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = palette.text
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
