package com.example.ui.viewmodel

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.ChatMessage
import com.example.data.model.GovFormDefinition
import com.example.data.model.Scheme
import com.example.data.model.SchemeCategory
import com.example.data.repository.FormRepository
import com.example.data.repository.SchemeRepository
import com.example.service.AppLanguage
import com.example.service.DocumentAnalysisResult
import com.example.service.LanguageStrings
import com.example.service.OcrManager
import com.example.service.PrivacyManager
import com.example.service.SampleDocument
import com.example.service.SpeechManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class InteractionMode {
    VOICE, TYPING
}

enum class ActiveScreen {
    HOME,
    VOICE_ASSISTANT,
    TYPING_ASSISTANT,
    SCHEMES_DIRECTORY,
    SCHEME_DETAIL,
    GUIDED_FORM_FILLER,
    DOCUMENT_READER,
    VOICE_TYPING,
    PRIVACY_GUARDIAN,
    LANGUAGE_SETTINGS
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    val speechManager = SpeechManager(application.applicationContext)

    // Language state
    private val _selectedLanguage = MutableStateFlow(AppLanguage.HINDI)
    val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

    // Screen & Interaction Mode
    private val _currentScreen = MutableStateFlow(ActiveScreen.HOME)
    val currentScreen: StateFlow<ActiveScreen> = _currentScreen.asStateFlow()

    private val _interactionMode = MutableStateFlow(InteractionMode.VOICE)
    val interactionMode: StateFlow<InteractionMode> = _interactionMode.asStateFlow()

    // High accessibility toggles
    private val _isHighContrast = MutableStateFlow(false)
    val isHighContrast: StateFlow<Boolean> = _isHighContrast.asStateFlow()

    private val _isLargeFont = MutableStateFlow(false)
    val isLargeFont: StateFlow<Boolean> = _isLargeFont.asStateFlow()

    // Schemes Directory
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<SchemeCategory?>(null)
    val selectedCategory: StateFlow<SchemeCategory?> = _selectedCategory.asStateFlow()

    private val _filteredSchemes = MutableStateFlow(SchemeRepository.allSchemes)
    val filteredSchemes: StateFlow<List<Scheme>> = _filteredSchemes.asStateFlow()

    private val _selectedScheme = MutableStateFlow<Scheme?>(null)
    val selectedScheme: StateFlow<Scheme?> = _selectedScheme.asStateFlow()

    // Chat / Assistant Messages
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    // Guided Form State
    private val _activeForm = MutableStateFlow<GovFormDefinition?>(FormRepository.sampleForms.firstOrNull())
    val activeForm: StateFlow<GovFormDefinition?> = _activeForm.asStateFlow()

    private val _formCurrentFieldIndex = MutableStateFlow(0)
    val formCurrentFieldIndex: StateFlow<Int> = _formCurrentFieldIndex.asStateFlow()

    private val _formAnswers = MutableStateFlow<Map<String, String>>(emptyMap())
    val formAnswers: StateFlow<Map<String, String>> = _formAnswers.asStateFlow()

    private val _isFormReviewing = MutableStateFlow(false)
    val isFormReviewing: StateFlow<Boolean> = _isFormReviewing.asStateFlow()

    // Document Reader & Scanner State
    private val _documentRawText = MutableStateFlow("")
    val documentRawText: StateFlow<String> = _documentRawText.asStateFlow()

    private val _documentAnalysis = MutableStateFlow<DocumentAnalysisResult?>(null)
    val documentAnalysis: StateFlow<DocumentAnalysisResult?> = _documentAnalysis.asStateFlow()

    private val _isOcrProcessing = MutableStateFlow(false)
    val isOcrProcessing: StateFlow<Boolean> = _isOcrProcessing.asStateFlow()

    // Voice Typing Notepad State (Wispr Flow style)
    private val _dictationText = MutableStateFlow("")
    val dictationText: StateFlow<String> = _dictationText.asStateFlow()

    private val textHistory = mutableListOf<String>()

    // Toast & Dialog Alerts
    private val _uiToastEvent = MutableStateFlow<String?>(null)
    val uiToastEvent: StateFlow<String?> = _uiToastEvent.asStateFlow()

    init {
        // Welcome message in initial language
        initWelcomeMessage()

        // Setup speech result handling
        speechManager.onSpeechResult = { text ->
            handleSpokenText(text)
        }

        speechManager.onCommandDetected = { command ->
            handleVoiceCommand(command)
        }
    }

    private fun initWelcomeMessage() {
        val welcome = when (_selectedLanguage.value) {
            AppLanguage.MARATHI -> "नमस्कार! मी व्हॉइस साथी AI आहे. शेती, शिष्यवृत्ती, पेन्शन, सरकारी योजना किंवा कागदपत्रांबद्दल मला काहीही विचारा किंवा सांगा."
            AppLanguage.HINDI -> "नमस्ते! मैं वॉइस साथी AI हूँ। किसान, छात्रवृत्ति, पेंशन, सरकारी योजनाओं या दस्तावेजों के बारे में मुझसे कुछ भी पूछें।"
            AppLanguage.ENGLISH -> "Hello! I am Voice Sathi AI. Ask me anything about government schemes, scholarships, farmer benefits, pensions, or document reading."
        }
        _messages.value = listOf(
            ChatMessage(
                text = welcome,
                isUser = false
            )
        )
    }

    fun setLanguage(language: AppLanguage) {
        _selectedLanguage.value = language
        val confirm = when (language) {
            AppLanguage.MARATHI -> "भाषा मराठी निवडली आहे."
            AppLanguage.HINDI -> "भाषा हिंदी चुनी गई है।"
            AppLanguage.ENGLISH -> "Language set to English."
        }
        speechManager.speak(confirm, language)
        showToast(confirm)
        initWelcomeMessage()
    }

    fun navigateTo(screen: ActiveScreen) {
        speechManager.stopSpeaking()
        speechManager.stopListening()
        PrivacyManager.setCameraActive(false)
        _currentScreen.value = screen
    }

    fun setInteractionMode(mode: InteractionMode) {
        _interactionMode.value = mode
        val msg = if (mode == InteractionMode.VOICE) {
            when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "आवाज मोड सुरू केला."
                AppLanguage.HINDI -> "आवाज मोड चालू किया गया।"
                AppLanguage.ENGLISH -> "Switched to Voice Mode."
            }
        } else {
            when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "टायपिंग मोड सुरू केला."
                AppLanguage.HINDI -> "टाइपिंग मोड चालू किया गया।"
                AppLanguage.ENGLISH -> "Switched to Typing Mode."
            }
        }
        showToast(msg)
    }

    fun toggleHighContrast() {
        _isHighContrast.value = !_isHighContrast.value
    }

    fun toggleLargeFont() {
        _isLargeFont.value = !_isLargeFont.value
    }

    // --- Schemes Operations ---
    fun onSearchQueryChanged(q: String) {
        _searchQuery.value = q
        applySchemesFilter()
    }

    fun onCategorySelected(cat: SchemeCategory?) {
        _selectedCategory.value = cat
        applySchemesFilter()
    }

    private fun applySchemesFilter() {
        _filteredSchemes.value = SchemeRepository.searchSchemes(
            query = _searchQuery.value,
            category = _selectedCategory.value
        )
    }

    fun openSchemeDetail(scheme: Scheme) {
        _selectedScheme.value = scheme
        navigateTo(ActiveScreen.SCHEME_DETAIL)
    }

    fun readSchemeAloud(scheme: Scheme) {
        val text = when (_selectedLanguage.value) {
            AppLanguage.MARATHI -> "${scheme.nameMr}. ${scheme.summaryMr}. लाभ: ${scheme.benefitsMr}. आवश्यक कागदपत्रे: ${scheme.requiredDocumentsMr.joinToString(", ")}."
            AppLanguage.HINDI -> "${scheme.nameHi}। ${scheme.summaryHi}। लाभ: ${scheme.benefitsHi}। आवश्यक दस्तावेज: ${scheme.requiredDocumentsHi.joinToString(", ")}।"
            AppLanguage.ENGLISH -> "${scheme.nameEn}. ${scheme.summaryEn}. Benefits: ${scheme.benefitsEn}. Required documents: ${scheme.requiredDocumentsEn.joinToString(", ")}."
        }
        speechManager.speak(text, _selectedLanguage.value)
    }

    // --- Speech & Assistant Logic ---
    fun toggleListening() {
        if (PrivacyManager.isMasterMicMuted.value) {
            showToast("Microphone is currently muted in Privacy Guardian.")
            return
        }

        if (speechManager.isListening.value) {
            speechManager.stopListening()
            PrivacyManager.setMicrophoneActive(false)
        } else {
            PrivacyManager.setMicrophoneActive(true)
            speechManager.startListening(_selectedLanguage.value)
        }
    }

    fun handleSpokenText(spokenText: String) {
        PrivacyManager.setMicrophoneActive(false)
        val cleanText = spokenText.trim()
        if (cleanText.isEmpty()) return

        when (_currentScreen.value) {
            ActiveScreen.VOICE_TYPING -> {
                appendDictationText(cleanText)
            }
            ActiveScreen.GUIDED_FORM_FILLER -> {
                setAnswerForCurrentFormField(cleanText)
            }
            else -> {
                // Route to Assistant
                processAssistantQuery(cleanText, isVoice = true)
            }
        }
    }

    fun processAssistantQuery(query: String, isVoice: Boolean) {
        if (query.isBlank()) return

        // Sensitive information masking check
        val safeQuery = PrivacyManager.maskSensitiveText(query)

        val userMsg = ChatMessage(
            text = safeQuery,
            isUser = true,
            isVoiceGenerated = isVoice
        )
        _messages.value = _messages.value + userMsg

        val lower = query.lowercase().trim()

        // 1. Check if user asked about government schemes
        val matchedSchemes = SchemeRepository.searchSchemes(lower)
        val responseText: String
        var refSchemeId: String? = null

        if (matchedSchemes.isNotEmpty()) {
            val topScheme = matchedSchemes.first()
            refSchemeId = topScheme.id
            responseText = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "मला '${topScheme.nameMr}' ची माहिती मिळाली. ${topScheme.summaryMr} यात दरवर्षी ${topScheme.benefitsMr} मिळतात. अधिक माहितीसाठी 'तपशील पहा' वर क्लिक करा."
                AppLanguage.HINDI -> "मुझे '${topScheme.nameHi}' की जानकारी मिली है। ${topScheme.summaryHi} इसमें ${topScheme.benefitsHi} प्रदान किया जाता है।"
                AppLanguage.ENGLISH -> "I found '${topScheme.nameEn}'. ${topScheme.summaryEn} Benefits include ${topScheme.benefitsEn}. You can review full details and apply online."
            }
        } else if (lower.contains("pension") || lower.contains("पेन्शन") || lower.contains("पेंशन")) {
            val s = SchemeRepository.getSchemeById("ignoaps")!!
            refSchemeId = s.id
            responseText = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "६० वर्षांवरील नागरिकांसाठी 'इंदिरा गांधी राष्ट्रीय वृद्धापकाळ निवृत्तीवेतन योजना' उपलब्ध आहे. यात दरमहा खात्यात पेन्शन जमा होते."
                AppLanguage.HINDI -> "60 वर्ष या अधिक आयु के बुजुर्गों के लिए 'इंदिरा गांधी राष्ट्रीय वृद्धावस्था पेंशन' उपलब्ध है। इसमें मासिक पेंशन सीधे बैंक खाते में मिलती है।"
                AppLanguage.ENGLISH -> "For citizens aged 60 and above, the Indira Gandhi National Old Age Pension scheme provides monthly direct financial pension."
            }
        } else if (lower.contains("farmer") || lower.contains("kisan") || lower.contains("किसान") || lower.contains("शेतकरी")) {
            val s = SchemeRepository.getSchemeById("pm_kisan")!!
            refSchemeId = s.id
            responseText = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "शेतकऱ्यांसाठी 'पीएम-किसान सन्मान निधी' योजना आहे ज्यामध्ये वर्षाला ₹६,००० तीन हप्त्यांत मिळतात. तसेच पीक संरक्षणासाठी 'पंतप्रधान पीक विमा योजना' आहे."
                AppLanguage.HINDI -> "किसानों के लिए 'पीएम-किसान' योजना में ₹6,000 प्रति वर्ष मिलते हैं और 'प्रधानमंत्री फसल बीमा योजना' में कम प्रीमियम पर पूर्ण फसल सुरक्षा मिलती है।"
                AppLanguage.ENGLISH -> "For farmers, PM-KISAN provides ₹6,000 yearly income support, and PM Fasal Bima Yojana gives comprehensive crop insurance."
            }
        } else if (lower.contains("scholarship") || lower.contains("student") || lower.contains("छात्रवृत्ति") || lower.contains("शिष्यवृत्ती")) {
            val s = SchemeRepository.getSchemeById("nsp_scholarship")!!
            refSchemeId = s.id
            responseText = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "विद्यार्थ्यांसाठी 'राष्ट्रीय शिष्यवृत्ती पोर्टल' (NSP) आणि मुलींसाठी तंत्रशिक्षणात ₹५०,००० ची 'एआयसीटीई प्रगती शिष्यवृत्ती' उपलब्ध आहे."
                AppLanguage.HINDI -> "छात्रों के लिए 'राष्ट्रीय छात्रवृत्ति पोर्टल (NSP)' और छात्राओं के लिए ₹50,000 वार्षिक की 'प्रगति छात्रवृत्ति' उपलब्ध है।"
                AppLanguage.ENGLISH -> "For students, the National Scholarship Portal (NSP) offers pre and post-matric financial aid, and AICTE Pragati offers ₹50,000/yr for girl students."
            }
        } else {
            responseText = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "मी शासकीय योजना, शिष्यवृत्ती, शेतकरी अनुदान, पेन्शन, रेशन कार्ड आणि अर्ज भरण्यास मदत करू शकतो. तुम्ही 'सरकारी योजना दाखवा' किंवा 'अर्ज भरा' बोलू शकता."
                AppLanguage.HINDI -> "मैं सरकारी योजनाओं, छात्रवृत्ति, किसान सहायता, पेंशन, राशन कार्ड और फॉर्म भरने में मदद कर सकता हूँ। आप सीधे योजना का नाम या अपनी समस्या बता सकते हैं।"
                AppLanguage.ENGLISH -> "I can assist you with government schemes, scholarships, farmer support, senior pensions, and guided form filling. What would you like help with today?"
            }
        }

        val aiMsg = ChatMessage(
            text = responseText,
            isUser = false,
            referencedSchemeId = refSchemeId
        )
        _messages.value = _messages.value + aiMsg

        // If in voice mode, speak response aloud automatically
        if (isVoice || _interactionMode.value == InteractionMode.VOICE) {
            val safeSpeech = PrivacyManager.sanitizeForSpeech(responseText)
            speechManager.speak(safeSpeech, _selectedLanguage.value)
        }
    }

    private fun handleVoiceCommand(cmd: String) {
        when (cmd) {
            "STOP_SPEAKING" -> {
                speechManager.stopSpeaking()
                showToast("Speaking stopped")
            }
            "NAV_SCHEMES" -> {
                navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
            }
            "NAV_STUDENT_SCHEMES" -> {
                _selectedCategory.value = SchemeCategory.STUDENT
                applySchemesFilter()
                navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
            }
            "NAV_FARMER_SCHEMES" -> {
                _selectedCategory.value = SchemeCategory.FARMER
                applySchemesFilter()
                navigateTo(ActiveScreen.SCHEMES_DIRECTORY)
            }
            "NAV_FORM" -> {
                navigateTo(ActiveScreen.GUIDED_FORM_FILLER)
            }
            "NAV_DOCUMENT" -> {
                navigateTo(ActiveScreen.DOCUMENT_READER)
            }
            "SWITCH_TYPING" -> {
                setInteractionMode(InteractionMode.TYPING)
                navigateTo(ActiveScreen.TYPING_ASSISTANT)
            }
            "GO_BACK" -> {
                navigateTo(ActiveScreen.HOME)
            }
        }
    }

    // --- Guided Form Assistant Methods ---
    fun selectForm(formId: String) {
        val form = FormRepository.getFormById(formId)
        _activeForm.value = form
        _formCurrentFieldIndex.value = 0
        _formAnswers.value = emptyMap()
        _isFormReviewing.value = false
        explainCurrentFormField()
    }

    fun explainCurrentFormField() {
        val form = _activeForm.value ?: return
        val fields = form.fields
        if (_formCurrentFieldIndex.value in fields.indices) {
            val field = fields[_formCurrentFieldIndex.value]
            val prompt = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "${field.titleMr}. ${field.explanationMr}"
                AppLanguage.HINDI -> "${field.titleHi}। ${field.explanationHi}"
                AppLanguage.ENGLISH -> "${field.titleEn}. ${field.explanationEn}"
            }
            speechManager.speak(prompt, _selectedLanguage.value)
        }
    }

    fun setAnswerForCurrentFormField(answer: String) {
        val form = _activeForm.value ?: return
        val fields = form.fields
        if (_formCurrentFieldIndex.value in fields.indices) {
            val field = fields[_formCurrentFieldIndex.value]
            val updated = _formAnswers.value.toMutableMap()
            updated[field.id] = answer
            _formAnswers.value = updated

            // Audio confirmation back to user
            val confirm = when (_selectedLanguage.value) {
                AppLanguage.MARATHI -> "नोंदवले: $answer. पुढील माहिती सांगा."
                AppLanguage.HINDI -> "दर्ज किया: $answer। अगली जानकारी बताएं।"
                AppLanguage.ENGLISH -> "Recorded: $answer. Moving to next question."
            }
            speechManager.speak(confirm, _selectedLanguage.value)

            // Auto-advance if not at last field
            if (_formCurrentFieldIndex.value < fields.size - 1) {
                _formCurrentFieldIndex.value += 1
                explainCurrentFormField()
            } else {
                _isFormReviewing.value = true
                val done = when (_selectedLanguage.value) {
                    AppLanguage.MARATHI -> "सर्व माहिती भरून झाली आहे. कृपया आपल्या अर्जाचा सारांश तपासून घ्या."
                    AppLanguage.HINDI -> "सभी आवश्यक जानकारी दर्ज हो गई है। कृपया फॉर्म का सारांश जांचें।"
                    AppLanguage.ENGLISH -> "All fields recorded. Please review your application summary."
                }
                speechManager.speak(done, _selectedLanguage.value)
            }
        }
    }

    fun nextFormField() {
        val form = _activeForm.value ?: return
        if (_formCurrentFieldIndex.value < form.fields.size - 1) {
            _formCurrentFieldIndex.value += 1
            explainCurrentFormField()
        } else {
            _isFormReviewing.value = true
        }
    }

    fun previousFormField() {
        if (_formCurrentFieldIndex.value > 0) {
            _formCurrentFieldIndex.value -= 1
            _isFormReviewing.value = false
            explainCurrentFormField()
        }
    }

    fun jumpToFormField(index: Int) {
        val form = _activeForm.value ?: return
        if (index in form.fields.indices) {
            _formCurrentFieldIndex.value = index
            _isFormReviewing.value = false
            explainCurrentFormField()
        }
    }

    // --- Document Reader & OCR Methods ---
    fun loadSampleDocument(doc: SampleDocument) {
        _documentRawText.value = doc.simulatedOcrText
        _documentAnalysis.value = OcrManager.analyzeDocumentText(doc.simulatedOcrText, _selectedLanguage.value)
        showToast("Loaded ${doc.title}")
    }

    fun processCapturedImage(bitmap: Bitmap) {
        viewModelScope.launch {
            _isOcrProcessing.value = true
            val result = OcrManager.recognizeTextFromBitmap(bitmap)
            _isOcrProcessing.value = false
            result.onSuccess { text ->
                if (text.isNotBlank()) {
                    _documentRawText.value = text
                    _documentAnalysis.value = OcrManager.analyzeDocumentText(text, _selectedLanguage.value)
                    showToast("Text extracted successfully!")
                } else {
                    showToast("No clear text detected. Please ensure good lighting.")
                }
            }.onFailure { err ->
                showToast("Failed to process image: ${err.localizedMessage}")
            }
        }
    }

    fun readDocumentSummaryAloud() {
        val analysis = _documentAnalysis.value ?: return
        val speech = "${analysis.documentTitle}. ${analysis.plainLanguageExplanation} क्रिया: ${analysis.actionItems.joinToString(". ")}"
        speechManager.speak(speech, _selectedLanguage.value)
    }

    // --- Wispr Flow Voice Typing Methods ---
    fun appendDictationText(newText: String) {
        textHistory.add(_dictationText.value)
        if (_dictationText.value.isBlank()) {
            _dictationText.value = newText
        } else {
            _dictationText.value = _dictationText.value + " " + newText
        }
    }

    fun addPunctuation(symbol: String) {
        textHistory.add(_dictationText.value)
        _dictationText.value = _dictationText.value.trimEnd() + symbol + " "
    }

    fun undoLastAction() {
        if (textHistory.isNotEmpty()) {
            _dictationText.value = textHistory.removeAt(textHistory.size - 1)
            showToast("Undone last action")
        } else if (_dictationText.value.isNotBlank()) {
            // Delete last word
            val words = _dictationText.value.trim().split(" ")
            if (words.size > 1) {
                _dictationText.value = words.dropLast(1).joinToString(" ") + " "
            } else {
                _dictationText.value = ""
            }
            showToast("Deleted last word")
        }
    }

    fun clearDictation() {
        textHistory.add(_dictationText.value)
        _dictationText.value = ""
        showToast("Cleared text")
    }

    fun copyToClipboard(text: String, label: String = "Voice Sathi") {
        val clipboard = getApplication<Application>().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        showToast("Copied to clipboard!")
    }

    fun shareText(text: String) {
        try {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, text)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            getApplication<Application>().startActivity(Intent.createChooser(intent, "Share via").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (e: Exception) {
            showToast("Unable to share: ${e.localizedMessage}")
        }
    }

    fun openWebUrl(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            getApplication<Application>().startActivity(intent)
        } catch (e: Exception) {
            showToast("Cannot open link: $url")
        }
    }

    fun showToast(msg: String) {
        _uiToastEvent.value = msg
        Toast.makeText(getApplication(), msg, Toast.LENGTH_SHORT).show()
    }

    fun resetSessionData() {
        _messages.value = emptyList()
        _formAnswers.value = emptyMap()
        _dictationText.value = ""
        _documentRawText.value = ""
        _documentAnalysis.value = null
        initWelcomeMessage()
        showToast("Session data cleared safely")
    }

    override fun onCleared() {
        super.onCleared()
        speechManager.destroy()
    }
}
