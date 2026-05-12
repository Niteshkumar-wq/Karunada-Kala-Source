package com.karunadakala.source.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtisanDetailScreen(artisanId: String, onBack: () -> Unit) {
    val artisan = SampleData.artisans.find { it.id == artisanId }
    val context = LocalContext.current

    if (artisan == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Artisan not found")
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(artisan.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back") }
                },
                actions = {
                    // Share button
                    IconButton(onClick = {
                        val shareText = "Check out ${artisan.name}, a ${artisan.artForm} artisan from ${artisan.location}! Contact: ${artisan.phoneNumber}\n\nvia Karunada-Kala Source"
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share Artisan Profile"))
                    }) {
                        Icon(Icons.Filled.Share, "Share", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaRed,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Profile Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Brush.verticalGradient(listOf(KarnatakaRed.copy(alpha = 0.2f), Color.Transparent))),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(KarnatakaYellow.copy(alpha = 0.3f))
                            .border(3.dp, KarnatakaYellow, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Person, "Photo", modifier = Modifier.size(56.dp), tint = KarnatakaRed)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(artisan.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(artisan.nameKannada, style = MaterialTheme.typography.titleMedium, color = KarnatakaRed)
                }
            }

            // Info Cards
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoChip("🎨", artisan.artForm, Modifier.weight(1f))
                InfoChip("📍", artisan.location, Modifier.weight(1f))
                InfoChip("⏳", "${artisan.yearsOfExperience} yrs", Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // TAP TO CALL - Prominent button (FR-10)
            Button(
                onClick = {
                    val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${artisan.phoneNumber}"))
                    context.startActivity(callIntent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KarnatakaRed),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Filled.Phone, "Call", modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Tap to Call", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // WhatsApp button
            OutlinedButton(
                onClick = {
                    val whatsappUri = Uri.parse("https://wa.me/${artisan.phoneNumber.replace("+", "")}")
                    context.startActivity(Intent(Intent.ACTION_VIEW, whatsappUri))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF25D366)),
                border = BorderStroke(1.dp, Color(0xFF25D366))
            ) {
                Text("💬 WhatsApp", fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Speciality
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("🏆 Speciality", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(artisan.speciality, style = MaterialTheme.typography.bodyLarge)
                    Text(artisan.specialityKannada, style = MaterialTheme.typography.bodyMedium, color = KarnatakaRed)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bio
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("📝 About", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(artisan.bio, style = MaterialTheme.typography.bodyMedium, lineHeight = 22.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(artisan.bioKannada, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 22.sp)
                }
            }

            // Location type badge
            Card(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (artisan.locationType == com.karunadakala.source.data.model.LocationType.WORKSHOP) "🔨" else "🎭",
                        fontSize = 24.sp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Location Type", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(artisan.locationType.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun InfoChip(emoji: String, text: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = KarnatakaYellow.copy(alpha = 0.1f)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Medium, maxLines = 1)
        }
    }
}
