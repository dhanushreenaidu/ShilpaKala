package com.shilpakala.showcase.ui.screens.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import androidx.hilt.navigation.compose.hiltViewModel
import com.shilpakala.showcase.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToOnboarding: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    var logoVisible by remember { mutableStateOf(false) }
    var taglineVisible by remember { mutableStateOf(false) }
    var particlesVisible by remember { mutableStateOf(false) }

    val logoAlpha by animateFloatAsState(
        targetValue = if (logoVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 900, easing = EaseOutCubic),
        label = "logoAlpha"
    )
    val logoScale by animateFloatAsState(
        targetValue = if (logoVisible) 1f else 0.6f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "logoScale"
    )
    val taglineAlpha by animateFloatAsState(
        targetValue = if (taglineVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 700, easing = EaseOut),
        label = "taglineAlpha"
    )

    // Infinite shimmer for the gold emblem
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val shimmer by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmer"
    )

    LaunchedEffect(Unit) {
        delay(200)
        logoVisible = true
        delay(600)
        taglineVisible = true
        delay(600)
        particlesVisible = true
        
        viewModel.isSeedingCompleted.collect { completed ->
            if (completed) {
                delay(400)
                val currentUser = FirebaseAuth.getInstance().currentUser
                if (currentUser != null) {
                    onNavigateToHome()
                } else {
                    onNavigateToOnboarding()
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF2D1400),
                        Color(0xFF1A0A00),
                        Color(0xFF0D0600)
                    ),
                    radius = 1200f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Ambient glow effect
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(0.15f * shimmer)
                .background(
                    Brush.radialGradient(
                        colors = listOf(GoldAccent, Color.Transparent)
                    ),
                    shape = RoundedCornerShape(50)
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Heritage Emblem with animation
            Box(
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
            ) {
                // Outer glow ring
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .alpha(0.3f * shimmer)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(GoldAccent.copy(alpha = 0.5f), Color.Transparent)
                            ),
                            shape = RoundedCornerShape(50)
                        )
                )
                // Main icon container
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .align(Alignment.Center)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(GoldAccent, Color(0xFFB8860B), Color(0xFF8B6914))
                            ),
                            shape = RoundedCornerShape(28.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountBalance,
                        contentDescription = null,
                        tint = Color(0xFF1A0A00),
                        modifier = Modifier.size(52.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // App name
            AnimatedVisibility(
                visible = logoVisible,
                enter = fadeIn(tween(700)) + slideInVertically(tween(700)) { 20 }
            ) {
                Text(
                    text = "SHILPA-KALA",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldAccent,
                    letterSpacing = 6.sp
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Decorative line
            AnimatedVisibility(
                visible = logoVisible,
                enter = fadeIn(tween(800, delayMillis = 200)) + expandHorizontally(tween(500))
            ) {
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(1.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color.Transparent, GoldAccent, Color.Transparent)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Tagline
            Text(
                text = "Preserving Heritage Through\nDigital Craftsmanship",
                fontSize = 13.sp,
                color = SandstoneBeige.copy(alpha = taglineAlpha * 0.75f),
                textAlign = TextAlign.Center,
                fontStyle = FontStyle.Italic,
                letterSpacing = 0.5.sp,
                lineHeight = 20.sp
            )
        }

        // Loading indicator at bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp)
                .alpha(taglineAlpha)
        ) {
            LinearProgressIndicator(
                modifier = Modifier.width(60.dp),
                color = GoldAccent,
                trackColor = GoldAccent.copy(alpha = 0.2f)
            )
        }
    }
}
