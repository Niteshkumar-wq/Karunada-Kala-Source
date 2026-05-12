package com.karunadakala.source.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.maps.model.*
import com.google.maps.android.compose.*
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.data.model.Artisan
import com.karunadakala.source.data.model.LocationType
import com.karunadakala.source.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtisanMapScreen(onArtisanClick: (String) -> Unit) {
    val artisans = SampleData.artisans
    val artForms = SampleData.artForms.map { it.name }
    var selectedFilter by remember { mutableStateOf("All") }
    var selectedArtisan by remember { mutableStateOf<Artisan?>(null) }

    val filteredArtisans = if (selectedFilter == "All") artisans
    else artisans.filter { it.artForm == selectedFilter }

    val karnatakaCenter = LatLng(15.3173, 75.7139)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(karnatakaCenter, 6.5f)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Artisan Map", fontWeight = FontWeight.Bold)
                        Text("ಕಲಾವಿದ ನಕ್ಷೆ", style = MaterialTheme.typography.labelSmall, color = KarnatakaYellow)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaRed, titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(mapType = MapType.NORMAL),
                uiSettings = MapUiSettings(zoomControlsEnabled = true, compassEnabled = true)
            ) {
                filteredArtisans.forEach { artisan ->
                    val markerColor = when (artisan.locationType) {
                        LocationType.WORKSHOP -> BitmapDescriptorFactory.HUE_YELLOW
                        LocationType.PERFORMANCE -> BitmapDescriptorFactory.HUE_RED
                    }
                    Marker(
                        state = MarkerState(position = LatLng(artisan.latitude, artisan.longitude)),
                        title = artisan.name,
                        snippet = "${artisan.artForm} • ${artisan.locationType.name}",
                        icon = BitmapDescriptorFactory.defaultMarker(markerColor),
                        onClick = { selectedArtisan = artisan; false }
                    )
                }
            }

            // Filter chips
            Column(modifier = Modifier.align(Alignment.TopStart).padding(8.dp)) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedFilter == "All",
                        onClick = { selectedFilter = "All" },
                        label = { Text("All") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = KarnatakaRed, selectedLabelColor = Color.White)
                    )
                    artForms.forEach { artForm ->
                        FilterChip(
                            selected = selectedFilter == artForm,
                            onClick = { selectedFilter = artForm },
                            label = { Text(artForm, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = KarnatakaRed, selectedLabelColor = Color.White)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🔨", fontSize = 14.sp); Spacer(Modifier.width(4.dp))
                            Text("Workshop (Yellow)", style = MaterialTheme.typography.labelSmall)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🎭", fontSize = 14.sp); Spacer(Modifier.width(4.dp))
                            Text("Performance (Red)", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            // Selected artisan card
            selectedArtisan?.let { artisan ->
                Card(
                    onClick = { onArtisanClick(artisan.id) },
                    modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(56.dp).background(
                                if (artisan.locationType == LocationType.WORKSHOP) KarnatakaYellow.copy(alpha = 0.2f) else KarnatakaRed.copy(alpha = 0.2f),
                                RoundedCornerShape(12.dp)
                            ), contentAlignment = Alignment.Center
                        ) {
                            Text(if (artisan.locationType == LocationType.WORKSHOP) "🔨" else "🎭", fontSize = 28.sp)
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(artisan.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                            Text(artisan.artForm, style = MaterialTheme.typography.bodySmall, color = KarnatakaRed)
                            Text(artisan.location, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Filled.ChevronRight, "View Details")
                    }
                }
            }
        }
    }
}
