package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.SchemeCategory
import com.example.data.repository.FormRepository
import com.example.data.repository.SchemeRepository
import com.example.service.AppLanguage
import com.example.service.OcrManager
import com.example.service.PrivacyManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context matches Voice Sathi`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Voice Sathi", appName)
    }

    @Test
    fun `scheme repository contains required categories and verified schemes`() {
        val schemes = SchemeRepository.allSchemes
        assertTrue("Schemes repository should not be empty", schemes.isNotEmpty())

        val farmerSchemes = SchemeRepository.searchSchemes("", SchemeCategory.FARMER)
        assertTrue("Farmer schemes should be available", farmerSchemes.isNotEmpty())

        val studentSchemes = SchemeRepository.searchSchemes("scholarship")
        assertTrue("Scholarship schemes should be searchable", studentSchemes.isNotEmpty())

        val seniorSchemes = SchemeRepository.searchSchemes("pension", SchemeCategory.SENIOR_CITIZEN)
        assertTrue("Senior pension schemes should be available", seniorSchemes.isNotEmpty())
    }

    @Test
    fun `privacy manager masks sensitive 12-digit aadhaar numbers`() {
        val testInput = "My Aadhaar number is 1234 5678 9012"
        val masked = PrivacyManager.maskSensitiveText(testInput)
        assertEquals("My Aadhaar number is XXXX-XXXX-9012", masked)
    }

    @Test
    fun `privacy manager sanitizes spoken output from leaking sensitive otp`() {
        val textWithOtp = "Your verification OTP is 492041 please do not share"
        val sanitized = PrivacyManager.sanitizeForSpeech(textWithOtp)
        assertFalse("Sanitized speech should not contain raw OTP", sanitized.contains("492041"))
        assertTrue("Sanitized speech should contain security shield message", sanitized.contains("Security Shield"))
    }

    @Test
    fun `form repository provides guided forms with required steps`() {
        val forms = FormRepository.sampleForms
        assertTrue("Sample forms should contain at least 4 forms", forms.size >= 4)
        val kisanForm = FormRepository.getFormById("form_farmer_kisan")
        assertNotNull("PM-KISAN form should exist", kisanForm)
        assertTrue("Form should have fields", kisanForm!!.fields.isNotEmpty())
    }

    @Test
    fun `ocr document analyzer extracts plain language advice`() {
        val sample = OcrManager.sampleDocuments.first()
        val analysis = OcrManager.analyzeDocumentText(sample.simulatedOcrText, AppLanguage.ENGLISH)
        assertNotNull("Analysis result should exist", analysis)
        assertTrue("Analysis should identify action items", analysis.actionItems.isNotEmpty())
    }
}
