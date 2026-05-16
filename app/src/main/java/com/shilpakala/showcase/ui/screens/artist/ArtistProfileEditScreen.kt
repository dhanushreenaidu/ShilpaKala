package com.shilpakala.showcase.ui.screens.artist

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.shilpakala.showcase.ui.theme.GoldAccent
import com.shilpakala.showcase.ui.theme.SandstoneBeige

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtistProfileEditScreen(
    onNavigateBack: () -> Unit,
    viewModel: ArtistProfileEditViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val artist = uiState.artist

    var name by remember(artist?.id) { mutableStateOf(artist?.name ?: "") }
    var biography by remember(artist?.id) { mutableStateOf(artist?.biography ?: "") }
    var workshopLocation by remember(artist?.id) { mutableStateOf(artist?.workshopLocation ?: "") }
    var yearsText by remember(artist?.id) { mutableStateOf(artist?.yearsOfExperience?.toString() ?: "") }
    var contactNumber by remember(artist?.id) { mutableStateOf(artist?.contactNumber ?: "") }
    var specialtiesText by remember(artist?.id) { mutableStateOf(artist?.specialtyStyles?.joinToString(", ") ?: "") }
    var instagramLink by remember(artist?.id) { mutableStateOf(artist?.socialLinks?.get("instagram") ?: "") }
    var websiteLink by remember(artist?.id) { mutableStateOf(artist?.socialLinks?.get("website") ?: "") }
    var profileImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileImageUri = uri
    }

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            snackbarHostState.showSnackbar("Profile saved successfully!")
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
                title = { Text("Edit Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = GoldAccent)
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Profile Photo
            Box(
                modifier = Modifier.size(110.dp),
                contentAlignment = Alignment.Center
            ) {
                val displayImage: Any? = profileImageUri ?: artist?.photoUrl?.takeIf { it.isNotEmpty() }
                if (displayImage != null) {
                    AsyncImage(
                        model = displayImage,
                        contentDescription = "Profile Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .border(3.dp, GoldAccent, CircleShape)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .background(GoldAccent.copy(alpha = 0.15f))
                            .border(3.dp, GoldAccent.copy(alpha = 0.5f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, null, tint = GoldAccent, modifier = Modifier.size(48.dp))
                    }
                }
                // Camera button
                IconButton(
                    onClick = { imagePicker.launch("image/*") },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(34.dp)
                        .background(GoldAccent, CircleShape)
                ) {
                    Icon(Icons.Default.CameraAlt, null, tint = Color(0xFF1A0A00), modifier = Modifier.size(18.dp))
                }
            }

            Text("Tap camera to update photo", fontSize = 12.sp, color = SandstoneBeige.copy(alpha = 0.5f))

            Spacer(modifier = Modifier.height(4.dp))

            // Basic Info Section
            SectionTitle("Basic Information")

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name *") },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = biography,
                onValueChange = { biography = it },
                label = { Text("Biography") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 6,
                placeholder = { Text("Share your journey as an artist...") }
            )

            // Location & Experience
            SectionTitle("Workshop Details")

            OutlinedTextField(
                value = workshopLocation,
                onValueChange = { workshopLocation = it },
                label = { Text("Workshop Location") },
                leadingIcon = { Icon(Icons.Default.LocationOn, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = yearsText,
                onValueChange = { yearsText = it },
                label = { Text("Years of Experience") },
                leadingIcon = { Icon(Icons.Default.WorkHistory, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            OutlinedTextField(
                value = specialtiesText,
                onValueChange = { specialtiesText = it },
                label = { Text("Specialty Styles (comma separated)") },
                leadingIcon = { Icon(Icons.Default.Palette, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("e.g. Stone Carving, Temple Sculpture") }
            )

            // Contact
            SectionTitle("Contact Information")

            OutlinedTextField(
                value = contactNumber,
                onValueChange = { contactNumber = it },
                label = { Text("WhatsApp / Contact Number") },
                leadingIcon = { Icon(Icons.Default.Phone, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                )
            )

            // Social Links
            SectionTitle("Social Links")

            OutlinedTextField(
                value = instagramLink,
                onValueChange = { instagramLink = it },
                label = { Text("Instagram Profile URL") },
                leadingIcon = { Icon(Icons.Default.Link, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = websiteLink,
                onValueChange = { websiteLink = it },
                label = { Text("Website / Portfolio URL") },
                leadingIcon = { Icon(Icons.Default.Language, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Save Button
            Button(
                onClick = {
                    val specialties = specialtiesText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                    val socialLinks = buildMap {
                        if (instagramLink.isNotEmpty()) put("instagram", instagramLink)
                        if (websiteLink.isNotEmpty()) put("website", websiteLink)
                    }
                    viewModel.saveProfile(
                        name = name,
                        biography = biography,
                        workshopLocation = workshopLocation,
                        yearsOfExperience = yearsText.toIntOrNull() ?: 0,
                        specialtyStyles = specialties,
                        contactNumber = contactNumber,
                        socialLinks = socialLinks,
                        profileImageUri = profileImageUri
                    )
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = !uiState.isSaving && name.isNotEmpty(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GoldAccent,
                    contentColor = Color(0xFF1A0A00)
                )
            ) {
                if (uiState.isSaving) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color(0xFF1A0A00), strokeWidth = 2.dp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Saving...")
                } else {
                    Icon(Icons.Default.Save, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save Profile", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(3.dp)
                .height(18.dp)
                .background(GoldAccent, RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = GoldAccent
        )
    }
}
