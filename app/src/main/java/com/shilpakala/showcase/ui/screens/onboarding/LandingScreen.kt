package com.shilpakala.showcase.ui.screens.onboarding

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.shilpakala.showcase.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun LandingScreen(
    onExploreGallery: () -> Unit,
    onContinueWithGoogle: () -> Unit,
    onSignIn: () -> Unit,
    onBecomeArtisan: () -> Unit
) {
    val scrollState = rememberScrollState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Parallax Background
        AsyncImage(
            model = "https://images.unsplash.com/photo-1590013330462-09494958f33c?q=80&w=2070&auto=format&fit=crop",
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    translationY = -scrollState.value * 0.4f
                }
                .alpha(0.35f),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f), Color.Black)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Hero Section
            HeroSection()

            Spacer(modifier = Modifier.height(60.dp))

            // Rotating Showcase
            ShowcaseSection()

            Spacer(modifier = Modifier.height(60.dp))

            // Heritage Info Sections
            HeritageInfoSection(
                title = "Preserving Indian Stone Heritage",
                description = "Our mission is to bring the timeless beauty of Indian stone carving to the global stage, ensuring every chisel stroke is celebrated."
            )

            HeritageInfoSection(
                title = "Discover Master Sculptors",
                description = "Connect directly with 'Shilpis' from heritage villages like Shivarapatna, whose hands breathe life into silent stones."
            )

            HeritageInfoSection(
                title = "Ancient Temples to Modern Buyers",
                description = "Bridging the gap between millenia-old traditions and contemporary luxury spaces."
            )

            Spacer(modifier = Modifier.height(80.dp))

            // CTA Section
            CTASection(
                onExploreGallery = onExploreGallery,
                onContinueWithGoogle = onContinueWithGoogle,
                onSignIn = onSignIn,
                onBecomeArtisan = onBecomeArtisan
            )

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}

@Composable
fun HeroSection() {
    val infiniteTransition = rememberInfiniteTransition(label = "hero")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 120.dp, start = 24.dp, end = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "SHILPA-KALA",
            fontSize = 30.sp,
            fontWeight = FontWeight.Light,
            color = GoldAccent,
            modifier = Modifier.alpha(alpha),
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(1.dp)
                .background(GoldAccent.copy(alpha = 0.4f))
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "PREMIUM DIGITAL SHOWCASE",
            fontSize = 12.sp,
            color = SandstoneBeige,
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ShowcaseSection() {
    val pagerState = rememberPagerState(pageCount = { 3 })
    
    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            val nextPage = (pagerState.currentPage + 1) % 3
            pagerState.animateScrollToPage(nextPage)
        }
    }

    val images = listOf(
        "https://upload.wikimedia.org/wikipedia/commons/6/6b/01_Madanika_at_Chennakeshava_Temple.jpg",
        "https://images.unsplash.com/photo-1605649487212-47bdab064df7?auto=format&fit=crop&w=1200",
        "https://images.unsplash.com/photo-1590013330462-09494958f33c?auto=format&fit=crop&w=1200"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .height(350.dp)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 48.dp),
            pageSpacing = 16.dp
        ) { page ->
            var isLoading by remember { mutableStateOf(true) }
            
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val pageOffset = (
                            (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                        )
                        val scale = 1f - (pageOffset * 0.1f).let { kotlin.math.abs(it) }.coerceIn(0f, 0.2f)
                        scaleX = scale
                        scaleY = scale
                        alpha = 1f - (pageOffset * 0.3f).let { kotlin.math.abs(it) }.coerceIn(0f, 0.5f)
                    },
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFF1A1A1A),
                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.1f))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = GoldAccent,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    
                    AsyncImage(
                        model = coil.request.ImageRequest.Builder(androidx.compose.ui.platform.LocalContext.current)
                            .data(images[page])
                            .crossfade(true)
                            .build(),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                        onLoading = { isLoading = true },
                        onSuccess = { isLoading = false },
                        onError = { isLoading = false }
                    )
                    
                    // Subtle overlay gradient
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
                                )
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun HeritageInfoSection(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 24.dp)
    ) {
        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = GoldAccent,
            lineHeight = 32.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = description,
            fontSize = 16.sp,
            color = SandstoneBeige.copy(alpha = 0.7f),
            lineHeight = 24.sp
        )
    }
}

@Composable
fun CTASection(
    onExploreGallery: () -> Unit,
    onContinueWithGoogle: () -> Unit,
    onSignIn: () -> Unit,
    onBecomeArtisan: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = onExploreGallery,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("EXPLORE GALLERY", color = Color.Black, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = onContinueWithGoogle,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, SandstoneBeige.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("CONTINUE WITH GOOGLE", color = SandstoneBeige)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextButton(onClick = onSignIn) {
                Text("SIGN IN", color = GoldAccent)
            }
            TextButton(onClick = onBecomeArtisan) {
                Text("BECOME AN ARTISAN", color = GoldAccent)
            }
        }
    }
}
