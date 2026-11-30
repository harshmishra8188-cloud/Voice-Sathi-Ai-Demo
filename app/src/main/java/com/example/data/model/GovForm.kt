package com.example.data.model

data class FormFieldDefinition(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val titleMr: String,
    val explanationEn: String,
    val explanationHi: String,
    val explanationMr: String,
    val inputType: FormInputType = FormInputType.TEXT,
    val options: List<String> = emptyList(),
    val isRequired: Boolean = true,
    val termClarificationTitleEn: String? = null,
    val termClarificationTitleHi: String? = null,
    val termClarificationTitleMr: String? = null,
    val termClarificationBodyEn: String? = null,
    val termClarificationBodyHi: String? = null,
    val termClarificationBodyMr: String? = null
)

enum class FormInputType {
    TEXT, NUMBER, PHONE, DATE, DROPDOWN, YES_NO
}

data class GovFormDefinition(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val nameMr: String,
    val purposeEn: String,
    val purposeHi: String,
    val purposeMr: String,
    val targetDepartmentEn: String,
    val targetDepartmentHi: String,
    val targetDepartmentMr: String,
    val officialPortalUrl: String,
    val fields: List<FormFieldDefinition>,
    val requiredDocuments: List<String>
)
