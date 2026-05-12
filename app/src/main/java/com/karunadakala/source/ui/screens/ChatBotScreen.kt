package com.karunadakala.source.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunadakala.source.data.model.ChatMessage
import com.karunadakala.source.ui.theme.*
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatBotScreen(onBack: () -> Unit) {
    var userInput by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }

    // Welcome message
    LaunchedEffect(Unit) {
        messages.add(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Namaskara! 🙏 I'm your Karnataka Cultural Guide. Ask me anything about Karnataka's art forms, artisans, or cultural heritage!\n\nನಮಸ್ಕಾರ! ಕರ್ನಾಟಕದ ಕಲಾ ಪ್ರಕಾರಗಳು, ಕಲಾವಿದರು ಅಥವಾ ಸಾಂಸ್ಕೃತಿಕ ಪರಂಪರೆಯ ಬಗ್ಗೆ ನನ್ನನ್ನು ಕೇಳಿ!",
                isFromUser = false
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(36.dp).clip(CircleShape).background(KarnatakaYellow),
                            contentAlignment = Alignment.Center
                        ) { Text("🤖", fontSize = 20.sp) }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("Cultural AI Guide", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Powered by Gemini", style = MaterialTheme.typography.labelSmall, color = KarnatakaYellow)
                        }
                    }
                },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KarnatakaRed, titleContentColor = Color.White, navigationIconContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Quick suggestion chips
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("What is Yakshagana?", "Tell me about Bidriware", "Dollu Kunitha history", "Where to buy Kinnala toys?").forEach { suggestion ->
                    SuggestionChip(
                        onClick = {
                            userInput = suggestion
                        },
                        label = { Text(suggestion, fontSize = 12.sp) },
                        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = KarnatakaYellow.copy(alpha = 0.15f))
                    )
                }
            }

            // Chat messages
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                state = listState,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message ->
                    ChatBubble(message)
                }
                if (isLoading) {
                    item {
                        Row(modifier = Modifier.padding(8.dp)) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = KarnatakaRed, strokeWidth = 2.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Thinking...", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Input bar
            Surface(tonalElevation = 4.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = userInput,
                        onValueChange = { userInput = it },
                        placeholder = { Text("Ask about Karnataka arts...") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        maxLines = 3
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (userInput.isBlank()) return@IconButton
                            val question = userInput.trim()
                            userInput = ""
                            messages.add(ChatMessage(id = UUID.randomUUID().toString(), text = question, isFromUser = true))
                            isLoading = true
                            scope.launch {
                                listState.animateScrollToItem(messages.size - 1)
                                // Generate AI response (fallback for demo)
                                val response = generateCulturalResponse(question)
                                messages.add(ChatMessage(id = UUID.randomUUID().toString(), text = response, isFromUser = false))
                                isLoading = false
                                listState.animateScrollToItem(messages.size - 1)
                            }
                        },
                        modifier = Modifier.size(48.dp).clip(CircleShape).background(KarnatakaRed)
                    ) {
                        Icon(Icons.Filled.Send, "Send", tint = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    val isUser = message.isFromUser
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            shape = RoundedCornerShape(
                topStart = 16.dp, topEnd = 16.dp,
                bottomStart = if (isUser) 16.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 16.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = if (isUser) KarnatakaRed else MaterialTheme.colorScheme.surfaceVariant
            ),
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(14.dp),
                color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 20.sp
            )
        }
    }
}

// Fallback AI response generator for demo
private fun generateCulturalResponse(question: String): String {
    val q = question.lowercase()
    return when {
        "yakshagana" in q -> "🎭 **Yakshagana** is a traditional theatre form from coastal Karnataka, combining dance, music, and drama. It has over 800 years of history and depicts stories from the Ramayana and Mahabharata.\n\nPerformed mainly in Udupi, Dakshina Kannada, and Uttara Kannada districts, it's a living tradition that preserves mythology and community bonding."
        "bidri" in q -> "⚱️ **Bidriware** is a unique metal craft from Bidar, dating back to the 14th century Bahmani Sultanate. It's made from zinc-copper alloy with pure silver inlay.\n\nThe distinctive black finish comes from special soil found only in Bidar Fort. It has a GI tag and UNESCO recognition."
        "kinnala" in q -> "🪆 **Kinnala Toys** are wooden craft figurines from Koppal district, made by the Chitrakara community for over 500 years.\n\nThey depict gods, animals, and rural life, carved from softwood and painted with vegetable dyes. They have a GI tag."
        "dollu" in q -> "🥁 **Dollu Kunitha** is an energetic drum dance by the Kuruba community. Dancers wear large drums (dollu) around their necks and perform acrobatic movements.\n\nIt originated as devotional dance for deity Beereshwara and has UNESCO recognition."
        "ilkal" in q -> "🧶 **Ilkal Weaving** produces traditional handloom sarees in Bagalkot district, dating back to the 8th century Chalukya period.\n\nKnown for the 'tope teni' technique where the pallu is joined using an interlocking weave."
        "channapatna" in q -> "🧸 **Channapatna Toys** are lacquerware toys made from ivory wood in Ramanagara district.\n\nIntroduced by Tipu Sultan in the 18th century, the town is called 'Toy Town of India'. They use safe, natural dyes and are GI-tagged."
        "workshop" in q || "learn" in q -> "📚 You can register for workshops through our app! We have:\n• Yakshagana training in Udupi\n• Kinnala toy making in Koppal\n• Bidriware crafting in Bidar\n• Ilkal weaving in Bagalkot\n\nUse the Workshop Sign-Up form to register!"
        "buy" in q || "purchase" in q -> "🛒 You can contact artisans directly through their profile pages! Use the 'Tap to Call' button to reach them.\n\nOur app connects you directly with authentic artisans — no middlemen!"
        "kannada" in q || "ಕನ್ನಡ" in q -> "ನಮಸ್ಕಾರ! ಕರ್ನಾಟಕದ ಸಾಂಸ್ಕೃತಿಕ ಪರಂಪರೆ ಬಹಳ ಶ್ರೀಮಂತವಾಗಿದೆ. ಯಕ್ಷಗಾನ, ಕಿನ್ನಾಳ ಗೊಂಬೆಗಳು, ಬಿದ್ರಿವೇರ್, ಇಳಕಲ್ ಸೀರೆಗಳು, ಡೊಳ್ಳು ಕುಣಿತ ಮತ್ತು ಚನ್ನಪಟ್ಟಣ ಗೊಂಬೆಗಳು ಪ್ರಮುಖ ಕಲಾ ಪ್ರಕಾರಗಳು."
        else -> "🏛️ Karnataka has a rich cultural heritage! I can tell you about:\n\n🎭 Yakshagana - Dance Drama\n🪆 Kinnala Toys - Wood Craft\n⚱️ Bidriware - Metal Craft\n🧶 Ilkal Weaving - Textiles\n🥁 Dollu Kunitha - Folk Dance\n🧸 Channapatna Toys - Lacquerware\n\nAsk me about any of these art forms!"
    }
}
