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
import com.karunadakala.source.data.model.ArtForm
import com.karunadakala.source.data.model.Artisan
import com.karunadakala.source.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtFormDetailScreen(
    artFormId: String,
    onArtisanClick: (String) -> Unit,
    onBack: () -> Unit
) {
    val artForm = SampleData.artForms.find { it.id == artFormId }
    val relatedArtisans = SampleData.artisans.filter { it.artFormId == artFormId }
    var showKannada by remember { mutableStateOf(false) }

    if (artForm == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Art form not found")
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(artForm.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { showKannada = !showKannada }) {
                        Text(
                            if (showKannada) "English" else "ಕನ್ನಡ",
                            color = KarnatakaYellow,
                            fontWeight = FontWeight.Bold
                        )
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
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Art Form Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(
                        Brush.verticalGradient(listOf(KarnatakaRed.copy(alpha = 0.3f), Color.Transparent))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(artForm.iconEmoji, fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        if (showKannada) artForm.nameKannada else artForm.name,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        artForm.category + " • " + (if (showKannada) artForm.regionKannada else artForm.region),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Description
            SectionCard("About", if (showKannada) artForm.descriptionKannada else artForm.description, "📖")

            // History
            SectionCard("History", if (showKannada) artForm.historyKannada else artForm.history, "📜")

            // Cultural Significance
            SectionCard(
                "Cultural Significance",
                if (showKannada) artForm.culturalSignificanceKannada else artForm.culturalSignificance,
                "🏛️"
            )

            // Video Section
            if (artForm.videoUrl.isNotEmpty()) {
                VideoSection(artForm.videoUrl)
            }

            // Related Artisans
            if (relatedArtisans.isNotEmpty()) {
                Text(
                    "Related Artisans",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                )
                relatedArtisans.forEach { artisan ->
                    ArtisanMiniCard(artisan, onClick = { onArtisanClick(artisan.id) })
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SectionCard(title: String, content: String, emoji: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(emoji, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun VideoSection(videoUrl: String) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🎬", fontSize = 20.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Watch Performance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = KarnatakaRed),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.PlayArrow, "Play")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Watch on YouTube", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun ArtisanMiniCard(artisan: Artisan, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(KarnatakaYellow.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Person, "Artisan", tint = KarnatakaYellowDark, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(artisan.name, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleSmall)
                Text(artisan.speciality, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("${artisan.yearsOfExperience} years exp • ${artisan.location}", style = MaterialTheme.typography.labelSmall, color = KarnatakaRed)
            }
            Icon(Icons.Filled.ChevronRight, "View", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
