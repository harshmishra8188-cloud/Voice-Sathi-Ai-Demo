package com.example.service

import java.util.Locale

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val localeTag: String
) {
    ENGLISH("en", "English", "English", "en-IN"),
    HINDI("hi", "हिंदी", "Hindi", "hi-IN"),
    MARATHI("mr", "मराठी", "Marathi", "mr-IN");

    fun toJavaLocale(): Locale {
        return when (this) {
            ENGLISH -> Locale.ENGLISH
            HINDI -> Locale("hi", "IN")
            MARATHI -> Locale("mr", "IN")
        }
    }
}

object LanguageStrings {
    fun get(lang: AppLanguage, key: String): String {
        return when (lang) {
            AppLanguage.ENGLISH -> englishMap[key] ?: key
            AppLanguage.HINDI -> hindiMap[key] ?: englishMap[key] ?: key
            AppLanguage.MARATHI -> marathiMap[key] ?: hindiMap[key] ?: englishMap[key] ?: key
        }
    }

    private val englishMap = mapOf(
        "app_title" to "Voice Sathi AI",
        "tagline" to "Your Voice-First Government & Public Companion",
        "mode_voice" to "Voice Mode",
        "mode_typing" to "Typing Mode",
        "voice_status_listening" to "Listening... Speak naturally",
        "voice_status_idle" to "Tap mic to speak",
        "voice_status_speaking" to "Speaking answer...",
        "voice_status_stopped" to "Audio stopped",
        "switch_to_typing" to "Switch to Typing",
        "switch_to_voice" to "Switch to Voice",
        
        // Navigation & Home
        "nav_home" to "Home",
        "nav_schemes" to "Schemes",
        "nav_form" to "Fill Form",
        "nav_document" to "Read Document",
        "nav_voice_typing" to "Voice Typing",
        "nav_privacy" to "Privacy Guardian",
        
        // Quick Action Cards
        "card_voice_title" to "Voice Assistant",
        "card_voice_desc" to "Speak in Marathi, Hindi, or English to ask questions and find schemes",
        "card_typing_title" to "Typing Assistant",
        "card_typing_desc" to "Chat, type questions, get simplified government answers",
        "card_schemes_title" to "Government Schemes",
        "card_schemes_desc" to "Farmer, student, senior, and welfare benefits verified for 2024-25",
        "card_form_title" to "Guided Form Assistant",
        "card_form_desc" to "Step-by-step help filling government applications by voice",
        "card_doc_title" to "Document Reader & OCR",
        "card_doc_desc" to "Scan government letters, extract text & hear simple explanations",
        "card_voice_typing_title" to "Voice Typing Notepad",
        "card_voice_typing_desc" to "Dictate letters and messages with punctuation & word undo",
        "card_privacy_title" to "Privacy Guardian",
        "card_privacy_desc" to "Microphone & camera controls, OTP shield, zero data leakage",

        // Actions
        "speak" to "Speak",
        "listen" to "Listen",
        "stop" to "Stop",
        "clear" to "Clear",
        "send" to "Send",
        "copy" to "Copy",
        "share" to "Share",
        "copied_toast" to "Text copied to clipboard",
        "search_hint" to "Search schemes (e.g. Kisan, Scholarship, Pension)...",
        "all_categories" to "All Categories",
        "verified_badge" to "Verified Official Source",
        "view_details" to "View Details",
        "apply_online" to "Apply on Official Portal",
        "read_aloud" to "Read Aloud",
        "fill_with_assistant" to "Fill with Assistant",
        "privacy_notice" to "Private & On-Device: We never collect passwords, ATM PINs, or bank secrets."
    )

    private val hindiMap = mapOf(
        "app_title" to "वॉइस साथी AI",
        "tagline" to "आपका अपना सरकारी और जन-कल्याण साथी",
        "mode_voice" to "आवाज मोड (बोलकर)",
        "mode_typing" to "टाइपिंग मोड (लिखकर)",
        "voice_status_listening" to "सुन रहा हूँ... बोलिए",
        "voice_status_idle" to "बोलने के लिए माइक दबाएं",
        "voice_status_speaking" to "उत्तर सुना रहा हूँ...",
        "voice_status_stopped" to "आवाज रोक दी गई",
        "switch_to_typing" to "लिखकर बात करें",
        "switch_to_voice" to "बोलकर बात करें",
        
        // Navigation & Home
        "nav_home" to "होम",
        "nav_schemes" to "सरकारी योजनाएं",
        "nav_form" to "फॉर्म भरें",
        "nav_document" to "दस्तावेज पढ़ें",
        "nav_voice_typing" to "बोलकर टाइप करें",
        "nav_privacy" to "प्राइवेसी सुरक्षा",
        
        // Quick Action Cards
        "card_voice_title" to "आवाज सहायक",
        "card_voice_desc" to "हिंदी, मराठी या अंग्रेजी में बोलकर सवाल पूछें और योजनाएं खोजें",
        "card_typing_title" to "टाइपिंग सहायक",
        "card_typing_desc" to "चैट करें, प्रश्न लिखें और सरल भाषा में सरकारी जानकारी पाएं",
        "card_schemes_title" to "सरकारी योजनाएं",
        "card_schemes_desc" to "किसान, छात्र, बुजुर्ग और महिलाओं के लिए सत्यापित योजनाएं",
        "card_form_title" to "फॉर्म भरने में सहायता",
        "card_form_desc" to "बोलकर या लिखकर कदम-दर-कदम सरकारी फॉर्म भरें",
        "card_doc_title" to "दस्तावेज़ स्कैनर और वाचक",
        "card_doc_desc" to "सरकारी पत्र स्कैन करें और सरल हिंदी में सुनें",
        "card_voice_typing_title" to "वॉइस टाइपिंग पैड",
        "card_voice_typing_desc" to "बोलकर पत्र या संदेश टाइप करें, विराम चिन्ह लगाएं",
        "card_privacy_title" to "प्राइवेसी सुरक्षा गार्ड",
        "card_privacy_desc" to "माइक/कैमरा नियंत्रण, OTP सुरक्षा, संवेदनशील डेटा सुरक्षित",

        // Actions
        "speak" to "बोलें",
        "listen" to "सुनें",
        "stop" to "रोकें",
        "clear" to "साफ करें",
        "send" to "भेजें",
        "copy" to "कॉपी करें",
        "share" to "शेयर करें",
        "copied_toast" to "टेक्स्ट कॉपी हो गया",
        "search_hint" to "योजना खोजें (जैसे: किसान, छात्रवृत्ति, पेंशन)...",
        "all_categories" to "सभी श्रेणियां",
        "verified_badge" to "सरकारी सत्यापित",
        "view_details" to "पूरी जानकारी देखें",
        "apply_online" to "आधिकारिक वेबसाइट पर जाएं",
        "read_aloud" to "बोलकर सुनाएं",
        "fill_with_assistant" to "सहायक के साथ फॉर्म भरें",
        "privacy_notice" to "सुरक्षित: हम कभी पासवर्ड, एटीएम पिन या बैंक ओटीपी नहीं मांगते।"
    )

    private val marathiMap = mapOf(
        "app_title" to "व्हॉइस साथी AI",
        "tagline" to "तुमचा हक्काचा सरकारी आणि जनकल्याण सोबती",
        "mode_voice" to "आवाज मोड (बोलून)",
        "mode_typing" to "टायपिंग मोड (लिहून)",
        "voice_status_listening" to "ऐकत आहे... बोला",
        "voice_status_idle" to "बोलण्यासाठी माईक दाबा",
        "voice_status_speaking" to "उत्तर वाचून दाखवत आहे...",
        "voice_status_stopped" to "आवाज थांबवला",
        "switch_to_typing" to "टायपिंग सुरू करा",
        "switch_to_voice" to "बोलून संवाद साधा",
        
        // Navigation & Home
        "nav_home" to "मुख्य पान",
        "nav_schemes" to "शासकीय योजना",
        "nav_form" to "अर्ज भरा",
        "nav_document" to "कागदपत्र वाचा",
        "nav_voice_typing" to "बोलून टाईप करा",
        "nav_privacy" to "गोपनीयता रक्षक",
        
        // Quick Action Cards
        "card_voice_title" to "आवाज सहायक",
        "card_voice_desc" to "मराठी, हिंदी किंवा इंग्रजीत बोलून प्रश्न विचारा आणि योजना शोधा",
        "card_typing_title" to "टायपिंग सहायक",
        "card_typing_desc" to "चॅट करा, माहिती विचारा आणि सोप्या भाषेत सरकारी उत्तरे मिळवा",
        "card_schemes_title" to "शासकीय योजनांची यादी",
        "card_schemes_desc" to "शेतकरी, विद्यार्थी, ज्येष्ठ नागरिक आणि महिलांसाठी अधिकृत योजना",
        "card_form_title" to "अर्ज भरण्यास मदत",
        "card_form_desc" to "बोलून किंवा लिहून पायरी-पायरीने सरकारी अर्ज भरा",
        "card_doc_title" to "कागदपत्र वाचक व स्कॅनर",
        "card_doc_desc" to "सरकारी पत्र स्कॅन करा आणि सोप्या भाषेत अर्थ समजून घ्या",
        "card_voice_typing_title" to "व्हॉइस टायपिंग नोटपॅड",
        "card_voice_typing_desc" to "बोलून संदेश आणि अर्ज टाईप करा, विरामचिन्हे लावा",
        "card_privacy_title" to "गोपनीयता रक्षक (प्रायव्हसी)",
        "card_privacy_desc" to "माईक/कॅमेरा नियंत्रण, ओटीपी सुरक्षा, कोणतीही माहिती लिक नाही",

        // Actions
        "speak" to "बोला",
        "listen" to "ऐका",
        "stop" to "थांबवा",
        "clear" to "पुसा",
        "send" to "पाठवा",
        "copy" to "कॉपी करा",
        "share" to "शेअर करा",
        "copied_toast" to "मजकूर कॉपी झाला",
        "search_hint" to "योजना शोधा (उदा: शेतकरी, शिष्यवृत्ती, पेन्शन)...",
        "all_categories" to "सर्व वर्गवारी",
        "verified_badge" to "अधिकृत पडताळणीकृत",
        "view_details" to "तपशील पहा",
        "apply_online" to "अधिकृत पोर्टलवर जा",
        "read_aloud" to "मोठ्याने वाचून दाखवा",
        "fill_with_assistant" to "सहायकासह अर्ज भरा",
        "privacy_notice" to "सुरक्षित: आम्ही कधीही पासवर्ड, पिन किंवा बँक तपशील विचारत नाही."
    )
}
