package com.example.service

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

data class DocumentAnalysisResult(
    val rawText: String,
    val documentTitle: String,
    val detectedPurpose: String,
    val importantDates: List<String>,
    val actionItems: List<String>,
    val plainLanguageExplanation: String
)

data class SampleDocument(
    val id: String,
    val title: String,
    val category: String,
    val simulatedOcrText: String
)

object OcrManager {

    private val recognizer by lazy {
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    }

    suspend fun recognizeTextFromBitmap(bitmap: Bitmap): Result<String> {
        return suspendCancellableCoroutine { continuation ->
            try {
                val image = InputImage.fromBitmap(bitmap, 0)
                recognizer.process(image)
                    .addOnSuccessListener { visionText ->
                        continuation.resume(Result.success(visionText.text))
                    }
                    .addOnFailureListener { e ->
                        continuation.resume(Result.failure(e))
                    }
            } catch (e: Exception) {
                continuation.resume(Result.failure(e))
            }
        }
    }

    suspend fun recognizeTextFromUri(context: Context, uri: Uri): Result<String> {
        return suspendCancellableCoroutine { continuation ->
            try {
                val image = InputImage.fromFilePath(context, uri)
                recognizer.process(image)
                    .addOnSuccessListener { visionText ->
                        continuation.resume(Result.success(visionText.text))
                    }
                    .addOnFailureListener { e ->
                        continuation.resume(Result.failure(e))
                    }
            } catch (e: Exception) {
                continuation.resume(Result.failure(e))
            }
        }
    }

    /**
     * Analyzes extracted document text into clear, simple government sections in the target language
     */
    fun analyzeDocumentText(rawText: String, language: AppLanguage): DocumentAnalysisResult {
        val lower = rawText.lowercase()

        val dates = mutableListOf<String>()
        val dateRegex = Regex("""\b(\d{1,2}[./-]\d{1,2}[./-]\d{2,4}|\d{1,2}\s+(?:Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)[a-z]*\s+\d{2,4})\b""", RegexOption.IGNORE_CASE)
        dateRegex.findAll(rawText).forEach { match ->
            dates.add(match.value)
        }

        val actionItems = mutableListOf<String>()
        var docTitle = "Government Document / Notice"
        var purpose = "Public Administration & Welfare Circular"
        var explanation = ""

        when {
            lower.contains("kisan") || lower.contains("pm-kisan") || lower.contains("agriculture") -> {
                docTitle = when (language) {
                    AppLanguage.MARATHI -> "पीएम-किसान ई-केवायसी व भूमी अभिलेख सूचना"
                    AppLanguage.HINDI -> "पीएम-किसान e-KYC एवं भूमि सत्यापन सूचना"
                    AppLanguage.ENGLISH -> "PM-KISAN e-KYC & Land Seeding Notice"
                }
                purpose = when (language) {
                    AppLanguage.MARATHI -> "शेतकरी सन्मान निधीचा पुढील हप्ता मिळवण्यासाठी आवश्यक कार्यवाही."
                    AppLanguage.HINDI -> "किसान सम्मान निधि की अगली किस्त पाने हेतु आवश्यक दिशा-निर्देश।"
                    AppLanguage.ENGLISH -> "Mandatory requirements to receive the upcoming financial installment."
                }
                actionItems.addAll(
                    when (language) {
                        AppLanguage.MARATHI -> listOf(
                            "आधार कार्ड आणि बँक खाते NPCI शी जोडा.",
                            "pmkisan.gov.in किंवा सीएससी केंद्रावर ओटीपी/बायोमेट्रिक ई-केवायसी करा.",
                            "७/१२ उतारा तलाठ्याकडे जमा करून लँड सीडिंग पूर्ण करा."
                        )
                        AppLanguage.HINDI -> listOf(
                            "आधार कार्ड और बैंक खाता एनपीसीआई (NPCI) से मैप कराएं।",
                            "pmkisan.gov.in या नजदीकी सीएससी से ई-केवाईसी पूरी करें।",
                            "लेखपाल/पटवारी से मिलकर भूलेख अंकन (Land Seeding) कराएं।"
                        )
                        AppLanguage.ENGLISH -> listOf(
                            "Link Aadhaar card with bank account via NPCI mapping.",
                            "Complete biometric or OTP e-KYC on pmkisan.gov.in.",
                            "Submit land 7/12 record to the village revenue office for Land Seeding."
                        )
                    }
                )
                explanation = when (language) {
                    AppLanguage.MARATHI -> "हा सरकारी आदेश सांगतो की ज्या शेतकऱ्यांनी अद्याप ई-केवायसी केलेले नाही किंवा ज्यांचे बँक खाते आधारशी जोडलेले नाही, त्यांचे ₹२,००० चे अनुदान थांबवले जाऊ शकते. तातडीने जवळच्या सीएससी केंद्रात जाऊन बोटाचा ठसा देऊन ई-केवायसी पूर्ण करा."
                    AppLanguage.HINDI -> "यह सरकारी सूचना बताती है कि जिन किसानों ने अभी तक ई-केवाईसी नहीं कराई है अथवा बैंक खाता आधार से लिंक नहीं है, उनकी ₹2,000 की किस्त रुक सकती है। तुरंत नजदीकी ग्राहक सेवा केंद्र पर जाकर ई-केवाईसी पूरी कराएं।"
                    AppLanguage.ENGLISH -> "This official circular informs that farmer beneficiaries must complete mandatory Aadhaar e-KYC and ensure their bank accounts are NPCI-seeded to continue receiving the ₹2,000 quarterly installments without interruption."
                }
            }

            lower.contains("scholarship") || lower.contains("nsp") || lower.contains("education") || lower.contains("विद्यार्थी") -> {
                docTitle = when (language) {
                    AppLanguage.MARATHI -> "शासकीय शिष्यवृत्ती अर्ज सूचना २०२४-२५"
                    AppLanguage.HINDI -> "सरकारी छात्रवृत्ति आवेदन सूचना 2024-25"
                    AppLanguage.ENGLISH -> "National Scholarship Application Notice 2024-25"
                }
                purpose = when (language) {
                    AppLanguage.MARATHI -> "महाविद्यालयीन विद्यार्थ्यांसाठी फी परतावा व निर्वाह भत्त्याची अंतिम मुदत."
                    AppLanguage.HINDI -> "कॉलेज एवं तकनीकी छात्रों के लिए छात्रवृत्ति नवीनीकरण एवं नया आवेदन।"
                    AppLanguage.ENGLISH -> "Scholarship renewal and fresh registration guidelines for eligible students."
                }
                actionItems.addAll(
                    when (language) {
                        AppLanguage.MARATHI -> listOf(
                            "मागील वर्षाची गुणपत्रिका व चालू वर्षाची फी पावती तयार ठेवा.",
                            "सक्षम अधिकाऱ्याचा चालू वर्षाचा उत्पन्नाचा दाखला जोडा.",
                            "कॉलेजच्या नोडल अधिकाऱ्याकडून ऑनलाईन अर्जाची पडताळणी करून घ्या."
                        )
                        AppLanguage.HINDI -> listOf(
                            "पिछली कक्षा की मार्कशीट और चालू सत्र की फीस रसीद लगाएं।",
                            "सक्षम राजस्व अधिकारी द्वारा जारी वैध आय प्रमाण पत्र लगाएं।",
                            "संस्थान के नोडल अधिकारी से समय सीमा के भीतर सत्यापन कराएं।"
                        )
                        AppLanguage.ENGLISH -> listOf(
                            "Attach previous year marksheet and current college fee receipt.",
                            "Upload valid income certificate issued by Tehsildar.",
                            "Submit online application to institute nodal officer before deadline."
                        )
                    }
                )
                explanation = when (language) {
                    AppLanguage.MARATHI -> "विद्यार्थ्यांनी राष्ट्रीय शिष्यवृत्ती पोर्टलवर तात्काळ नोंदणी करून आपल्या कॉलेजकडून फॉर्म व्हेरिफाय करून घ्यावा. अंतिम मुदतीनंतर आलेले अर्ज स्वीकारले जाणार नाहीत."
                    AppLanguage.HINDI -> "छात्रों को राष्ट्रीय छात्रवृत्ति पोर्टल पर तुरंत आवेदन भरकर अपने संस्थान से सत्यापित कराना होगा। अंतिम तिथि के बाद आवेदन स्वीकार नहीं होंगे।"
                    AppLanguage.ENGLISH -> "Eligible students are instructed to submit their scholarship applications through scholarships.gov.in and ensure verification by their college before the closing date."
                }
            }

            lower.contains("ration") || lower.contains("ration card") || lower.contains("food") || lower.contains("धान्य") -> {
                docTitle = when (language) {
                    AppLanguage.MARATHI -> "राष्ट्रीय अन्न सुरक्षा - रेशन कार्ड आधार जोडणी सूचना"
                    AppLanguage.HINDI -> "राष्ट्रीय खाद्य सुरक्षा - राशन कार्ड आधार सीडिंग"
                    AppLanguage.ENGLISH -> "NFSA Ration Card Aadhaar Seeding Notice"
                }
                purpose = when (language) {
                    AppLanguage.MARATHI -> "मोफत धान्य चालू ठेवण्यासाठी रेशन कार्डातील सर्व सदस्यांची ई-केवायसी."
                    AppLanguage.HINDI -> "राशन की निरंतरता हेतु परिवार के सभी सदस्यों का बायोमेट्रिक सत्यापन।"
                    AppLanguage.ENGLISH -> "Mandatory family member Aadhaar verification at Fair Price Shops."
                }
                actionItems.addAll(
                    when (language) {
                        AppLanguage.MARATHI -> listOf(
                            "रेशन दुकानावरील ई-पॉस (e-PoS) मशीनवर सर्व सदस्यांचे अंगठ्याचे ठसे द्या.",
                            "आधार कार्डाची झेरॉक्स प्रत रेशन दुकानदाराकडे जमा करा.",
                            "मोबाईल नंबर रेशन कार्डशी जोडून घ्या."
                        )
                        AppLanguage.HINDI -> listOf(
                            "राशन डीलर की ई-पॉस मशीन पर परिवार के सभी सदस्यों का फिंगरप्रिंट लगाएं।",
                            "आधार कार्ड की छायाप्रति राशन डीलर को सौंपें।",
                            "मोबाइल नंबर को राशन कार्ड से जोड़ें।"
                        )
                        AppLanguage.ENGLISH -> listOf(
                            "Visit nearest Fair Price Shop with Aadhaar cards.",
                            "Authenticate biometric fingerprints on the e-PoS device.",
                            "Link mobile number for grain distribution SMS alerts."
                        )
                    }
                )
                explanation = when (language) {
                    AppLanguage.MARATHI -> "सर्व रेशनकार्डधारकांनी आपल्या घरातील प्रत्येक सदस्याची रेशन दुकानात जाऊन बायोमेट्रिक पडताळणी करावी, जेणेकरून तुमचे मोफत धान्य कोणत्याही अडथळ्याविना चालू राहील."
                    AppLanguage.HINDI -> "सभी राशन कार्ड धारकों को अपने परिवार के प्रत्येक सदस्य का फिंगरप्रिंट राशन की दुकान पर जाकर लगाना जरूरी है ताकि राशन वितरण निर्बाध रहे।"
                    AppLanguage.ENGLISH -> "All beneficiary family members must undergo one-time biometric Aadhaar authentication at their local ration shop to ensure continuous food grain benefits."
                }
            }

            else -> {
                docTitle = when (language) {
                    AppLanguage.MARATHI -> "अधिकृत शासकीय परिपत्रक / दस्तऐवज"
                    AppLanguage.HINDI -> "आधिकारिक सरकारी परिपत्र / दस्तावेज"
                    AppLanguage.ENGLISH -> "Official Government Circular / Notice"
                }
                purpose = when (language) {
                    AppLanguage.MARATHI -> "नागरिकांसाठी महत्त्वाची शासकीय मार्गदर्शक तत्त्वे व नियम."
                    AppLanguage.HINDI -> "नागरिकों हेतु महत्वपूर्ण सरकारी दिशा-निर्देश एवं नियम।"
                    AppLanguage.ENGLISH -> "Official public guidance and procedural instructions."
                }
                actionItems.addAll(
                    when (language) {
                        AppLanguage.MARATHI -> listOf(
                            "कागदपत्रावरील तारखा व मुदत तपासून घ्या.",
                            "आवश्यक असल्यास जवळच्या तहसील किंवा ग्राहक सेवा केंद्राशी संपर्क साधा.",
                            "मूळ कागदपत्रे आणि आधार कार्ड सोबत ठेवा."
                        )
                        AppLanguage.HINDI -> listOf(
                            "दस्तावेज में दी गई अंतिम तिथि की जांच करें।",
                            "आवश्यकता पड़ने पर नजदीकी तहसील या ग्राहक सेवा केंद्र से संपर्क करें।",
                            "मूल दस्तावेज और आधार कार्ड सुरक्षित रखें।"
                        )
                        AppLanguage.ENGLISH -> listOf(
                            "Check given deadlines and target dates.",
                            "Consult local Tehsildar office or Common Service Centre if required.",
                            "Keep original proof of identity and address ready."
                        )
                    }
                )
                explanation = when (language) {
                    AppLanguage.MARATHI -> "हे सरकारी परिपत्रक नागरिकांच्या सोयीसाठी प्रसिद्ध करण्यात आले आहे. सर्व अटी व नियम वाचून विहित मुदतीत आवश्यक कागदपत्रे सादर करा."
                    AppLanguage.HINDI -> "यह सरकारी आदेश जनहित में जारी किया गया है। सभी शर्तों की पूर्ति करते हुए समय पर आवश्यक दस्तावेज जमा करें।"
                    AppLanguage.ENGLISH -> "This official document outlines key government instructions. Review the eligibility requirements and submit all required certifications before the stated deadline."
                }
            }
        }

        return DocumentAnalysisResult(
            rawText = rawText,
            documentTitle = docTitle,
            detectedPurpose = purpose,
            importantDates = if (dates.isNotEmpty()) dates.distinct() else listOf("Valid for 2024-2025"),
            actionItems = actionItems,
            plainLanguageExplanation = explanation
        )
    }

    val sampleDocuments: List<SampleDocument> = listOf(
        SampleDocument(
            id = "sample_kisan_notice",
            title = "PM-KISAN 19th Installment e-KYC Advisory Notice",
            category = "Farmer Schemes",
            simulatedOcrText = """
                GOVERNMENT OF INDIA
                MINISTRY OF AGRICULTURE & FARMERS WELFARE
                DEPARTMENT OF AGRICULTURE & FARMERS WELFARE
                KRISHI BHAWAN, NEW DELHI - 110001
                
                PUBLIC ADVISORY NOTICE - PM-KISAN SCHEME
                Ref No: PMK/2024/CIRCULAR/8842
                Date: 15 October 2024
                
                Subject: Mandatory e-KYC, Aadhaar-Bank Account Seeding & Land Seeding for Beneficiaries.
                
                It is hereby informed to all landholding farmer families registered under the Pradhan Mantri Kisan Samman Nidhi (PM-KISAN) that the following three actions are mandatory for crediting the 19th installment of ₹2,000/- directly via DBT:
                
                1. Mandatory e-KYC: Beneficiaries must complete Aadhaar-based OTP e-KYC on the PM-KISAN portal (pmkisan.gov.in) or biometric e-KYC through nearest Common Service Centre (CSC) by 30th November 2024.
                2. Bank Account Seeding: Ensure bank account is active and linked with Aadhaar NPCI mapper.
                3. Land Record Verification: Ensure 7/12 Land Record (Khatauni) is verified by Patwari/Revenue Inspector.
                
                Failure to comply before the cutoff date may result in withholding of financial assistance.
                For assistance, contact Kisan Call Centre Toll Free: 155261 / 1800115526.
            """.trimIndent()
        ),
        SampleDocument(
            id = "sample_scholarship_notice",
            title = "State Post-Matric Scholarship Scheme Circular",
            category = "Student Schemes",
            simulatedOcrText = """
                DIRECTORATE OF HIGHER EDUCATION & SOCIAL WELFARE
                ACADEMIC SESSION: 2024 - 2025
                CIRCULAR NO: DHE/SCHOL/2024/712
                Dated: 22 September 2024
                
                NOTIFICATION: ONLINE APPLICATION FOR POST-MATRIC SCHOLARSHIP
                
                Applications are invited from eligible students belonging to SC / ST / VJNT / OBC / SBC / SEBC / EWS categories admitted to recognized Colleges, Polytechnics, Engineering, and Medical institutions.
                
                Eligibility Criteria:
                - Minimum 50% aggregate marks in preceding annual examination.
                - Annual family income must not exceed INR 2,50,000/- (Rupees Two Lakh Fifty Thousand only).
                - Valid Caste Validity and Tehsildar Income Certificate required.
                
                Schedule:
                - Application Portal Opening: 01 October 2024
                - Last Date for Online Submission: 31 December 2024
                - Institute Scrutiny Deadline: 15 January 2025
                
                Disbursement of tuition fees and maintenance allowance will be made directly to student's Aadhaar-linked bank account through PFMS DBT.
            """.trimIndent()
        ),
        SampleDocument(
            id = "sample_ration_notice",
            title = "National Food Security Ration Card Biometric Verification",
            category = "Welfare & Ration",
            simulatedOcrText = """
                DEPARTMENT OF FOOD, CIVIL SUPPLIES & CONSUMER AFFAIRS
                DISTRICT SUPPLY OFFICE
                ORDER NO: DSO/NFSA/E-KYC/109
                Dated: 05 November 2024
                
                SUBJECT: SPECIAL DRIVE FOR RATION CARD E-KYC (BIOMETRIC SEEDING)
                
                Under the National Food Security Act (NFSA) and Pradhan Mantri Garib Kalyan Anna Yojana (PMGKAY), free food grains are being distributed to eligible Antyodaya and Priority Household cardholders.
                
                All family members named in the Ration Card must visit their respective Fair Price Shop (FPS) and authenticate via e-PoS biometric scanner before 15 December 2024.
                
                Required Documents:
                - Original Ration Card
                - Aadhaar Card of every family member
                
                De-duplication will be carried out and unseeded units may be marked inactive.
            """.trimIndent()
        )
    )
}
