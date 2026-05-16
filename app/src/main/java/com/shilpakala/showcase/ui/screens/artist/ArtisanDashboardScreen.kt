package com.shilpakala.showcase.ui.screens.artist

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.ui.theme.GoldAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtisanDashboardScreen(
    onNavigateToAddSculpture: () -> Unit,
    onNavigateToEditSculpture: (String) -> Unit,
    onNavigateToProfileEdit: () -> Unit,
    onNavigateToDetail: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: ArtisanDashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var sculptureToDelete by remember { mutableStateOf<Sculpture?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("DASHBOARD", style = MaterialTheme.typography.labelLarge, letterSpacing = 4.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, null, tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddSculpture,
                containerColor = GoldAccent,
                contentColor = Color.Black,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Add, null)
            }
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = GoldAccent)
            }
        } else if (uiState.error != null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.ErrorOutline, null, tint = Color(0xFFFF6B6B), modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(uiState.error!!, color = Color.White.copy(alpha = 0.7f), textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { viewModel.loadDashboardData() }, colors = ButtonDefaults.buttonColors(containerColor = GoldAccent)) {
                        Text("RETRY", color = Color.Black)
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(24.dp)
            ) {
                item {
                    Text(
                        text = "WELCOME, ${uiState.artistProfile?.name?.uppercase() ?: "SHILPI"}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Light,
                        letterSpacing = 2.sp,
                        color = GoldAccent
                    )
                    Text(
                        "Manage your heritage portfolio and inquiries.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        DashboardStat(Modifier.weight(1f), "VIEWS", uiState.totalViews.toString(), Icons.Default.Visibility)
                        DashboardStat(Modifier.weight(1f), "INQUIRIES", uiState.totalInquiries.toString(), Icons.Default.Chat)
                    }
                    Spacer(modifier = Modifier.height(40.dp))
                }

                item {
                    Text("MY MASTERPIECES", style = MaterialTheme.typography.labelSmall, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                }

                if (uiState.mySculptures.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No artworks listed yet.", color = GoldAccent.copy(alpha = 0.5f))
                        }
                    }
                } else {
                    items(uiState.mySculptures) { sculpture ->
                        ArtisanSculptureRow(
                            sculpture = sculpture,
                            onClick = { onNavigateToDetail(sculpture.id) },
                            onEditClick = { onNavigateToEditSculpture(sculpture.id) },
                            onDeleteClick = { sculptureToDelete = sculpture }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(100.dp)) }
            }
        }
    }

    if (sculptureToDelete != null) {
        AlertDialog(
            onDismissRequest = { sculptureToDelete = null },
            title = { Text("DELETE MASTERPIECE?") },
            text = { Text("This will permanently remove '${sculptureToDelete?.title}' from your portfolio and the gallery. This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        sculptureToDelete?.let { viewModel.deleteSculpture(it) }
                        sculptureToDelete = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFF6B6B))
                ) {
                    Text("DELETE PERMANENTLY")
                }
            },
            dismissButton = {
                TextButton(onClick = { sculptureToDelete = null }) {
                    Text("CANCEL")
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = GoldAccent,
            textContentColor = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun DashboardStat(modifier: Modifier, label: String, value: String, icon: ImageVector) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.5.dp, GoldAccent.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, null, tint = GoldAccent, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = GoldAccent.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun ArtisanSculptureRow(
    sculpture: Sculpture,
    onClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.5.dp, GoldAccent.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = sculpture.images.firstOrNull(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(sculpture.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    text = if (sculpture.price > 0) "₹${String.format("%,.0f", sculpture.price)}" else "Price not set",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (sculpture.price > 0) GoldAccent else Color(0xFFFF6B6B)
                )
            }
            Row {
                IconButton(onClick = onEditClick) {
                    Icon(Icons.Default.Edit, null, tint = GoldAccent, modifier = Modifier.size(20.dp))
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(Icons.Default.Delete, null, tint = Color(0xFFFF6B6B).copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}
