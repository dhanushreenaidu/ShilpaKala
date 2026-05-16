package com.shilpakala.showcase.ui.screens.auth

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.shilpakala.showcase.domain.model.Role
import com.shilpakala.showcase.ui.theme.GoldAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToArtistEdit: () -> Unit,
    onNavigateToArtisanDashboard: () -> Unit,
    onNavigateToAddSculpture: () -> Unit,
    onNavigateToGallery: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val user = uiState.user
    val scrollState = rememberScrollState()

    LaunchedEffect(uiState.user == null && !uiState.isLoading) {
        if (uiState.user == null && !uiState.isLoading) {
            onNavigateToLogin()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PROFILE", style = MaterialTheme.typography.labelLarge, letterSpacing = 4.sp) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ─── PROFILE IMAGE ───────────────────────────────────────────
            Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f))
            ) {
                if (!user?.photoUrl.isNullOrEmpty()) {
                    AsyncImage(
                        model = user?.photoUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(Icons.Default.Person, null, tint = GoldAccent, modifier = Modifier.padding(32.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = user?.name ?: "Heritage Seeker",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Light,
                letterSpacing = 2.sp
            )
            Text(
                text = user?.email ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // ─── ACTIONS ──────────────────────────────────────────────────
            ProfileLink(Icons.Default.FavoriteBorder, "SAVED MASTERPIECES", onNavigateToGallery)
            
            if (user?.role == Role.ARTIST || user?.role == Role.ADMIN) {
                ProfileLink(Icons.Default.Dashboard, "ARTISAN DASHBOARD", onNavigateToArtisanDashboard)
                ProfileLink(Icons.Default.Add, "UPLOAD NEW WORK", onNavigateToAddSculpture)
            }

            Spacer(modifier = Modifier.height(48.dp))
            
            // ─── SYSTEM ───────────────────────────────────────────────────
            Text("SYSTEM CONTROL", style = MaterialTheme.typography.labelSmall, letterSpacing = 2.sp, color = GoldAccent)
            Spacer(modifier = Modifier.height(16.dp))
            
            SystemAction("SEED REALISTIC DATA", Icons.Default.AutoAwesome) {
                viewModel.seedDemoData()
            }
            
            SystemAction("FACTORY RESET APP", Icons.Default.DeleteForever, color = Color(0xFFFF6B6B)) {
                viewModel.factoryReset()
            }

            Spacer(modifier = Modifier.height(48.dp))

            TextButton(
                onClick = { viewModel.logout(); onNavigateToLogin() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("LOGOUT SESSION", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f), letterSpacing = 2.sp)
            }

            Spacer(modifier = Modifier.height(100.dp))
        }
    }
    
    if (uiState.isLoading) {
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = GoldAccent)
        }
    }
}

@Composable
fun ProfileLink(icon: ImageVector, text: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.5.dp, GoldAccent.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = GoldAccent, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(20.dp))
            Text(text, style = MaterialTheme.typography.labelLarge, letterSpacing = 2.sp)
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Default.KeyboardArrowRight, null, tint = GoldAccent.copy(alpha = 0.3f))
        }
    }
}

@Composable
fun SystemAction(text: String, icon: ImageVector, color: Color = GoldAccent, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.05f),
        border = BorderStroke(0.5.dp, color.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text, style = MaterialTheme.typography.labelMedium, color = color, letterSpacing = 1.sp)
        }
    }
}
