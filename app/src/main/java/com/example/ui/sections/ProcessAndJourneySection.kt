package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PortfolioContent
import com.example.model.JourneyMilestone
import com.example.model.ServiceItem
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProcessAndJourneySection(
    activeProcessStepIndex: Int,
    isWideScreen: Boolean,
    onSelectProcessStep: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val safeStepIdx = activeProcessStepIndex.coerceIn(0, PortfolioContent.PROCESS_STEPS.lastIndex)
    val activeStep = PortfolioContent.PROCESS_STEPS[safeStepIdx]

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(42.dp)
    ) {
        // Services
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "SERVICES",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.4.sp,
                    color = palette.accentBright
                )
                Text(
                    text = "What I Build.",
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    color = palette.text
                )
                Text(
                    text = "Focused capabilities combining visual craft, clean architecture, and mobile-ready engineering.",
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = palette.textMuted
                )
            }

            if (isWideScreen) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    PortfolioContent.SERVICES.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            pair.forEach { svc ->
                                ServiceCard(svc = svc, modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    PortfolioContent.SERVICES.forEach { svc ->
                        ServiceCard(svc = svc, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
        }

        // Interactive Creative Process
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = palette.surface,
            border = BorderStroke(1.dp, palette.border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Explore,
                            contentDescription = null,
                            tint = palette.accentBright,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "CREATIVE PROCESS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 2.2.sp,
                            color = palette.accentBright
                        )
                    }
                    Text(
                        text = "From Concept to Living Interface.",
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = palette.text
                    )
                    Text(
                        text = "Select any phase to inspect workflow",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }

                if (isWideScreen) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        ProcessStepList(
                            activeStepIdx = safeStepIdx,
                            onSelectStep = onSelectProcessStep,
                            modifier = Modifier.weight(0.95f)
                        )
                        ProcessStepDetailCard(
                            step = activeStep,
                            modifier = Modifier.weight(1.25f)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        ProcessStepList(
                            activeStepIdx = safeStepIdx,
                            onSelectStep = onSelectProcessStep,
                            modifier = Modifier.fillMaxWidth()
                        )
                        ProcessStepDetailCard(
                            step = activeStep,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // Experience & Journey + Core Stack
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "EXPERIENCE & JOURNEY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.4.sp,
                    color = palette.accentBright
                )
                Text(
                    text = "Evolution of the Craft.",
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    color = palette.text
                )
            }

            if (isWideScreen) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    PortfolioContent.JOURNEY_MILESTONES.forEach { milestone ->
                        JourneyMilestoneCard(
                            milestone = milestone,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    PortfolioContent.JOURNEY_MILESTONES.forEach { milestone ->
                        JourneyMilestoneCard(
                            milestone = milestone,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Core Stack Strip
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.borderSubtle)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Memory,
                            contentDescription = null,
                            tint = palette.accentBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "CORE STACK",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.6.sp,
                            color = palette.text
                        )
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PortfolioContent.TECH_STACK.forEachIndexed { idx, tech ->
                            Text(
                                text = if (idx < PortfolioContent.TECH_STACK.lastIndex) "$tech ·" else tech,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = palette.text
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ServiceCard(
    svc: ServiceItem,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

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
            Text(
                text = "${svc.index}.",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.accentBright
            )
            Text(
                text = svc.title,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 19.sp,
                color = palette.text
            )
            Text(
                text = svc.description,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = palette.textMuted
            )
            HorizontalDivider(color = palette.borderSubtle)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                svc.deliverables.forEachIndexed { idx, item ->
                    Text(
                        text = if (idx < svc.deliverables.lastIndex) "$item ·" else item,
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun ProcessStepList(
    activeStepIdx: Int,
    onSelectStep: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        PortfolioContent.PROCESS_STEPS.forEachIndexed { idx, item ->
            val active = idx == activeStepIdx
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelectStep(idx) }
                    .testTag("process_step_$idx"),
                shape = RoundedCornerShape(14.dp),
                color = if (active) palette.surfaceElevated else palette.bg,
                border = BorderStroke(
                    1.dp,
                    if (active) palette.accentBright else palette.borderSubtle
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = item.step,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (active) palette.accentBright else palette.textMuted
                        )
                        Text(
                            text = item.title,
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = palette.text,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = if (active) palette.accentBright else palette.textMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ProcessStepDetailCard(
    step: com.example.model.ProcessStep,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = palette.bg,
        border = BorderStroke(1.dp, palette.borderSubtle)
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Phase ${step.step}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.accentBright
            )
            Text(
                text = step.title,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = palette.text
            )
            Text(
                text = step.description,
                fontSize = 15.sp,
                lineHeight = 23.sp,
                color = palette.textMuted
            )
            HorizontalDivider(color = palette.borderSubtle)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Outcome",
                    fontSize = 13.sp,
                    color = palette.textMuted
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = step.outcome,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.accentBright
                )
            }
        }
    }
}

@Composable
private fun JourneyMilestoneCard(
    milestone: JourneyMilestone,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.borderSubtle)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = milestone.phase,
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.accentBright
            )
            Text(
                text = milestone.title,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                color = palette.text
            )
            Text(
                text = milestone.focus,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = palette.textMuted
            )
            Text(
                text = milestone.description,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                color = palette.textMuted
            )
        }
    }
}
