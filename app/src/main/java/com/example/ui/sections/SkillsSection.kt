package com.example.ui.sections

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PortfolioContent
import com.example.model.SkillCapability
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkillsSection(
    selectedSkillGroupId: String,
    isWideScreen: Boolean,
    onSelectGroup: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val activeGroup = PortfolioContent.SKILL_GROUPS.firstOrNull { it.id == selectedSkillGroupId }
        ?: PortfolioContent.SKILL_GROUPS.first()

    fun iconForGroup(id: String): ImageVector = when (id) {
        "frontend" -> Icons.Default.Code
        "web-design" -> Icons.Default.Layers
        "ui-ux" -> Icons.Default.Palette
        "creative-dev" -> Icons.Default.AutoFixHigh
        "interactive" -> Icons.Default.Memory
        else -> Icons.Default.AutoAwesome
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "CAPABILITIES & DISCIPLINES",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.4.sp,
                color = palette.accentBright
            )
            Text(
                text = "Craft Across Code & Motion.",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                lineHeight = 38.sp,
                color = palette.text
            )
            Text(
                text = "Organized by creative and engineering discipline rather than arbitrary percentages—focused on real capability and clarity.",
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = palette.textMuted
            )
        }

        // Category selector tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PortfolioContent.SKILL_GROUPS.forEach { group ->
                val active = group.id == activeGroup.id
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSelectGroup(group.id) }
                        .testTag("skill_tab_${group.id}"),
                    shape = RoundedCornerShape(12.dp),
                    color = if (active) palette.accentMuted else palette.surface,
                    border = BorderStroke(
                        1.dp,
                        if (active) palette.accentBright else palette.borderSubtle
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = iconForGroup(group.id),
                            contentDescription = null,
                            tint = if (active) palette.accentBright else palette.textMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = group.label,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (active) palette.text else palette.textMuted
                        )
                    }
                }
            }
        }

        // Active group header card
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = palette.surface,
            border = BorderStroke(1.dp, palette.border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = activeGroup.label.uppercase(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.6.sp,
                    color = palette.accentBright
                )
                Text(
                    text = activeGroup.headline,
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 21.sp,
                    color = palette.text
                )
                Text(
                    text = activeGroup.description,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = palette.textMuted
                )
            }
        }

        // 3 Capability cards
        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                activeGroup.capabilities.forEachIndexed { idx, cap ->
                    SkillCapabilityCard(
                        capability = cap,
                        index = idx,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                activeGroup.capabilities.forEachIndexed { idx, cap ->
                    SkillCapabilityCard(
                        capability = cap,
                        index = idx,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillCapabilityCard(
    capability: SkillCapability,
    index: Int,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val animatedBar by animateFloatAsState(
        targetValue = capability.tier.fraction,
        animationSpec = tween(durationMillis = 480),
        label = "skill_bar"
    )

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.borderSubtle)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = capability.tier.label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.accentBright
                )
                Text(
                    text = "0${index + 1}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = palette.textMuted
                )
            }

            Text(
                text = capability.name,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                color = palette.text
            )

            Text(
                text = capability.detail,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                color = palette.textMuted
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(palette.bg)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedBar)
                        .height(4.dp)
                        .clip(RoundedCornerShape(50))
                        .background(palette.accentBright)
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                capability.tools.forEachIndexed { idx, tool ->
                    Text(
                        text = if (idx < capability.tools.lastIndex) "$tool ·" else tool,
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }
            }
        }
    }
}
