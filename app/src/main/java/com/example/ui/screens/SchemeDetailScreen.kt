package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Scheme
import com.example.service.AppLanguage
import com.example.service.LanguageStrings
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.ShieldGreen

@Composable
fun SchemeDetailScreen(
    scheme: Scheme,
    currentLanguage: AppLanguage,
    onReadAloud: () -> Unit,
    onApplyOnline: () -> Unit,
    onFillWithAssistant: () -> Unit
) {
    val title = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.nameMr
        AppLanguage.HINDI -> scheme.nameHi
        AppLanguage.ENGLISH -> scheme.nameEn
    }

    val summary = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.summaryMr
        AppLanguage.HINDI -> scheme.summaryHi
        AppLanguage.ENGLISH -> scheme.summaryEn
    }

    val beneficiaries = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.beneficiariesMr
        AppLanguage.HINDI -> scheme.beneficiariesHi
        AppLanguage.ENGLISH -> scheme.beneficiariesEn
    }

    val eligibility = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.eligibilityMr
        AppLanguage.HINDI -> scheme.eligibilityHi
        AppLanguage.ENGLISH -> scheme.eligibilityEn
    }

    val documents = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.requiredDocumentsMr
        AppLanguage.HINDI -> scheme.requiredDocumentsHi
        AppLanguage.ENGLISH -> scheme.requiredDocumentsEn
    }

    val procedure = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.procedureMr
        AppLanguage.HINDI -> scheme.procedureHi
        AppLanguage.ENGLISH -> scheme.procedureEn
    }

    val benefits = when (currentLanguage) {
        AppLanguage.MARATHI -> scheme.benefitsMr
        AppLanguage.HINDI -> scheme.benefitsHi
        AppLanguage.ENGLISH -> scheme.benefitsEn
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("scheme_detail_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Section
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
                    // Category & Verification badge
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = NavyPrimary.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = scheme.category.englishLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = NavyPrimary,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.VerifiedUser,
                                contentDescription = "Verified",
                                tint = ShieldGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = scheme.lastVerifiedDate,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = ShieldGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            lineHeight = 26.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Source: ${scheme.officialSource}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Listen to Scheme button
                    Button(
                        onClick = onReadAloud,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SaffronSecondary,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("scheme_detail_read_aloud_btn")
                    ) {
                        Icon(imageVector = Icons.Default.VolumeUp, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = LanguageStrings.get(currentLanguage, "read_aloud"),
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }

        // Key Benefits Section
        item {
            DetailSectionCard(
                title = "Financial & Social Benefits / लाभ",
                icon = Icons.Default.CheckCircle,
                iconColor = EmeraldTertiary
            ) {
                Text(
                    text = benefits,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        }

        // Intended Beneficiaries Section
        item {
            DetailSectionCard(
                title = "Intended Beneficiaries / लाभार्थी",
                icon = Icons.Default.People,
                iconColor = NavyPrimary
            ) {
                Text(
                    text = beneficiaries,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp)
                )
            }
        }

        // Eligibility Criteria Checklist
        item {
            DetailSectionCard(
                title = "Eligibility Criteria / पात्रता निकष",
                icon = Icons.Default.Info,
                iconColor = NavyPrimary
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    eligibility.forEach { item ->
                        Row(verticalAlignment = Alignment.Top) {
                            Text(
                                text = "✓ ",
                                color = ShieldGreen,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = item,
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Required Documents Checklist
        item {
            DetailSectionCard(
                title = "Required Documents / आवश्यक कागदपत्रे",
                icon = Icons.Default.Description,
                iconColor = SaffronSecondary
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    documents.forEach { doc ->
                        Row(verticalAlignment = Alignment.Top) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 6.dp)
                                    .size(6.dp)
                                    .background(SaffronSecondary, shape = RoundedCornerShape(3.dp))
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = doc,
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Application Procedure
        item {
            DetailSectionCard(
                title = "How to Apply / अर्ज करण्याची पद्धत",
                icon = Icons.Default.Assignment,
                iconColor = NavyPrimary
            ) {
                Text(
                    text = procedure,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                )
            }
        }

        // Action Buttons: Guided Form & Official Website
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onFillWithAssistant,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NavyPrimary,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("scheme_fill_with_assistant_btn")
                ) {
                    Icon(imageVector = Icons.Default.Assignment, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = LanguageStrings.get(currentLanguage, "fill_with_assistant"),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Button(
                    onClick = onApplyOnline,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("scheme_official_portal_btn")
                ) {
                    Icon(imageVector = Icons.Default.OpenInNew, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = LanguageStrings.get(currentLanguage, "apply_online"),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailSectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
