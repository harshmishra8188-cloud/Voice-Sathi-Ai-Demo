// Voice Sathi AI — Multilingual Citizen, Scheme, Form & Privacy Engine

const SCHEMES = [
  {
    id: "pm_kisan",
    category: "Farmer",
    name: {
      en: "PM-KISAN Samman Nidhi",
      mr: "पीएम-किसान सन्मान निधी",
      hi: "पीएम-किसान सम्मान निधि",
    },
    benefit: {
      en: "₹6,000 per year in three ₹2,000 installments directly to bank account",
      mr: "दरवर्षी ₹६,००० थेट बँक खात्यात (३ हप्त्यांत ₹२,०००)",
      hi: "सालाना ₹6,000 सीधे बैंक खाते में (₹2,000 की 3 किस्तें)",
    },
    eligibility: "Small & marginal landholding farmer families with valid Aadhaar & land records (7/12).",
    documents: ["Aadhaar Card", "Land Record (7/12 Extract)", "Bank Passbook", "Mobile Number"],
    portal: "https://pmkisan.gov.in/",
  },
  {
    id: "pmfby",
    category: "Farmer",
    name: {
      en: "PM Fasal Bima Yojana (Crop Insurance)",
      mr: "प्रधानमंत्री पीक विमा योजना",
      hi: "प्रधानमंत्री फसल बीमा योजना",
    },
    benefit: {
      en: "Low-premium crop insurance against drought, flood, hailstorm, and pest damage",
      mr: "दुष्काळ, अतिवृष्टी व नैसर्गिक आपत्तीपासून पिकांचे विमा संरक्षण",
      hi: "सूखा, बाढ़ और ओलावृष्टि से फसल नुकसान का बीमा सुरक्षा कवच",
    },
    eligibility: "Loanee and non-loanee farmers cultivating notified crops.",
    documents: ["Aadhaar Card", "7/12 Crop Sowing Certificate", "Bank Account"],
    portal: "https://pmfby.gov.in/",
  },
  {
    id: "nsp_scholarship",
    category: "Student",
    name: {
      en: "National Scholarship Portal (NSP)",
      mr: "राष्ट्रीय शिष्यवृत्ती पोर्टल (NSP)",
      hi: "राष्ट्रीय छात्रवृत्ति पोर्टल (NSP)",
    },
    benefit: {
      en: "Pre-Matric, Post-Matric & Merit-cum-Means tuition + maintenance scholarship",
      mr: "दहावीपूर्व, दहावीनंतर व उच्च शिक्षणासाठी ट्युशन फी आणि शिष्यवृत्ती",
      hi: "प्री-मैट्रिक, पोस्ट-मैट्रिक और उच्च शिक्षा के लिए छात्रवृत्ति",
    },
    eligibility: "Students scoring ≥50% in previous exam within applicable income limits.",
    documents: ["Aadhaar Card", "Income Certificate", "Previous Marksheet", "Bonafide Certificate"],
    portal: "https://scholarships.gov.in/",
  },
  {
    id: "aicte_pragati",
    category: "Student",
    name: {
      en: "AICTE Pragati Scholarship for Girls",
      mr: "AICTE प्रगती मुलींसाठी शिष्यवृत्ती",
      hi: "AICTE प्रगति छात्रा छात्रवृत्ति",
    },
    benefit: {
      en: "₹50,000 per year for technical diploma/degree girl students",
      mr: "अभियांत्रिकी व तांत्रिक शिक्षणातील मुलींना दरवर्षी ₹५०,००० मदत",
      hi: "तकनीकी डिप्लोमा/डिग्री छात्राओं को ₹50,000 प्रति वर्ष",
    },
    eligibility: "Girl students admitted to AICTE-approved institutions with family income ≤ ₹8 lakh.",
    documents: ["Admission Letter", "Family Income Certificate", "Aadhaar Card", "Bank Passbook"],
    portal: "https://www.aicte-india.org/",
  },
  {
    id: "ignoaps",
    category: "Senior Citizen",
    name: {
      en: "Indira Gandhi National Old Age Pension",
      mr: "इंदिरा गांधी राष्ट्रीय वृद्धापकाळ निवृत्तीवेतन",
      hi: "इंदिरा गांधी राष्ट्रीय वृद्धावस्था पेंशन",
    },
    benefit: {
      en: "Monthly pension support for senior citizens aged 60+ in BPL households",
      mr: "६० वर्षांवरील गरजू ज्येष्ठ नागरिकांना दरमहा नियमित पेन्शन",
      hi: "60 वर्ष से अधिक उम्र के बीपीएल बुजुर्गों को मासिक पेंशन",
    },
    eligibility: "Citizens aged 60+ from BPL / eligible low-income families.",
    documents: ["Age Proof / Aadhaar", "BPL Ration Card", "Bank Passbook"],
    portal: "https://nsap.nic.in/",
  },
  {
    id: "vayoshri_yojana",
    category: "Senior Citizen",
    name: {
      en: "Rashtriya Vayoshri Yojana (Assistive Aids)",
      mr: "राष्ट्रीय वयोश्री योजना (ज्येष्ठ नागरिक सहाय्य साधने)",
      hi: "राष्ट्रीय वयोश्री योजना (सहायक उपकरण)",
    },
    benefit: {
      en: "Free spectacles, hearing aids, walking sticks, and wheelchairs for seniors",
      mr: "ज्येष्ठ नागरिकांना मोफत चष्मा, श्रवणयंत्र, काठी व व्हीलचेअर",
      hi: "वरिष्ठ नागरिकों को मुफ्त चश्मा, श्रवण यंत्र, छड़ी और व्हीलचेयर",
    },
    eligibility: "Senior citizens aged 60+ with age-related disability and income ≤ ₹15,000/month.",
    documents: ["Aadhaar Card", "Age Certificate", "Income Proof / BPL Card"],
    portal: "https://socialjustice.gov.in/",
  },
  {
    id: "ayushman_bharat",
    category: "Healthcare",
    name: {
      en: "Ayushman Bharat PM-JAY",
      mr: "आयुष्मान भारत प्रधानमंत्री जन आरोग्य योजना",
      hi: "आयुष्मान भारत प्रधानमंत्री जन आरोग्य योजना",
    },
    benefit: {
      en: "Up to ₹5 lakh free secondary & tertiary hospital treatment per family per year",
      mr: "प्रति कुटुंब दरवर्षी ₹५ लाखांपर्यंत मोफत रुग्णालय उपचार",
      hi: "प्रति परिवार ₹5 लाख तक का मुफ्त अस्पताल इलाज",
    },
    eligibility: "Eligible SECC/Ration card households and senior citizens aged 70+.",
    documents: ["Aadhaar Card", "Ration Card", "Ayushman Health ID"],
    portal: "https://beneficiary.nha.gov.in/",
  },
  {
    id: "pm_ujjwala",
    category: "Housing & Finance",
    name: {
      en: "Pradhan Mantri Ujjwala Yojana",
      mr: "प्रधानमंत्री उज्ज्वला गॅस योजना",
      hi: "प्रधानमंत्री उज्ज्वला योजना",
    },
    benefit: {
      en: "Deposit-free LPG connection + first refill & stove support for women",
      mr: "महिलांना मोफत एलपीजी गॅस कनेक्शन व अनुदान",
      hi: "महिलाओं को मुफ्त एलपीजी गैस कनेक्शन और सब्सिडी",
    },
    eligibility: "Adult woman of eligible BPL/rural household without existing LPG connection.",
    documents: ["Aadhaar Card", "Ration Card", "Bank Account"],
    portal: "https://www.pmuy.gov.in/",
  },
  {
    id: "pmay_housing",
    category: "Housing & Finance",
    name: {
      en: "Pradhan Mantri Awas Yojana (PMAY)",
      mr: "प्रधानमंत्री आवास योजना (घरकुल)",
      hi: "प्रधानमंत्री आवास योजना",
    },
    benefit: {
      en: "Financial subsidy/grant to construct a pucca house with basic amenities",
      mr: "पक्के घर बांधण्यासाठी आर्थिक अनुदान मदत",
      hi: "पक्का घर बनाने के लिए सरकारी आर्थिक सहायता",
    },
    eligibility: "Homeless families or living in kutcha houses without existing pucca house.",
    documents: ["Aadhaar Card", "Job Card / Income Proof", "Bank Account"],
    portal: "https://pmaymis.gov.in/",
  },
];

const FORMS = [
  {
    id: "form_farmer_kisan",
    name: {
      en: "PM-KISAN Farmer Registration",
      mr: "पीएम-किसान शेतकरी अर्ज",
      hi: "पीएम-किसान किसान पंजीकरण",
    },
    portal: "https://pmkisan.gov.in/",
    fields: [
      { id: "full_name", title: { en: "Farmer Full Name", mr: "शेतकऱ्याचे पूर्ण नाव", hi: "किसान का पूरा नाम" }, help: "Speak your full name as printed on Aadhaar." },
      { id: "district", title: { en: "Village & District", mr: "गाव आणि जिल्हा", hi: "गाँव और जिला" }, help: "Say your village, taluka, and district name." },
      { id: "land_survey", title: { en: "7/12 Survey / Khasra No.", mr: "७/१२ गट / सर्व्हे क्रमांक", hi: "खसरा / भूमि सर्वे नंबर" }, help: "Enter the land survey number from your 7/12 extract." },
      { id: "bank_ifsc", title: { en: "Bank Name & IFSC", mr: "बँकेचे नाव आणि IFSC", hi: "बैंक का नाम और IFSC" }, help: "Used for Direct Benefit Transfer (DBT) of ₹2,000 installments." },
    ],
  },
  {
    id: "form_scholarship",
    name: {
      en: "Student Scholarship Application",
      mr: "विद्यार्थी शिष्यवृत्ती अर्ज",
      hi: "छात्र छात्रवृत्ति फॉर्म",
    },
    portal: "https://scholarships.gov.in/",
    fields: [
      { id: "student_name", title: { en: "Student Full Name", mr: "विद्यार्थ्याचे पूर्ण नाव", hi: "छात्र का पूरा नाम" }, help: "Match your school/college marksheet." },
      { id: "institute", title: { en: "School / College Name", mr: "शाळा / महाविद्यालयाचे नाव", hi: "स्कूल / कॉलेज का नाम" }, help: "Enter your current institution and course." },
      { id: "income", title: { en: "Annual Family Income (₹)", mr: "वार्षिक कौटुंबिक उत्पन्न (₹)", hi: "वार्षिक पारिवारिक आय (₹)" }, help: "From your Tehsildar income certificate." },
    ],
  },
  {
    id: "form_senior_pension",
    name: {
      en: "Senior Citizen Pension Draft",
      mr: "ज्येष्ठ नागरिक पेन्शन अर्ज",
      hi: "वरिष्ठ नागरिक पेंशन फॉर्म",
    },
    portal: "https://nsap.nic.in/",
    fields: [
      { id: "senior_name", title: { en: "Applicant Full Name", mr: "अर्जदाराचे पूर्ण नाव", hi: "आवेदक का पूरा नाम" }, help: "Name as per Aadhaar or Voter ID." },
      { id: "age", title: { en: "Age (60+)", mr: "वय (६०+ वर्षे)", hi: "उम्र (60+ वर्ष)" }, help: "Applicant must be 60 years or older." },
      { id: "ration_type", title: { en: "Ration Card Category", mr: "रेशन कार्ड प्रकार", hi: "राशन कार्ड श्रेणी" }, help: "e.g., BPL / Antyodaya / Yellow Card." },
    ],
  },
];

const SAMPLE_DOCUMENTS = [
  {
    id: "kisan_notice",
    title: "PM-KISAN e-KYC Verification Circular",
    rawText:
      "GOVERNMENT OF INDIA - AGRICULTURE DEPT CIRCULAR: All PM-KISAN beneficiaries must complete Aadhaar e-KYC before 30th November to receive the ₹2,000 installment directly via DBT. Visit pmkisan.gov.in or your nearest CSC center with Aadhaar card.",
    summary: {
      en: "This official notice asks PM-KISAN farmers to complete Aadhaar e-KYC by 30 November so their ₹2,000 installment is not paused.",
      mr: "या सूचनेनुसार सर्व पीएम-किसान शेतकऱ्यांनी ३० नोव्हेंबरपूर्वी आधार e-KYC पूर्ण करणे आवश्यक आहे जेणेकरून ₹२,००० चा हप्ता वेळेवर मिळेल.",
      hi: "इस सूचना के अनुसार सभी पीएम-किसान किसानों को ₹2,000 की किस्त पाने के लिए 30 नवंबर से पहले आधार e-KYC पूरा करना होगा।",
    },
    actions: ["Keep Aadhaar card ready", "Complete OTP or biometric e-KYC at CSC / pmkisan.gov.in"],
  },
  {
    id: "scholarship_notice",
    title: "NSP Scholarship Renewal Notice",
    rawText:
      "NATIONAL SCHOLARSHIP PORTAL NOTICE: Students applying for Post-Matric renewal must upload bonafide certificate and income certificate (< ₹2,50,000) before deadline 15 December.",
    summary: {
      en: "Students renewing their NSP scholarship need to upload a bonafide letter and income certificate (under ₹2.5 lakh) before 15 December.",
      mr: "शिष्यवृत्ती नूतनीकरणासाठी विद्यार्थ्यांनी १५ डिसेंबरपूर्वी बोनाफाईड व उत्पन्न प्रमाणपत्र (₹२.५ लाखांपेक्षा कमी) अपलोड करावे.",
      hi: "छात्रवृत्ति नवीनीकरण के लिए छात्रों को 15 दिसंबर से पहले बोनाफाइड और आय प्रमाण पत्र (₹2.5 लाख से कम) अपलोड करना होगा।",
    },
    actions: ["Collect Bonafide Certificate from college", "Upload Income Certificate on scholarships.gov.in"],
  },
];

const I18N = {
  en: {
    nav_home: "Home",
    nav_assistant: "Assistant",
    nav_schemes: "Schemes",
    nav_forms: "Forms",
    nav_privacy: "Privacy",
    hero_title: "Your Trusted Multilingual Voice & Civic Companion",
    hero_desc: "Discover verified government schemes, understand circulars in plain language, and fill forms by voice or typing.",
    speak_intro: "🔊 Listen to Welcome Guide",
    voice_btn: "🎤 Speak to Voice Sathi",
    type_btn: "⌨️ Type Question",
  },
  mr: {
    nav_home: "मुख्यपृष्ठ",
    nav_assistant: "मदतनीस",
    nav_schemes: "योजना",
    nav_forms: "अर्ज",
    nav_privacy: "सुरक्षा",
    hero_title: "तुमचा विश्वासू मराठी व्हॉइस आणि नागरिक मदतनीस",
    hero_desc: "शासकीय योजना शोधा, कठीण कागदपत्रे सोप्या भाषेत समजून घ्या आणि बोलून किंवा टाइप करून अर्ज भरा.",
    speak_intro: "🔊 माहिती ऐका",
    voice_btn: "🎤 बोलून प्रश्न विचारा",
    type_btn: "⌨️ टाइप करा",
  },
  hi: {
    nav_home: "होम",
    nav_assistant: "सहायक",
    nav_schemes: "योजनाएँ",
    nav_forms: "फॉर्म",
    nav_privacy: "सुरक्षा",
    hero_title: "आपका विश्वसनीय बहुभाषी वॉइस एवं नागरिक सहायक",
    hero_desc: "सरकारी योजनाएँ खोजें, दस्तावेज़ों को सरल भाषा में समझें और बोलकर या लिखकर फॉर्म भरें।",
    speak_intro: "🔊 परिचय सुनें",
    voice_btn: "🎤 बोलकर पूछें",
    type_btn: "⌨️ लिखकर पूछें",
  },
};

const state = {
  screen: "home",
  language: "en",
  mode: "voice",
  highContrast: false,
  largeFont: false,
  micMuted: false,
  otpShield: true,
  privateMode: false,
  otpRevealed: false,
  selectedCategory: "All",
  searchQuery: "",
  selectedSchemeId: null,
  activeFormId: "form_farmer_kisan",
  formFieldIndex: 0,
  formAnswers: {},
  formReview: false,
  docResult: SAMPLE_DOCUMENTS[0],
  docCustomText: "",
  dictationText: "",
  isListening: false,
  messages: [
    {
      sender: "bot",
      text: "Namaste! Ask me about PM-KISAN, scholarships, senior citizen pension, Ayushman Bharat, or guided forms in Marathi, Hindi, or English.",
    },
  ],
};

function t(key) {
  return (I18N[state.language] && I18N[state.language][key]) || I18N.en[key] || key;
}

function showToast(msg) {
  const el = document.getElementById("toast");
  el.textContent = msg;
  el.classList.remove("hidden");
  clearTimeout(showToast._timer);
  showToast._timer = setTimeout(() => el.classList.add("hidden"), 2600);
}

function maskSensitive(text) {
  return text
    .replace(/\b\d{4}[\s-]?\d{4}[\s-]?(\d{4})\b/g, "XXXX-XXXX-$1")
    .replace(/\b(\d{6})\b/g, (m) => (state.otpShield ? "•••••• [OTP Hidden]" : m));
}

function speakText(text) {
  if (!("speechSynthesis" in window)) {
    showToast("Browser speech output unavailable on this device.");
    return;
  }
  window.speechSynthesis.cancel();
  const safeText = state.otpShield
    ? text.replace(/\b\d{4,6}\b/g, " [protected code] ")
    : text;
  const utter = new SpeechSynthesisUtterance(safeText);
  utter.lang = state.language === "mr" ? "mr-IN" : state.language === "hi" ? "hi-IN" : "en-IN";
  window.speechSynthesis.speak(utter);
}

function startSpeechInput(onResult) {
  if (state.micMuted) {
    showToast("Microphone is muted in Privacy Guardian.");
    return;
  }
  const SpeechRec = window.SpeechRecognition || window.webkitSpeechRecognition;
  if (!SpeechRec) {
    showToast("Browser SpeechRecognition unavailable — please type or use quick prompts.");
    return;
  }
  const rec = new SpeechRec();
  rec.lang = state.language === "mr" ? "mr-IN" : state.language === "hi" ? "hi-IN" : "en-IN";
  rec.interimResults = false;
  state.isListening = true;
  render();
  rec.onresult = (event) => {
    state.isListening = false;
    const transcript = event.results[0][0].transcript;
    onResult(transcript);
    render();
  };
  rec.onerror = () => {
    state.isListening = false;
    showToast("Voice capture cancelled — you can type anytime.");
    render();
  };
  rec.onend = () => {
    state.isListening = false;
    render();
  };
  rec.start();
}

async function handleAssistantQuery(rawQuery) {
  const query = rawQuery.trim();
  if (!query) return;
  const safeUser = maskSensitive(query);
  state.messages.push({ sender: "user", text: safeUser });

  const q = query.toLowerCase();
  const matched = SCHEMES.filter(
    (s) =>
      s.name.en.toLowerCase().includes(q) ||
      s.category.toLowerCase().includes(q) ||
      (q.includes("farmer") && s.category === "Farmer") ||
      (q.includes("kisan") && s.id === "pm_kisan") ||
      (q.includes("शेतकरी") && s.category === "Farmer") ||
      (q.includes("student") && s.category === "Student") ||
      (q.includes("scholarship") && s.category === "Student") ||
      (q.includes("senior") && s.category === "Senior Citizen") ||
      (q.includes("pension") && s.category === "Senior Citizen") ||
      (q.includes("health") && s.category === "Healthcare")
  );

  let reply = "";
  if (matched.length > 0) {
    reply = matched
      .slice(0, 2)
      .map((s) => `• ${s.name[state.language] || s.name.en}: ${s.benefit[state.language] || s.benefit.en}`)
      .join("\n");
  } else {
    try {
      const resp = await fetch("/api/ai-assist", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ prompt: safeUser, language: state.language }),
      });
      const data = await resp.json();
      if (data.reply) {
        reply = data.reply;
      } else {
        reply =
          `${data.message || "Key not set — offline guidance active."}\n\n` +
          `I found ${SCHEMES.length} verified schemes across Farmer, Student, Senior Citizen, Healthcare, and Housing. Open the Schemes tab or tap Forms to start a guided application.`;
      }
    } catch {
      reply = "Built-in assistant ready! Try asking about Farmer, Scholarship, Pension, or Healthcare schemes.";
    }
  }

  state.messages.push({ sender: "bot", text: reply });
  render();
  if (state.mode === "voice") speakText(reply);
}

function navigate(screen) {
  state.screen = screen;
  render();
}

function render() {
  document.body.classList.toggle("high-contrast", state.highContrast);
  document.body.classList.toggle("large-font", state.largeFont);

  document.getElementById("back-btn").classList.toggle("hidden", state.screen === "home");
  document.getElementById("mode-toggle-btn").textContent = state.mode === "voice" ? "🎤 Voice" : "⌨️ Typing";
  document.getElementById("language-select").value = state.language;

  document.querySelectorAll(".nav-item").forEach((btn) => {
    const target = btn.getAttribute("data-screen");
    btn.classList.toggle("active", target === state.screen);
    const labelEl = btn.querySelector("[data-i18n]");
    if (labelEl) labelEl.textContent = t(labelEl.getAttribute("data-i18n"));
  });

  const root = document.getElementById("main-content");
  if (state.screen === "home") root.innerHTML = renderHome();
  else if (state.screen === "assistant") root.innerHTML = renderAssistant();
  else if (state.screen === "schemes") root.innerHTML = renderSchemes();
  else if (state.screen === "scheme_detail") root.innerHTML = renderSchemeDetail();
  else if (state.screen === "forms") root.innerHTML = renderForms();
  else if (state.screen === "docs") root.innerHTML = renderDocs();
  else if (state.screen === "voice_typing") root.innerHTML = renderVoiceTyping();
  else if (state.screen === "privacy") root.innerHTML = renderPrivacy();

  wireScreenEvents();
}

function renderHome() {
  return `
    <section class="card hero-card">
      <h2>${t("hero_title")}</h2>
      <p>${t("hero_desc")}</p>
      <div class="row" style="margin-top: 14px; flex-wrap: wrap;">
        <button class="btn btn-saffron" id="home-voice-btn">${t("voice_btn")}</button>
        <button class="btn btn-outline" id="home-type-btn">${t("type_btn")}</button>
        <button class="btn btn-emerald" id="home-intro-btn">${t("speak_intro")}</button>
      </div>
    </section>

    <section class="grid-2">
      <button class="service-tile" data-nav="schemes">
        <span class="tile-icon">🏛️</span>
        <span class="tile-title">Government Schemes Directory</span>
        <span class="tile-desc">Browse ${SCHEMES.length} verified central &amp; state schemes for farmers, students, seniors &amp; families.</span>
      </button>
      <button class="service-tile" data-nav="forms">
        <span class="tile-icon">📝</span>
        <span class="tile-title">Guided Voice Form Filler</span>
        <span class="tile-desc">Step-by-step PM-KISAN, Scholarship &amp; Pension draft builder with review &amp; copy.</span>
      </button>
      <button class="service-tile" data-nav="docs">
        <span class="tile-icon">📄</span>
        <span class="tile-title">Plain-Language Document Reader</span>
        <span class="tile-desc">Paste or test government circulars to extract deadlines, benefits &amp; action steps.</span>
      </button>
      <button class="service-tile" data-nav="voice_typing">
        <span class="tile-icon">✍️</span>
        <span class="tile-title">Wispr-Style Voice Typing</span>
        <span class="tile-desc">Dictate messages with smart punctuation, undo word &amp; read-aloud check.</span>
      </button>
      <button class="service-tile" data-nav="privacy">
        <span class="tile-icon">🛡️</span>
        <span class="tile-title">Privacy Guardian &amp; OTP Shield</span>
        <span class="tile-desc">Master mic mute, Aadhaar masking, OTP read-aloud shield &amp; one-tap session wipe.</span>
      </button>
      <div class="card">
        <div class="tile-title">Accessibility Controls</div>
        <div class="chip-row" style="margin-top: 10px;">
          <button class="chip ${state.highContrast ? "active" : ""}" id="toggle-contrast-btn">High Contrast</button>
          <button class="chip ${state.largeFont ? "active" : ""}" id="toggle-font-btn">Large Text</button>
        </div>
      </div>
    </section>
  `;
}

function renderAssistant() {
  const bubbles = state.messages
    .map(
      (m) => `
      <div class="bubble ${m.sender}">
        <div>${m.text.replace(/\n/g, "<br/>")}</div>
        ${m.sender === "bot" ? `<button class="chip" style="margin-top:6px" data-speak="${encodeURIComponent(m.text)}">🔊 Listen</button>` : ""}
      </div>`
    )
    .join("");

  return `
    <section class="card">
      <div class="row space-between">
        <h3>🎙️ Multilingual Voice &amp; Typing Assistant</h3>
        <button class="btn btn-saffron ${state.isListening ? "mic-pulse" : ""}" id="assistant-mic-btn">
          ${state.isListening ? "Listening..." : "🎤 Speak"}
        </button>
      </div>
      <div class="chip-row" style="margin-top:10px;">
        <button class="chip quick-q" data-q="Farmer scheme PM-KISAN">PM-KISAN Farmer</button>
        <button class="chip quick-q" data-q="Student scholarship">Student Scholarship</button>
        <button class="chip quick-q" data-q="Senior citizen pension">Senior Pension</button>
        <button class="chip quick-q" data-q="Healthcare Ayushman">Ayushman Health</button>
      </div>
      <div class="chat-feed" id="chat-feed" style="margin-top:12px;">${bubbles}</div>
      <form id="chat-form" class="row" style="margin-top:10px;">
        <input id="chat-input" class="input" placeholder="Ask about any scheme or form..." />
        <button class="btn btn-primary" type="submit">Send</button>
      </form>
    </section>
  `;
}

function renderSchemes() {
  const cats = ["All", "Farmer", "Student", "Senior Citizen", "Healthcare", "Housing & Finance"];
  const q = state.searchQuery.trim().toLowerCase();
  const filtered = SCHEMES.filter((s) => {
    const catOk = state.selectedCategory === "All" || s.category === state.selectedCategory;
    const textOk =
      !q ||
      s.name.en.toLowerCase().includes(q) ||
      s.benefit.en.toLowerCase().includes(q) ||
      s.category.toLowerCase().includes(q);
    return catOk && textOk;
  });

  return `
    <section class="card">
      <h3>🏛️ Verified Government Schemes (${filtered.length})</h3>
      <input id="scheme-search" class="input" style="margin-top:10px;" value="${state.searchQuery}" placeholder="Search farmer, scholarship, pension, housing..." />
      <div class="chip-row" style="margin-top:10px;">
        ${cats.map((c) => `<button class="chip scheme-cat ${state.selectedCategory === c ? "active" : ""}" data-cat="${c}">${c}</button>`).join("")}
      </div>
    </section>
    <section class="grid-2">
      ${filtered
        .map(
          (s) => `
        <div class="card">
          <span class="chip" style="font-size:11px;">${s.category}</span>
          <h4 style="margin-top:8px;">${s.name[state.language] || s.name.en}</h4>
          <p style="font-size:13px; color:var(--text-muted); margin-top:4px;">${s.benefit[state.language] || s.benefit.en}</p>
          <div class="row" style="margin-top:12px; flex-wrap:wrap;">
            <button class="btn btn-primary open-scheme" data-id="${s.id}">Details</button>
            <button class="btn btn-outline speak-scheme" data-id="${s.id}">🔊 Listen</button>
          </div>
        </div>`
        )
        .join("")}
    </section>
  `;
}

function renderSchemeDetail() {
  const s = SCHEMES.find((x) => x.id === state.selectedSchemeId) || SCHEMES[0];
  return `
    <section class="card">
      <span class="chip">${s.category}</span>
      <h2 style="margin-top:8px;">${s.name[state.language] || s.name.en}</h2>
      <p style="margin-top:8px;"><strong>Benefit:</strong> ${s.benefit[state.language] || s.benefit.en}</p>
      <p style="margin-top:8px;"><strong>Eligibility:</strong> ${s.eligibility}</p>
      <p style="margin-top:8px;"><strong>Required Documents:</strong> ${s.documents.join(", ")}</p>
      <div class="row" style="margin-top:14px; flex-wrap:wrap;">
        <button class="btn btn-saffron" id="detail-fill-btn">📝 Fill Form with Assistant</button>
        <button class="btn btn-emerald" id="detail-speak-btn">🔊 Read Aloud</button>
        <a class="btn btn-outline" href="${s.portal}" target="_blank" rel="noopener">Official Portal ↗</a>
      </div>
    </section>
  `;
}

function renderForms() {
  const form = FORMS.find((f) => f.id === state.activeFormId) || FORMS[0];
  const pct = state.formReview ? 100 : Math.round(((state.formFieldIndex + 1) / form.fields.length) * 100);

  let bodyHtml = "";
  if (!state.formReview) {
    const field = form.fields[state.formFieldIndex];
    const val = state.formAnswers[field.id] || "";
    bodyHtml = `
      <div style="margin-top:14px;">
        <div class="row space-between">
          <strong>Step ${state.formFieldIndex + 1} of ${form.fields.length}: ${field.title[state.language] || field.title.en}</strong>
          <button class="chip" id="form-speak-q">🔊 Read Question</button>
        </div>
        <p style="color:var(--text-muted); font-size:13px; margin:6px 0 10px;">${field.help}</p>
        <input id="form-field-input" class="input" value="${val}" placeholder="Speak or type your answer..." />
        <div class="row" style="margin-top:12px; flex-wrap:wrap;">
          <button class="btn btn-saffron" id="form-voice-btn">🎤 Speak Answer</button>
          <button class="btn btn-outline" id="form-prev-btn" ${state.formFieldIndex === 0 ? "disabled" : ""}>Previous</button>
          <button class="btn btn-primary" id="form-next-btn">${state.formFieldIndex === form.fields.length - 1 ? "Review Draft" : "Next"}</button>
        </div>
      </div>
    `;
  } else {
    bodyHtml = `
      <div style="margin-top:14px;">
        <h4>Application Draft Review</h4>
        <div style="margin-top:8px; display:flex; flex-direction:column; gap:8px;">
          ${form.fields
            .map(
              (f, idx) => `
            <div class="row space-between" style="padding:10px; background:var(--surface-alt); border-radius:10px;">
              <div>
                <div style="font-size:12px; color:var(--text-muted);">${f.title.en}</div>
                <strong>${state.formAnswers[f.id] || "[Not provided]"}</strong>
              </div>
              <button class="chip edit-field-btn" data-idx="${idx}">Edit</button>
            </div>`
            )
            .join("")}
        </div>
        <div class="row" style="margin-top:14px; flex-wrap:wrap;">
          <button class="btn btn-emerald" id="copy-draft-btn">📋 Copy Application Draft</button>
          <a class="btn btn-primary" href="${form.portal}" target="_blank" rel="noopener">Open Official Portal ↗</a>
        </div>
      </div>
    `;
  }

  return `
    <section class="card">
      <h3>📝 Guided Government Form Assistant</h3>
      <div class="chip-row" style="margin-top:10px;">
        ${FORMS.map((f) => `<button class="chip form-tab ${f.id === form.id ? "active" : ""}" data-id="${f.id}">${f.name[state.language] || f.name.en}</button>`).join("")}
      </div>
      <div class="progress-track"><div class="progress-fill" style="width:${pct}%"></div></div>
      ${bodyHtml}
    </section>
  `;
}

function renderDocs() {
  return `
    <section class="card">
      <h3>📄 Plain-Language Document Reader</h3>
      <div class="chip-row" style="margin-top:10px;">
        ${SAMPLE_DOCUMENTS.map((d) => `<button class="chip doc-sample" data-id="${d.id}">${d.title}</button>`).join("")}
      </div>
      <textarea id="doc-custom-input" class="textarea" style="margin-top:12px;" placeholder="Or paste any official circular / notice text here to simplify...">${state.docCustomText}</textarea>
      <div class="row" style="margin-top:10px;">
        <button class="btn btn-primary" id="analyze-doc-btn">Analyze Document</button>
        <button class="btn btn-emerald" id="speak-doc-btn">🔊 Read Plain Summary</button>
      </div>
    </section>
    <section class="card">
      <h4>Plain-Language Explanation</h4>
      <p style="margin-top:8px;">${state.docResult.summary[state.language] || state.docResult.summary.en}</p>
      <h4 style="margin-top:12px;">Action Checklist</h4>
      <ul style="padding-left:20px; margin-top:6px;">
        ${state.docResult.actions.map((a) => `<li>${a}</li>`).join("")}
      </ul>
    </section>
  `;
}

function renderVoiceTyping() {
  return `
    <section class="card">
      <div class="row space-between">
        <h3>✍️ Wispr-Style Voice Typing</h3>
        <button class="btn btn-emerald" id="vt-read-btn">🔊 Read Aloud</button>
      </div>
      <textarea id="vt-editor" class="textarea" style="margin-top:12px; min-height:170px;" placeholder="Tap Speak to dictate in Marathi, Hindi, or English...">${state.dictationText}</textarea>
      <div class="chip-row" style="margin-top:10px;">
        <button class="chip vt-punct" data-p=".">.</button>
        <button class="chip vt-punct" data-p=",">,</button>
        <button class="chip vt-punct" data-p="?">?</button>
        <button class="chip vt-punct" data-p="!">!</button>
        <button class="chip vt-punct" data-p="\n">↵ New Line</button>
      </div>
      <div class="row" style="margin-top:12px; flex-wrap:wrap;">
        <button class="btn btn-saffron" id="vt-mic-btn">🎤 Dictate</button>
        <button class="btn btn-outline" id="vt-undo-btn">Undo Word</button>
        <button class="btn btn-outline" id="vt-copy-btn">📋 Copy</button>
        <button class="btn btn-danger" id="vt-clear-btn">Clear</button>
      </div>
    </section>
  `;
}

function renderPrivacy() {
  return `
    <section class="card">
      <h3>🛡️ Privacy Guardian &amp; Security Controls</h3>
      <div class="grid-2" style="margin-top:12px;">
        <div class="card">
          <strong>Microphone Status:</strong>
          <p>${state.micMuted ? "🔴 Master Muted (Blocked)" : state.isListening ? "🟠 Active Listening" : "🟢 Standby (Idle)"}</p>
          <button class="btn ${state.micMuted ? "btn-emerald" : "btn-danger"}" id="privacy-mute-btn" style="margin-top:10px;">
            ${state.micMuted ? "Unmute Microphone" : "Mute Microphone Globally"}
          </button>
        </div>
        <div class="card">
          <strong>Interactive OTP Read-Aloud Shield:</strong>
          <p style="margin-top:6px;">Incoming SMS: Your Aadhaar e-KYC OTP is <strong>${state.otpRevealed ? "784920" : "•••••• [Hidden by Shield]"}</strong></p>
          <button class="btn btn-primary" id="privacy-reveal-btn" style="margin-top:10px;">
            ${state.otpRevealed ? "Hide OTP" : "Private Tap-to-Reveal"}
          </button>
        </div>
      </div>
      <div class="chip-row" style="margin-top:14px;">
        <button class="chip ${state.otpShield ? "active" : ""}" id="toggle-otp-shield">OTP Read-Aloud Shield: ${state.otpShield ? "ON" : "OFF"}</button>
        <button class="chip ${state.privateMode ? "active" : ""}" id="toggle-private-mode">Private Session Mode: ${state.privateMode ? "ON" : "OFF"}</button>
      </div>
      <div style="margin-top:16px;">
        <button class="btn btn-danger" id="wipe-session-btn">🗑️ Erase All Session Data</button>
      </div>
    </section>
  `;
}

function wireScreenEvents() {
  document.querySelectorAll("[data-nav]").forEach((el) => {
    el.onclick = () => navigate(el.getAttribute("data-nav"));
  });

  const homeVoice = document.getElementById("home-voice-btn");
  if (homeVoice) homeVoice.onclick = () => { state.mode = "voice"; navigate("assistant"); };
  const homeType = document.getElementById("home-type-btn");
  if (homeType) homeType.onclick = () => { state.mode = "typing"; navigate("assistant"); };
  const homeIntro = document.getElementById("home-intro-btn");
  if (homeIntro) homeIntro.onclick = () => speakText(t("hero_title") + ". " + t("hero_desc"));

  const contrastBtn = document.getElementById("toggle-contrast-btn");
  if (contrastBtn) contrastBtn.onclick = () => { state.highContrast = !state.highContrast; render(); };
  const fontBtn = document.getElementById("toggle-font-btn");
  if (fontBtn) fontBtn.onclick = () => { state.largeFont = !state.largeFont; render(); };

  const chatForm = document.getElementById("chat-form");
  if (chatForm) {
    chatForm.onsubmit = (e) => {
      e.preventDefault();
      const input = document.getElementById("chat-input");
      handleAssistantQuery(input.value);
      input.value = "";
    };
  }
  const assistantMic = document.getElementById("assistant-mic-btn");
  if (assistantMic) assistantMic.onclick = () => startSpeechInput((txt) => handleAssistantQuery(txt));

  document.querySelectorAll(".quick-q").forEach((btn) => {
    btn.onclick = () => handleAssistantQuery(btn.getAttribute("data-q"));
  });
  document.querySelectorAll("[data-speak]").forEach((btn) => {
    btn.onclick = () => speakText(decodeURIComponent(btn.getAttribute("data-speak")));
  });

  const searchInput = document.getElementById("scheme-search");
  if (searchInput) {
    searchInput.oninput = (e) => {
      state.searchQuery = e.target.value;
      render();
      const el = document.getElementById("scheme-search");
      if (el) { el.focus(); el.setSelectionRange(el.value.length, el.value.length); }
    };
  }
  document.querySelectorAll(".scheme-cat").forEach((b) => {
    b.onclick = () => { state.selectedCategory = b.getAttribute("data-cat"); render(); };
  });
  document.querySelectorAll(".open-scheme").forEach((b) => {
    b.onclick = () => { state.selectedSchemeId = b.getAttribute("data-id"); navigate("scheme_detail"); };
  });
  document.querySelectorAll(".speak-scheme").forEach((b) => {
    b.onclick = () => {
      const s = SCHEMES.find((x) => x.id === b.getAttribute("data-id"));
      if (s) speakText(`${s.name[state.language] || s.name.en}. ${s.benefit[state.language] || s.benefit.en}`);
    };
  });

  const detailSpeak = document.getElementById("detail-speak-btn");
  if (detailSpeak) {
    detailSpeak.onclick = () => {
      const s = SCHEMES.find((x) => x.id === state.selectedSchemeId) || SCHEMES[0];
      speakText(`${s.name[state.language] || s.name.en}. ${s.benefit[state.language] || s.benefit.en}`);
    };
  }
  const detailFill = document.getElementById("detail-fill-btn");
  if (detailFill) {
    detailFill.onclick = () => {
      if (state.selectedSchemeId === "nsp_scholarship" || state.selectedSchemeId === "aicte_pragati") {
        state.activeFormId = "form_scholarship";
      } else if (state.selectedSchemeId === "ignoaps" || state.selectedSchemeId === "vayoshri_yojana") {
        state.activeFormId = "form_senior_pension";
      } else {
        state.activeFormId = "form_farmer_kisan";
      }
      state.formFieldIndex = 0;
      state.formReview = false;
      navigate("forms");
    };
  }

  document.querySelectorAll(".form-tab").forEach((b) => {
    b.onclick = () => {
      state.activeFormId = b.getAttribute("data-id");
      state.formFieldIndex = 0;
      state.formReview = false;
      render();
    };
  });

  const formInput = document.getElementById("form-field-input");
  const form = FORMS.find((f) => f.id === state.activeFormId) || FORMS[0];
  if (formInput) {
    formInput.oninput = (e) => {
      state.formAnswers[form.fields[state.formFieldIndex].id] = e.target.value;
    };
  }
  const formSpeakQ = document.getElementById("form-speak-q");
  if (formSpeakQ) {
    formSpeakQ.onclick = () => {
      const field = form.fields[state.formFieldIndex];
      speakText(`${field.title[state.language] || field.title.en}. ${field.help}`);
    };
  }
  const formVoiceBtn = document.getElementById("form-voice-btn");
  if (formVoiceBtn) {
    formVoiceBtn.onclick = () =>
      startSpeechInput((txt) => {
        state.formAnswers[form.fields[state.formFieldIndex].id] = txt;
      });
  }
  const formPrev = document.getElementById("form-prev-btn");
  if (formPrev) formPrev.onclick = () => { if (state.formFieldIndex > 0) { state.formFieldIndex--; render(); } };
  const formNext = document.getElementById("form-next-btn");
  if (formNext) {
    formNext.onclick = () => {
      if (state.formFieldIndex < form.fields.length - 1) state.formFieldIndex++;
      else state.formReview = true;
      render();
    };
  }
  document.querySelectorAll(".edit-field-btn").forEach((b) => {
    b.onclick = () => { state.formFieldIndex = Number(b.getAttribute("data-idx")); state.formReview = false; render(); };
  });
  const copyDraft = document.getElementById("copy-draft-btn");
  if (copyDraft) {
    copyDraft.onclick = () => {
      const text = form.fields.map((f) => `${f.title.en}: ${state.formAnswers[f.id] || ""}`).join("\n");
      navigator.clipboard?.writeText(text);
      showToast("Application draft copied!");
    };
  }

  document.querySelectorAll(".doc-sample").forEach((b) => {
    b.onclick = () => {
      const doc = SAMPLE_DOCUMENTS.find((d) => d.id === b.getAttribute("data-id"));
      if (doc) { state.docResult = doc; state.docCustomText = doc.rawText; render(); }
    };
  });
  const docInput = document.getElementById("doc-custom-input");
  if (docInput) docInput.oninput = (e) => { state.docCustomText = e.target.value; };
  const analyzeDoc = document.getElementById("analyze-doc-btn");
  if (analyzeDoc) {
    analyzeDoc.onclick = () => {
      const raw = state.docCustomText.trim();
      if (!raw) { showToast("Paste document text or choose a sample circular."); return; }
      const lower = raw.toLowerCase();
      const summary = lower.includes("kyc") || lower.includes("kisan")
        ? "This document discusses farmer benefit verification (e-KYC). Keep your Aadhaar card ready and verify before the deadline."
        : lower.includes("scholarship")
        ? "This circular covers student scholarship verification. Gather your income and bonafide certificates before the deadline."
        : `Plain-language takeaway: ${raw.slice(0, 180)}...`;
      state.docResult = {
        id: "custom",
        title: "Analyzed Notice",
        rawText: raw,
        summary: { en: summary, mr: summary, hi: summary },
        actions: ["Check mentioned deadline", "Keep Aadhaar & supporting certificates ready"],
      };
      render();
    };
  }
  const speakDoc = document.getElementById("speak-doc-btn");
  if (speakDoc) speakDoc.onclick = () => speakText(state.docResult.summary[state.language] || state.docResult.summary.en);

  const vtEditor = document.getElementById("vt-editor");
  if (vtEditor) vtEditor.oninput = (e) => { state.dictationText = e.target.value; };
  const vtMic = document.getElementById("vt-mic-btn");
  if (vtMic) vtMic.onclick = () => startSpeechInput((txt) => { state.dictationText = (state.dictationText + " " + txt).trim(); });
  document.querySelectorAll(".vt-punct").forEach((b) => {
    b.onclick = () => { state.dictationText += b.getAttribute("data-p"); render(); };
  });
  const vtUndo = document.getElementById("vt-undo-btn");
  if (vtUndo) vtUndo.onclick = () => { state.dictationText = state.dictationText.trim().split(/\s+/).slice(0, -1).join(" "); render(); };
  const vtCopy = document.getElementById("vt-copy-btn");
  if (vtCopy) vtCopy.onclick = () => { navigator.clipboard?.writeText(state.dictationText); showToast("Dictation copied!"); };
  const vtClear = document.getElementById("vt-clear-btn");
  if (vtClear) vtClear.onclick = () => { state.dictationText = ""; render(); };
  const vtRead = document.getElementById("vt-read-btn");
  if (vtRead) vtRead.onclick = () => speakText(state.dictationText || "Nothing typed yet.");

  const muteBtn = document.getElementById("privacy-mute-btn");
  if (muteBtn) muteBtn.onclick = () => { state.micMuted = !state.micMuted; render(); };
  const revealBtn = document.getElementById("privacy-reveal-btn");
  if (revealBtn) revealBtn.onclick = () => { state.otpRevealed = !state.otpRevealed; render(); };
  const otpShieldBtn = document.getElementById("toggle-otp-shield");
  if (otpShieldBtn) otpShieldBtn.onclick = () => { state.otpShield = !state.otpShield; render(); };
  const privModeBtn = document.getElementById("toggle-private-mode");
  if (privModeBtn) privModeBtn.onclick = () => { state.privateMode = !state.privateMode; render(); };
  const wipeBtn = document.getElementById("wipe-session-btn");
  if (wipeBtn) {
    wipeBtn.onclick = () => {
      state.formAnswers = {};
      state.dictationText = "";
      state.messages = [{ sender: "bot", text: "Session cleared safely. Ask a new question anytime." }];
      showToast("All session data erased.");
      render();
    };
  }
}

async function init() {
  document.getElementById("back-btn").onclick = () => navigate("home");
  document.getElementById("privacy-quick-btn").onclick = () => navigate("privacy");
  document.getElementById("mode-toggle-btn").onclick = () => {
    state.mode = state.mode === "voice" ? "typing" : "voice";
    navigate("assistant");
  };
  document.getElementById("language-select").onchange = (e) => {
    state.language = e.target.value;
    render();
  };
  document.querySelectorAll(".nav-item").forEach((btn) => {
    btn.onclick = () => navigate(btn.getAttribute("data-screen"));
  });

  try {
    const res = await fetch("/api/status");
    const status = await res.json();
    document.getElementById("env-status-line").textContent = `Port ${status.port} • Multilingual Prototype`;
    document.getElementById("key-status-text").textContent = status.message;
    document.getElementById("key-status-pill").textContent = status.geminiKeySet ? "Cloud AI" : "Offline Ready";
  } catch {
    document.getElementById("env-status-line").textContent = "Offline Mode";
  }

  render();
}

init();
