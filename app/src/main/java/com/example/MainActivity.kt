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

    // Speech states
    val isListening by viewModel.speechManager.isListening.collectAsState()
    val isSpeaking by viewModel.speechManager.isSpeaking.collectAsState()
    val speechRms by viewModel.speechManager.speechRms.collectAsState()
    val currentTranscript by viewModel.speechManager.currentTranscript.collectAsState()
    val lastFinalText by viewModel.speechManager.lastFinalText.collectAsState()
    val speechErrorMessage by viewModel.speechManager.errorMessage.collectAsState()

    // Data states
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

    // BackHandler: Ensure back key always returns to previous screen or Home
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
