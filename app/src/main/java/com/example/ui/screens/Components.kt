package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

/**
 * Custom half-circle gauge matching the "Crop Distribution" of the third screenshot.
 */
@Composable
fun CropAllocationGauge(
    totalHectares: Double,
    modifier: Modifier = Modifier
) {
    var animateTrigger by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        animateTrigger = true
    }
    
    val sweepAngleAnimate by animateTransition(target = 180f, enabled = animateTrigger)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(240.dp, 160.dp)) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            
            val arcRadius = canvasWidth / 2 - 30.dp.toPx()
            val centerOffset = Offset(canvasWidth / 2, canvasHeight - 20.dp.toPx())

            // 1. Draw background dim arc
            drawArc(
                color = CardDarkBgSecondary,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round),
                size = Size(arcRadius * 2, arcRadius * 2),
                topLeft = Offset(centerOffset.x - arcRadius, centerOffset.y - arcRadius)
            )

            // 2. Draw colored gradient arc (Green -> Yellow -> Orange)
            drawArc(
                brush = Brush.horizontalGradient(
                    colors = listOf(HeatGreen, HeatYellow, HeatRed)
                ),
                startAngle = 180f,
                sweepAngle = sweepAngleAnimate,
                useCenter = false,
                style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round),
                size = Size(arcRadius * 2, arcRadius * 2),
                topLeft = Offset(centerOffset.x - arcRadius, centerOffset.y - arcRadius)
            )

            // 3. Draw tick marks mirroring the speedometer detail in the screenshot
            val ticksCount = 40
            for (i in 0..ticksCount) {
                val fraction = i.toFloat() / ticksCount
                val angleRad = (180f + fraction * 180f) * (Math.PI / 180f).toFloat()

                val innerRadius = arcRadius - 16.dp.toPx()
                val outerRadius = arcRadius - 28.dp.toPx()

                val startX = centerOffset.x + innerRadius * cos(angleRad)
                val startY = centerOffset.y + innerRadius * sin(angleRad)
                val endX = centerOffset.x + outerRadius * cos(angleRad)
                val endY = centerOffset.y + outerRadius * sin(angleRad)

                drawStrokeLine(
                    color = if (fraction < 0.8) WhiteTransparent else RedTransparent,
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = 2.dp.toPx()
                )
            }
        }

        // Center labels
        Column(
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Hectares",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 12.sp,
                    color = Color.LightGray
                )
            )
            Text(
                text = String.format("%.1f", totalHectares),
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 38.sp,
                    color = Color.White
                )
            )
        }
    }
}

private val WhiteTransparent = Color.White.copy(alpha = 0.35f)
private val RedTransparent = Color(0xFFFF5252).copy(alpha = 0.45f)

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawStrokeLine(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float
) {
    drawLine(
        color = color,
        start = start,
        end = end,
        strokeWidth = strokeWidth
    )
}

@Composable
private fun animateTransition(target: Float, enabled: Boolean): State<Float> {
    return animateFloatAsState(
        targetValue = if (enabled) target else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessVeryLow),
        label = "gauge_anim"
    )
}

/**
 * A beautiful temperature gradient progress bar matching the middle "Weather" widget.
 */
@Composable
fun WeatherProgressHeatbar() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        // Temperature Labels Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("6°", "27°", "28°", "29°", "31°", "32°", "33°", "34°").forEach { temp ->
                Text(
                    text = temp,
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Heatbar linear gradient matching the middle screenshot
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(18.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF4CAF50), // Cool Green at 9 AM
                            Color(0xFF8BC34A),
                            Color(0xFFFFEB3B), // Warm Yellow at 12 PM
                            Color(0xFFFF9800),
                            Color(0xFFF44336)  // Red peak at 3 PM
                        )
                    ),
                    shape = MaterialTheme.shapes.extraSmall
                )
        ) {}

        Spacer(modifier = Modifier.height(4.dp))

        // Hourly timeline
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("9 AM", "10 AM", "11 AM", "12 PM", "1PM", "2 PM", "3 PM").forEach { hour ->
                Text(
                    text = hour,
                    fontSize = 9.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * A customized sparkline component matching the middle "Water" widget.
 * Simulates soil moisture history in an interactive grid canvas.
 */
@Composable
fun WaterSparkline(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height

        // Draw horizontal grid divider lines matching the screenshot
        val gridLines = 4
        for (i in 0..gridLines) {
            val y = (height / gridLines) * i
            drawLine(
                color = Color.White.copy(alpha = 0.15f),
                start = Offset(0f, y),
                end = Offset(width, y),
                strokeWidth = 1.dp.toPx()
            )
        }

        // Generate moisture point segments
        val points = listOf(
            Offset(0.0f, 0.45f),
            Offset(0.15f, 0.5f),
            Offset(0.3f, 0.42f),
            Offset(0.45f, 0.65f), // drop indicating danger level
            Offset(0.6f, 0.68f),
            Offset(0.75f, 0.35f),
            Offset(0.9f, 0.32f),
            Offset(1.0f, 0.3f)
        )

        // Draw segments with corresponding color
        for (idx in 0 until points.size - 1) {
            val p1 = points[idx]
            val p2 = points[idx + 1]

            val startX = p1.x * width
            val startY = p1.y * height
            val endX = p2.x * width
            val endY = p2.y * height

            val segmentColor = if (p1.y > 0.6f || p2.y > 0.6f) {
                HeatRed // Danger level indicators
            } else {
                HeatGreen // Good levels
            }

            drawLine(
                color = segmentColor,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = 2.dp.toPx()
            )

            // Draw a subtle helper indicator box matching the screenshot's green lines
            drawCircle(
                color = segmentColor,
                radius = 3.dp.toPx(),
                center = Offset(startX, startY)
            )
        }
    }
}
