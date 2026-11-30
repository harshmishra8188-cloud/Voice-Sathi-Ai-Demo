package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Badge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import com.example.service.LanguageStrings
import com.example.service.PrivacyManager
import com.example.ui.theme.MicActiveRed
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.ShieldGreen
import com.example.ui.viewmodel.ActiveScreen
import com.example.ui.viewmodel.InteractionMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoiceSathiTopBar(
    currentScreen: ActiveScreen,
    currentLanguage: AppLanguage,
    interactionMode: InteractionMode,
    isMasterMicMuted: Boolean,
    onBackClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onToggleInteractionMode: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    val titleText = when (currentScreen) {
        ActiveScreen.HOME -> LanguageStrings.get(currentLanguage, "app_title")
        ActiveScreen.VOICE_ASSISTANT -> LanguageStrings.get(currentLanguage, "card_voice_title")
        ActiveScreen.TYPING_ASSISTANT -> LanguageStrings.get(currentLanguage, "card_typing_title")
        ActiveScreen.SCHEMES_DIRECTORY -> LanguageStrings.get(currentLanguage, "card_schemes_title")
        ActiveScreen.SCHEME_DETAIL -> LanguageStrings.get(currentLanguage, "view_details")
        ActiveScreen.GUIDED_FORM_FILLER -> LanguageStrings.get(currentLanguage, "card_form_title")
        ActiveScreen.DOCUMENT_READER -> LanguageStrings.get(currentLanguage, "card_doc_title")
        ActiveScreen.VOICE_TYPING -> LanguageStrings.get(currentLanguage, "card_voice_typing_title")
        ActiveScreen.PRIVACY_GUARDIAN -> LanguageStrings.get(currentLanguage, "card_privacy_title")
        ActiveScreen.LANGUAGE_SETTINGS -> "Language & Accessibility"
    }

    Surface(
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        tonalElevation = 4.dp
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.onPrimary,
                navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                actionIconContentColor = MaterialTheme.colorScheme.onPrimary
            ),
            navigationIcon = {
                if (currentScreen != ActiveScreen.HOME) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("topbar_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go Back"
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Mic,
                            contentDescription = "Voice Sathi Logo",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            },
            title = {
                Column {
                    Text(
                        text = titleText,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        maxLines = 1
                    )
                    if (currentScreen == ActiveScreen.HOME) {
                        Text(
                            text = currentLanguage.nativeName,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                                fontSize = 12.sp
                            )
                        )
                    }
                }
            },
            actions = {
                // Interaction Mode Quick Toggle Pill
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (interactionMode == InteractionMode.VOICE) SaffronSecondary else MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = if (interactionMode == InteractionMode.VOICE) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier
                        .clickable { onToggleInteractionMode() }
                        .testTag("mode_toggle_pill")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (interactionMode == InteractionMode.VOICE) Icons.Default.Mic else Icons.Default.Chat,
                            contentDescription = "Toggle Interaction Mode",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (interactionMode == InteractionMode.VOICE) "Voice" else "Type",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                // Language Switcher Icon
                IconButton(
                    onClick = onLanguageClick,
                    modifier = Modifier.testTag("language_switch_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Translate,
                        contentDescription = "Change Language"
                    )
                }

                // Privacy Guardian Status Icon
                IconButton(
                    onClick = onPrivacyClick,
                    modifier = Modifier.testTag("privacy_guardian_icon")
                ) {
                    Box(contentAlignment = Alignment.TopEnd) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = "Privacy Guardian",
                            tint = if (isMasterMicMuted) MicActiveRed else ShieldGreen
                        )
                    }
                }
            }
        )
    }
}
