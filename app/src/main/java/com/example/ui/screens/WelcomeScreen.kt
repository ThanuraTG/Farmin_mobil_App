package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun WelcomeScreen(
    currentLanguage: String,
    onLanguageToggle: (String) -> Unit,
    onProceed: () -> Unit
) {
    // Elegant breathing scale animation for the proceed button
    val infiniteTransition = rememberInfiniteTransition(label = "btn_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepForestDark)
            .drawBehind {
                // Draw luxury high-tech concentric circular grids mimicking the scanning globe in the screenshot!
                val w = size.width
                val h = size.height
                
                // Draw forest green background diagonal gradient
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(CardDarkBg, DeepForestDark),
                        center = Offset(w, h * 0.7f),
                        radius = w * 1.5f
                    )
                )

                // Concentric circles representing smart agriculture sensors/globe
                drawCircle(
                    color = SageGreen.copy(alpha = 0.15f),
                    radius = w * 0.45f,
                    center = Offset(w * 0.8f, h * 0.45f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(2f)
                )
                drawCircle(
                    color = VividEmerald.copy(alpha = 0.1f),
                    radius = w * 0.35f,
                    center = Offset(w * 0.8f, h * 0.45f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(4f)
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.05f),
                    radius = w * 0.25f,
                    center = Offset(w * 0.8f, h * 0.45f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(1.5f)
                )
            }
            .safeDrawingPadding()
    ) {
        
        // Language Toggle in the top corner (highly functional!)
        IconButton(
            onClick = {
                onLanguageToggle(if (currentLanguage == "en") "si" else "en")
            },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .background(Color.White.copy(alpha = 0.1f), CircleShape)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Translate,
                    contentDescription = "Switch Language",
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (currentLanguage == "en") "සිං" else "EN",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }

        // Main Content Overlay
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp, start = 24.dp, end = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            
            // Stylized "Digitalization" Badge matching the screenshot
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.12f))
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Small leaf icon
                    Text(
                        text = "🌱   Digitalization",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Large displays
            Text(
                text = Translations.getString("digital_agri", currentLanguage),
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.SansSerif,
                textAlign = TextAlign.Center,
                lineHeight = 40.sp,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = Translations.getString("solutions_practice", currentLanguage),
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 15.sp,
                fontFamily = FontFamily.SansSerif,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))

            // Pulsing proceed circular button matching screenshot precisely
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.1f))
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                // Radial border pulse
                Box(
                    modifier = Modifier
                        .size(64.dp * pulseScale)
                        .background(VividEmerald.copy(alpha = 0.3f), CircleShape)
                )

                // Core inner action white button
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .clickable { onProceed() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Proceed to Dashboard",
                        tint = DeepForestDark,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}
