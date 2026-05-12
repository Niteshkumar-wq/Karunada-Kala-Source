package com.karunadakala.source.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.data.model.CulturalEvent
import com.karunadakala.source.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventFeedScreen(onSubmitEvent: () -> Unit) {
    val events = SampleData.events.sortedBy { it.date }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Events", fontWeight = FontWeight.Bold)
                        Text("ಸಾಂಸ್ಕೃತಿಕ ಕಾರ್ಯಕ್ರಮಗಳು", style = MaterialTheme.typography.labelSmall, color = KarnatakaYellow)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaRed,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onSubmitEvent,
                containerColor = KarnatakaYellow,
                contentColor = Color.Black
            ) {
                Icon(Icons.Filled.Add, "Add Event")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Submit Event", fontWeight = FontWeight.SemiBold)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Upcoming Cultural Events",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    "${events.size} events found",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(events) { event ->
                EventCard(event)
            }
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun EventCard(event: CulturalEvent) {
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    val formattedDate = dateFormat.format(Date(event.date))

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Art type badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = KarnatakaRed.copy(alpha = 0.1f)
            ) {
                Text(
                    event.artType,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    color = KarnatakaRed,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(event.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            if (event.nameKannada.isNotEmpty()) {
                Text(event.nameKannada, style = MaterialTheme.typography.bodyMedium, color = KarnatakaRed)
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(event.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 20.sp)

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            Spacer(modifier = Modifier.height(12.dp))

            // Date
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.CalendarToday, "Date", modifier = Modifier.size(18.dp), tint = KarnatakaYellow)
                Spacer(modifier = Modifier.width(8.dp))
                Text(formattedDate, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Location
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.LocationOn, "Location", modifier = Modifier.size(18.dp), tint = KarnatakaRed)
                Spacer(modifier = Modifier.width(8.dp))
                Text(event.location, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Organizer
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Person, "Organizer", modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.width(8.dp))
                Text(event.organizerName, style = MaterialTheme.typography.bodyMedium)
            }

            if (event.organizerContact.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${event.organizerContact}"))
                        context.startActivity(intent)
                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, KarnatakaRed)
                ) {
                    Icon(Icons.Filled.Phone, "Call", tint = KarnatakaRed, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Contact Organizer", color = KarnatakaRed, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}
