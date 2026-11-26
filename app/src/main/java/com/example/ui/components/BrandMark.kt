package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily

enum class BrandMarkSize(val boxDp: Dp, val fontSp: Int) {
    SM(28.dp, 16),
    MD(34.dp, 18),
    LG(52.dp, 22)
}

@Composable
fun BrandMark(
    modifier: Modifier = Modifier,
    size: BrandMarkSize = BrandMarkSize.MD,
    showWordmark: Boolean = true
) {
    val palette = LocalSoloPalette.current

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Canvas(modifier = Modifier.size(size.boxDp)) {
            val scale = this.size.width / 48f
            val pad = 3f * scale
            val boxSide = 42f * scale
            val radius = 11f * scale

            drawRoundRect(
                color = palette.surface,
                topLeft = Offset(pad, pad),
                size = Size(boxSide, boxSide),
                cornerRadius = CornerRadius(radius, radius)
            )
            drawRoundRect(
                color = palette.border,
                topLeft = Offset(pad, pad),
                size = Size(boxSide, boxSide),
                cornerRadius = CornerRadius(radius, radius),
                style = Stroke(width = 1.5f * scale)
            )

            val crown = Path().apply {
                moveTo(12f * scale, 31f * scale)
                lineTo(15.5f * scale, 18.5f * scale)
                lineTo(24f * scale, 24.5f * scale)
                lineTo(32.5f * scale, 18.5f * scale)
                lineTo(36f * scale, 31f * scale)
                close()
            }
            drawPath(
                path = crown,
                color = palette.accentBright,
                style = Stroke(
                    width = 2.1f * scale,
                    join = StrokeJoin.Round
                )
            )

            drawCircle(
                color = palette.accentBright,
                radius = 1.85f * scale,
                center = Offset(15.5f * scale, 14.5f * scale)
            )
            drawCircle(
                color = palette.text,
                radius = 2.15f * scale,
                center = Offset(24f * scale, 12.5f * scale)
            )
            drawCircle(
                color = palette.accentBright,
                radius = 1.85f * scale,
                center = Offset(32.5f * scale, 14.5f * scale)
            )

            drawLine(
                color = palette.accent,
                start = Offset(15f * scale, 35.5f * scale),
                end = Offset(33f * scale, 35.5f * scale),
                strokeWidth = 2.0f * scale,
                cap = StrokeCap.Round
            )
        }

        if (showWordmark) {
            Text(
                text = "SOLO",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = size.fontSp.sp,
                letterSpacing = 3.sp,
                color = palette.text
            )
        }
    }
}
