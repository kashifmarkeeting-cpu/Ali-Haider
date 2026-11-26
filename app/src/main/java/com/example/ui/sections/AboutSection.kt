package com.example.ui.sections

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PortfolioContent
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily

@Composable
fun AboutSection(
    selectedPillarIndex: Int,
    isReducedMotion: Boolean,
    isWideScreen: Boolean,
    onSelectPillar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        // Editorial Marquee Divider
        MarqueeDivider(isReducedMotion = isReducedMotion)

        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(28.dp),
                verticalAlignment = Alignment.Top
            ) {
                AboutPortraitCard(modifier = Modifier.weight(0.95f))
                AboutNarrativeColumn(
                    modifier = Modifier.weight(1.25f),
                    selectedPillarIndex = selectedPillarIndex,
                    isWideScreen = true,
                    onSelectPillar = onSelectPillar
                )
            }
        } else {
            AboutPortraitCard(modifier = Modifier.fillMaxWidth())
            AboutNarrativeColumn(
                modifier = Modifier.fillMaxWidth(),
                selectedPillarIndex = selectedPillarIndex,
                isWideScreen = false,
                onSelectPillar = onSelectPillar
            )
        }
    }
}

@Composable
private fun MarqueeDivider(isReducedMotion: Boolean) {
    val palette = LocalSoloPalette.current
    val infiniteTransition = rememberInfiniteTransition(label = "marquee")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -1f,
        animationSpec = infiniteRepeatable(
            animation = tween(22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "marquee_offset"
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider(color = palette.borderSubtle)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clipToBounds()
                .padding(vertical = 12.dp)
        ) {
            val phrase = "DIGITAL IDENTITY · CREATIVE DEVELOPMENT · MOTION ARCHITECTURE · UI CRAFT · "
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState(), enabled = false)
                    .graphicsLayer {
                        if (!isReducedMotion) {
                            translationX = progress * 560.dp.toPx()
                        }
                    }
            ) {
                repeat(3) {
                    Text(
                        text = phrase,
                        fontSize = 11.sp,
                        letterSpacing = 3.sp,
                        color = palette.textMuted,
                        maxLines = 1
                    )
                }
            }
        }
        HorizontalDivider(color = palette.borderSubtle)
    }
}

@Composable
private fun AboutPortraitCard(modifier: Modifier = Modifier) {
    val palette = LocalSoloPalette.current

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.radialGradient(
                        colors = listOf(palette.accentMuted, Color.Transparent)
                    )
                )
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.solo_portrait),
                    contentDescription = "SOLO creative studio portrait",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 310.dp)
                )
                HorizontalDivider(color = palette.borderSubtle)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Digital Creator · Developer",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                    Text(
                        text = "Identity 01",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.accentBright
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutNarrativeColumn(
    selectedPillarIndex: Int,
    isWideScreen: Boolean,
    onSelectPillar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val pillarIcons = listOf(
        Icons.Default.Terminal,
        Icons.Default.AutoAwesome,
        Icons.Default.Layers
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "ABOUT SOLO",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.4.sp,
                color = palette.accentBright
            )
            Text(
                text = PortfolioContent.About.HEADLINE,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 34.sp,
                lineHeight = 40.sp,
                color = palette.text
            )
        }

        Text(
            text = PortfolioContent.About.LEAD,
            fontSize = 18.sp,
            lineHeight = 27.sp,
            fontWeight = FontWeight.Medium,
            color = palette.text
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PortfolioContent.About.PARAGRAPHS.forEach { para ->
                Text(
                    text = para,
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    color = palette.textMuted
                )
            }
        }

        if (isWideScreen) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PortfolioContent.About.PILLARS.forEachIndexed { idx, pillar ->
                    PillarCard(
                        modifier = Modifier.weight(1f),
                        icon = pillarIcons[idx],
                        title = pillar.title,
                        detail = pillar.detail,
                        selected = idx == selectedPillarIndex,
                        onClick = { onSelectPillar(idx) },
                        testTag = "about_pillar_$idx"
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PortfolioContent.About.PILLARS.forEachIndexed { idx, pillar ->
                    PillarCard(
                        modifier = Modifier.fillMaxWidth(),
                        icon = pillarIcons[idx],
                        title = pillar.title,
                        detail = pillar.detail,
                        selected = idx == selectedPillarIndex,
                        onClick = { onSelectPillar(idx) },
                        testTag = "about_pillar_$idx"
                    )
                }
            }
        }
    }
}

@Composable
private fun PillarCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    detail: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        color = if (selected) palette.surfaceElevated else palette.surface,
        border = BorderStroke(
            1.dp,
            if (selected) palette.accentBright else palette.borderSubtle
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(11.dp),
                color = palette.accentMuted,
                border = BorderStroke(1.dp, palette.border),
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = palette.accentBright,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(
                text = title,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                color = palette.text
            )
            Text(
                text = detail,
                fontSize = 12.sp,
                lineHeight = 18.sp,
                color = palette.textMuted
            )
        }
    }
}
