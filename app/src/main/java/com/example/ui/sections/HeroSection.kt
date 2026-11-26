package com.example.ui.sections

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PortfolioContent
import com.example.data.SoloThemes
import com.example.model.ThemeId
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    themeId: ThemeId,
    autoRotate: Boolean,
    secondsRemaining: Int,
    localTime: String,
    isReducedMotion: Boolean,
    isWideScreen: Boolean,
    onSelectTheme: (ThemeId) -> Unit,
    onExploreClick: () -> Unit,
    onConnectClick: () -> Unit,
    onScrollToAbout: () -> Unit,
    onSocialClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    val context = LocalContext.current
    val roles = PortfolioContent.Hero.ROLES

    var roleIndex by remember { mutableIntStateOf(0) }
    var typedRole by remember { mutableStateOf(roles.first()) }
    var glitchSkew by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(roleIndex, isReducedMotion) {
        val target = roles[roleIndex]
        if (isReducedMotion) {
            typedRole = target
            delay(3200L)
            roleIndex = (roleIndex + 1) % roles.size
            return@LaunchedEffect
        }

        typedRole = ""
        glitchSkew = -0.14f
        delay(80L)
        glitchSkew = 0.08f
        delay(80L)
        glitchSkew = 0f

        for (i in 1..target.length) {
            typedRole = target.substring(0, i)
            delay(46L)
        }
        delay(2700L)
        roleIndex = (roleIndex + 1) % roles.size
    }

    val animatedSkew by animateFloatAsState(
        targetValue = glitchSkew,
        animationSpec = spring(),
        label = "glitch_skew"
    )

    var dragX by remember { mutableFloatStateOf(0f) }
    var dragY by remember { mutableFloatStateOf(0f) }
    val parallaxX by animateFloatAsState(
        targetValue = if (isReducedMotion) 0f else dragX,
        animationSpec = spring(stiffness = 220f),
        label = "px"
    )
    val parallaxY by animateFloatAsState(
        targetValue = if (isReducedMotion) 0f else dragY,
        animationSpec = spring(stiffness = 220f),
        label = "py"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "hero_orbits")
    val outerOrbitDeg by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(28000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outer_orbit"
    )
    val innerOrbitDeg by infiniteTransition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(38000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "inner_orbit"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 86.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(28.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroCopyColumn(
                    modifier = Modifier.weight(1.25f),
                    typedRole = typedRole,
                    animatedSkew = animatedSkew,
                    isReducedMotion = isReducedMotion,
                    onExploreClick = onExploreClick,
                    onConnectClick = onConnectClick,
                    onOpenUrl = { url ->
                        onSocialClick()
                        runCatching {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    }
                )
                HeroPortraitStage(
                    modifier = Modifier.weight(1f),
                    localTime = localTime,
                    outerOrbitDeg = if (isReducedMotion) 0f else outerOrbitDeg,
                    innerOrbitDeg = if (isReducedMotion) 0f else innerOrbitDeg,
                    parallaxX = parallaxX,
                    parallaxY = parallaxY,
                    onDrag = { dx, dy ->
                        dragX = (dragX + dx * 0.14f).coerceIn(-18f, 18f)
                        dragY = (dragY + dy * 0.14f).coerceIn(-14f, 14f)
                    },
                    onDragEnd = {
                        dragX = 0f
                        dragY = 0f
                    }
                )
            }
        } else {
            HeroPortraitStage(
                modifier = Modifier.fillMaxWidth(),
                localTime = localTime,
                outerOrbitDeg = if (isReducedMotion) 0f else outerOrbitDeg,
                innerOrbitDeg = if (isReducedMotion) 0f else innerOrbitDeg,
                parallaxX = parallaxX,
                parallaxY = parallaxY,
                onDrag = { dx, dy ->
                    dragX = (dragX + dx * 0.14f).coerceIn(-16f, 16f)
                    dragY = (dragY + dy * 0.14f).coerceIn(-12f, 12f)
                },
                onDragEnd = {
                    dragX = 0f
                    dragY = 0f
                }
            )
            HeroCopyColumn(
                modifier = Modifier.fillMaxWidth(),
                typedRole = typedRole,
                animatedSkew = animatedSkew,
                isReducedMotion = isReducedMotion,
                onExploreClick = onExploreClick,
                onConnectClick = onConnectClick,
                onOpenUrl = { url ->
                    onSocialClick()
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    }
                }
            )
        }

        HorizontalDivider(color = palette.borderSubtle)

        // Bottom Studio Strip: Quick 4-Theme Selector + Scroll Cue
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.borderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SoloThemes.THEME_ORDER.forEach { id ->
                        val t = SoloThemes.get(id)
                        val active = id == themeId
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onSelectTheme(id) }
                                .testTag("hero_theme_chip_${id.storageKey}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) palette.surfaceElevated else Color.Transparent,
                            border = if (active) BorderStroke(1.dp, t.border) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.linearGradient(listOf(t.swatchStart, t.swatchEnd))
                                        )
                                )
                                Text(
                                    text = t.name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (active) palette.text else palette.textMuted
                                )
                            }
                        }
                    }

                    if (autoRotate) {
                        Text(
                            text = "Auto · ${secondsRemaining}s",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            color = palette.textMuted,
                            modifier = Modifier.padding(horizontal = 10.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onScrollToAbout)
                    .padding(horizontal = 6.dp, vertical = 10.dp)
                    .testTag("hero_scroll_explore_button"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "SCROLL TO EXPLORE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.6.sp,
                    color = palette.textMuted
                )
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = null,
                    tint = palette.accentBright,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroCopyColumn(
    typedRole: String,
    animatedSkew: Float,
    isReducedMotion: Boolean,
    onExploreClick: () -> Unit,
    onConnectClick: () -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = PortfolioContent.Hero.INTRO.uppercase(),
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 2.4.sp,
            color = palette.accentBright
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = PortfolioContent.Hero.GREETING,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 26.sp,
                color = palette.textMuted
            )
            Text(
                text = PortfolioContent.Hero.BRAND,
                style = TextStyle(
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 64.sp,
                    letterSpacing = 4.sp,
                    brush = Brush.linearGradient(
                        listOf(Color.White, palette.accentBright, palette.accent)
                    )
                )
            )
        }

        // Role typewriter + cursor
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.heightIn(min = 34.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(1.5.dp)
                    .background(palette.accentBright)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.graphicsLayer {
                    translationX = animatedSkew * 18f
                }
            ) {
                Text(
                    text = typedRole,
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 21.sp,
                    color = palette.text
                )
                if (!isReducedMotion) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Box(
                        modifier = Modifier
                            .width(2.dp)
                            .height(22.dp)
                            .background(palette.accentBright)
                    )
                }
            }
        }

        Text(
            text = PortfolioContent.Hero.DESCRIPTION,
            fontSize = 15.sp,
            lineHeight = 23.sp,
            color = palette.textMuted,
            modifier = Modifier.widthIn(max = 540.dp)
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onExploreClick,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.accent,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("hero_explore_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Explore,
                    contentDescription = null,
                    modifier = Modifier.size(17.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = PortfolioContent.Hero.PRIMARY_CTA,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(17.dp)
                )
            }

            OutlinedButton(
                onClick = onConnectClick,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, palette.border),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("hero_connect_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = null,
                    tint = palette.accentBright,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = PortfolioContent.Hero.SECONDARY_CTA,
                    color = palette.text,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Social Links + Decorative Studio Status
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            itemVerticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PortfolioContent.SOCIAL_LINKS.forEach { link ->
                    Surface(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onOpenUrl(link.url) }
                            .testTag("hero_social_${link.label.lowercase().replace(" ", "_")}"),
                        shape = RoundedCornerShape(12.dp),
                        color = palette.surface,
                        border = BorderStroke(1.dp, palette.borderSubtle)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            when (link.label) {
                                "GitHub" -> Icon(
                                    imageVector = Icons.Default.Code,
                                    contentDescription = "${link.label} (${link.handle})",
                                    tint = palette.textMuted,
                                    modifier = Modifier.size(18.dp)
                                )
                                "Instagram" -> Icon(
                                    imageVector = Icons.Default.PhotoCamera,
                                    contentDescription = "${link.label} (${link.handle})",
                                    tint = palette.textMuted,
                                    modifier = Modifier.size(18.dp)
                                )
                                "LinkedIn" -> Icon(
                                    imageVector = Icons.Default.WorkOutline,
                                    contentDescription = "${link.label} (${link.handle})",
                                    tint = palette.textMuted,
                                    modifier = Modifier.size(18.dp)
                                )
                                else -> Text(
                                    text = "𝕏",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = palette.textMuted
                                )
                            }
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = palette.accentBright,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = PortfolioContent.Hero.STUDIO_STATUS,
                    fontSize = 12.sp,
                    color = palette.textMuted
                )
            }
        }
    }
}

@Composable
private fun HeroPortraitStage(
    localTime: String,
    outerOrbitDeg: Float,
    innerOrbitDeg: Float,
    parallaxX: Float,
    parallaxY: Float,
    onDrag: (Float, Float) -> Unit,
    onDragEnd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Box(
        modifier = modifier
            .heightIn(min = 340.dp, max = 470.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = onDragEnd,
                    onDragCancel = onDragEnd,
                    onDrag = { change, dragAmount ->
                        change.consume()
                        onDrag(dragAmount.x, dragAmount.y)
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        // Atmospheric volumetric glow & orbital rings
        Canvas(
            modifier = Modifier
                .size(340.dp)
                .offset { IntOffset((-parallaxX * 0.4f).roundToInt(), (-parallaxY * 0.4f).roundToInt()) }
        ) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val maxR = size.minDimension / 2f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(palette.glow.copy(alpha = 0.48f), Color.Transparent),
                    center = center,
                    radius = maxR
                ),
                radius = maxR,
                center = center
            )

            // Outer dashed rotating orbit with glowing node
            rotate(degrees = outerOrbitDeg, pivot = center) {
                val outerR = maxR * 0.92f
                drawCircle(
                    color = palette.border,
                    radius = outerR,
                    center = center,
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                    )
                )
                drawCircle(
                    color = palette.accentBright,
                    radius = 5.dp.toPx(),
                    center = Offset(center.x, center.y - outerR)
                )
            }

            // Inner rotating orbit
            rotate(degrees = innerOrbitDeg, pivot = center) {
                val innerR = maxR * 0.72f
                drawCircle(
                    color = palette.borderSubtle,
                    radius = innerR,
                    center = center,
                    style = Stroke(width = 1.2.dp.toPx())
                )
            }
        }

        // Uncropped original portrait preserving proportions
        Box(
            modifier = Modifier
                .widthIn(max = 320.dp)
                .offset { IntOffset(parallaxX.roundToInt(), parallaxY.roundToInt()) },
            contentAlignment = Alignment.BottomCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.solo_portrait),
                contentDescription = "Portrait of SOLO wearing sunglasses and earphones",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp)
            )
            // Soft bottom edge blend into canvas background
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, palette.bg)
                        )
                    )
            )
        }

        // Top-left theme framing chip
        Surface(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 8.dp, start = 4.dp),
            shape = RoundedCornerShape(10.dp),
            color = palette.surface.copy(alpha = 0.82f),
            border = BorderStroke(1.dp, palette.border)
        ) {
            Text(
                text = "SOLO · ${palette.name}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                color = palette.textMuted,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }

        // Bottom-right live clock chip
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 24.dp, end = 4.dp),
            shape = RoundedCornerShape(10.dp),
            color = palette.surface.copy(alpha = 0.82f),
            border = BorderStroke(1.dp, palette.border)
        ) {
            Text(
                text = localTime,
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                color = palette.text,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }
    }
}
