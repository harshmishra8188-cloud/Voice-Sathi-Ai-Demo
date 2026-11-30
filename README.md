# Voice Sathi AI

**Voice Sathi AI** is an accessible, multilingual Android application built with **Kotlin** and **Jetpack Compose** to help farmers, students, senior citizens, persons with disabilities, and first-time smartphone users discover verified government schemes, understand documents, and fill out government forms using **voice or typing**.

---

## Key Features

- **Dual Interaction Modes (Voice & Typing)**
  - Switch freely between **Voice Mode** (Android `SpeechRecognizer` + `TextToSpeech` with live audio visualizer) and **Typing Mode** at any time.
  - Supports voice navigation commands (e.g., open schemes, go back, switch modes, stop speaking).
- **Wispr Flow–Inspired Voice Typing Notepad**
  - Dictate naturally in Marathi, Hindi, or English, add one-tap punctuation, undo words, read text aloud before using, copy, or share.
- **Government Schemes Directory (9 Categories)**
  - Categories: Farmer, Student, Senior Citizen, Women & Girls, Disability Assistance, Employment & Skill Development, Health & Welfare, Housing Assistance, and General Government Schemes.
  - Displays scheme description, beneficiaries, eligibility criteria, required documents, application steps, benefits, official portal URL, information source, and last verified date.
- **Guided Form-Filling Assistant**
  - Step-by-step guided demo forms for farmer assistance, scholarships, senior pensions, and general citizen services.
  - Explains fields in plain language, accepts voice or typed answers, reviews missing fields before submission, and links to official portals (no silent auto-submission).
- **Document Reader (On-Device OCR)**
  - Uses explicit user-initiated camera capture (`ActivityResultContracts.TakePicturePreview`) or sample documents with **Google ML Kit Text Recognition** to extract text, highlight key action items, and read summaries aloud.
- **Privacy Guardian & OTP / Notification Safety**
  - Live Microphone & Camera sensor status indicators and one-tap **Stop Listening / Master Mic Mute**.
  - **Private Session Mode**, **OTP Read-Aloud Shield** (masks 12-digit Aadhaar/OTP patterns and prevents speaking OTPs aloud), **Banking Filter**, and one-tap **Delete All Session Data**.
  - Explicit consent model: no unrestricted SMS reading, no hidden screen scraping, and no payment automation.
- **Multilingual & Accessibility First**
  - Supports **Marathi (मराठी)**, **Hindi (हिंदी)**, and **English**.
  - Large touch targets, **High Contrast Mode**, **Large Text Sizing**, and light/dark Material 3 themes.

---

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose + Material Design 3
- **Architecture:** MVVM (`MainViewModel` + `StateFlow`)
- **Voice & Speech:** Android `SpeechRecognizer` & `TextToSpeech`
- **OCR / Vision:** Google ML Kit Text Recognition (`com.google.mlkit:text-recognition`) & CameraX / Camera preview contract
- **Testing:** JUnit 4 + Robolectric (`sdk = 36`)
- **Min SDK:** 24 (Android 7.0) | **Target / Compile SDK:** 36

---

## Quick Start with Docker (Port 3000)

The repository includes a self-contained Dockerized interactive web prototype alongside the native Android Jetpack Compose application. It starts cleanly **without a `.env` file or secret API keys**:

```bash
docker compose up --build
```

Then open **http://localhost:3000** in any browser to use Voice Sathi AI immediately (Marathi/Hindi/English assistant, Schemes Directory, Guided Form Filler, Document Reader, Voice Typing, and Privacy Guardian). If `GEMINI_API_KEY` is not set, the app automatically runs with its built-in offline engine and displays a status notice.

---

## Project Structure

```text
docker-compose.yml             # One-command container setup (exposes port 3000)
Dockerfile                     # Lightweight Python 3.12 Alpine image
.env.example                   # Optional environment variable placeholders
web/                           # Interactive browser app served on port 3000
├── server.py
├── index.html
├── styles.css
└── app.js
app/src/
├── main/
│   ├── AndroidManifest.xml
│   ├── java/com/example/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   ├── model/
│   │   │   │   ├── ChatMessage.kt
│   │   │   │   ├── GovForm.kt
│   │   │   │   └── Scheme.kt
│   │   │   └── repository/
│   │   │       ├── FormRepository.kt
│   │   │       └── SchemeRepository.kt
│   │   ├── service/
│   │   │   ├── LanguageManager.kt
│   │   │   ├── OcrManager.kt
│   │   │   ├── PrivacyManager.kt
│   │   │   └── SpeechManager.kt
│   │   └── ui/
│   │       ├── components/
│   │       │   ├── AudioWaveVisualizer.kt
│   │       │   ├── VoiceSathiBottomBar.kt
│   │       │   └── VoiceSathiTopBar.kt
│   │       ├── screens/
│   │       │   ├── DocumentReaderScreen.kt
│   │       │   ├── FormAssistantScreen.kt
│   │       │   ├── HomeScreen.kt
│   │       │   ├── LanguageScreen.kt
│   │       │   ├── PrivacyGuardianScreen.kt
│   │       │   ├── SchemeDetailScreen.kt
│   │       │   ├── SchemesScreen.kt
│   │       │   ├── TypingAssistantScreen.kt
│   │       │   ├── VoiceAssistantScreen.kt
│   │       │   └── VoiceTypingScreen.kt
│   │       ├── theme/
│   │       └── viewmodel/
│   │           └── MainViewModel.kt
│   └── res/
└── test/java/com/example/
    └── ExampleRobolectricTest.kt
```

---

## Permissions

Declared in `app/src/main/AndroidManifest.xml`:
- `android.permission.RECORD_AUDIO` — Runtime-requested only when the user activates Voice Mode or Voice Typing.
- `android.permission.CAMERA` — Used only when the user explicitly taps to capture a document photo.
- `android.permission.INTERNET` — Used to open official government scheme websites in the browser.

---

## Native Android Build & Run Instructions

1. Clone this repository and open the root folder in **Android Studio** (Meerkat / Ladybug or newer with JDK 11+).
2. Let Gradle sync dependencies.
3. Run on an Android device or emulator (Android 7.0 / API 24+):
   ```bash
   ./gradlew assembleDebug
   ```
4. Run local unit & Robolectric tests:
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```

---

## Disclaimer & Scope Notes

- Government scheme details and form templates are curated for guidance and hackathon demonstration. Always verify final eligibility and submit applications on the official government portals linked in each scheme.
- No sensitive user data, OTPs, or banking credentials are stored or transmitted.
