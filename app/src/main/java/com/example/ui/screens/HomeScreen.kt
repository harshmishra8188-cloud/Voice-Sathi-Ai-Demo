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
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.KeyboardVoice
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Security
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.service.AppLanguage
import com.example.service.LanguageStrings
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.ShieldGreen
import com.example.ui.viewmodel.ActiveScreen
import com.example.ui.viewmodel.InteractionMode

@Composable
fun HomeScreen(
    currentLanguage: AppLanguage,
    onNavigate: (ActiveScreen) -> Unit,
    onSetInteractionMode: (InteractionMode) -> Unit,
    onSpeakIntro: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen_content"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner with Warm Indian Public Service Styling
        item {
            ElevatedCard(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_hero_card")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    NavyPrimary.copy(alpha = 0.95f),
                                    NavyPrimary.copy(alpha = 0.82f)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(CircleShape)
                                        .background(SaffronSecondary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Mic,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = LanguageStrings.get(currentLanguage, "app_title"),
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 22.sp
                                        )
                                    )
                                    Text(
                                        text = "By Voice. By Text. For Everyone.",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = Color.White.copy(alpha = 0.85f),
                                            fontSize = 12.sp
                                        )
                                    )
                                }
                            }

                            // Read Aloud Intro Button
                            IconButton(
                                onClick = onSpeakIntro,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .testTag("hero_listen_intro_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Listen Introduction",
                                    tint = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = LanguageStrings.get(currentLanguage, "tagline"),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color.White,
                                fontSize = 14.sp,
                                lineHeight = 20.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        // Two interaction modes equally visible side by side (Requirement 2)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    onSetInteractionMode(InteractionMode.VOICE)
                                    onNavigate(ActiveScreen.VOICE_ASSISTANT)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SaffronSecondary,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp)
                                    .testTag("home_voice_mode_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Mic,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = LanguageStrings.get(currentLanguage, "mode_voice"),
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                )
                            }

                            Button(
                                onClick = {
                                    onSetInteractionMode(InteractionMode.TYPING)
                                    onNavigate(ActiveScreen.TYPING_ASSISTANT)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White,
                                    contentColor = NavyPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp)
                                    .testTag("home_typing_mode_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Chat,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = LanguageStrings.get(currentLanguage, "mode_typing"),
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        // Section Title: Quick Access Services
        item {
            Text(
                text = "Key Services / मुख्य सेवा",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )
        }

        // 1. Government Schemes Directory Card
        item {
            AccessibleServiceCard(
                title = LanguageStrings.get(currentLanguage, "card_schemes_title"),
                subtitle = LanguageStrings.get(currentLanguage, "card_schemes_desc"),
                badge = "9 Categories • 2024-25 Verified",
                icon = Icons.Default.MenuBook,
                iconBgColor = EmeraldTertiary,
                testTag = "home_card_schemes",
                onClick = { onNavigate(ActiveScreen.SCHEMES_DIRECTORY) }
            )
        }

        // 2. Guided Form Filling Card
        item {
            AccessibleServiceCard(
                title = LanguageStrings.get(currentLanguage, "card_form_title"),
                subtitle = LanguageStrings.get(currentLanguage, "card_form_desc"),
                badge = "10-Step Voice Guided Assistant",
                icon = Icons.Default.Assignment,
                iconBgColor = SaffronSecondary,
                testTag = "home_card_form",
                onClick = { onNavigate(ActiveScreen.GUIDED_FORM_FILLER) }
            )
        }

        // 3. Document Reader & Scanner Card
        item {
            AccessibleServiceCard(
                title = LanguageStrings.get(currentLanguage, "card_doc_title"),
                subtitle = LanguageStrings.get(currentLanguage, "card_doc_desc"),
                badge = "On-Device ML Kit OCR • Plain Language",
                icon = Icons.Default.DocumentScanner,
                iconBgColor = NavyPrimary,
                testTag = "home_card_document",
                onClick = { onNavigate(ActiveScreen.DOCUMENT_READER) }
            )
        }

        // 4. Wispr Flow Voice Typing Card
        item {
            AccessibleServiceCard(
                title = LanguageStrings.get(currentLanguage, "card_voice_typing_title"),
                subtitle = LanguageStrings.get(currentLanguage, "card_voice_typing_desc"),
                badge = "Smart Punctuation & Word Undo",
                icon = Icons.Default.KeyboardVoice,
                iconBgColor = Color(0xFF6A1B9A),
                testTag = "home_card_voice_typing",
                onClick = { onNavigate(ActiveScreen.VOICE_TYPING) }
            )
        }

        // 5. Privacy Guardian Card
        item {
            AccessibleServiceCard(
                title = LanguageStrings.get(currentLanguage, "card_privacy_title"),
                subtitle = LanguageStrings.get(currentLanguage, "card_privacy_desc"),
                badge = "OTP Shield • Zero Bank Data Leakage",
                icon = Icons.Default.Security,
                iconBgColor = ShieldGreen,
                testTag = "home_card_privacy",
                onClick = { onNavigate(ActiveScreen.PRIVACY_GUARDIAN) }
            )
        }

        // 6. Language & Accessibility Card
        item {
            AccessibleServiceCard(
                title = "Language & Accessibility / भाषा",
                subtitle = "Select Marathi, Hindi, or English. High contrast and large text options.",
                badge = "${currentLanguage.nativeName} (${currentLanguage.englishName})",
                icon = Icons.Default.Translate,
                iconBgColor = Color(0xFF00695C),
                testTag = "home_card_language",
                onClick = { onNavigate(ActiveScreen.LANGUAGE_SETTINGS) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun AccessibleServiceCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    iconBgColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = iconBgColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = iconBgColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 17.sp
                    )
                )
            }
        }
    }
}
