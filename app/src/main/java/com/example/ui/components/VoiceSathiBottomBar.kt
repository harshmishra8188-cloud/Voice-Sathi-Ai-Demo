package com.example.ui.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.service.AppLanguage
import com.example.service.LanguageStrings
import com.example.ui.viewmodel.ActiveScreen
import com.example.ui.viewmodel.InteractionMode

@Composable
fun VoiceSathiBottomBar(
    currentScreen: ActiveScreen,
    currentLanguage: AppLanguage,
    interactionMode: InteractionMode,
    onNavigate: (ActiveScreen) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.navigationBars)
            .testTag("voice_sathi_bottom_bar")
    ) {
        val assistantScreen = if (interactionMode == InteractionMode.VOICE) {
            ActiveScreen.VOICE_ASSISTANT
        } else {
            ActiveScreen.TYPING_ASSISTANT
        }

        // 1. Home
        NavigationBarItem(
            selected = currentScreen == ActiveScreen.HOME,
            onClick = { onNavigate(ActiveScreen.HOME) },
            icon = {
                Icon(
                    imageVector = if (currentScreen == ActiveScreen.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = LanguageStrings.get(currentLanguage, "nav_home"),
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = LanguageStrings.get(currentLanguage, "nav_home"),
                    fontSize = 11.sp,
                    maxLines = 1
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            modifier = Modifier.testTag("nav_item_home")
        )

        // 2. Schemes Directory
        NavigationBarItem(
            selected = currentScreen == ActiveScreen.SCHEMES_DIRECTORY || currentScreen == ActiveScreen.SCHEME_DETAIL,
            onClick = { onNavigate(ActiveScreen.SCHEMES_DIRECTORY) },
            icon = {
                Icon(
                    imageVector = if (currentScreen == ActiveScreen.SCHEMES_DIRECTORY || currentScreen == ActiveScreen.SCHEME_DETAIL) Icons.Filled.MenuBook else Icons.Outlined.MenuBook,
                    contentDescription = LanguageStrings.get(currentLanguage, "nav_schemes"),
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = LanguageStrings.get(currentLanguage, "nav_schemes"),
                    fontSize = 11.sp,
                    maxLines = 1
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            modifier = Modifier.testTag("nav_item_schemes")
        )

        // 3. Central Assistant (Voice / Typing)
        NavigationBarItem(
            selected = currentScreen == ActiveScreen.VOICE_ASSISTANT || currentScreen == ActiveScreen.TYPING_ASSISTANT,
            onClick = { onNavigate(assistantScreen) },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Mic,
                    contentDescription = "Voice Sathi Assistant",
                    modifier = Modifier.size(26.dp)
                )
            },
            label = {
                Text(
                    text = if (interactionMode == InteractionMode.VOICE) "Voice AI" else "Chat AI",
                    fontSize = 11.sp,
                    maxLines = 1
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.testTag("nav_item_assistant")
        )

        // 4. Guided Form
        NavigationBarItem(
            selected = currentScreen == ActiveScreen.GUIDED_FORM_FILLER,
            onClick = { onNavigate(ActiveScreen.GUIDED_FORM_FILLER) },
            icon = {
                Icon(
                    imageVector = if (currentScreen == ActiveScreen.GUIDED_FORM_FILLER) Icons.Filled.Assignment else Icons.Outlined.Assignment,
                    contentDescription = LanguageStrings.get(currentLanguage, "nav_form"),
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = LanguageStrings.get(currentLanguage, "nav_form"),
                    fontSize = 11.sp,
                    maxLines = 1
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            modifier = Modifier.testTag("nav_item_form")
        )

        // 5. Document Reader
        NavigationBarItem(
            selected = currentScreen == ActiveScreen.DOCUMENT_READER,
            onClick = { onNavigate(ActiveScreen.DOCUMENT_READER) },
            icon = {
                Icon(
                    imageVector = if (currentScreen == ActiveScreen.DOCUMENT_READER) Icons.Filled.DocumentScanner else Icons.Outlined.DocumentScanner,
                    contentDescription = LanguageStrings.get(currentLanguage, "nav_document"),
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = LanguageStrings.get(currentLanguage, "nav_document"),
                    fontSize = 11.sp,
                    maxLines = 1
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            modifier = Modifier.testTag("nav_item_document")
        )
    }
}
