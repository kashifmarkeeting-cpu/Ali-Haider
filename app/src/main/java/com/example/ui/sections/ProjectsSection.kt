package com.example.ui.sections

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallMade
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.PortfolioContent
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily

@Composable
fun ProjectsSection(
    activeFilter: ProjectCategory,
    selectedProject: ProjectItem?,
    isWideScreen: Boolean,
    onSelectFilter: (ProjectCategory) -> Unit,
    onOpenProject: (ProjectItem) -> Unit,
    onCloseProject: () -> Unit,
    onDiscussSimilarWork: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val visibleProjects = if (activeFilter == ProjectCategory.ALL) {
        PortfolioContent.PROJECTS
    } else {
        PortfolioContent.PROJECTS.filter { it.category == activeFilter }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Section header & filter bar
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "SELECTED SHOWCASE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.4.sp,
                    color = palette.accentBright
                )
                Text(
                    text = "Featured Digital Worlds.",
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    lineHeight = 38.sp,
                    color = palette.text
                )
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.borderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(5.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ProjectCategory.entries.forEach { cat ->
                        val active = cat == activeFilter
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onSelectFilter(cat) }
                                .testTag("project_filter_${cat.name.lowercase()}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) palette.surfaceElevated else Color.Transparent,
                            border = if (active) BorderStroke(1.dp, palette.border) else null
                        ) {
                            Text(
                                text = cat.label,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (active) palette.text else palette.textMuted,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }

        // Showcase Grid
        if (isWideScreen) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                var i = 0
                while (i < visibleProjects.size) {
                    val current = visibleProjects[i]
                    if (current.isWide && visibleProjects.size >= 3) {
                        ProjectCard(
                            project = current,
                            isWideCard = true,
                            onClick = { onOpenProject(current) }
                        )
                        i += 1
                    } else if (i + 1 < visibleProjects.size && !visibleProjects[i + 1].isWide) {
                        val next = visibleProjects[i + 1]
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            ProjectCard(
                                project = current,
                                isWideCard = false,
                                onClick = { onOpenProject(current) },
                                modifier = Modifier.weight(1f)
                            )
                            ProjectCard(
                                project = next,
                                isWideCard = false,
                                onClick = { onOpenProject(next) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        i += 2
                    } else {
                        ProjectCard(
                            project = current,
                            isWideCard = false,
                            onClick = { onOpenProject(current) }
                        )
                        i += 1
                    }
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                visibleProjects.forEach { project ->
                    ProjectCard(
                        project = project,
                        isWideCard = false,
                        onClick = { onOpenProject(project) }
                    )
                }
            }
        }
    }

    if (selectedProject != null) {
        ProjectDetailDialog(
            project = selectedProject,
            onDismiss = onCloseProject,
            onDiscussSimilar = {
                onCloseProject()
                onDiscussSimilarWork()
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProjectCard(
    project: ProjectItem,
    isWideCard: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag("project_card_${project.id}"),
        shape = RoundedCornerShape(22.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.borderSubtle)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(if (isWideCard) 21f / 9f else 16f / 10f)
                    .background(palette.bg)
            ) {
                Image(
                    painter = painterResource(id = project.imageRes),
                    contentDescription = project.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.28f),
                                    palette.surface
                                )
                            )
                        )
                )
            }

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
                        text = "${project.category.label} · ${project.year}",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                    Text(
                        text = "Concept Showcase",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = palette.textMuted
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = project.title,
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = palette.text
                    )
                    Text(
                        text = project.summary,
                        fontSize = 14.sp,
                        lineHeight = 21.sp,
                        color = palette.textMuted
                    )
                }

                HorizontalDivider(color = palette.borderSubtle)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FlowRow(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        project.technologies.forEachIndexed { index, tech ->
                            Text(
                                text = if (index < project.technologies.lastIndex) "$tech ·" else tech,
                                fontSize = 12.sp,
                                color = palette.textMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onClick)
                            .testTag("view_project_${project.id}"),
                        shape = RoundedCornerShape(10.dp),
                        color = palette.accentMuted
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = "View Project",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.accentBright
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.CallMade,
                                contentDescription = null,
                                tint = palette.accentBright,
                                modifier = Modifier.size(15.dp)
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
private fun ProjectDetailDialog(
    project: ProjectItem,
    onDismiss: () -> Unit,
    onDiscussSimilar: () -> Unit
) {
    val palette = LocalSoloPalette.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.80f))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .heightIn(max = 760.dp),
                shape = RoundedCornerShape(22.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Sticky top bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(palette.surface)
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = project.category.label,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.accentBright
                            )
                            Text(
                                text = "·",
                                fontSize = 12.sp,
                                color = palette.textMuted
                            )
                            Text(
                                text = project.year,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = palette.textMuted
                            )
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("project_modal_close")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close project details",
                                tint = palette.textMuted
                            )
                        }
                    }

                    HorizontalDivider(color = palette.borderSubtle)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .background(palette.bg)
                        ) {
                            Image(
                                painter = painterResource(id = project.imageRes),
                                contentDescription = project.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, palette.surface)
                                        )
                                    )
                            )
                        }

                        Column(
                            modifier = Modifier.padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = project.conceptStatus,
                                    fontSize = 12.sp,
                                    color = palette.textMuted
                                )
                                Text(
                                    text = project.title,
                                    fontFamily = OutfitFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 26.sp,
                                    color = palette.text
                                )
                                Text(
                                    text = project.description,
                                    fontSize = 15.sp,
                                    lineHeight = 23.sp,
                                    color = palette.textMuted
                                )
                            }

                            HorizontalDivider(color = palette.borderSubtle)

                            // Architecture notes
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Layers,
                                        contentDescription = null,
                                        tint = palette.accentBright,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "ARCHITECTURE NOTES",
                                        fontFamily = OutfitFontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 13.sp,
                                        letterSpacing = 1.2.sp,
                                        color = palette.text
                                    )
                                }
                                project.architectureNotes.forEach { note ->
                                    Text(
                                        text = "• $note",
                                        fontSize = 14.sp,
                                        lineHeight = 20.sp,
                                        color = palette.textMuted
                                    )
                                }
                            }

                            // Key deliverables
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "KEY DELIVERABLES",
                                    fontFamily = OutfitFontFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp,
                                    letterSpacing = 1.2.sp,
                                    color = palette.text
                                )
                                project.deliverables.forEach { item ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = palette.accentBright,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = item,
                                            fontSize = 14.sp,
                                            color = palette.textMuted
                                        )
                                    }
                                }
                            }

                            // Technologies
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Technologies",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.text
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    project.technologies.forEachIndexed { idx, tech ->
                                        Text(
                                            text = if (idx < project.technologies.lastIndex) "$tech ·" else tech,
                                            fontSize = 12.sp,
                                            color = palette.textMuted
                                        )
                                    }
                                }
                            }

                            HorizontalDivider(color = palette.borderSubtle)

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = onDiscussSimilar,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = palette.accent,
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("modal_discuss_button")
                                ) {
                                    Text(
                                        text = "Discuss Similar Work",
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                OutlinedButton(
                                    onClick = onDismiss,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, palette.borderSubtle),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("modal_close_preview_button")
                                ) {
                                    Text(
                                        text = "Close Preview",
                                        color = palette.textMuted
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
