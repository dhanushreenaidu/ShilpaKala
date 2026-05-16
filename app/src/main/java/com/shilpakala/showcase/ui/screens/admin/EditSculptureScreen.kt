package com.shilpakala.showcase.ui.screens.admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.shilpakala.showcase.domain.model.TimelineStage
import com.shilpakala.showcase.ui.theme.GoldAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSculptureScreen(
    onNavigateBack: () -> Unit,
    viewModel: EditSculptureViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val sculpture = uiState.sculpture

    // State for fields
    var title by remember(sculpture?.id) { mutableStateOf(sculpture?.title ?: "") }
    var description by remember(sculpture?.id) { mutableStateOf(sculpture?.description ?: "") }
    var material by remember(sculpture?.id) { mutableStateOf(sculpture?.material ?: "") }
    var heritageStyle by remember(sculpture?.id) { mutableStateOf(sculpture?.heritageStyle ?: "") }
    var dimensions by remember(sculpture?.id) { mutableStateOf(sculpture?.dimensions ?: "") }
    var weight by remember(sculpture?.id) { mutableStateOf(sculpture?.weight ?: "") }
    var priceText by remember(sculpture?.id) { mutableStateOf(sculpture?.price?.toString() ?: "") }
    var category by remember(sculpture?.id) { mutableStateOf(sculpture?.category ?: "") }
    var story by remember(sculpture?.id) { mutableStateOf(sculpture?.story ?: "") }
    var tagsText by remember(sculpture?.id) { mutableStateOf(sculpture?.tags?.joinToString(", ") ?: "") }
    var existingImages by remember(sculpture?.id) { mutableStateOf(sculpture?.images ?: emptyList()) }
    var newImageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var timelineStages by remember(sculpture?.id) { mutableStateOf(sculpture?.timelineStages ?: emptyList()) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris ->
        newImageUris = newImageUris + uris
    }

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onNavigateBack()
        }
    }

    LaunchedEffect(uiState.error) {
        uiState.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("EDIT MASTERPIECE", style = MaterialTheme.typography.labelLarge, letterSpacing = 2.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = GoldAccent)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                Text("REVISE DETAILS", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Light, color = GoldAccent)
                Spacer(modifier = Modifier.height(32.dp))

                // Image Management
                Text("GALLERY IMAGES", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        onClick = { imagePicker.launch("image/*") },
                        modifier = Modifier.size(100.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.5.dp, GoldAccent.copy(alpha = 0.3f))
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                            Icon(Icons.Default.AddPhotoAlternate, null, tint = GoldAccent)
                            Text("Add", style = MaterialTheme.typography.labelSmall)
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        itemsIndexed(existingImages) { _, url ->
                            Box {
                                AsyncImage(model = url, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(100.dp).clip(RoundedCornerShape(12.dp)))
                                IconButton(
                                    onClick = { existingImages = existingImages.filter { it != url } },
                                    modifier = Modifier.align(Alignment.TopEnd).size(24.dp).background(Color.Black.copy(alpha = 0.6f), CircleShape).padding(4.dp)
                                ) {
                                    Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                        itemsIndexed(newImageUris) { _, uri ->
                            Box {
                                AsyncImage(model = uri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(100.dp).clip(RoundedCornerShape(12.dp)))
                                IconButton(
                                    onClick = { newImageUris = newImageUris.filter { it != uri } },
                                    modifier = Modifier.align(Alignment.TopEnd).size(24.dp).background(Color.Black.copy(alpha = 0.6f), CircleShape).padding(4.dp)
                                ) {
                                    Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))

                // Details
                Text("ARTWORK DETAILS", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
                Spacer(modifier = Modifier.height(16.dp))
                
                ArtisanTextField(value = title, onValueChange = { title = it }, label = "Title")
                ArtisanTextField(value = description, onValueChange = { description = it }, label = "Description", singleLine = false, minLines = 3)
                
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ArtisanTextField(value = category, onValueChange = { category = it }, label = "Category", modifier = Modifier.weight(1f))
                    ArtisanTextField(value = material, onValueChange = { material = it }, label = "Material", modifier = Modifier.weight(1f))
                }
                
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ArtisanTextField(value = heritageStyle, onValueChange = { heritageStyle = it }, label = "Heritage Style", modifier = Modifier.weight(1f))
                    ArtisanTextField(value = priceText, onValueChange = { priceText = it }, label = "Price (₹)", modifier = Modifier.weight(1f))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ArtisanTextField(value = dimensions, onValueChange = { dimensions = it }, label = "Dimensions", modifier = Modifier.weight(1f))
                    ArtisanTextField(value = weight, onValueChange = { weight = it }, label = "Weight", modifier = Modifier.weight(1f))
                }

                ArtisanTextField(value = story, onValueChange = { story = it }, label = "The Story Behind This Work", singleLine = false, minLines = 2)
                ArtisanTextField(value = tagsText, onValueChange = { tagsText = it }, label = "Tags (comma separated)")
                
                Spacer(modifier = Modifier.height(32.dp))

                // Timeline Management
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("CREATION TIMELINE", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp, modifier = Modifier.weight(1f))
                    TextButton(onClick = { timelineStages = timelineStages + TimelineStage() }) {
                        Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                        Text("ADD STAGE")
                    }
                }
                
                timelineStages.forEachIndexed { index, stage ->
                    TimelineStageEditor(
                        stage = stage,
                        onUpdate = { updated -> timelineStages = timelineStages.toMutableList().apply { set(index, updated) } },
                        onRemove = { timelineStages = timelineStages.toMutableList().apply { removeAt(index) } }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = {
                        val tags = tagsText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                        viewModel.saveSculpture(
                            title, description, material, dimensions, weight, priceText,
                            category, heritageStyle, story, tags, existingImages, newImageUris, timelineStages
                        )
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    enabled = !uiState.isSaving && title.isNotEmpty(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = Color.Black)
                ) {
                    if (uiState.isSaving) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.Black)
                    } else {
                        Text("SAVE CHANGES", fontWeight = FontWeight.Bold)
                    }
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

