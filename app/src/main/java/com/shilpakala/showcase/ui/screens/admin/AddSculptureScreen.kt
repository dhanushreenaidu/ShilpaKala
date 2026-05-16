package com.shilpakala.showcase.ui.screens.admin

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.shilpakala.showcase.domain.model.TimelineStage
import com.shilpakala.showcase.ui.theme.GoldAccent
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSculptureScreen(
    onNavigateBack: () -> Unit,
    viewModel: AddSculptureViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var material by remember { mutableStateOf("") }
    var heritageStyle by remember { mutableStateOf("") }
    var dimensions by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Stone Sculptures") }
    var story by remember { mutableStateOf("") }
    var tagsText by remember { mutableStateOf("") }
    
    var selectedImages by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var timelineStages by remember { mutableStateOf<List<TimelineStage>>(emptyList()) }
    
    // Camera Support
    var tempImageUri by remember { mutableStateOf<Uri?>(null) }
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success && tempImageUri != null) {
            selectedImages = selectedImages + tempImageUri!!
        }
    }
    
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris ->
        selectedImages = selectedImages + uris
    }

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            tempImageUri = createTempImageUri(context)
            tempImageUri?.let { cameraLauncher.launch(it) }
        }
    }

    if (uiState.isSuccess) {
        LaunchedEffect(Unit) {
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CREATOR STUDIO", style = MaterialTheme.typography.labelLarge, letterSpacing = 2.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(24.dp)
        ) {
            item {
                Text("UPLOAD MASTERPIECE", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Light, color = GoldAccent)
                Text("Share your craft with the world.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(32.dp))
            }

            // Image Upload Section
            item {
                Text("GALLERY IMAGES", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    UploadBox(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.PhotoLibrary,
                        label = "Gallery",
                        onClick = { galleryLauncher.launch("image/*") }
                    )
                    UploadBox(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.CameraAlt,
                        label = "Camera",
                        onClick = {
                            if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                tempImageUri = createTempImageUri(context)
                                tempImageUri?.let { cameraLauncher.launch(it) }
                            } else {
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }
                    )
                }
                
                if (selectedImages.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        itemsIndexed(selectedImages) { index, uri ->
                            Box {
                                AsyncImage(
                                    model = uri,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(100.dp).clip(RoundedCornerShape(12.dp))
                                )
                                IconButton(
                                    onClick = { selectedImages = selectedImages.filterIndexed { i, _ -> i != index } },
                                    modifier = Modifier.align(Alignment.TopEnd).size(24.dp).background(Color.Black.copy(alpha = 0.6f), CircleShape).padding(4.dp)
                                ) {
                                    Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }

            // Details
            item {
                Text("ARTWORK DETAILS", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
                Spacer(modifier = Modifier.height(16.dp))
                
                ArtisanTextField(value = title, onValueChange = { title = it }, label = "Title (e.g., Granite Nandi)")
                ArtisanTextField(value = description, onValueChange = { description = it }, label = "The Story / Description", singleLine = false, minLines = 3)
                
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
            }

            // Timeline Management
            item {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("WORK-IN-PROGRESS TIMELINE", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp, modifier = Modifier.weight(1f))
                    TextButton(onClick = { timelineStages = timelineStages + TimelineStage() }) {
                        Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ADD STAGE")
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            itemsIndexed(timelineStages) { index, stage ->
                TimelineStageEditor(
                    stage = stage,
                    onUpdate = { updated -> timelineStages = timelineStages.toMutableList().apply { set(index, updated) } },
                    onRemove = { timelineStages = timelineStages.toMutableList().apply { removeAt(index) } }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Action
            item {
                if (uiState.error != null) {
                    Text(
                        text = uiState.error!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                Button(
                    onClick = {
                        val tags = tagsText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                        viewModel.submitSculpture(
                            title, description, material, dimensions, weight, priceText, 
                            viewModel.getCurrentArtistId() ?: "", category, heritageStyle, tags, selectedImages, timelineStages, story
                        )
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    enabled = !uiState.isLoading && title.isNotEmpty() && selectedImages.isNotEmpty(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = Color.Black)
                ) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.Black)
                    } else {
                        Text("PUBLISH MASTERPIECE", fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}


private fun createTempImageUri(context: Context): Uri? {
    val directory = File(context.externalCacheDir, "images")
    if (!directory.exists()) directory.mkdirs()
    val file = File(directory, "sculpture_${System.currentTimeMillis()}.jpg")
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}
