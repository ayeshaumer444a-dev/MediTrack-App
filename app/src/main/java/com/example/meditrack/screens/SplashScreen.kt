package com.example.meditrack.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {

    var showContent by remember {
        mutableStateOf(false)
    }

    val logoScale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.65f,
        animationSpec = tween(
            durationMillis = 800,
            easing = FastOutSlowInEasing
        ),
        label = "Logo Animation"
    )

    LaunchedEffect(Unit) {

        showContent = true

        delay(2200)

        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF4F8FF),
                        Color.White
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        // Soft background circle - top right
        Box(
            modifier = Modifier
                .size(190.dp)
                .background(
                    color = Color(0xFFE7F0FF),
                    shape = CircleShape
                )
                .align(Alignment.TopEnd)
        )

        // Soft background circle - bottom left
        Box(
            modifier = Modifier
                .size(160.dp)
                .background(
                    color = Color(0xFFEAF8F3),
                    shape = CircleShape
                )
                .align(Alignment.BottomStart)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Animated logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(logoScale)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF4E7FE5),
                                Color(0xFF315BB5)
                            )
                        ),
                        shape = RoundedCornerShape(34.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Medication,
                    contentDescription = "MediTrack",
                    modifier = Modifier.size(65.dp),
                    tint = Color.White
                )
            }

            Spacer(
                modifier = Modifier.size(28.dp)
            )

            AnimatedVisibility(
                visible = showContent,
                enter = fadeIn(
                    animationSpec = tween(900)
                ) + scaleIn(
                    animationSpec = tween(900)
                )
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "MediTrack",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color(0xFF315BB5)
                    )

                    Spacer(
                        modifier = Modifier.size(8.dp)
                    )

                    Text(
                        text = "Your medicine, your health.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF6B7280)
                    )

                    Spacer(
                        modifier = Modifier.size(6.dp)
                    )

                    Text(
                        text = "Stay on track. Stay healthy.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF9CA3AF)
                    )
                }
            }
        }
    }
}