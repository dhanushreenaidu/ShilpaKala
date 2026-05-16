package com.shilpakala.showcase.ui.screens.main

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.shilpakala.showcase.ui.navigation.Screen
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import com.shilpakala.showcase.ui.theme.GoldAccent
import com.shilpakala.showcase.ui.theme.MatteBlack

@Composable
fun MainScreen(
    navController: NavHostController,
    content: @Composable (PaddingValues) -> Unit
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val bottomTabScreens = listOf(
        Screen.Home,
        Screen.Gallery,
        Screen.Collections,
        Screen.Profile
    )
    
    val showBottomBar = bottomTabScreens.any { screen ->
        currentDestination?.hierarchy?.any { it.route == screen.route } == true
    }

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = fadeIn() + slideInVertically(initialOffsetY = { h -> h / 2 }),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { h -> h / 2 })
            ) {
                FloatingBottomNavigation(
                    navController = navController,
                    screens = bottomTabScreens
                )
            }
        }
    ) { padding ->
        content(padding)
    }
}

@Composable
fun FloatingBottomNavigation(
    navController: NavHostController,
    screens: List<Screen>
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val haptic = LocalHapticFeedback.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .shadow(
                    elevation = 20.dp,
                    shape = RoundedCornerShape(28.dp),
                    ambientColor = GoldAccent.copy(alpha = 0.5f),
                    spotColor = GoldAccent.copy(alpha = 0.5f)
                ),
            shape = RoundedCornerShape(28.dp),
            color = MatteBlack.copy(alpha = 0.9f),
            border = androidx.compose.foundation.BorderStroke(
                0.5.dp, 
                GoldAccent.copy(alpha = 0.2f)
            )
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                screens.forEach { screen ->
                    val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    
                    BottomTabItem(
                        screen = screen,
                        isSelected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun BottomTabItem(
    screen: Screen,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val icon = when (screen) {
        Screen.Home -> if (isSelected) Icons.Filled.Home else Icons.Outlined.Home
        Screen.Gallery -> if (isSelected) Icons.Filled.Collections else Icons.Outlined.Collections
        Screen.Collections -> if (isSelected) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder
        Screen.Profile -> if (isSelected) Icons.Filled.Person else Icons.Outlined.PersonOutline
        else -> Icons.Default.Circle
    }

    val label = when (screen) {
        Screen.Home -> "Explore"
        Screen.Gallery -> "Gallery"
        Screen.Collections -> "Saved"
        Screen.Profile -> "Studio"
        else -> ""
    }

    val animatedColor by animateColorAsState(
        targetValue = if (isSelected) GoldAccent else Color.White.copy(alpha = 0.4f),
        animationSpec = tween(300)
    )
    
    val animatedScale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.graphicsLayer { 
                scaleX = animatedScale
                scaleY = animatedScale 
            }
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = animatedColor,
                modifier = Modifier.size(26.dp)
            )
            
            AnimatedVisibility(
                visible = isSelected,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = GoldAccent,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
