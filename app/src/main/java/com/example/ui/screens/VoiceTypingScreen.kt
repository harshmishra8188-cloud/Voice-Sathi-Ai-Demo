package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.KeyboardVoice
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.service.AppLanguage
import com.example.ui.components.AudioWaveVisualizer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.MicActiveRed
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary

@Composable
fun VoiceTypingScreen(
    currentLanguage: AppLanguage,
    dictationText: String,
    isListening: Boolean,
    isSpeaking: Boolean,
    rmsLevel: Float,
    onTextChange: (String) -> Unit,
    onToggleListening: () -> Unit,
    onAddPunctuation: (String) -> Unit,
    onUndo: () -> Unit,
    onClear: () -> Unit,
    onReadAloud: () -> Unit,
    onCopy: (String) -> Unit,
    onShare: (String) -> Unit
) {
    val punctuationSymbols = listOf(
        "." to "Period (.)",
        "," to "Comma (,)",
        "?" to "Question (?)",
        "!" to "Exclamation (!)",
        "\n" to "New Line (↵)",
        " - " to "Hyphen (-)"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("voice_typing_screen")
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Wispr Flow Voice Typing",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NavyPrimary
                    )
                )
                Text(
                    text = "Dictate, punctuate & correct with voice",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            // Read text aloud before using it (Requirement 3)
            IconButton(
                onClick = onReadAloud,
                enabled = dictationText.isNotBlank(),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(NavyPrimary.copy(alpha = 0.1f))
                    .testTag("voice_typing_read_aloud_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Read Aloud",
                    tint = NavyPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Main Text Editor Area
        OutlinedTextField(
            value = dictationText,
            onValueChange = onTextChange,
            placeholder = {
                Text("Tap the microphone below and speak naturally in ${currentLanguage.nativeName} or English...")
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .testTag("voice_typing_editor_area")
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Smart Punctuation Bar (Requirement 3)
        Text(
            text = "Smart Punctuation / विरामचिन्हे:",
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(punctuationSymbols) { (sym, label) ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .clickable { onAddPunctuation(sym) }
                        .testTag("punct_btn_$sym")
                ) {
                    Text(
                        text = if (sym == "\n") "↵ Line" else sym,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Quick Editing Actions: Undo & Delete Last Word & Clear
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onUndo,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("voice_typing_undo_btn")
            ) {
                Icon(imageVector = Icons.Default.Undo, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Undo Word")
            }

            OutlinedButton(
                onClick = onClear,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("voice_typing_clear_btn")
            ) {
                Icon(imageVector = Icons.Default.DeleteSweep, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Clear All")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Audio Waveform
        AudioWaveVisualizer(
            isListening = isListening,
            isSpeaking = isSpeaking,
            rmsLevel = rmsLevel,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Dictation Mic Button & Action Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Copy
            IconButton(
                onClick = { onCopy(dictationText) },
                enabled = dictationText.isNotBlank(),
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .testTag("voice_typing_copy_btn")
            ) {
                Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Copy")
            }

            // Big Central Mic Button
            Button(
                onClick = onToggleListening,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isListening) MicActiveRed else SaffronSecondary,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .size(72.dp)
                    .testTag("voice_typing_mic_btn")
            ) {
                Icon(
                    imageVector = if (isListening) Icons.Default.MicOff else Icons.Default.Mic,
                    contentDescription = "Dictate Speech",
                    modifier = Modifier.size(36.dp)
                )
            }

            // Share
            IconButton(
                onClick = { onShare(dictationText) },
                enabled = dictationText.isNotBlank(),
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .testTag("voice_typing_share_btn")
            ) {
                Icon(imageVector = Icons.Default.Share, contentDescription = "Share")
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = if (isListening) "Listening... speak now" else "Tap microphone to dictate",
            style = MaterialTheme.typography.bodySmall.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp
            ),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
