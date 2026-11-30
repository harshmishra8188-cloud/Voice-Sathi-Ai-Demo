package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ChatMessage
import com.example.service.AppLanguage
import com.example.service.LanguageStrings
import com.example.ui.components.AudioWaveVisualizer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.MicActiveRed
import com.example.ui.theme.MicGlowOrange
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary
import com.example.ui.viewmodel.ActiveScreen
import com.example.ui.viewmodel.InteractionMode

@Composable
fun VoiceAssistantScreen(
    currentLanguage: AppLanguage,
    isListening: Boolean,
    isSpeaking: Boolean,
    rmsLevel: Float,
    currentTranscript: String,
    lastFinalText: String,
    messages: List<ChatMessage>,
    errorMessage: String?,
    onToggleListening: () -> Unit,
    onStopSpeaking: () -> Unit,
    onSimulateVoice: (String) -> Unit,
    onSwitchToTyping: () -> Unit,
    onNavigateToScheme: (String) -> Unit
) {
    var testInputText by remember { mutableStateOf("") }

    val suggestedVoiceQueries = when (currentLanguage) {
        AppLanguage.MARATHI -> listOf(
            "शेतकऱ्यांसाठी कोणत्या शासकीय योजना आहेत?",
            "इंजिनिअरिंग विद्यार्थिनींसाठी शिष्यवृत्ती दाखवा",
            "ज्येष्ठ नागरिकांसाठी वृद्धापकाळ पेन्शन सांगा",
            "सरकारी योजना दाखवा",
            "अर्ज भरा",
            "कागदपत्र वाचा",
            "आवाज थांबवा"
        )
        AppLanguage.HINDI -> listOf(
            "किसानों के लिए सरकारी योजनाएं बताएं",
            "इंजीनियरिंग छात्रों के लिए छात्रवृत्ति दिखाओ",
            "वरिष्ठ नागरिकों के लिए पेंशन योजनाएं बताओ",
            "सरकारी योजनाएं खोलो",
            "फॉर्म भरो",
            "दस्तावेज पढ़ो",
            "बोलना बंद करो"
        )
        AppLanguage.ENGLISH -> listOf(
            "Find government schemes for farmers",
            "Show scholarships for engineering students",
            "Tell me about pension schemes for senior citizens",
            "Open government schemes",
            "Open form",
            "Read document",
            "Stop speaking"
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .testTag("voice_assistant_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Top Status Badge
        item {
            val statusColor = when {
                isListening -> MicActiveRed
                isSpeaking -> SaffronSecondary
                else -> NavyPrimary
            }
            val statusText = when {
                isListening -> LanguageStrings.get(currentLanguage, "voice_status_listening")
                isSpeaking -> LanguageStrings.get(currentLanguage, "voice_status_speaking")
                else -> LanguageStrings.get(currentLanguage, "voice_status_idle")
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = statusColor.copy(alpha = 0.12f),
                modifier = Modifier.testTag("voice_status_pill")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(statusColor)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = statusColor,
                            fontSize = 13.sp
                        )
                    )
                }
            }
        }

        // Animated Audio Soundwave Visualizer
        item {
            AudioWaveVisualizer(
                isListening = isListening,
                isSpeaking = isSpeaking,
                rmsLevel = rmsLevel,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Central Giant Pulsing Microphone Action Button (Accessibility focus)
        item {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(vertical = 12.dp)
            ) {
                // Outer glow halo
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            if (isListening) MicActiveRed.copy(alpha = 0.2f)
                            else if (isSpeaking) SaffronSecondary.copy(alpha = 0.2f)
                            else NavyPrimary.copy(alpha = 0.1f)
                        )
                )

                // Main circular mic button
                Button(
                    onClick = onToggleListening,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) MicActiveRed else NavyPrimary,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .size(92.dp)
                        .testTag("voice_mic_fab")
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Default.MicOff else Icons.Default.Mic,
                        contentDescription = "Tap to Speak",
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
        }

        // Action Buttons Row: Stop Speaking & Switch to Typing
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isSpeaking) {
                    Button(
                        onClick = onStopSpeaking,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MicActiveRed,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .testTag("voice_stop_speaking_button")
                    ) {
                        Icon(imageVector = Icons.Default.Stop, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Stop Speaking")
                    }
                }

                Button(
                    onClick = onSwitchToTyping,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("voice_switch_to_typing_btn")
                ) {
                    Icon(imageVector = Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(LanguageStrings.get(currentLanguage, "switch_to_typing"))
                }
            }
        }

        // Live recognized transcript card
        item {
            val transcriptToShow = when {
                currentTranscript.isNotBlank() -> currentTranscript
                lastFinalText.isNotBlank() -> lastFinalText
                else -> ""
            }

            if (transcriptToShow.isNotBlank()) {
                ElevatedCard(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("voice_transcript_card")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Recognized Speech / तुमची भाषा:",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NavyPrimary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "\"$transcriptToShow\"",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 17.sp
                            )
                        )
                    }
                }
            }
        }

        // Latest AI response card
        item {
            val lastAssistantMsg = messages.lastOrNull { !it.isUser }
            if (lastAssistantMsg != null) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("voice_assistant_response_card")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Voice Sathi Response",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )

                            if (lastAssistantMsg.referencedSchemeId != null) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = EmeraldTertiary,
                                    modifier = Modifier.clickable {
                                        onNavigateToScheme(lastAssistantMsg.referencedSchemeId)
                                    }
                                ) {
                                    Text(
                                        text = "View Scheme Details →",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = lastAssistantMsg.text,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 15.sp,
                                lineHeight = 22.sp
                            )
                        )
                    }
                }
            }
        }

        // Error message if any
        if (errorMessage != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MicActiveRed.copy(alpha = 0.1f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = errorMessage,
                        style = MaterialTheme.typography.bodySmall.copy(color = MicActiveRed),
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Suggested Spoken Queries Header
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Try Saying / बोलून पहा:",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(suggestedVoiceQueries) { query ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clickable { onSimulateVoice(query) }
                                .testTag("voice_suggested_query_${query.take(10)}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = null,
                                    tint = NavyPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = query,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        // Voice Simulator / Test Bar (Ensures seamless testing in browser streaming emulator)
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .testTag("voice_simulator_card")
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "Voice Simulator (For testing without microphone hardware):",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = testInputText,
                            onValueChange = { testInputText = it },
                            placeholder = { Text("Type test voice command...", fontSize = 13.sp) },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("voice_simulator_textfield")
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                if (testInputText.isNotBlank()) {
                                    onSimulateVoice(testInputText)
                                    testInputText = ""
                                }
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                            modifier = Modifier.testTag("voice_simulator_send_btn")
                        ) {
                            Text("Speak")
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
