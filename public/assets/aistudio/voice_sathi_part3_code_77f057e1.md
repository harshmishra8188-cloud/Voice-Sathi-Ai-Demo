# Voice Sathi AI — Source Code (Part 3 / Final)

This file contains the remaining source files for **Voice Sathi AI**:
- `app/src/main/java/com/example/ui/screens/VoiceTypingScreen.kt`
- `app/src/main/java/com/example/ui/screens/PrivacyGuardianScreen.kt`
- `app/src/main/java/com/example/ui/screens/LanguageScreen.kt`
- `app/src/main/java/com/example/MainActivity.kt`
- `app/src/test/java/com/example/ExampleRobolectricTest.kt`

---

## `app/src/main/java/com/example/ui/screens/VoiceTypingScreen.kt`
```kotlin
package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
            items(punctuationSymbols) { (sym, _) ->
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

        AudioWaveVisualizer(
            isListening = isListening,
            isSpeaking = isSpeaking,
            rmsLevel = rmsLevel,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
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
```

---

## `app/src/main/java/com/example/ui/screens/PrivacyGuardianScreen.kt`
```kotlin
package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.example.service.PrivacyManager
import com.example.ui.theme.MicActiveRed
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.ShieldGreen

@Composable
fun PrivacyGuardianScreen(
    currentLanguage: AppLanguage,
    onResetAllSessionData: () -> Unit
) {
    val isMicActive by PrivacyManager.isMicrophoneActive.collectAsState()
    val isCameraActive by PrivacyManager.isCameraActive.collectAsState()
    val isMasterMicMuted by PrivacyManager.isMasterMicMuted.collectAsState()
    val isPrivateMode by PrivacyManager.isPrivateModeEnabled.collectAsState()
    val isOtpShieldEnabled by PrivacyManager.isOtpReadAloudShieldEnabled.collectAsState()
    val isBankingFilterEnabled by PrivacyManager.bankingFilterEnabled.collectAsState()

    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var testOtpRevealed by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("privacy_guardian_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(ShieldGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Privacy Guardian / प्राइवेसी सुरक्षा",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Hardware Indicators & Security Controls",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isMasterMicMuted) MicActiveRed.copy(alpha = 0.12f)
                            else if (isMicActive) SaffronSecondary.copy(alpha = 0.15f)
                            else ShieldGreen.copy(alpha = 0.12f),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("privacy_mic_status_tile")
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Icon(
                                    imageVector = if (isMasterMicMuted) Icons.Default.MicOff else Icons.Default.Mic,
                                    contentDescription = null,
                                    tint = if (isMasterMicMuted) MicActiveRed else if (isMicActive) SaffronSecondary else ShieldGreen,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Microphone",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = if (isMasterMicMuted) "Muted / Off" else if (isMicActive) "Active" else "Standby (Idle)",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isMasterMicMuted) MicActiveRed else if (isMicActive) SaffronSecondary else ShieldGreen
                                    )
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isCameraActive) SaffronSecondary.copy(alpha = 0.15f) else ShieldGreen.copy(alpha = 0.12f),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("privacy_camera_status_tile")
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Icon(
                                    imageVector = Icons.Default.CameraAlt,
                                    contentDescription = null,
                                    tint = if (isCameraActive) SaffronSecondary else ShieldGreen,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Camera Sensor",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = if (isCameraActive) "Active" else "Disabled (Safe)",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isCameraActive) SaffronSecondary else ShieldGreen
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = { PrivacyManager.toggleMasterMicMute() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isMasterMicMuted) ShieldGreen else MicActiveRed,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("privacy_master_mute_btn")
                    ) {
                        Icon(
                            imageVector = if (isMasterMicMuted) Icons.Default.Mic else Icons.Default.MicOff,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isMasterMicMuted) "Unmute Microphone" else "Stop Listening & Mute Mic / माईक बंद करा",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Security Policies / सुरक्षा नियम",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Private Session Mode",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Do not save chat logs, form drafts, or audio transcripts to disk.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                        Switch(
                            checked = isPrivateMode,
                            onCheckedChange = { PrivacyManager.setPrivateMode(it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = NavyPrimary),
                            modifier = Modifier.testTag("privacy_mode_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "OTP Read-Aloud Shield",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Never speak OTP codes aloud by default (prevents nearby eavesdropping).",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                        Switch(
                            checked = isOtpShieldEnabled,
                            onCheckedChange = { PrivacyManager.setOtpShield(it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = ShieldGreen),
                            modifier = Modifier.testTag("privacy_otp_shield_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Exclude Banking & Financial Alerts",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Blocks payment SMS, PINs, and bank transactions from assistant reader.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                        Switch(
                            checked = isBankingFilterEnabled,
                            onCheckedChange = { PrivacyManager.setBankingFilter(it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = ShieldGreen),
                            modifier = Modifier.testTag("privacy_banking_filter_switch")
                        )
                    }
                }
            }
        }

        item {
            ElevatedCard(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = SaffronSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "OTP Security & Consent Guide (Section 8)",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = SaffronSecondary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Voice Sathi uses zero-permission consent. We never request unrestricted SMS access and never speak verification codes out loud in public.",
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Interactive OTP Privacy Test / प्रात्यक्षिक:",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NavyPrimary
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Incoming Message: \"Your official Aadhaar e-KYC OTP is: " +
                                        if (testOtpRevealed) "784920" else "•••••• [Hidden by Shield]\""
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Button(
                                    onClick = { testOtpRevealed = !testOtpRevealed },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = NavyPrimary,
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier.testTag("privacy_reveal_otp_btn")
                                ) {
                                    Icon(
                                        imageVector = if (testOtpRevealed) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (testOtpRevealed) "Hide OTP" else "Private Tap-to-Reveal",
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = null,
                            tint = NavyPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Notification Assistance Rules (Section 9)",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "• Notification reading requires explicit user activation in Android Settings.\n" +
                                "• Banking and financial notifications are permanently excluded.\n" +
                                "• Zero background screen scraping.\n" +
                                "• Notifications are never stored or transmitted to any external server.",
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp)
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Erase Data & Preferences / डेटा नष्ट करा",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MicActiveRed
                        )
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Wipe all conversation history, form answers, and temporary dictation from this device.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = { showDeleteConfirmDialog = true },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MicActiveRed),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("privacy_delete_data_btn")
                    ) {
                        Icon(imageVector = Icons.Default.DeleteForever, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Delete All Session Data Now")
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (showDeleteConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmDialog = false },
            title = { Text("Confirm Data Deletion") },
            text = {
                Text("Are you sure you want to delete all form drafts, chat messages, and temporary dictation? This action cannot be undone.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteConfirmDialog = false
                        onResetAllSessionData()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MicActiveRed)
                ) {
                    Text("Yes, Delete All")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
```

---

## `app/src/main/java/com/example/ui/screens/LanguageScreen.kt`
```kotlin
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.InvertColors
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.service.AppLanguage
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary

@Composable
fun LanguageScreen(
    currentLanguage: AppLanguage,
    isHighContrast: Boolean,
    isLargeFont: Boolean,
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggleHighContrast: () -> Unit,
    onToggleLargeFont: () -> Unit,
    onAuditionLanguage: (AppLanguage) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("language_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(NavyPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Select App Language / भाषा निवडा",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Choose your preferred spoken and reading language",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        AppLanguage.values().forEach { lang ->
                            val isSelected = currentLanguage == lang

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) NavyPrimary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant,
                                border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, NavyPrimary) else null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectLanguage(lang) }
                                    .testTag("lang_option_${lang.code}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(if (isSelected) NavyPrimary else Color.Gray.copy(alpha = 0.3f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (isSelected) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = "Selected",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column {
                                            Text(
                                                text = lang.nativeName,
                                                style = MaterialTheme.typography.titleMedium.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 17.sp
                                                )
                                            )
                                            Text(
                                                text = lang.englishName,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            )
                                        }
                                    }

                                    IconButton(
                                        onClick = { onAuditionLanguage(lang) },
                                        modifier = Modifier.testTag("lang_audition_${lang.code}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.VolumeUp,
                                            contentDescription = "Audition Voice",
                                            tint = if (isSelected) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Accessibility Options / सुलभता",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.InvertColors,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "High Contrast Mode",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = "Enhances text legibility for outdoor sunlight and seniors.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                        Switch(
                            checked = isHighContrast,
                            onCheckedChange = { onToggleHighContrast() },
                            colors = SwitchDefaults.colors(checkedThumbColor = NavyPrimary),
                            modifier = Modifier.testTag("high_contrast_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FormatSize,
                                contentDescription = null,
                                tint = SaffronSecondary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Large Text Sizing",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = "Increases font sizing across questions and schemes.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                        Switch(
                            checked = isLargeFont,
                            onCheckedChange = { onToggleLargeFont() },
                            colors = SwitchDefaults.colors(checkedThumbColor = SaffronSecondary),
                            modifier = Modifier.testTag("large_font_switch")
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
```

---

## `app/src/main/java/com/example/MainActivity.kt`
```kotlin
package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.example.service.AppLanguage
import com.example.service.PrivacyManager
import com.example.ui.components.VoiceSathiBottomBar
import com.example.ui.components.VoiceSathiTopBar
import com.example.ui.screens.DocumentReaderScreen
import com.example.ui.screens.FormAssistantScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguageScreen
import com.example.ui.screens.PrivacyGuardianScreen
import com.example.ui.screens.SchemeDetailScreen
import com.example.ui.screens.SchemesScreen
import com.example.ui.screens.TypingAssistantScreen
import com.example.ui.screens.VoiceAssistantScreen
import com.example.ui.screens.VoiceTypingScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.ActiveScreen
import com.example.ui.viewmodel.InteractionMode
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isHighContrast by viewModel.isHighContrast.collectAsState()
            val darkTheme = isSystemInDarkTheme() || isHighContrast

            MyApplicationTheme(darkTheme = darkTheme) {
                VoiceSathiApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun VoiceSathiApp(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val currentLanguage by viewModel.selectedLanguage.collectAsState()
    val interactionMode by viewModel.interactionMode.collectAsState()
    val isMasterMicMuted by PrivacyManager.isMasterMicMuted.collectAsState()

    val isListening by viewModel.speechManager.isListening.collectAsState()
    val isSpeaking by viewModel.speechManager.isSpeaking.collectAsState()
    val speechRms by viewModel.speechManager.speechRms.collectAsState()
    val currentTranscript by viewModel.speechManager.currentTranscript.collectAsState()
    val lastFinalText by viewModel.speechManager.lastFinalText.collectAsState()
    val speechErrorMessage by viewModel.speechManager.errorMessage.collectAsState()

    val messages by viewModel.messages.collectAsState()
    val filteredSchemes by viewModel.filteredSchemes.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val selectedScheme by viewModel.selectedScheme.collectAsState()

    val activeForm by viewModel.activeForm.collectAsState()
    val formCurrentFieldIndex by viewModel.formCurrentFieldIndex.collectAsState()
    val formAnswers by viewModel.formAnswers.collectAsState()
    val isFormReviewing by viewModel.isFormReviewing.collectAsState()

    val documentRawText by viewModel.documentRawText.collectAsState()
    val documentAnalysis by viewModel.documentAnalysis.collectAsState()
    val isOcrProcessing by viewModel.isOcrProcessing.collectAsState()

    val dictationText by viewModel.dictationText.collectAsState()
    val isHighContrast by viewModel.isHighContrast.collectAsState()
    val isLargeFont by viewModel.isLargeFont.collectAsState()

    BackHandler(enabled = currentScreen != ActiveScreen.HOME) {
        if (currentScreen == ActiveScreen.SCHEME_DETAIL) {
            viewModel.navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
        } else {
            viewModel.navigateTo(ActiveScreen.HOME)
        }
    }

    Scaffold(
        topBar = {
            VoiceSathiTopBar(
                currentScreen = currentScreen,
                currentLanguage = currentLanguage,
                interactionMode = interactionMode,
                isMasterMicMuted = isMasterMicMuted,
                onBackClick = {
                    if (currentScreen == ActiveScreen.SCHEME_DETAIL) {
                        viewModel.navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
                    } else {
                        viewModel.navigateTo(ActiveScreen.HOME)
                    }
                },
                onLanguageClick = { viewModel.navigateTo(ActiveScreen.LANGUAGE_SETTINGS) },
                onToggleInteractionMode = {
                    val newMode = if (interactionMode == InteractionMode.VOICE) {
                        InteractionMode.TYPING
                    } else {
                        InteractionMode.VOICE
                    }
                    viewModel.setInteractionMode(newMode)
                    if (newMode == InteractionMode.VOICE) {
                        viewModel.navigateTo(ActiveScreen.VOICE_ASSISTANT)
                    } else {
                        viewModel.navigateTo(ActiveScreen.TYPING_ASSISTANT)
                    }
                },
                onPrivacyClick = { viewModel.navigateTo(ActiveScreen.PRIVACY_GUARDIAN) }
            )
        },
        bottomBar = {
            VoiceSathiBottomBar(
                currentScreen = currentScreen,
                currentLanguage = currentLanguage,
                interactionMode = interactionMode,
                onNavigate = { screen -> viewModel.navigateTo(screen) }
            )
        },
        modifier = Modifier
            .fillMaxSize()
            .testTag("voice_sathi_main_scaffold")
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                ActiveScreen.HOME -> {
                    HomeScreen(
                        currentLanguage = currentLanguage,
                        onNavigate = { screen -> viewModel.navigateTo(screen) },
                        onSetInteractionMode = { mode -> viewModel.setInteractionMode(mode) },
                        onSpeakIntro = {
                            val intro = when (currentLanguage) {
                                AppLanguage.MARATHI -> "व्हॉइस साथी AI मध्ये आपले स्वागत आहे. मी शेतकरी, विद्यार्थी, ज्येष्ठ नागरिक व महिलांच्या योजना शोधण्यास आणि शासकीय अर्ज भरण्यास मदत करतो."
                                AppLanguage.HINDI -> "वॉइस साथी AI में आपका स्वागत है। मैं किसानों, छात्रों, बुजुर्गों एवं महिलाओं की योजनाओं को खोजने और सरकारी फॉर्म भरने में सहायता करता हूँ।"
                                AppLanguage.ENGLISH -> "Welcome to Voice Sathi AI. I help farmers, students, seniors, and citizens discover verified government schemes, read official documents, and fill applications by voice or typing."
                            }
                            viewModel.speechManager.speak(intro, currentLanguage)
                        }
                    )
                }

                ActiveScreen.VOICE_ASSISTANT -> {
                    VoiceAssistantScreen(
                        currentLanguage = currentLanguage,
                        isListening = isListening,
                        isSpeaking = isSpeaking,
                        rmsLevel = speechRms,
                        currentTranscript = currentTranscript,
                        lastFinalText = lastFinalText,
                        messages = messages,
                        errorMessage = speechErrorMessage,
                        onToggleListening = { viewModel.toggleListening() },
                        onStopSpeaking = { viewModel.speechManager.stopSpeaking() },
                        onSimulateVoice = { query -> viewModel.speechManager.simulateVoiceInput(query) },
                        onSwitchToTyping = {
                            viewModel.setInteractionMode(InteractionMode.TYPING)
                            viewModel.navigateTo(ActiveScreen.TYPING_ASSISTANT)
                        },
                        onNavigateToScheme = { schemeId ->
                            val scheme = com.example.data.repository.SchemeRepository.getSchemeById(schemeId)
                            if (scheme != null) {
                                viewModel.openSchemeDetail(scheme)
                            }
                        }
                    )
                }

                ActiveScreen.TYPING_ASSISTANT -> {
                    TypingAssistantScreen(
                        currentLanguage = currentLanguage,
                        messages = messages,
                        onSendMessage = { query -> viewModel.processAssistantQuery(query, isVoice = false) },
                        onSpeakMessage = { text ->
                            val safe = PrivacyManager.sanitizeForSpeech(text)
                            viewModel.speechManager.speak(safe, currentLanguage)
                        },
                        onCopyMessage = { text -> viewModel.copyToClipboard(text) },
                        onSwitchToVoice = {
                            viewModel.setInteractionMode(InteractionMode.VOICE)
                            viewModel.navigateTo(ActiveScreen.VOICE_ASSISTANT)
                        },
                        onNavigateToScheme = { schemeId ->
                            val scheme = com.example.data.repository.SchemeRepository.getSchemeById(schemeId)
                            if (scheme != null) {
                                viewModel.openSchemeDetail(scheme)
                            }
                        }
                    )
                }

                ActiveScreen.SCHEMES_DIRECTORY -> {
                    SchemesScreen(
                        currentLanguage = currentLanguage,
                        schemes = filteredSchemes,
                        searchQuery = searchQuery,
                        selectedCategory = selectedCategory,
                        onSearchChange = { viewModel.onSearchQueryChanged(it) },
                        onCategorySelect = { viewModel.onCategorySelected(it) },
                        onSchemeClick = { scheme -> viewModel.openSchemeDetail(scheme) },
                        onReadAloud = { scheme -> viewModel.readSchemeAloud(scheme) },
                        onApplyOnline = { url -> viewModel.openWebUrl(url) }
                    )
                }

                ActiveScreen.SCHEME_DETAIL -> {
                    val scheme = selectedScheme
                    if (scheme != null) {
                        SchemeDetailScreen(
                            scheme = scheme,
                            currentLanguage = currentLanguage,
                            onReadAloud = { viewModel.readSchemeAloud(scheme) },
                            onApplyOnline = { viewModel.openWebUrl(scheme.officialWebsite) },
                            onFillWithAssistant = {
                                when (scheme.id) {
                                    "pm_kisan", "pmfby" -> viewModel.selectForm("form_farmer_kisan")
                                    "nsp_scholarship", "aicte_pragati" -> viewModel.selectForm("form_scholarship")
                                    "ignoaps", "vayoshri_yojana" -> viewModel.selectForm("form_senior_pension")
                                    else -> viewModel.selectForm("form_jan_dhan")
                                }
                                viewModel.navigateTo(ActiveScreen.GUIDED_FORM_FILLER)
                            }
                        )
                    } else {
                        viewModel.navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
                    }
                }

                ActiveScreen.GUIDED_FORM_FILLER -> {
                    FormAssistantScreen(
                        currentLanguage = currentLanguage,
                        activeForm = activeForm,
                        currentFieldIndex = formCurrentFieldIndex,
                        formAnswers = formAnswers,
                        isReviewing = isFormReviewing,
                        isListening = isListening,
                        onSelectForm = { formId -> viewModel.selectForm(formId) },
                        onAnswerChanged = { answer -> viewModel.setAnswerForCurrentFormField(answer) },
                        onNextField = { viewModel.nextFormField() },
                        onPreviousField = { viewModel.previousFormField() },
                        onJumpToField = { index -> viewModel.jumpToFormField(index) },
                        onToggleVoiceInput = { viewModel.toggleListening() },
                        onExplainQuestion = { viewModel.explainCurrentFormField() },
                        onCopySummary = { text -> viewModel.copyToClipboard(text, "Form Draft") },
                        onShareSummary = { text -> viewModel.shareText(text) },
                        onOpenOfficialPortal = { url -> viewModel.openWebUrl(url) }
                    )
                }

                ActiveScreen.DOCUMENT_READER -> {
                    DocumentReaderScreen(
                        currentLanguage = currentLanguage,
                        documentRawText = documentRawText,
                        documentAnalysis = documentAnalysis,
                        isProcessing = isOcrProcessing,
                        isSpeaking = isSpeaking,
                        onLoadSample = { sample -> viewModel.loadSampleDocument(sample) },
                        onProcessBitmap = { bitmap -> viewModel.processCapturedImage(bitmap) },
                        onReadSummaryAloud = { viewModel.readDocumentSummaryAloud() },
                        onStopSpeaking = { viewModel.speechManager.stopSpeaking() }
                    )
                }

                ActiveScreen.VOICE_TYPING -> {
                    VoiceTypingScreen(
                        currentLanguage = currentLanguage,
                        dictationText = dictationText,
                        isListening = isListening,
                        isSpeaking = isSpeaking,
                        rmsLevel = speechRms,
                        onTextChange = { viewModel.appendDictationText(it) },
                        onToggleListening = { viewModel.toggleListening() },
                        onAddPunctuation = { symbol -> viewModel.addPunctuation(symbol) },
                        onUndo = { viewModel.undoLastAction() },
                        onClear = { viewModel.clearDictation() },
                        onReadAloud = {
                            if (dictationText.isNotBlank()) {
                                viewModel.speechManager.speak(dictationText, currentLanguage)
                            }
                        },
                        onCopy = { text -> viewModel.copyToClipboard(text, "Voice Typing") },
                        onShare = { text -> viewModel.shareText(text) }
                    )
                }

                ActiveScreen.PRIVACY_GUARDIAN -> {
                    PrivacyGuardianScreen(
                        currentLanguage = currentLanguage,
                        onResetAllSessionData = { viewModel.resetSessionData() }
                    )
                }

                ActiveScreen.LANGUAGE_SETTINGS -> {
                    LanguageScreen(
                        currentLanguage = currentLanguage,
                        isHighContrast = isHighContrast,
                        isLargeFont = isLargeFont,
                        onSelectLanguage = { lang -> viewModel.setLanguage(lang) },
                        onToggleHighContrast = { viewModel.toggleHighContrast() },
                        onToggleLargeFont = { viewModel.toggleLargeFont() },
                        onAuditionLanguage = { lang ->
                            val auditionText = when (lang) {
                                AppLanguage.MARATHI -> "नमस्कार, मी व्हॉइस साथी AI आहे. मी तुमच्या सेवेसाठी तयार आहे."
                                AppLanguage.HINDI -> "नमस्ते, मैं वॉइस साथी AI हूँ। मैं आपकी सहायता के लिए तैयार हूँ।"
                                AppLanguage.ENGLISH -> "Hello, I am Voice Sathi AI. I am ready to assist you."
                            }
                            viewModel.speechManager.speak(auditionText, lang)
                        }
                    )
                }
            }
        }
    }
}
```

---

## `app/src/test/java/com/example/ExampleRobolectricTest.kt`
```kotlin
package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.SchemeCategory
import com.example.data.repository.FormRepository
import com.example.data.repository.SchemeRepository
import com.example.service.AppLanguage
import com.example.service.OcrManager
import com.example.service.PrivacyManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context matches Voice Sathi`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Voice Sathi", appName)
    }

    @Test
    fun `scheme repository contains required categories and verified schemes`() {
        val schemes = SchemeRepository.allSchemes
        assertTrue("Schemes repository should not be empty", schemes.isNotEmpty())

        val farmerSchemes = SchemeRepository.searchSchemes("", SchemeCategory.FARMER)
        assertTrue("Farmer schemes should be available", farmerSchemes.isNotEmpty())

        val studentSchemes = SchemeRepository.searchSchemes("scholarship")
        assertTrue("Scholarship schemes should be searchable", studentSchemes.isNotEmpty())

        val seniorSchemes = SchemeRepository.searchSchemes("pension", SchemeCategory.SENIOR_CITIZEN)
        assertTrue("Senior pension schemes should be available", seniorSchemes.isNotEmpty())
    }

    @Test
    fun `privacy manager masks sensitive 12-digit aadhaar numbers`() {
        val testInput = "My Aadhaar number is 1234 5678 9012"
        val masked = PrivacyManager.maskSensitiveText(testInput)
        assertEquals("My Aadhaar number is XXXX-XXXX-9012", masked)
    }

    @Test
    fun `privacy manager sanitizes spoken output from leaking sensitive otp`() {
        val textWithOtp = "Your verification OTP is 492041 please do not share"
        val sanitized = PrivacyManager.sanitizeForSpeech(textWithOtp)
        assertFalse("Sanitized speech should not contain raw OTP", sanitized.contains("492041"))
        assertTrue("Sanitized speech should contain security shield message", sanitized.contains("Security Shield"))
    }

    @Test
    fun `form repository provides guided forms with required steps`() {
        val forms = FormRepository.sampleForms
        assertTrue("Sample forms should contain at least 4 forms", forms.size >= 4)
        val kisanForm = FormRepository.getFormById("form_farmer_kisan")
        assertNotNull("PM-KISAN form should exist", kisanForm)
        assertTrue("Form should have fields", kisanForm!!.fields.isNotEmpty())
    }

    @Test
    fun `ocr document analyzer extracts plain language advice`() {
        val sample = OcrManager.sampleDocuments.first()
        val analysis = OcrManager.analyzeDocumentText(sample.simulatedOcrText, AppLanguage.ENGLISH)
        assertNotNull("Analysis result should exist", analysis)
        assertTrue("Analysis should identify action items", analysis.actionItems.isNotEmpty())
    }
}
```
