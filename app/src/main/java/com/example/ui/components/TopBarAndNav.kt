package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PortfolioSection
import com.example.ui.theme.LocalSoloPalette

@Composable
fun SoloTopBar(
    scrollProgress: Float,
    isScrolled: Boolean,
    isWideScreen: Boolean,
    activeSection: PortfolioSection,
    soundMasterEnabled: Boolean,
    mobileNavOpen: Boolean,
    onNavigateSection: (PortfolioSection) -> Unit,
    onToggleSound: () -> Unit,
    onOpenStudio: () -> Unit,
    onToggleMobileNav: () -> Unit
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (isScrolled) palette.bg.copy(alpha = 0.88f) else Color.Transparent
            )
            .statusBarsPadding()
    ) {
        // Scroll progress indicator
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(scrollProgress.coerceIn(0f, 1f))
                    .height(2.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(palette.accent, palette.accentBright)
                        )
                    )
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 1140.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BrandMark(
                    size = BrandMarkSize.SM,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onNavigateSection(PortfolioSection.HOME) }
                        .padding(4.dp)
                        .testTag("nav_brand_home")
                )

                if (isWideScreen) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(22.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PortfolioSection.entries.forEach { sec ->
                            val active = sec == activeSection
                            Column(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { onNavigateSection(sec) }
                                    .padding(horizontal = 6.dp, vertical = 8.dp)
                                    .testTag("nav_link_${sec.id}"),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = sec.label,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (active) palette.text else palette.textMuted
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Box(
                                    modifier = Modifier
                                        .width(if (active) 20.dp else 0.dp)
                                        .height(2.dp)
                                        .clip(CircleShape)
                                        .background(palette.accentBright)
                                )
                            }
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Sound toggle button
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = onToggleSound)
                            .testTag("navbar_sound_toggle"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (soundMasterEnabled) palette.accentMuted else palette.surface,
                        border = BorderStroke(
                            1.dp,
                            if (soundMasterEnabled) palette.border else palette.borderSubtle
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (soundMasterEnabled) {
                                    Icons.AutoMirrored.Filled.VolumeUp
                                } else {
                                    Icons.AutoMirrored.Filled.VolumeOff
                                },
                                contentDescription = if (soundMasterEnabled) {
                                    "Mute app sound"
                                } else {
                                    "Enable ambient sound and effects"
                                },
                                tint = if (soundMasterEnabled) palette.accentBright else palette.textMuted,
                                modifier = Modifier.size(17.dp)
                            )
                            if (isWideScreen) {
                                Text(
                                    text = if (soundMasterEnabled) "Sound On" else "Sound",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (soundMasterEnabled) palette.accentBright else palette.textMuted
                                )
                            }
                        }
                    }

                    // Theme Studio button
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = onOpenStudio)
                            .testTag("navbar_theme_studio_button"),
                        shape = RoundedCornerShape(12.dp),
                        color = palette.surface,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(
                                            listOf(palette.swatchStart, palette.swatchEnd)
                                        )
                                    )
                            )
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = palette.accentBright,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Theme",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text
                            )
                        }
                    }

                    // Mobile Menu button
                    if (!isWideScreen) {
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(onClick = onToggleMobileNav)
                                .testTag("navbar_mobile_menu_toggle"),
                            shape = RoundedCornerShape(12.dp),
                            color = palette.surface,
                            border = BorderStroke(1.dp, palette.borderSubtle)
                        ) {
                            Box(
                                modifier = Modifier.padding(10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (mobileNavOpen) Icons.Default.Close else Icons.Default.Menu,
                                    contentDescription = if (mobileNavOpen) "Close navigation menu" else "Open navigation menu",
                                    tint = palette.text,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (isScrolled) {
            HorizontalDivider(color = palette.borderSubtle)
        }

        // Expandable mobile navigation drawer
        AnimatedVisibility(
            visible = !isWideScreen && mobileNavOpen,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(18.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.border),
                shadowElevation = 16.dp
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PortfolioSection.entries.forEach { sec ->
                        val active = sec == activeSection
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onNavigateSection(sec) }
                                .testTag("mobile_nav_${sec.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) palette.accentMuted else Color.Transparent
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = sec.label,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (active) palette.accentBright else palette.text
                                )
                                Text(
                                    text = if (active) "Current" else "View",
                                    fontSize = 12.sp,
                                    color = palette.textMuted
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        color = palette.borderSubtle,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = onOpenStudio)
                            .testTag("mobile_customize_studio_button"),
                        shape = RoundedCornerShape(12.dp),
                        color = palette.bg,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = palette.accentBright,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Customize Theme & Sound",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text
                            )
                        }
                    }
                }
            }
        }
    }
}
