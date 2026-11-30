package com.example.data.model

enum class SchemeCategory(val englishLabel: String, val hindiLabel: String, val marathiLabel: String) {
    FARMER("Farmer Schemes", "किसान योजनाएं", "शेतकरी योजना"),
    STUDENT("Student Schemes", "छात्र योजनाएं", "विद्यार्थी योजना"),
    SENIOR_CITIZEN("Senior Citizen Schemes", "वरिष्ठ नागरिक योजनाएं", "ज्येष्ठ नागरिक योजना"),
    WOMEN_GIRLS("Women and Girls Schemes", "महिला एवं बालिका योजनाएं", "महिला आणि मुलींच्या योजना"),
    DISABILITY("Disability Assistance", "दिव्यांगजन सहायता", "दिव्यांग सहाय्यता"),
    EMPLOYMENT("Employment & Skills", "रोजगार एवं कौशल्य", "रोजगार आणि कौशल्य विकास"),
    HEALTH("Health and Welfare", "स्वास्थ्य एवं कल्याण", "आरोग्य आणि जनकल्याण"),
    HOUSING("Housing Assistance", "आवास योजनाएं", "घरकुल आणि आवास योजना"),
    GENERAL("General Schemes", "सामान्य सरकारी योजनाएं", "सर्वसाधारण योजना")
}

data class Scheme(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val nameMr: String,
    val category: SchemeCategory,
    val summaryEn: String,
    val summaryHi: String,
    val summaryMr: String,
    val beneficiariesEn: String,
    val beneficiariesHi: String,
    val beneficiariesMr: String,
    val eligibilityEn: List<String>,
    val eligibilityHi: List<String>,
    val eligibilityMr: List<String>,
    val requiredDocumentsEn: List<String>,
    val requiredDocumentsHi: List<String>,
    val requiredDocumentsMr: List<String>,
    val procedureEn: String,
    val procedureHi: String,
    val procedureMr: String,
    val benefitsEn: String,
    val benefitsHi: String,
    val benefitsMr: String,
    val officialWebsite: String,
    val officialSource: String,
    val lastVerifiedDate: String = "November 2024 (Valid for 2024-25)",
    val isVerified: Boolean = true
)
