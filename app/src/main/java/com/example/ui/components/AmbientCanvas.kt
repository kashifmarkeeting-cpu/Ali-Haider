package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.example.model.ThemeMotif
import com.example.ui.theme.LocalSoloPalette
import kotlinx.coroutines.isActive
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

private class AmbientParticle(
    var nx: Float,
    var ny: Float,
    val vx: Float,
    val vy: Float,
    val radiusDp: Float,
    val alpha: Float,
    val colorIndex: Int
)

private class MatrixColumnState(
    val nx: Float,
    var ny: Float,
    val speed: Float,
    val lengthDp: Float
)

@Composable
fun AmbientCanvas(
    isReducedMotion: Boolean,
    pointerNormalized: Offset,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    val particles = remember {
        val rng = Random(42)
        List(34) {
            AmbientParticle(
                nx = rng.nextFloat(),
                ny = rng.nextFloat(),
                vx = (rng.nextFloat() - 0.5f) * 0.00045f,
                vy = -0.00025f - rng.nextFloat() * 0.00055f,
                radiusDp = 1.2f + rng.nextFloat() * 2.1f,
                alpha = 0.18f + rng.nextFloat() * 0.45f,
                colorIndex = rng.nextInt(4)
            )
        }
    }

    val matrixCols = remember {
        val rng = Random(99)
        List(18) { i ->
            MatrixColumnState(
                nx = (i + 0.5f) / 18f,
                ny = rng.nextFloat(),
                speed = 0.0018f + rng.nextFloat() * 0.0028f,
                lengthDp = 75f + rng.nextFloat() * 115f
            )
        }
    }

    var simTime by remember { mutableFloatStateOf(0f) }
    var frameTick by remember { mutableStateOf(0L) }

    if (!isReducedMotion) {
        LaunchedEffect(Unit) {
            var lastNanos = 0L
            while (isActive) {
                withFrameNanos { nanos ->
                    if (lastNanos != 0L) {
                        val dt = ((nanos - lastNanos) / 1_000_000_000.0f).coerceIn(0f, 0.05f)
                        simTime += dt * 0.72f
                        val stepScale = dt * 60f
                        for (p in particles) {
                            p.nx += (p.vx + sin(simTime + p.ny * 6f) * 0.00015f) * stepScale
                            p.ny += p.vy * stepScale
                            if (p.ny < -0.02f) {
                                p.ny = 1.02f
                                p.nx = Random.nextFloat()
                            }
                            if (p.nx < -0.02f) p.nx = 1.02f
                            if (p.nx > 1.02f) p.nx = -0.02f
                        }
                        for (col in matrixCols) {
                            col.ny += col.speed * stepScale
                            if (col.ny > 1.22f) {
                                col.ny = -0.1f
                            }
                        }
                        frameTick++
                    }
                    lastNanos = nanos
                }
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.bg)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Read frameTick to drive redraws cleanly
            @Suppress("UNUSED_VARIABLE")
            val tick = frameTick
            val w = size.width
            val h = size.height
            if (w <= 0f || h <= 0f) return@Canvas

            // Static fallback / base radial atmosphere
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(palette.smokeColor, Color.Transparent),
                    center = Offset(w * 0.72f, h * 0.22f),
                    radius = max(w, h) * 0.72f
                )
            )
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(palette.accentMuted.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(w * 0.16f, h * 0.80f),
                    radius = max(w, h) * 0.60f
                )
            )

            if (isReducedMotion) return@Canvas

            // Interactive pointer/touch halo
            val px = pointerNormalized.x.coerceIn(0f, 1f) * w
            val py = pointerNormalized.y.coerceIn(0f, 1f) * h
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(palette.smokeColor, Color.Transparent),
                    center = Offset(px, py),
                    radius = max(w, h) * 0.45f
                )
            )

            // Theme-specific atmospheric geometry
            when (palette.motif) {
                ThemeMotif.CYBER_GRID -> {
                    val gridStep = 64.dp.toPx()
                    val gridColor = Color(0x0E38BDF8)
                    val offsetY = (simTime * 22.dp.toPx()) % gridStep

                    var x = 0f
                    while (x < w) {
                        drawLine(
                            color = gridColor,
                            start = Offset(x, 0f),
                            end = Offset(x, h),
                            strokeWidth = 1.dp.toPx()
                        )
                        x += gridStep
                    }
                    var y = offsetY
                    while (y < h) {
                        drawLine(
                            color = gridColor,
                            start = Offset(0f, y),
                            end = Offset(w, y),
                            strokeWidth = 1.dp.toPx()
                        )
                        y += gridStep
                    }

                    val scanRange = h + 160.dp.toPx()
                    val scanY = ((simTime * 68.dp.toPx()) % scanRange) - 80.dp.toPx()
                    val scanBand = 80.dp.toPx()
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0x1838BDF8),
                                Color.Transparent
                            ),
                            startY = scanY - scanBand / 2f,
                            endY = scanY + scanBand / 2f
                        ),
                        topLeft = Offset(0f, scanY - scanBand / 2f),
                        size = Size(w, scanBand)
                    )
                }

                ThemeMotif.MATRIX_RAIN -> {
                    val strokeW = 1.3.dp.toPx()
                    for (col in matrixCols) {
                        val cx = col.nx * w
                        val cy = col.ny * h
                        val lenPx = col.lengthDp.dp.toPx()
                        drawLine(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color(0x174ADE80),
                                    Color(0x3D84CC16)
                                ),
                                startY = cy - lenPx,
                                endY = cy
                            ),
                            start = Offset(cx, cy - lenPx),
                            end = Offset(cx, cy),
                            strokeWidth = strokeW
                        )
                    }
                }

                ThemeMotif.CRIMSON_BEAMS -> {
                    val beamAngleDeg = (16f + sin(simTime * 0.45f) * 2.2f)
                    rotate(degrees = beamAngleDeg, pivot = Offset(w * 0.75f, -60.dp.toPx())) {
                        val beamWidth = 220.dp.toPx()
                        drawRect(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0x26E11D48),
                                    Color(0x0AE11D48),
                                    Color.Transparent
                                ),
                                startY = -60.dp.toPx(),
                                endY = h * 1.35f
                            ),
                            topLeft = Offset(w * 0.75f - beamWidth / 2f, -60.dp.toPx()),
                            size = Size(beamWidth, h * 1.4f)
                        )
                    }
                }

                ThemeMotif.CROWN_SMOKE -> {
                    val minDim = min(w, h)
                    for (i in 0 until 3) {
                        val cx = w * (0.24f + i * 0.27f) + sin(simTime * 0.5f + i) * 42.dp.toPx()
                        val cy = h * (0.35f + (i % 2) * 0.25f) + cos(simTime * 0.4f + i) * 34.dp.toPx()
                        val r = minDim * 0.46f
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(palette.smokeColor, Color.Transparent),
                                center = Offset(cx, cy),
                                radius = r
                            ),
                            radius = r,
                            center = Offset(cx, cy)
                        )
                    }
                }
            }

            // Floating luminous motes
            val colorCount = palette.particleColors.size.coerceAtLeast(1)
            for (p in particles) {
                val color = palette.particleColors[p.colorIndex % colorCount]
                drawCircle(
                    color = color.copy(alpha = p.alpha),
                    radius = p.radiusDp.dp.toPx(),
                    center = Offset(p.nx * w, p.ny * h)
                )
            }
        }
    }
}
