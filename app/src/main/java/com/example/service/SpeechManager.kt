package com.example.service

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class SpeechManager(private val context: Context) : RecognitionListener, TextToSpeech.OnInitListener {

    private var speechRecognizer: SpeechRecognizer? = null
    private var textToSpeech: TextToSpeech? = null
    private var isTtsReady = false

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _speechRms = MutableStateFlow(0f)
    val speechRms: StateFlow<Float> = _speechRms.asStateFlow()

    private val _currentTranscript = MutableStateFlow("")
    val currentTranscript: StateFlow<String> = _currentTranscript.asStateFlow()

    private val _lastFinalText = MutableStateFlow("")
    val lastFinalText: StateFlow<String> = _lastFinalText.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    var onSpeechResult: ((String) -> Unit)? = null
    var onCommandDetected: ((String) -> Unit)? = null

    init {
        initTts()
    }

    private fun initTts() {
        try {
            textToSpeech = TextToSpeech(context.applicationContext, this)
        } catch (e: Exception) {
            Log.e("SpeechManager", "Failed to initialize TextToSpeech", e)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsReady = true
            textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                }
            })
        }
    }

    fun startListening(language: AppLanguage) {
        stopSpeaking()
        _errorMessage.value = null
        _currentTranscript.value = ""

        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _errorMessage.value = "Speech recognition is not available on this device. Please use typing or demo speech mode."
            return
        }

        try {
            if (speechRecognizer == null) {
                speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
                    setRecognitionListener(this@SpeechManager)
                }
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.localeTag)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, language.localeTag)
                putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, language.localeTag)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
            }

            speechRecognizer?.startListening(intent)
            _isListening.value = true
        } catch (e: Exception) {
            Log.e("SpeechManager", "Error starting listening", e)
            _errorMessage.value = "Microphone error: ${e.localizedMessage}"
            _isListening.value = false
        }
    }

    fun stopListening() {
        try {
            speechRecognizer?.stopListening()
        } catch (e: Exception) {
            Log.e("SpeechManager", "Error stopping listening", e)
        } finally {
            _isListening.value = false
            _speechRms.value = 0f
        }
    }

    fun cancelListening() {
        try {
            speechRecognizer?.cancel()
        } catch (e: Exception) {
            Log.e("SpeechManager", "Error cancelling listening", e)
        } finally {
            _isListening.value = false
            _speechRms.value = 0f
        }
    }

    fun speak(text: String, language: AppLanguage, onDone: (() -> Unit)? = null) {
        if (!isTtsReady || textToSpeech == null) {
            Log.w("SpeechManager", "TTS is not ready yet")
            return
        }

        stopListening()
        val locale = language.toJavaLocale()
        val langResult = textToSpeech?.setLanguage(locale)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            // Fallback to default or Hindi/English
            textToSpeech?.language = Locale.ENGLISH
        }

        // Configure speech rate (slightly measured for senior citizens and low-literacy clarity)
        textToSpeech?.setSpeechRate(0.92f)
        textToSpeech?.setPitch(1.0f)

        val utteranceId = "VoiceSathi_${System.currentTimeMillis()}"
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stopSpeaking() {
        if (textToSpeech?.isSpeaking == true) {
            textToSpeech?.stop()
        }
        _isSpeaking.value = false
    }

    fun simulateVoiceInput(simulatedText: String) {
        _currentTranscript.value = simulatedText
        _lastFinalText.value = simulatedText
        checkVoiceCommands(simulatedText)
        onSpeechResult?.invoke(simulatedText)
    }

    // RecognitionListener callbacks
    override fun onReadyForSpeech(params: Bundle?) {
        _isListening.value = true
        _errorMessage.value = null
    }

    override fun onBeginningOfSpeech() {
        _isListening.value = true
    }

    override fun onRmsChanged(rmsdB: Float) {
        _speechRms.value = rmsdB.coerceIn(0f, 10f)
    }

    override fun onBufferReceived(buffer: ByteArray?) {}

    override fun onEndOfSpeech() {
        _isListening.value = false
        _speechRms.value = 0f
    }

    override fun onError(error: Int) {
        _isListening.value = false
        _speechRms.value = 0f
        val msg = when (error) {
            SpeechRecognizer.ERROR_AUDIO -> "Audio recording error"
            SpeechRecognizer.ERROR_CLIENT -> "Client side error"
            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission required"
            SpeechRecognizer.ERROR_NETWORK -> "Network connection required for speech service"
            SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network timeout"
            SpeechRecognizer.ERROR_NO_MATCH -> "No speech recognized. Try speaking closer to mic."
            SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Recognition service busy"
            SpeechRecognizer.ERROR_SERVER -> "Server error"
            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech detected"
            else -> "Speech recognition error ($error)"
        }
        Log.w("SpeechManager", "Speech error: $msg ($error)")
        _errorMessage.value = msg
    }

    override fun onResults(results: Bundle?) {
        _isListening.value = false
        _speechRms.value = 0f
        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        val text = matches?.firstOrNull() ?: ""
        if (text.isNotBlank()) {
            _currentTranscript.value = text
            _lastFinalText.value = text
            checkVoiceCommands(text)
            onSpeechResult?.invoke(text)
        }
    }

    override fun onPartialResults(partialResults: Bundle?) {
        val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        val text = matches?.firstOrNull() ?: ""
        if (text.isNotBlank()) {
            _currentTranscript.value = text
        }
    }

    override fun onEvent(eventType: Int, params: Bundle?) {}

    private fun checkVoiceCommands(text: String) {
        val lower = text.lowercase().trim()
        when {
            // Stop speaking commands
            lower.contains("stop speaking") || lower.contains("थांबा") || lower.contains("रुक जाओ") ||
                    lower.contains("शांत रहो") || lower.contains("चुप रहो") || lower == "stop" -> {
                stopSpeaking()
                onCommandDetected?.invoke("STOP_SPEAKING")
            }
            // Navigate to schemes
            lower.contains("open government schemes") || lower.contains("open schemes") ||
                    lower.contains("सरकारी योजना") || lower.contains("शासकीय योजना") || lower.contains("योजना दाखवा") -> {
                onCommandDetected?.invoke("NAV_SCHEMES")
            }
            // Student schemes
            lower.contains("student") || lower.contains("scholarship") ||
                    lower.contains("छात्र योजना") || lower.contains("विद्यार्थी योजना") || lower.contains("शिष्यवृत्ती") -> {
                onCommandDetected?.invoke("NAV_STUDENT_SCHEMES")
            }
            // Farmer schemes
            lower.contains("farmer") || lower.contains("kisan") ||
                    lower.contains("किसान") || lower.contains("शेतकरी") || lower.contains("शेती") -> {
                onCommandDetected?.invoke("NAV_FARMER_SCHEMES")
            }
            // Fill form
            lower.contains("fill form") || lower.contains("open form") ||
                    lower.contains("फॉर्म भरो") || lower.contains("अर्ज भरा") -> {
                onCommandDetected?.invoke("NAV_FORM")
            }
            // Read document
            lower.contains("read document") || lower.contains("scan document") ||
                    lower.contains("दस्तावेज़ पढ़ो") || lower.contains("कागदपत्र वाचा") -> {
                onCommandDetected?.invoke("NAV_DOCUMENT")
            }
            // Switch to typing
            lower.contains("switch to typing") || lower.contains("typing mode") ||
                    lower.contains("टाइपिंग") || lower.contains("टायपिंग") -> {
                onCommandDetected?.invoke("SWITCH_TYPING")
            }
            // Go back
            lower.contains("go back") || lower.contains("मागे जा") || lower.contains("पीछे जाओ") -> {
                onCommandDetected?.invoke("GO_BACK")
            }
        }
    }

    fun destroy() {
        stopSpeaking()
        stopListening()
        speechRecognizer?.destroy()
        speechRecognizer = null
        textToSpeech?.shutdown()
        textToSpeech = null
    }
}
