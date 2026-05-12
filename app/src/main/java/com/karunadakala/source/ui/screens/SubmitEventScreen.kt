package com.karunadakala.source.ui.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.data.model.CulturalEvent
import com.karunadakala.source.data.repository.KarunadaRepository
import com.karunadakala.source.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitEventScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val repository = remember { KarunadaRepository() }

    var eventName by remember { mutableStateOf("") }
    var artType by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var eventDate by remember { mutableStateOf("") }
    var organizerName by remember { mutableStateOf("") }
    var organizerContact by remember { mutableStateOf("") }
    var isSubmitting by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    val artFormOptions = SampleData.artForms.map { it.name }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Submit Event", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KarnatakaRed, titleContentColor = Color.White, navigationIconContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(20.dp)
        ) {
            Text("Add a Cultural Event", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Share upcoming performances and exhibitions", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(value = eventName, onValueChange = { eventName = it }, label = { Text("Event Name") }, leadingIcon = { Icon(Icons.Filled.Event, null) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(12.dp))

            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                OutlinedTextField(value = artType, onValueChange = {}, readOnly = true, label = { Text("Art Type") }, leadingIcon = { Icon(Icons.Filled.Palette, null) }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) }, modifier = Modifier.fillMaxWidth().menuAnchor(), shape = RoundedCornerShape(12.dp))
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    artFormOptions.forEach { option ->
                        DropdownMenuItem(text = { Text(option) }, onClick = { artType = option; expanded = false })
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, leadingIcon = { Icon(Icons.Filled.Description, null) }, modifier = Modifier.fillMaxWidth().height(120.dp), shape = RoundedCornerShape(12.dp), maxLines = 4)
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(value = eventDate, onValueChange = { eventDate = it }, label = { Text("Date (DD/MM/YYYY)") }, leadingIcon = { Icon(Icons.Filled.CalendarToday, null) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location") }, leadingIcon = { Icon(Icons.Filled.LocationOn, null) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(value = organizerName, onValueChange = { organizerName = it }, label = { Text("Organizer Name") }, leadingIcon = { Icon(Icons.Filled.Person, null) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(value = organizerContact, onValueChange = { organizerContact = it }, label = { Text("Organizer Phone") }, leadingIcon = { Icon(Icons.Filled.Phone, null) }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (eventName.isBlank() || artType.isBlank() || location.isBlank()) {
                        Toast.makeText(context, "Please fill required fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    isSubmitting = true
                    scope.launch {
                        val event = CulturalEvent(name = eventName, artType = artType, description = description, location = location, organizerName = organizerName, organizerContact = organizerContact, date = System.currentTimeMillis())
                        val success = repository.submitEvent(event)
                        isSubmitting = false
                        Toast.makeText(context, if (success) "Event submitted!" else "Event saved locally!", Toast.LENGTH_SHORT).show()
                        if (success) onBack()
                    }
                },
                enabled = !isSubmitting,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KarnatakaRed),
                shape = RoundedCornerShape(16.dp)
            ) {
                if (isSubmitting) CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                else {
                    Icon(Icons.Filled.Send, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Submit Event", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
