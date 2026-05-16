package com.shilpakala.showcase.ui.screens.admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage

@Composable
fun AddArtistScreen(
    onNavigateBack: () -> Unit,
    viewModel: AddArtistViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    var name by remember { mutableStateOf("") }
    var biography by remember { mutableStateOf("") }
    var yearsOfExperience by remember { mutableStateOf("") }
    var workshopLocation by remember { mutableStateOf("") }
    var contactNumber by remember { mutableStateOf("") }
    var specialtyStylesText by remember { mutableStateOf("") }
    
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImage = uri
    }

    if (uiState.isSuccess) {
        LaunchedEffect(Unit) {
            onNavigateBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Add New Artist",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Artist Name") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = biography,
            onValueChange = { biography = it },
            label = { Text("Biography") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = yearsOfExperience,
                onValueChange = { yearsOfExperience = it },
                label = { Text("Years of Experience") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = contactNumber,
                onValueChange = { contactNumber = it },
                label = { Text("Contact Number") },
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = workshopLocation,
            onValueChange = { workshopLocation = it },
            label = { Text("Workshop Location") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = specialtyStylesText,
            onValueChange = { specialtyStylesText = it },
            label = { Text("Specialty Styles (comma separated)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text("Profile Photo", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(
            onClick = { launcher.launch("image/*") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Image")
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (selectedImage == null) "Select Profile Photo" else "Change Profile Photo")
        }
        
        if (selectedImage != null) {
            Spacer(modifier = Modifier.height(8.dp))
            AsyncImage(
                model = selectedImage,
                contentDescription = "Selected Image",
                modifier = Modifier.size(100.dp)
            )
        }
        
        if (uiState.error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = uiState.error!!, color = MaterialTheme.colorScheme.error)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = {
                val styles = specialtyStylesText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                viewModel.submitArtist(
                    name, biography, yearsOfExperience, styles, workshopLocation, contactNumber, selectedImage
                )
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = !uiState.isLoading && name.isNotEmpty()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary)
            } else {
                Text("Add Artist", fontWeight = FontWeight.Bold)
            }
        }
    }
}
