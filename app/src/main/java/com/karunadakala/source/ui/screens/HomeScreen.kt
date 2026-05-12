package com.karunadakala.source.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.data.model.ArtForm
import com.karunadakala.source.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onArtFormClick: (String) -> Unit,
    onWorkshopClick: () -> Unit,
    onChatBotClick: () -> Unit
) {
    val artForms = SampleData.artForms

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Hero Banner
        HeroBanner(onChatBotClick = onChatBotClick)

        Spacer(modifier = Modifier.height(16.dp))

        // Quick Actions
        QuickActionsRow(onWorkshopClick = onWorkshopClick, onChatBotClick = onChatBotClick)

        Spacer(modifier = Modifier.height(24.dp))

        // Art Forms Section Header
        Text(
            text = "Explore Art Forms",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            text = "ಕಲಾ ಪ್ರಕಾರಗಳನ್ನು ಅನ್ವೇಷಿಸಿ",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Art Form Cards Grid
        artForms.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { artForm ->
                    ArtFormCard(
                        artForm = artForm,
                        onClick = { onArtFormClick(artForm.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Featured Artisan Section
        FeaturedSection()

        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun HeroBanner(onChatBotClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(KarnatakaRed, KarnatakaRedDark)
                )
            )
    ) {
        // Decorative circles
        Box(
            modifier = Modifier
                .size(150.dp)
                .offset(x = (-30).dp, y = (-30).dp)
                .clip(CircleShape)
                .background(KarnatakaYellow.copy(alpha = 0.15f))
        )
        Box(
            modifier = Modifier
                .size(100.dp)
                .align(Alignment.TopEnd)
                .offset(x = 20.dp, y = 40.dp)
                .clip(CircleShape)
                .background(KarnatakaYellow.copy(alpha = 0.1f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "🏛️ ಕರುನಾಡ ಕಲಾ ಸೋರ್ಸ್",
                style = MaterialTheme.typography.titleMedium,
                color = KarnatakaYellow,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Karunada-Kala Source",
                style = MaterialTheme.typography.displaySmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Discover Karnataka's Living Cultural Heritage",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.85f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onChatBotClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = KarnatakaYellow,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(24.dp)
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ask AI about Karnataka Arts", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun QuickActionsRow(onWorkshopClick: () -> Unit, onChatBotClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        QuickActionChip(
            icon = Icons.Filled.School,
            label = "Workshops",
            onClick = onWorkshopClick,
            containerColor = KarnatakaYellow.copy(alpha = 0.15f),
            contentColor = KarnatakaYellowDark,
            modifier = Modifier.weight(1f)
        )
        QuickActionChip(
            icon = Icons.Filled.Chat,
            label = "AI Guide",
            onClick = onChatBotClick,
            containerColor = KarnatakaRed.copy(alpha = 0.1f),
            contentColor = KarnatakaRed,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun QuickActionChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        color = containerColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(label, color = contentColor, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        }
    }
}

@Composable
fun ArtFormCard(artForm: ArtForm, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier.height(160.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Emoji icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(KarnatakaYellow.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = artForm.iconEmoji, fontSize = 24.sp)
            }

            Column {
                Text(
                    text = artForm.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = artForm.nameKannada,
                    style = MaterialTheme.typography.bodySmall,
                    color = KarnatakaRed,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = artForm.region,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun FeaturedSection() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text = "Why Karunada-Kala?",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(12.dp))
        FeatureItem("🎭", "Cultural Discovery", "Explore 6+ authentic Karnataka art forms with rich histories")
        FeatureItem("📍", "Find Artisans", "Locate workshops & performances on an interactive map")
        FeatureItem("📅", "Live Events", "Stay updated on upcoming cultural performances")
        FeatureItem("🤖", "AI-Powered", "Get cultural insights in English & Kannada via Gemini AI")
        FeatureItem("📞", "Direct Connect", "Tap-to-call artisans for authentic purchases")
    }
}

@Composable
fun FeatureItem(emoji: String, title: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(KarnatakaRed.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column {
            Text(title, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleSmall)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
