package com.shilpakala.showcase.ui.screens.onboarding

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shilpakala.showcase.ui.theme.*
import kotlinx.coroutines.launch

data class OnboardingPage(
    val icon: ImageVector,
    val accentColor: Color,
    val title: String,
    val subtitle: String,
    val backgroundColorTop: Color,
    val backgroundColorBottom: Color
)

private val onboardingPages = listOf(
    OnboardingPage(
        icon = Icons.Default.AccountBalance,
        accentColor = Color(0xFFD4AF37),
        title = "Discover Ancient Art",
        subtitle = "Explore rare sculptures and artworks crafted by master shilpis over generations — each piece a living testament to India's rich stone-carving heritage.",
        backgroundColorTop = Color(0xFF1A0A00),
        backgroundColorBottom = Color(0xFF2D1400)
    ),
    OnboardingPage(
        icon = Icons.Default.Person,
        accentColor = Color(0xFFDCC7A1),
        title = "Meet Traditional Shilpis",
        subtitle = "Connect with gifted artisans who have spent decades perfecting the ancient craft of sculpture — keepers of a tradition passed down through bloodlines.",
        backgroundColorTop = Color(0xFF0D1A00),
        backgroundColorBottom = Color(0xFF1A2E00)
    ),
    OnboardingPage(
        icon = Icons.Default.ZoomIn,
        accentColor = Color(0xFFCD853F),
        title = "Explore Sculptures in Detail",
        subtitle = "Witness the entire creation journey — from raw stone block to finished masterpiece — through our exclusive 3-stage timeline photography.",
        backgroundColorTop = Color(0xFF001A1A),
        backgroundColorBottom = Color(0xFF002D2D)
    ),
    OnboardingPage(
        icon = Icons.Default.Groups,
        accentColor = Color(0xFFB8860B),
        title = "Connect with Artisans Globally",
        subtitle = "Inquire, commission, and purchase directly from the artists. Support traditional craftsmanship and bring authentic Indian art into your home.",
        backgroundColorTop = Color(0xFF1A001A),
        backgroundColorBottom = Color(0xFF2D002D)
    )
)

@Composable
fun OnboardingScreen(
    onNavigateToLogin: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { pageIndex ->
            val page = onboardingPages[pageIndex]
            val isCurrentPage = pagerState.currentPage == pageIndex

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(page.backgroundColorTop, page.backgroundColorBottom, Color(0xFF0D0600))
                        )
                    )
            ) {
                // Ambient glow
                Box(
                    modifier = Modifier
                        .size(400.dp)
                        .align(Alignment.Center)
                        .alpha(0.08f)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(page.accentColor, Color.Transparent)
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Spacer(modifier = Modifier.height(80.dp))

                    // Animated Icon Container
                    val iconScale by animateFloatAsState(
                        targetValue = if (isCurrentPage) 1f else 0.8f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "iconScale"
                    )
                    val iconAlpha by animateFloatAsState(
                        targetValue = if (isCurrentPage) 1f else 0.4f,
                        animationSpec = tween(400),
                        label = "iconAlpha"
                    )

                    Box(
                        modifier = Modifier
                            .scale(iconScale)
                            .alpha(iconAlpha)
                    ) {
                        // Outer ring
                        Box(
                            modifier = Modifier
                                .size(180.dp)
                                .background(
                                    page.accentColor.copy(alpha = 0.08f),
                                    CircleShape
                                )
                        )
                        // Middle ring
                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .align(Alignment.Center)
                                .background(
                                    page.accentColor.copy(alpha = 0.12f),
                                    CircleShape
                                )
                        )
                        // Inner icon
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .align(Alignment.Center)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(page.accentColor, page.accentColor.copy(alpha = 0.7f))
                                    ),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = page.icon,
                                contentDescription = null,
                                tint = Color(0xFF1A0A00),
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(48.dp))

                    // Page number indicator above title
                    Text(
                        text = "${pageIndex + 1} / ${onboardingPages.size}",
                        color = page.accentColor.copy(alpha = 0.6f),
                        fontSize = 12.sp,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    AnimatedContent(
                        targetState = page.title,
                        transitionSpec = {
                            (fadeIn(tween(300)) + slideInVertically { it / 4 }) togetherWith
                            (fadeOut(tween(200)) + slideOutVertically { -it / 4 })
                        },
                        label = "titleAnim"
                    ) { title ->
                        Text(
                            text = title,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = page.accentColor,
                            textAlign = TextAlign.Center,
                            lineHeight = 34.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    AnimatedContent(
                        targetState = page.subtitle,
                        transitionSpec = {
                            fadeIn(tween(400, delayMillis = 100)) togetherWith fadeOut(tween(200))
                        },
                        label = "subtitleAnim"
                    ) { subtitle ->
                        Text(
                            text = subtitle,
                            fontSize = 15.sp,
                            color = SandstoneBeige.copy(alpha = 0.75f),
                            textAlign = TextAlign.Center,
                            lineHeight = 24.sp,
                            fontStyle = FontStyle.Italic
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // Bottom controls overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp, start = 24.dp, end = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dot indicators
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(onboardingPages.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    val dotWidth by animateDpAsState(
                        targetValue = if (isSelected) 28.dp else 8.dp,
                        animationSpec = tween(300),
                        label = "dotWidth"
                    )
                    val dotAlpha by animateFloatAsState(
                        targetValue = if (isSelected) 1f else 0.35f,
                        animationSpec = tween(300),
                        label = "dotAlpha"
                    )
                    Box(
                        modifier = Modifier
                            .width(dotWidth)
                            .height(8.dp)
                            .alpha(dotAlpha)
                            .background(
                                GoldAccent,
                                RoundedCornerShape(4.dp)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Navigation buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Skip button
                TextButton(
                    onClick = onNavigateToLogin
                ) {
                    Text(
                        "Skip",
                        color = SandstoneBeige.copy(alpha = 0.6f),
                        fontSize = 14.sp
                    )
                }

                // Continue / Get Started button
                Button(
                    onClick = {
                        if (pagerState.currentPage < onboardingPages.size - 1) {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else {
                            onNavigateToLogin()
                        }
                    },
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldAccent,
                        contentColor = Color(0xFF1A0A00)
                    ),
                    contentPadding = PaddingValues(horizontal = 28.dp, vertical = 14.dp)
                ) {
                    val isLast = pagerState.currentPage == onboardingPages.size - 1
                    AnimatedContent(
                        targetState = isLast,
                        transitionSpec = {
                            fadeIn(tween(200)) togetherWith fadeOut(tween(150))
                        },
                        label = "btnAnim"
                    ) { last ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                if (last) "Get Started" else "Continue",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            if (!last) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    Icons.Default.ArrowForward,
                                    null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
