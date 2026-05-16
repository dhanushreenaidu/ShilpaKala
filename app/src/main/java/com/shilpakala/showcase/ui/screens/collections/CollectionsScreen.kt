package com.shilpakala.showcase.ui.screens.collections

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shilpakala.showcase.ui.screens.explore.MuseumSculptureCard
import com.shilpakala.showcase.ui.screens.explore.ExploreViewModel
import com.shilpakala.showcase.ui.theme.GoldAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollectionsScreen(
    onNavigateToDetail: (String) -> Unit,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    // For now, using ExploreViewModel and filtering for favorites if logic exists, 
    // or just showing a curated "My Collection" view.
    val uiState by viewModel.uiState.collectAsState()
    
    // Simulating favorites for the demo if not implemented in VM
    val favorites = uiState.sculptures.take(4) 

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "MY CURATIONS", 
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp,
                        color = GoldAccent
                    ) 
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        val scrollState = rememberScrollState()
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(scrollState)
        ) {
            // ─── FAVORITES SECTION ──────────────────────────────────────────
            Text(
                "SAVED MASTERPIECES",
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 16.dp),
                style = MaterialTheme.typography.labelSmall,
                color = GoldAccent,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )

            if (favorites.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).height(120.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.1f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "Your collection starts here.",
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    favorites.forEach { sculpture ->
                        Box(modifier = Modifier.width(160.dp)) {
                            MuseumSculptureCard(
                                sculpture = sculpture, 
                                onClick = { onNavigateToDetail(sculpture.id) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // ─── CURATED THEMES ─────────────────────────────────────────────
            Text(
                "CURATED COLLECTIONS",
                modifier = Modifier.padding(start = 24.dp, bottom = 16.dp),
                style = MaterialTheme.typography.labelSmall,
                color = GoldAccent,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )

            val themes = listOf(
                "Temple Sanctum" to "Ancient stone deities from South India",
                "Mughal Elegance" to "Fine marble lattices and inlay works",
                "Bronze Legacies" to "Chola style lost-wax masterpieces",
                "Divine Clay" to "Rural terracotta and folk traditions"
            )

            themes.forEach { (title, subtitle) ->
                CuratedCollectionCard(title, subtitle)
            }

            Spacer(modifier = Modifier.height(120.dp))
        }
    }
}

@Composable
private fun CuratedCollectionCard(title: String, subtitle: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .height(100.dp),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.05f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(64.dp),
                shape = RoundedCornerShape(12.dp),
                color = GoldAccent.copy(alpha = 0.1f)
            ) {
                Icon(
                    Icons.Default.Stars, 
                    null, 
                    tint = GoldAccent, 
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward, 
                null, 
                tint = GoldAccent.copy(alpha = 0.3f)
            )
        }
    }
}
