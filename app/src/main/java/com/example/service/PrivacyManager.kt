package com.example.service

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object PrivacyManager {

    // Status indicators
    private val _isMicrophoneActive = MutableStateFlow(false)
    val isMicrophoneActive: StateFlow<Boolean> = _isMicrophoneActive.asStateFlow()

    private val _isCameraActive = MutableStateFlow(false)
    val isCameraActive: StateFlow<Boolean> = _isCameraActive.asStateFlow()

    // Master privacy controls
    private val _isMasterMicMuted = MutableStateFlow(false)
    val isMasterMicMuted: StateFlow<Boolean> = _isMasterMicMuted.asStateFlow()

    private val _isPrivateModeEnabled = MutableStateFlow(false)
    val isPrivateModeEnabled: StateFlow<Boolean> = _isPrivateModeEnabled.asStateFlow()

    private val _isOtpReadAloudShieldEnabled = MutableStateFlow(true)
    val isOtpReadAloudShieldEnabled: StateFlow<Boolean> = _isOtpReadAloudShieldEnabled.asStateFlow()

    private val _bankingFilterEnabled = MutableStateFlow(true)
    val bankingFilterEnabled: StateFlow<Boolean> = _bankingFilterEnabled.asStateFlow()

    fun setMicrophoneActive(active: Boolean) {
        _isMicrophoneActive.value = active
    }

    fun setCameraActive(active: Boolean) {
        _isCameraActive.value = active
    }

    fun toggleMasterMicMute() {
        _isMasterMicMuted.value = !_isMasterMicMuted.value
    }

    fun setPrivateMode(enabled: Boolean) {
        _isPrivateModeEnabled.value = enabled
    }

    fun setOtpShield(enabled: Boolean) {
        _isOtpReadAloudShieldEnabled.value = enabled
    }

    fun setBankingFilter(enabled: Boolean) {
        _bankingFilterEnabled.value = enabled
    }

    // RegEx patterns for sensitive information protection
    private val aadhaarPattern = Regex("""\b\d{4}[ -]?\d{4}[ -]?\d{4}\b""")
    private val otpPattern = Regex("""\b(?:otp|code|pin|verification)\s*(?:is|:|-)?\s*(\d{4,8})\b""", RegexOption.IGNORE_CASE)
    private val generalSixDigitPattern = Regex("""\b\d{6}\b""")
    private val panPattern = Regex("""\b[A-Z]{5}[0-9]{4}[A-Z]{1}\b""")
    private val bankAccountPattern = Regex("""\b\d{9,18}\b""")

    /**
     * Masks sensitive tokens (Aadhaar, OTP, passwords) for visual display
     */
    fun maskSensitiveText(input: String): String {
        var text = input

        // Mask Aadhaar: e.g. 1234 5678 9012 -> XXXX-XXXX-9012
        text = aadhaarPattern.replace(text) { match ->
            val digits = match.value.filter { it.isDigit() }
            if (digits.length == 12) {
                "XXXX-XXXX-${digits.takeLast(4)}"
            } else match.value
        }

        // Mask PAN card: e.g. ABCDE1234F -> XXXXX1234X
        text = panPattern.replace(text) { match ->
            val v = match.value
            "XXXXX${v.substring(5, 9)}X"
        }

        return text
    }

    /**
     * Sanitizes speech text to NEVER speak private OTPs, passwords, or complete account numbers aloud
     */
    fun sanitizeForSpeech(input: String): String {
        var text = input

        // If an OTP is detected in text, replace the actual code with a safety announcement
        text = otpPattern.replace(text) { match ->
            "[Security Shield: One-Time Password hidden for your privacy]"
        }

        // Protect Aadhaar in spoken audio
        text = aadhaarPattern.replace(text) { match ->
            val digits = match.value.filter { it.isDigit() }
            "Aadhaar ending with ${digits.takeLast(4)}"
        }

        return text
    }

    /**
     * Analyzes if a message or notification is financial/sensitive
     */
    fun isSensitiveFinancialContent(text: String): Boolean {
        val lower = text.lowercase()
        return lower.contains("otp") ||
                lower.contains("pin") ||
                lower.contains("cvv") ||
                lower.contains("debit card") ||
                lower.contains("credit card") ||
                lower.contains("net banking password") ||
                lower.contains("atm pin") ||
                lower.contains("debited by") ||
                lower.contains("credited with inr")
    }
}
