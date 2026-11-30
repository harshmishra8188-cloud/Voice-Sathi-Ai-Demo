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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GovFormDefinition
import com.example.data.repository.FormRepository
import com.example.service.AppLanguage
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.MicActiveRed
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.ShieldGreen
import com.example.ui.theme.WarningAmber

@Composable
fun FormAssistantScreen(
    currentLanguage: AppLanguage,
    activeForm: GovFormDefinition?,
    currentFieldIndex: Int,
    formAnswers: Map<String, String>,
    isReviewing: Boolean,
    isListening: Boolean,
    onSelectForm: (String) -> Unit,
    onAnswerChanged: (String) -> Unit,
    onNextField: () -> Unit,
    onPreviousField: () -> Unit,
    onJumpToField: (Int) -> Unit,
    onToggleVoiceInput: () -> Unit,
    onExplainQuestion: () -> Unit,
    onCopySummary: (String) -> Unit,
    onShareSummary: (String) -> Unit,
    onOpenOfficialPortal: (String) -> Unit
) {
    var showTermClarificationDialog by remember { mutableStateOf(false) }
    var currentAnswerInput by remember { mutableStateOf("") }

    val currentField = activeForm?.fields?.getOrNull(currentFieldIndex)

    // Update local text field when answer changes
    val savedAnswer = currentField?.let { formAnswers[it.id] } ?: ""
    if (currentAnswerInput.isEmpty() && savedAnswer.isNotEmpty()) {
        currentAnswerInput = savedAnswer
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("form_assistant_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Form Selector Tabs (4 Key Public Forms)
        item {
            Text(
                text = "1. Select Government Form / अर्ज निवडा:",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(FormRepository.sampleForms) { form ->
                    val isSelected = activeForm?.id == form.id
                    val name = when (currentLanguage) {
                        AppLanguage.MARATHI -> form.nameMr
                        AppLanguage.HINDI -> form.nameHi
                        AppLanguage.ENGLISH -> form.nameEn
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) NavyPrimary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .clickable { onSelectForm(form.id) }
                            .testTag("form_tab_${form.id}")
                    ) {
                        Text(
                            text = name,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            ),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        if (activeForm == null) return@LazyColumn

        // 2. Form Progress Indicator
        item {
            val totalFields = activeForm.fields.size
            val progress = (currentFieldIndex + 1).toFloat() / totalFields.toFloat()

            ElevatedCard(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isReviewing) "Final Review & Summary" else "Question ${currentFieldIndex + 1} of $totalFields",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary
                            )
                        )
                        Text(
                            text = "${(progress * 100).toInt()}% Complete",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { if (isReviewing) 1f else progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = SaffronSecondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }
        }

        // 3. Question Card or Review Screen
        if (!isReviewing && currentField != null) {
            val fieldTitle = when (currentLanguage) {
                AppLanguage.MARATHI -> currentField.titleMr
                AppLanguage.HINDI -> currentField.titleHi
                AppLanguage.ENGLISH -> currentField.titleEn
            }

            val fieldExplanation = when (currentLanguage) {
                AppLanguage.MARATHI -> currentField.explanationMr
                AppLanguage.HINDI -> currentField.explanationHi
                AppLanguage.ENGLISH -> currentField.explanationEn
            }

            item {
                ElevatedCard(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = SaffronSecondary.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = "Step ${currentFieldIndex + 1}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = SaffronSecondary,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            // Read Question Aloud Button (Requirement 5.3)
                            IconButton(
                                onClick = onExplainQuestion,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(NavyPrimary.copy(alpha = 0.1f))
                                    .testTag("form_read_question_aloud_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Read Aloud",
                                    tint = NavyPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Question Title
                        Text(
                            text = fieldTitle,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Simple Language Explanation (Requirement 5.2)
                        Text(
                            text = fieldExplanation,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 14.sp,
                                lineHeight = 20.sp
                            )
                        )

                        // Confusing Term Helper Button (Requirement 5.7)
                        if (currentField.termClarificationTitleEn != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            val termTitle = when (currentLanguage) {
                                AppLanguage.MARATHI -> currentField.termClarificationTitleMr ?: currentField.termClarificationTitleEn
                                AppLanguage.HINDI -> currentField.termClarificationTitleHi ?: currentField.termClarificationTitleEn
                                AppLanguage.ENGLISH -> currentField.termClarificationTitleEn
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = EmeraldTertiary.copy(alpha = 0.12f),
                                modifier = Modifier
                                    .clickable { showTermClarificationDialog = true }
                                    .testTag("form_term_help_btn")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.HelpOutline,
                                        contentDescription = null,
                                        tint = EmeraldTertiary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Help: $termTitle",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = EmeraldTertiary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Answer Input Field (Typing + Voice Supported) (Requirement 5.4)
                        OutlinedTextField(
                            value = currentAnswerInput,
                            onValueChange = {
                                currentAnswerInput = it
                                onAnswerChanged(it)
                            },
                            placeholder = { Text("Speak or type answer here...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("form_field_input")
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Voice Answer Button (Speak Answer) (Requirement 5.4, 5.5)
                        Button(
                            onClick = onToggleVoiceInput,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isListening) MicActiveRed else SaffronSecondary,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("form_voice_answer_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isListening) "Listening... Speak now" else "Speak Answer by Voice / बोलून उत्तर द्या",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Navigation Buttons: Previous & Next
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            OutlinedButton(
                                onClick = onPreviousField,
                                enabled = currentFieldIndex > 0,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.testTag("form_prev_btn")
                            ) {
                                Text("Previous")
                            }

                            Button(
                                onClick = {
                                    if (currentAnswerInput.isNotBlank()) {
                                        onAnswerChanged(currentAnswerInput)
                                    }
                                    onNextField()
                                    currentAnswerInput = ""
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                                modifier = Modifier.testTag("form_next_btn")
                            ) {
                                Text(if (currentFieldIndex == activeForm.fields.size - 1) "Review" else "Next")
                            }
                        }
                    }
                }
            }
        } else {
            // 4. Final Review & Summary Screen (Requirement 5.10)
            item {
                ReviewSummarySection(
                    activeForm = activeForm,
                    currentLanguage = currentLanguage,
                    answers = formAnswers,
                    onEditField = onJumpToField,
                    onCopySummary = onCopySummary,
                    onShareSummary = onShareSummary,
                    onOpenOfficialPortal = { onOpenOfficialPortal(activeForm.officialPortalUrl) }
                )
            }
        }

        // Required Documents Guidance (Requirement 5.9)
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Required Documents Checklist / आवश्यक कागदपत्रे:",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    activeForm.requiredDocuments.forEach { doc ->
                        Row(
                            modifier = Modifier.padding(vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = ShieldGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = doc, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Confusing Term Clarification Dialog
    if (showTermClarificationDialog && currentField != null) {
        val title = when (currentLanguage) {
            AppLanguage.MARATHI -> currentField.termClarificationTitleMr ?: currentField.termClarificationTitleEn ?: ""
            AppLanguage.HINDI -> currentField.termClarificationTitleHi ?: currentField.termClarificationTitleEn ?: ""
            AppLanguage.ENGLISH -> currentField.termClarificationTitleEn ?: ""
        }
        val body = when (currentLanguage) {
            AppLanguage.MARATHI -> currentField.termClarificationBodyMr ?: currentField.termClarificationBodyEn ?: ""
            AppLanguage.HINDI -> currentField.termClarificationBodyHi ?: currentField.termClarificationBodyEn ?: ""
            AppLanguage.ENGLISH -> currentField.termClarificationBodyEn ?: ""
        }

        AlertDialog(
            onDismissRequest = { showTermClarificationDialog = false },
            title = { Text(text = title, fontWeight = FontWeight.Bold) },
            text = { Text(text = body, fontSize = 14.sp, lineHeight = 20.sp) },
            confirmButton = {
                TextButton(onClick = { showTermClarificationDialog = false }) {
                    Text("Got it / समजले")
                }
            }
        )
    }
}

@Composable
fun ReviewSummarySection(
    activeForm: GovFormDefinition,
    currentLanguage: AppLanguage,
    answers: Map<String, String>,
    onEditField: (Int) -> Unit,
    onCopySummary: (String) -> Unit,
    onShareSummary: (String) -> Unit,
    onOpenOfficialPortal: () -> Unit
) {
    val missingFields = activeForm.fields.filter { field ->
        field.isRequired && answers[field.id].isNullOrBlank()
    }

    val summaryText = buildString {
        appendLine("=== Voice Sathi AI - Application Draft Summary ===")
        appendLine("Form: ${activeForm.nameEn}")
        appendLine("Department: ${activeForm.targetDepartmentEn}")
        appendLine("Date: ${java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault()).format(java.util.Date())}")
        appendLine("-------------------------------------------------")
        activeForm.fields.forEach { field ->
            val value = answers[field.id] ?: "[Not Provided]"
            appendLine("${field.titleEn}: $value")
        }
        appendLine("-------------------------------------------------")
        appendLine("Official Portal: ${activeForm.officialPortalUrl}")
        appendLine("Note: Verified Application Draft. Take to nearest CSC or submit on official portal.")
    }

    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Application Review / अर्जाचा सारांश",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Review all answers before visiting the official portal or CSC center.",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
            )

            // Missing information warning (Requirement 5.8)
            if (missingFields.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = WarningAmber.copy(alpha = 0.15f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = WarningAmber,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${missingFields.size} required fields are missing. Tap below to fill.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF7E4A00),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Fields Review List
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                activeForm.fields.forEachIndexed { index, field ->
                    val answer = answers[field.id]
                    val isMissing = answer.isNullOrBlank()

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isMissing) WarningAmber.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onEditField(index) }
                            .testTag("summary_row_${field.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = field.titleEn,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isMissing) "[Missing - Tap to add]" else answer!!,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isMissing) WarningAmber else MaterialTheme.colorScheme.onSurface
                                    )
                                )
                            }
                            Text(
                                text = "Edit ✎",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = NavyPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { onCopySummary(summaryText) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("summary_copy_btn")
                ) {
                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy Draft")
                }

                OutlinedButton(
                    onClick = { onShareSummary(summaryText) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("summary_share_btn")
                ) {
                    Icon(imageVector = Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Share")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onOpenOfficialPortal,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("summary_official_portal_btn")
            ) {
                Icon(imageVector = Icons.Default.OpenInNew, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Open Official Government Portal")
            }
        }
    }
}
