package com.example.data.repository

import com.example.data.model.Scheme
import com.example.data.model.SchemeCategory

object SchemeRepository {

    val allSchemes: List<Scheme> = listOf(
        // 1. Farmer: PM-KISAN
        Scheme(
            id = "pm_kisan",
            nameEn = "PM-KISAN (Pradhan Mantri Kisan Samman Nidhi)",
            nameHi = "प्रधानमंत्री किसान सम्मान निधि (PM-KISAN)",
            nameMr = "पंतप्रधान किसान सन्मान निधी (PM-KISAN)",
            category = SchemeCategory.FARMER,
            summaryEn = "Provides ₹6,000 per year directly into bank accounts of landholding farmer families in 3 equal installments of ₹2,000.",
            summaryHi = "भूमिधारक किसान परिवारों को ₹6,000 प्रति वर्ष तीन समान किस्तों (₹2,000 प्रत्येक) में सीधे बैंक खाते में प्रदान करता है।",
            summaryMr = "जमीनधारक शेतकरी कुटुंबांना दरवर्षी ₹६,००० तीन समान हप्त्यांमध्ये (प्रत्येकी ₹२,०००) थेट बँक खात्यात दिले जातात.",
            beneficiariesEn = "Small and marginal farmers holding cultivable land in their names.",
            beneficiariesHi = "छोटे और सीमांत किसान जिनके नाम पर कृषि योग्य भूमि पंजीकृत है।",
            beneficiariesMr = "ज्यांच्या नावावर शेतीजमीन आहे असे सर्व लहान व सीमांत शेतकरी.",
            eligibilityEn = listOf(
                "Landholder farmer family with cultivable land record",
                "Aadhaar card mandatory",
                "Active bank account linked with Aadhaar & NPCI (DBT enabled)",
                "Exclusions: Institutional landholders, tax payers, constitutional post holders"
            ),
            eligibilityHi = listOf(
                "कृषि योग्य भूमि का स्वामित्व रखने वाला किसान परिवार",
                "आधार कार्ड अनिवार्य है",
                "आधार और NPCI से जुड़ा सक्रिय बैंक खाता (DBT सक्षम)",
                "आयकर दाता एवं संवैधानिक पदधारक पात्र नहीं हैं"
            ),
            eligibilityMr = listOf(
                "नावावर शेतजमीन असलेला शेतकरी परिवार",
                "आधार कार्ड अनिवार्य",
                "आधार आणि NPCI शी जोडलेले सक्रिय बँक खाते (DBT सुरू)",
                "आयकर भरणारे किंवा घटनात्मक पद धारण केलेले व्यक्ती अपात्र"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card",
                "Land ownership proof (7/12 extract / Khatauni / Jamabandi)",
                "Aadhaar-seeded Bank Passbook with IFSC",
                "Active mobile number linked with Aadhaar for e-KYC"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "जमीन का मालिकाना हक (खतौनी / 7/12 उतारा)",
                "आधार से जुड़ी बैंक पासबुक एवं IFSC कोड",
                "ई-केवाईसी के लिए आधार से जुड़ा मोबाइल नंबर"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "जमिनीचा ७/१२ उतारा व ८-अ दाखला",
                "आधार लिंक असलेले बँक पासबुक व IFSC",
                "ई-केवायसीसाठी आधार लिंक मोबाईल क्रमांक"
            ),
            procedureEn = "Step 1: Visit pmkisan.gov.in > Farmers Corner > New Farmer Registration. Step 2: Enter Aadhaar & State. Step 3: Fill land details and bank account. Step 4: Complete biometric/OTP e-KYC.",
            procedureHi = "चरण 1: pmkisan.gov.in पर जाएं > न्यू फार्मर रजिस्ट्रेशन चुनें। चरण 2: आधार व राज्य दर्ज करें। चरण 3: जमीन और बैंक विवरण भरें। चरण 4: ओटीपी या बायोमेट्रिक से e-KYC पूरा करें।",
            procedureMr = "पायरी १: pmkisan.gov.in वर जाऊन New Farmer Registration निवडा. पायरी २: आधार व राज्य टाका. पायरी ३: शेतजमीन व बँक माहिती भरा. पायरी ४: ओटीपीने ई-केवायसी पूर्ण करा.",
            benefitsEn = "₹6,000 per annum paid directly to bank in 3 installments (April-July, Aug-Nov, Dec-March).",
            benefitsHi = "₹6,000 प्रति वर्ष 3 समान किस्तों में सीधे बैंक खाते में अंतरित।",
            benefitsMr = "दरवर्षी ₹६,००० थेट बँक खात्यात तीन हप्त्यांत जमा होतात.",
            officialWebsite = "https://pmkisan.gov.in",
            officialSource = "Ministry of Agriculture & Farmers Welfare, Govt of India"
        ),

        // 2. Farmer: PM Fasal Bima Yojana
        Scheme(
            id = "pmfby",
            nameEn = "PM Fasal Bima Yojana (PMFBY)",
            nameHi = "प्रधानमंत्री फसल बीमा योजना (PMFBY)",
            nameMr = "पंतप्रधान पीक विमा योजना (PMFBY)",
            category = SchemeCategory.FARMER,
            summaryEn = "Comprehensive crop insurance shield against non-preventable natural risks from pre-sowing to post-harvest at ultra-low farmer premium (1.5% - 2%).",
            summaryHi = "प्राकृतिक आपदाओं, कीटों और रोगों से फसल के नुकसान पर अत्यंत कम प्रीमियम (1.5% से 2%) पर व्यापक सुरक्षा।",
            summaryMr = "नैसर्गिक आपत्ती, अवकाळी पाऊस किंवा दुष्काळामुळे होणाऱ्या पीक नुकसानीवर केवळ १.५% ते २% नाममात्र प्रीमियमवर पूर्ण विमा संरक्षण.",
            beneficiariesEn = "All farmers including sharecroppers and tenant farmers growing notified crops.",
            beneficiariesHi = "अधिसूचित फसलें उगाने वाले सभी किसान, बटाईदार और काश्तकार।",
            beneficiariesMr = "अधिसूचित पिके घेणारे सर्व शेतकरी, कुळ आणि भाडेकरू शेतकरी.",
            eligibilityEn = listOf(
                "Farmer growing notified crops in notified area",
                "Incurred crop sowing, standing crop damage, or post-harvest loss",
                "Timely enrollment before cutoff date for Kharif/Rabi seasons"
            ),
            eligibilityHi = listOf(
                "अधिसूचित क्षेत्र में अधिसूचित फसल उगाने वाले किसान",
                "खरीफ या रबी मौसम की अंतिम तिथि से पूर्व आवेदन",
                "फसल बुवाई या प्राकृतिक आपदा से नुकसान की स्थिति"
            ),
            eligibilityMr = listOf(
                "अधिसूचित क्षेत्रातील अधिसूचित पिके घेणारे शेतकरी",
                "खरीप किंवा रब्बी हंगामाच्या मुदतीपूर्वी अर्ज",
                "नैसर्गिक आपत्तीमुळे पिकांचे नुकसान झाल्यास ७२ तासांत सूचना देणे"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card",
                "Land 7/12 Record / Sowing Certificate (Pik Pera)",
                "Bank Account Passbook",
                "Crop Sowing Self-declaration"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "खतौनी / जमीन का दस्तावेज / बुवाई प्रमाण पत्र",
                "बैंक खाता पासबुक",
                "फसल बुवाई का स्व-घोषणा पत्र"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "७/१२ उतारा व पीक पेरा नोंद",
                "बँक पासबुक झेरॉक्स",
                "पीक पेरणीचे स्वयंघोषणापत्र"
            ),
            procedureEn = "Apply via pmfby.gov.in or nearest Common Service Centre (CSC) or bank branch before season cutoff date.",
            procedureHi = "pmfby.gov.in पोर्टल पर जाएं या नजदीकी सीएससी (CSC) या बैंक शाखा से आवेदन करें।",
            procedureMr = "pmfby.gov.in पोर्टलवर जाऊन किंवा जवळच्या महा-ई-सेवा केंद्र / सीएससी केंद्रावर अर्ज करा.",
            benefitsEn = "Financial payout for yield losses, localized calamities, prevented sowing, and post-harvest cyclone damage.",
            benefitsHi = "फसल नुकसान पर बीमा दावा राशि सीधे बैंक खाते में भुगतान।",
            benefitsMr = "पीक नुकसान झाल्यास थेट बँक खात्यात विमा भरपाई रक्कम जमा.",
            officialWebsite = "https://pmfby.gov.in",
            officialSource = "Department of Agriculture & Farmers Welfare, Govt of India"
        ),

        // 3. Student: National Scholarship Portal (NSP)
        Scheme(
            id = "nsp_scholarship",
            nameEn = "National Scholarship Portal (NSP) - Pre & Post Matric Scholarships",
            nameHi = "राष्ट्रीय छात्रवृत्ति पोर्टल (NSP) - प्री एवं पोस्ट मैट्रिक छात्रवृत्ति",
            nameMr = "राष्ट्रीय शिष्यवृत्ती पोर्टल (NSP) - पूर्व व उत्तर मॅट्रिक शिष्यवृत्ती",
            category = SchemeCategory.STUDENT,
            summaryEn = "Single digital platform providing central and state scholarships for school, college, technical, and university students.",
            summaryHi = "स्कूल, कॉलेज और उच्च शिक्षा के छात्रों के लिए केंद्र और राज्य सरकार की सभी छात्रवृत्तियों का एकीकृत मंच।",
            summaryMr = "शाळा, महाविद्यालय आणि उच्च शिक्षणातील विद्यार्थ्यांसाठी केंद्र आणि राज्य शासनाच्या शिष्यवृत्तींचा अधिकृत मंच.",
            beneficiariesEn = "Students from Class 1 to Ph.D. level belonging to SC/ST/OBC/Minority/General-EWS categories.",
            beneficiariesHi = "कक्षा 1 से लेकर पीएचडी तक के एससी, एसटी, ओबीसी, अल्पसंख्यक और ईडब्ल्यूएस श्रेणी के छात्र।",
            beneficiariesMr = "इयत्ता १ ली ते पदव्युत्तर/पीएचडी पर्यंतचे अनुसूचित जाती, जमाती, ओबीसी, अल्पसंख्याक व ईडब्ल्यूएस विद्यार्थी.",
            eligibilityEn = listOf(
                "Enrolled in recognized school, college, or university",
                "Minimum 50% marks in previous final examination",
                "Family annual income below ₹2.5 Lakhs (or specified scheme cap)",
                "One scholarship per student per academic year"
            ),
            eligibilityHi = listOf(
                "मान्यता प्राप्त संस्थान में नियमित रूप से अध्ययनरत",
                "पिछली कक्षा में न्यूनतम 50% अंक",
                "पारिवारिक वार्षिक आय ₹2.5 लाख से कम (योजना अनुसार)",
                "एक छात्र के लिए केवल एक छात्रवृत्ति अनुमत"
            ),
            eligibilityMr = listOf(
                "मान्यताप्राप्त शाळा किंवा महाविद्यालयात नियमित प्रवेश",
                "मागील परीक्षेत किमान ५०% गुण",
                "कुटुंबाचे वार्षिक उत्पन्न ₹२.५ लाखांपेक्षा कमी",
                "एका वर्षात एका विद्यार्थ्याला एकच शिष्यवृत्ती अनुज्ञेय"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card or Aadhaar Enrollment slip",
                "Previous year mark sheet / Grade card",
                "Current year College/School Fee receipt & Bonafide certificate",
                "Competent Authority Income Certificate",
                "Caste / Minority Certificate (if applicable)",
                "Bank Account Passbook in student's name"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "पिछली कक्षा की अंकतालिका",
                "चालू वर्ष की फीस रसीद और बोनाफाइड प्रमाणपत्र",
                "तहसीलदार द्वारा जारी आय प्रमाण पत्र",
                "जाति या अल्पसंख्यक प्रमाण पत्र",
                "छात्र के नाम पर बैंक पासबुक"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "मागील वर्षाची गुणपत्रिका",
                "चालू वर्षाची फी पावती व बोनाफाईड प्रमाणपत्र",
                "सक्षम अधिकाऱ्याचा उत्पन्नाचा दाखला",
                "जात किंवा अल्पसंख्याक प्रमाणपत्र",
                "विद्यार्थ्याच्या नावाचे बँक पासबुक"
            ),
            procedureEn = "Register on scholarships.gov.in using Aadhaar/OTR. Complete profile, select applicable scheme, upload docs, and submit for institute verification.",
            procedureHi = "scholarships.gov.in पर OTR से पंजीकरण करें, उपयुक्त योजना चुनें, दस्तावेज अपलोड करें और संस्थान सत्यापन हेतु जमा करें।",
            procedureMr = "scholarships.gov.in वर OTR द्वारे नोंदणी करा, योग्य शिष्यवृत्ती निवडा, कागदपत्रे अपलोड करा व कॉलेजकडून पडताळणी करून घ्या.",
            benefitsEn = "Direct tuition fee reimbursement and maintenance allowance ranging from ₹1,000 to ₹50,000+ per year via DBT.",
            benefitsHi = "ट्यूशन फीस प्रतिपूर्ति और ₹1,000 से ₹50,000+ तक का वार्षिक भत्ता सीधे बैंक खाते में।",
            benefitsMr = "शिकवणी फी परतावा आणि दरमहा शैक्षणिक निर्वाह भत्ता थेट बँक खात्यात.",
            officialWebsite = "https://scholarships.gov.in",
            officialSource = "Ministry of Electronics & IT / Ministry of Social Justice & MoE"
        ),

        // 4. Student: AICTE Pragati Scholarship for Girls
        Scheme(
            id = "aicte_pragati",
            nameEn = "AICTE Pragati Scholarship for Girl Students",
            nameHi = "एआईसीटीई प्रगति छात्रवृत्ति (बालिकाओं के लिए)",
            nameMr = "एआयसीटीई प्रगती शिष्यवृत्ती (मुलींसाठी)",
            category = SchemeCategory.STUDENT,
            summaryEn = "Provides ₹50,000 per year to girl students admitted to technical degree or diploma courses in AICTE approved institutions.",
            summaryHi = "एआईसीटीई मान्यता प्राप्त संस्थानों में तकनीकी डिग्री या डिप्लोमा में प्रवेश लेने वाली छात्राओं को ₹50,000 प्रति वर्ष।",
            summaryMr = "एआयसीटीई मान्यताप्राप्त अभियांत्रिकी व पदविका (डिप्लोमा) मध्ये शिक्षण घेणाऱ्या मुलींना दरवर्षी ₹५०,००० ची आर्थिक मदत.",
            beneficiariesEn = "Girl students admitted in 1st year or 2nd year (lateral entry) of technical degree/diploma courses.",
            beneficiariesHi = "तकनीकी डिग्री या डिप्लोमा के प्रथम वर्ष या द्वितीय वर्ष (लैटरल एंट्री) में प्रवेशित छात्राएं।",
            beneficiariesMr = "इंजिनिअरिंग किंवा डिप्लोमा अभ्यासक्रमाच्या प्रथम किंवा द्वितीय वर्षात प्रवेश घेतलेल्या विद्यार्थिनी.",
            eligibilityEn = listOf(
                "Maximum 2 girl children per family",
                "Family annual income not more than ₹8 Lakh per annum",
                "Admitted to AICTE approved technical institution via centralized admission"
            ),
            eligibilityHi = listOf(
                "प्रति परिवार अधिकतम 2 छात्राएं",
                "पारिवारिक वार्षिक आय ₹8 लाख से अधिक न हो",
                "केंद्रीय प्रवेश प्रक्रिया द्वारा मान्यता प्राप्त संस्थान में प्रवेश"
            ),
            eligibilityMr = listOf(
                "एका कुटुंबातील कमाल २ मुली",
                "कुटुंबाचे वार्षिक उत्पन्न ₹८ लाखांपेक्षा कमी",
                "केंद्रीभूत प्रवेश प्रक्रियेतून (CAP) तांत्रिक अभ्यासक्रमात प्रवेश"
            ),
            requiredDocumentsEn = listOf(
                "Class 10th & 12th / Diploma Marksheets",
                "Allotment letter for admission",
                "Income Certificate issued by Tehsildar/SDM",
                "Tuition fee receipt",
                "Aadhaar card & Student bank passbook"
            ),
            requiredDocumentsHi = listOf(
                "10वीं, 12वीं या डिप्लोमा अंकतालिका",
                "संस्थान प्रवेश आवंटन पत्र",
                "सक्षम अधिकारी द्वारा आय प्रमाणपत्र (8 लाख से कम)",
                "फीस रसीद और आधार कार्ड",
                "छात्रा का बैंक पासबुक"
            ),
            requiredDocumentsMr = listOf(
                "१० वी, १२ वी किंवा डिप्लोमा गुणपत्रिका",
                "महाविद्यालय प्रवेश वाटप पत्र (Allotment Letter)",
                "तहसीलदारांचा उत्पन्नाचा दाखला",
                "कॉलेज फी पावती आणि आधार कार्ड",
                "विद्यार्थिनीचे बँक पासबुक"
            ),
            procedureEn = "Apply through National Scholarship Portal (scholarships.gov.in) under AICTE schemes section.",
            procedureHi = "राष्ट्रीय छात्रवृत्ति पोर्टल (NSP) पर एआईसीटीई योजना अनुभाग के तहत ऑनलाइन आवेदन करें।",
            procedureMr = "नॅशनल स्कॉलरशिप पोर्टलवर AICTE विभागात जाऊन ऑनलाईन अर्ज सादर करा.",
            benefitsEn = "₹50,000 per year of study for college fee, computer purchase, books, and competitive exam fees.",
            benefitsHi = "₹50,000 प्रति वर्ष अध्ययन अवधि तक कॉलेज फीस, किताबें व लैपटॉप हेतु।",
            benefitsMr = "अभ्यासक्रमाच्या प्रत्येक वर्षासाठी ₹५०,००० थेट खात्यात जमा.",
            officialWebsite = "https://www.aicte-india.org",
            officialSource = "All India Council for Technical Education (AICTE)"
        ),

        // 5. Senior Citizen: Indira Gandhi National Old Age Pension
        Scheme(
            id = "ignoaps",
            nameEn = "Indira Gandhi National Old Age Pension Scheme (IGNOAPS)",
            nameHi = "इंदिरा गांधी राष्ट्रीय वृद्धावस्था पेंशन योजना (IGNOAPS)",
            nameMr = "इंदिरा गांधी राष्ट्रीय वृद्धापकाळ निवृत्तीवेतन योजना",
            category = SchemeCategory.SENIOR_CITIZEN,
            summaryEn = "Monthly pension support for senior citizens aged 60 and above living below the poverty line (BPL).",
            summaryHi = "गरीबी रेखा से नीचे (BPL) रहने वाले 60 वर्ष या अधिक आयु के वरिष्ठ नागरिकों के लिए मासिक पेंशन सहायता।",
            summaryMr = "दारिद्र्यरेषेखालील (BPL) ६० वर्षे किंवा त्याहून अधिक वयाच्या ज्येष्ठ नागरिकांना दरमहा आर्थिक निवृत्तीवेतन.",
            beneficiariesEn = "Senior citizens aged 60+ belonging to destitute or BPL families.",
            beneficiariesHi = "60 वर्ष या उससे अधिक आयु के बीपीएल परिवार के वृद्ध नागरिक।",
            beneficiariesMr = "६० वर्षे व त्यावरील दारिद्र्यरेषेखालील वृद्ध नागरिक.",
            eligibilityEn = listOf(
                "Applicant age must be 60 years or above",
                "Family must be registered in the official BPL list",
                "Must not be receiving another government retirement pension"
            ),
            eligibilityHi = listOf(
                "आयु 60 वर्ष या उससे अधिक होनी चाहिए",
                "परिवार बीपीएल (गरीबी रेखा से नीचे) सूची में शामिल होना चाहिए",
                "अन्य कोई सरकारी पेंशन प्राप्त न हो"
            ),
            eligibilityMr = listOf(
                "वय किमान ६० वर्षे पूर्ण असणे आवश्यक",
                "कुटुंब दारिद्र्यरेषेखालील (BPL) यादीत असणे आवश्यक",
                "शासकीय सेवेतील निवृत्तीवेतन नसलेले वृद्ध"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card / Voter ID for age proof",
                "BPL Ration Card or BPL Certificate",
                "Bank Passbook linked with Aadhaar",
                "Passport size photograph"
            ),
            requiredDocumentsHi = listOf(
                "आयु प्रमाण पत्र / आधार कार्ड / वोटर आईडी",
                "बीपीएल राशन कार्ड या बीपीएल प्रमाण पत्र",
                "आधार से जुड़ा बैंक पासबुक",
                "पासपोर्ट आकार का फोटो"
            ),
            requiredDocumentsMr = listOf(
                "वयाचा पुरावा (आधार कार्ड / मतदान ओळखपत्र)",
                "बीपीएल रेशन कार्ड किंवा बीपीएल दाखला",
                "आधार संलग्न बँक पासबुक",
                "पासपोर्ट आकाराचा फोटो"
            ),
            procedureEn = "Submit physical application form at Gram Panchayat / Block Development Office / Tehsildar or apply through state social welfare portals.",
            procedureHi = "ग्राम पंचायत, ब्लॉक विकास कार्यालय (BDO) या तहसील कार्यालय में आवेदन जमा करें अथवा राज्य कल्याण पोर्टल पर आवेदन करें।",
            procedureMr = "ग्रामपंचायत, पंचायत समिती किंवा तहसील कार्यालयात अर्ज सादर करा अथवा राज्य शासनाच्या महाडीबीटी पोर्टलवर ऑनलाईन भरा.",
            benefitsEn = "Monthly cash pension transferred directly into bank account (State top-ups typically range from ₹1,000 to ₹2,500/month).",
            benefitsHi = "मासिक पेंशन सीधे बैंक खाते में (राज्य अंशदान सहित ₹1,000 से ₹2,500/माह)।",
            benefitsMr = "दरमहा खात्यात पेन्शन जमा (राज्याच्या अनुदानासह ₹१,००० ते ₹२,५०० दरमहा).",
            officialWebsite = "https://nsap.nic.in",
            officialSource = "Ministry of Rural Development, Govt of India"
        ),

        // 6. Senior Citizen: Rashtriya Vayoshri Yojana
        Scheme(
            id = "vayoshri_yojana",
            nameEn = "Rashtriya Vayoshri Yojana (RVY)",
            nameHi = "राष्ट्रीय वयोश्री योजना (RVY)",
            nameMr = "राष्ट्रीय वयोश्री योजना",
            category = SchemeCategory.SENIOR_CITIZEN,
            summaryEn = "Provides free physical aids and assisted living devices (hearing aids, wheelchairs, walkers, spectacles, dentures) for senior citizens from BPL category.",
            summaryHi = "बीपीएल श्रेणी के वरिष्ठ नागरिकों को निशुल्क सहायक उपकरण (श्रवण यंत्र, व्हीलचेयर, चश्मा, कृत्रिम दांत, वॉकर) प्रदान किए जाते हैं।",
            summaryMr = "ज्येष्ठ नागरिकांना मोफत श्रवणयंत्र, व्हीलचेअर, काठी, चष्मा, दात यांसारखी सहाय्यक उपकरणे मोफत दिली जातात.",
            beneficiariesEn = "Senior citizens aged 60+ suffering from age-related disabilities or infirmities with monthly income under ₹15,000 or BPL card.",
            beneficiariesHi = "आयु संबंधी अक्षमताओं से ग्रस्त 60 वर्ष या अधिक उम्र के बीपीएल वृद्ध।",
            beneficiariesMr = "वयोमानानुसार अंधत्व, कर्णबधिरता किंवा चालण्यात त्रास असणारे ६० वर्षांवरील गरजू ज्येष्ठ नागरिक.",
            eligibilityEn = listOf(
                "Age 60 years or above",
                "Possession of BPL card or monthly income under ₹15,000",
                "Medical certificate of age-related impairment from government doctor"
            ),
            eligibilityHi = listOf(
                "आयु 60 वर्ष या अधिक",
                "बीपीएल राशन कार्ड या ₹15,000 से कम मासिक आय",
                "सरकारी डॉक्टर द्वारा जारी अक्षमता/उपकरण आवश्यकता प्रमाण पत्र"
            ),
            eligibilityMr = listOf(
                "वय ६० वर्षे किंवा जास्त",
                "बीपीएल रेशन कार्ड किंवा १५ हजार रुपयांपेक्षा कमी मासिक उत्पन्न",
                "सरकारी वैद्यकीय अधिकाऱ्याचे तपासणी प्रमाणपत्र"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card",
                "BPL Ration Card / Income Certificate",
                "Medical Assessment Certificate from District Hospital / ALIMCO camp",
                "Passport size photograph"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "बीपीएल राशन कार्ड या आय प्रमाण पत्र",
                "जिला अस्पताल या अलिम्को (ALIMCO) शिविर का चिकित्सा प्रमाण पत्र",
                "पासपोर्ट साइज फोटो"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "बीपीएल रेशन कार्ड किंवा उत्पन्नाचा दाखला",
                "जिल्हा रुग्णालय किंवा अलिम्को शिबिराचे वैद्यकीय तपासणी पत्र",
                "पासपोर्ट साईझ फोटो"
            ),
            procedureEn = "Register at District Social Welfare Office or attend designated ALIMCO assessment camps organized in district.",
            procedureHi = "जिला समाज कल्याण अधिकारी कार्यालय में पंजीकरण करें अथवा जिले में आयोजित अलिम्को जांच शिविर में जाएं।",
            procedureMr = "जिल्हा समाजकल्याण कार्यालयात नोंदणी करा किंवा आयोजित शिबिरामध्ये तपासणी करून लाभ घ्या.",
            benefitsEn = "Free custom-fitted assistive living devices (Wheelchairs, Hearing Aids, Walking sticks, Tripods, Artificial Dentures, Spectacles).",
            benefitsHi = "निशुल्क व्हीलचेयर, श्रवण यंत्र, वॉकर, चश्मा, दांत और अन्य सहायक उपकरण।",
            benefitsMr = "मोफत व्हीलचेअर, ऐकण्याचे मशिन, काठी, चष्मे आणि आवश्यक साधने मिळतात.",
            officialWebsite = "https://socialjustice.gov.in",
            officialSource = "Ministry of Social Justice and Empowerment / ALIMCO"
        ),

        // 7. Women & Girls: Sukanya Samriddhi Yojana
        Scheme(
            id = "sukanya_samriddhi",
            nameEn = "Sukanya Samriddhi Yojana (SSY)",
            nameHi = "सुकन्या समृद्धि योजना (SSY)",
            nameMr = "सुकन्या समृद्धी योजना",
            category = SchemeCategory.WOMEN_GIRLS,
            summaryEn = "High-interest government backed small savings scheme for girl children with 8.2% annual interest and Section 80C tax exemption.",
            summaryHi = "बेटियों के उज्ज्वल भविष्य और शिक्षा हेतु 8.2% उच्चतम ब्याज दर और कर छूट वाली सरकारी बचत योजना।",
            summaryMr = "मुलींच्या उच्च शिक्षण आणि विवाहासाठी सर्वोच्च ८.२% व्याजदर देणारी व करमुक्त केंद्र सरकारची अल्पबचत योजना.",
            beneficiariesEn = "Girl children below 10 years of age through their parents/legal guardians.",
            beneficiariesHi = "10 वर्ष से कम उम्र की बेटियां (माता-पिता या अभिभावक के माध्यम से)।",
            beneficiariesMr = "१० वर्षांपेक्षा कमी वय असलेल्या मुली (पालकांच्या खात्याद्वारे).",
            eligibilityEn = listOf(
                "Account can be opened from girl child birth up to 10 years of age",
                "Maximum 2 accounts per family (allowed for twins/triplets)",
                "Minimum deposit ₹250 per year, maximum ₹1.5 Lakh per year"
            ),
            eligibilityHi = listOf(
                "जन्म से लेकर 10 वर्ष की आयु तक खाता खोला जा सकता है",
                "एक परिवार में अधिकतम दो बेटियों के लिए खाता",
                "न्यूनतम जमा ₹250 और अधिकतम ₹1.5 लाख प्रति वर्ष"
            ),
            eligibilityMr = listOf(
                "मुलीच्या जन्मापासून ते वयाच्या १० व्या वर्षापर्यंत खाते उघडता येते",
                "एका कुटुंबात कमाल २ मुलींसाठी खाते उघडता येते",
                "किमान ₹२५० व कमाल ₹१.५ लाख दरवर्षी जमा करता येतात"
            ),
            requiredDocumentsEn = listOf(
                "Birth Certificate of the girl child",
                "Identity and Address Proof of parent/guardian (Aadhaar / Voter ID / PAN)",
                "Passport size photos of parent and child"
            ),
            requiredDocumentsHi = listOf(
                "बालिका का जन्म प्रमाण पत्र",
                "माता-पिता/अभिभावक का आधार कार्ड और पैन कार्ड",
                "अभिभावक और बेटी की पासपोर्ट साइज फोटो"
            ),
            requiredDocumentsMr = listOf(
                "मुलीचा अधिकृत जन्म दाखला",
                "पालकांचे आधार कार्ड व पॅन कार्ड",
                "पालक व मुलीचे पासपोर्ट फोटो"
            ),
            procedureEn = "Open account at any Post Office or authorized commercial bank branch by submitting SSY opening form.",
            procedureHi = "किसी भी डाकघर (Post Office) या बैंक शाखा में जाकर सुकन्या खाता फॉर्म भरें।",
            procedureMr = "कोणत्याही पोस्ट ऑफिस किंवा राष्ट्रीयकृत बँकेच्या शाखेत जाऊन सुकन्या समृद्धी अर्ज सादर करा.",
            benefitsEn = "Highest guaranteed government interest (currently 8.2%), 100% tax-free maturity amount when the girl turns 21.",
            benefitsHi = "8.2% गारंटीड ब्याज, बेटी के 21 वर्ष की होने पर पूर्णतः करमुक्त मैच्योरिटी राशि।",
            benefitsMr = "८.२% हमीशीर व्याज, मुलगी २१ वर्षांची झाल्यावर संपूर्ण रक्कम करमुक्त मिळते.",
            officialWebsite = "https://www.indiapost.gov.in",
            officialSource = "Department of Posts / Ministry of Finance, Govt of India"
        ),

        // 8. Women: PM Ujjwala Yojana
        Scheme(
            id = "pm_ujjwala",
            nameEn = "Pradhan Mantri Ujjwala Yojana (PMUY 2.0)",
            nameHi = "प्रधानमंत्री उज्ज्वला योजना 2.0",
            nameMr = "पंतप्रधान उज्ज्वला योजना २.०",
            category = SchemeCategory.WOMEN_GIRLS,
            summaryEn = "Provides deposit-free LPG gas connections with a free first cylinder and stove to adult women from poor households.",
            summaryHi = "गरीब परिवारों की वयस्क महिलाओं को बिना किसी जमा राशि के मुफ्त एलपीजी गैस कनेक्शन, पहला सिलेंडर और चूल्हा।",
            summaryMr = "ग्रामीण व गरीब घरातील महिलांना मोफत गॅस कनेक्शन, पहिला भरलेला सिलिंडर आणि मोफत शेगडी दिली जाते.",
            beneficiariesEn = "Adult women belonging to SC/ST, PMAY, Antyodaya (AAY), forest dwellers, or BPL households without an existing LPG connection.",
            beneficiariesHi = "एससी, एसटी, अति-गरीब (AAY) या बीपीएल परिवार की 18 वर्ष से अधिक उम्र की महिलाएं।",
            beneficiariesMr = "१८ वर्षांवरील दारिद्र्यरेषेखालील (BPL) कुटुंबातील महिला ज्यांच्या घरी गॅस कनेक्शन नाही.",
            eligibilityEn = listOf(
                "Applicant must be an adult woman (18+ years)",
                "No existing LPG connection in the same household",
                "Must belong to poor household (BPL/Ration card verification)"
            ),
            eligibilityHi = listOf(
                "आवेदक महिला की आयु न्यूनतम 18 वर्ष होनी चाहिए",
                "घर में पहले से कोई एलपीजी कनेक्शन न हो",
                "बीपीएल या राशन कार्ड सत्यापन आवश्यक"
            ),
            eligibilityMr = listOf(
                "अर्जदार महिलेचे वय १८ वर्षे पूर्ण असणे आवश्यक",
                "कुटुंबात आधीचे कोणतेही गॅस कनेक्शन नसावे",
                "रेशन कार्ड व दारिद्र्यरेषेखालील पुरावा"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card of applicant and adult family members",
                "Ration Card showing family composition",
                "Bank Passbook with IFSC (linked with Aadhaar for subsidy)",
                "Address proof / Self-declaration for migrant workers"
            ),
            requiredDocumentsHi = listOf(
                "महिला और परिवार के सभी वयस्कों का आधार कार्ड",
                "राशन कार्ड (परिवार के सदस्यों के नाम सहित)",
                "सब्सिडी हेतु आधार लिंक बैंक पासबुक",
                "निवास प्रमाण पत्र या प्रवासी स्व-घोषणा"
            ),
            requiredDocumentsMr = listOf(
                "अर्जदार महिला व घरातील सदस्यांचे आधार कार्ड",
                "रेशन कार्ड (कुटुंबाच्या नोंदीसह)",
                "सब्सिडी मिळण्यासाठी बँक पासबुक",
                "रहिवासी पुरावा"
            ),
            procedureEn = "Apply online at pmuy.gov.in or submit application form at nearest LPG distributor (Indane, Bharat Gas, HP Gas).",
            procedureHi = "pmuy.gov.in पर ऑनलाइन आवेदन करें या नजदीकी गैस वितरक (Indane, Bharat, HP) के पास फॉर्म जमा करें।",
            procedureMr = "pmuy.gov.in वर ऑनलाईन अर्ज करा किंवा जवळच्या गॅस एजन्सीकडे (Indane/Bharat/HP) कागदपत्रे जमा करा.",
            benefitsEn = "Free LPG security deposit, free gas regulator, free pressure hose, free stove, and subsidized refill cylinder.",
            benefitsHi = "मुफ्त गैस कनेक्शन, मुफ्त चूल्हा, सुरक्षा पाइप और पहला सिलेंडर बिल्कुल फ्री।",
            benefitsMr = "मोफत गॅस जोडणी, मोफत शेगडी आणि अनुदानावर भरलेला सिलिंडर.",
            officialWebsite = "https://www.pmuy.gov.in",
            officialSource = "Ministry of Petroleum and Natural Gas, Govt of India"
        ),

        // 9. Disability: Unique Disability ID (UDID) & ADIP
        Scheme(
            id = "udid_adip",
            nameEn = "Unique Disability ID (UDID) & ADIP Assistance Scheme",
            nameHi = "विशिष्ट दिव्यांगता पहचान पत्र (UDID) एवं एडिप सहायता योजना",
            nameMr = "युनिक दिव्यांग ओळखपत्र (UDID) व एडिप सहाय्यता योजना",
            category = SchemeCategory.DISABILITY,
            summaryEn = "National database card granting standardized disability certification, free medical assessment, and high-quality assistive aids.",
            summaryHi = "दिव्यांगजनों के लिए राष्ट्रव्यापी डिजिटल पहचान पत्र, सरकारी लाभों तक आसान पहुंच और मुफ्त आधुनिक सहायक उपकरण।",
            summaryMr = "दिव्यांग व्यक्तींसाठी राष्ट्रीय पातळीवरील डिजिटल ओळखपत्र व आधुनिक सहाय्यक साधने (श्रवणयंत्र, मोटराइज्ड ट्रायसिकल) मोफत मिळण्याची योजना.",
            beneficiariesEn = "Persons with Disabilities (PwD) with benchmark disability of 40% and above.",
            beneficiariesHi = "40% या उससे अधिक बेंचमार्क दिव्यांगता वाले सभी व्यक्ति।",
            beneficiariesMr = "किमान ४०% किंवा त्याहून अधिक दिव्यांगत्व असलेले व्यक्ती.",
            eligibilityEn = listOf(
                "Indian citizen with certified disability of 40% or more",
                "For free assistive devices under ADIP: Monthly income below ₹20,000 (100% subsidy)",
                "Medical board evaluation at district hospital"
            ),
            eligibilityHi = listOf(
                "40% या अधिक दिव्यांगता का प्रमाण",
                "एडिप उपकरण हेतु: मासिक आय ₹20,000 से कम (100% निशुल्क उपकरण)",
                "जिला अस्पताल के मेडिकल बोर्ड द्वारा जांच"
            ),
            eligibilityMr = listOf(
                "४०% किंवा त्यापेक्षा जास्त दिव्यांगत्वाचे वैद्यकीय प्रमाणपत्र",
                "मोफत साधनांसाठी: मासिक उत्पन्न ₹२०,००० पेक्षा कमी",
                "जिल्हा शल्यचिकित्सक मंडळाकडून तपासणी"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card",
                "Existing Disability Certificate (if available) or clinical records",
                "Income Certificate",
                "Recent passport photograph showing disability (where visible)"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "पुराना दिव्यांगता प्रमाण पत्र या अस्पताल का पर्चा",
                "आय प्रमाण पत्र (तहसीलदार द्वारा)",
                "दिव्यांगता दर्शाने वाली नवीनतम पासपोर्ट फोटो"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "उपलब्ध असल्यास जुने अपंगत्व प्रमाणपत्र",
                "उत्पन्नाचा दाखला",
                "दिव्यांगत्व दर्शवणारा स्पष्ट फोटो"
            ),
            procedureEn = "Apply online at swavlambancard.gov.in. Schedule medical appointment at District Civil Hospital. Receive digital UDID card and attend distribution camps.",
            procedureHi = "swavlambancard.gov.in पर ऑनलाइन आवेदन करें। जिला अस्पताल में जांच करवाएं। डिजिटल यूडीआईडी कार्ड प्राप्त करें।",
            procedureMr = "swavlambancard.gov.in वर ऑनलाईन नोंदणी करा. जिल्हा रुग्णालयात वैद्यकीय तपासणी करून UDID कार्ड मिळवा.",
            benefitsEn = "Universal recognition across all Indian states for railway/bus travel concessions, pensions, jobs, education quotas, and motorized tricycles.",
            benefitsHi = "रेलवे/बस में रियायत, आरक्षण, छात्रवृत्ति, मासिक दिव्यांग पेंशन और मोटराइज्ड तिपहिया साइकिल।",
            benefitsMr = "रेल्वे व एसटी बस प्रवासात सवलत, नोकरी व शिक्षणात आरक्षण, पेन्शन व मोफत तीनचाकी सायकल.",
            officialWebsite = "https://www.swavlambancard.gov.in",
            officialSource = "Department of Empowerment of Persons with Disabilities (DEPwD)"
        ),

        // 10. Employment: PM Kaushal Vikas Yojana (PMKVY 4.0)
        Scheme(
            id = "pmkvy",
            nameEn = "PM Kaushal Vikas Yojana (PMKVY 4.0 - Skill India)",
            nameHi = "प्रधानमंत्री कौशल विकास योजना 4.0 (स्किल इंडिया)",
            nameMr = "पंतप्रधान कौशल्य विकास योजना ४.० (स्किल इंडिया)",
            category = SchemeCategory.EMPLOYMENT,
            summaryEn = "Free industry-relevant skill training, certification, and placement assistance across sectors including AI, coding, solar, healthcare, and retail.",
            summaryHi = "युवाओं को उद्योग-उन्मुख निःशुल्क कौशल प्रशिक्षण, सरकारी प्रमाणपत्र और रोजगार सहायता।",
            summaryMr = "तरुणांना अत्याधुनिक तंत्रज्ञान, कृषी, सौर ऊर्जा आणि उद्योगांशी संबंधित मोफत कौशल्य प्रशिक्षण व नोकरीच्या संधी.",
            beneficiariesEn = "Unemployed youth, school/college dropouts, and job seekers aged 15 to 45.",
            beneficiariesHi = "15 से 45 वर्ष के बेरोजगार युवा और स्कूल/कॉलेज छोड़ने वाले छात्र।",
            beneficiariesMr = "१५ ते ४५ वयोगटातील बेरोजगार तरुण-तरुणी व शिक्षण अर्धवट सुटलेले विद्यार्थी.",
            eligibilityEn = listOf(
                "Age between 15 to 45 years",
                "Aadhaar card holder",
                "Indian citizen with basic educational readiness for the chosen job role"
            ),
            eligibilityHi = listOf(
                "आयु 15 से 45 वर्ष के बीच",
                "आधार कार्ड होना अनिवार्य",
                "चयनित कोर्स के अनुसार न्यूनतम शैक्षणिक योग्यता"
            ),
            eligibilityMr = listOf(
                "वय १५ ते ४५ वर्षांच्या दरम्यान",
                "आधार कार्ड असणे आवश्यक",
                "निवडलेल्या अभ्यासक्रमानुसार किमान शैक्षणिक पात्रता"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card",
                "Educational qualification certificates",
                "Bank account passbook for skill incentive",
                "Passport size photograph"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "अंतिम शैक्षणिक योग्यता प्रमाण पत्र",
                "बैंक खाता पासबुक",
                "पासपोर्ट साइज फोटो"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "शैक्षणिक गुणपत्रिका / शाळा सोडल्याचा दाखला",
                "बँक पासबुक",
                "पासपोर्ट फोटो"
            ),
            procedureEn = "Register on skillindia.gov.in or visit the nearest PMKVY Training Centre or National Skill Training Institute (NSTI).",
            procedureHi = "skillindia.gov.in पर पंजीकरण करें या नजदीकी पीएमकेवीवाई प्रशिक्षण केंद्र पर संपर्क करें।",
            procedureMr = "skillindia.gov.in वर नोंदणी करा किंवा जवळच्या कौशल्य विकास केंद्राला भेट द्या.",
            benefitsEn = "100% free course fees, government Skill India certificate, assessment, travel stipend, and placement assistance.",
            benefitsHi = "100% निशुल्क प्रशिक्षण, सरकारी प्रमाणपत्र, वजीफा और नौकरी में सहायता।",
            benefitsMr = "१००% मोफत प्रशिक्षण, अधिकृत प्रमाणपत्र आणि नोकरीची थेट संधी.",
            officialWebsite = "https://www.skillindia.gov.in",
            officialSource = "Ministry of Skill Development and Entrepreneurship (MSDE)"
        ),

        // 11. Health: Ayushman Bharat PM-JAY
        Scheme(
            id = "pm_jay",
            nameEn = "Ayushman Bharat - PM Jan Arogya Yojana (PM-JAY)",
            nameHi = "आयुष्मान भारत - प्रधानमंत्री जन आरोग्य योजना (PM-JAY)",
            nameMr = "आयुष्मान भारत - प्रधानमंत्री जन आरोग्य योजना",
            category = SchemeCategory.HEALTH,
            summaryEn = "World's largest government-funded healthcare program offering up to ₹5,00,000 cashless medical coverage per family per year across 27,000+ hospitals.",
            summaryHi = "प्रति परिवार प्रति वर्ष ₹5,00,000 तक का निशुल्क कैशलेस इलाज सरकारी और सूचीबद्ध निजी अस्पतालों में।",
            summaryMr = "दरवर्षी प्रति कुटुंब ₹५ लाखांपर्यंत मोफत व कॅशलेस उपचार; सर्व सरकारी आणि खाजगी नामांकित रुग्णालयांमध्ये लागू.",
            beneficiariesEn = "Poor, vulnerable rural families and identified occupational categories of urban workers based on SECC 2011 + Senior citizens aged 70+.",
            beneficiariesHi = "गरीब, ग्रामीण परिवार, शहरी श्रमिक और 70 वर्ष से अधिक आयु के सभी वरिष्ठ नागरिक (बिना आय सीमा)।",
            beneficiariesMr = "दारिद्र्यरेषेखालील कुटुंबे, असंघटित कामगार आणि ७० वर्षांवरील सर्व ज्येष्ठ नागरिक.",
            eligibilityEn = listOf(
                "Family listed in SECC 2011 database or NFSA Ration Card",
                "New: All Senior Citizens aged 70 years and above are now eligible irrespective of income",
                "Cashless across all empaneled public and private hospitals across India"
            ),
            eligibilityHi = listOf(
                "एसईसीसी 2011 या राष्ट्रीय खाद्य सुरक्षा राशन कार्ड में नाम",
                "विशेष: 70 वर्ष या अधिक उम्र के सभी वरिष्ठ नागरिक आय सीमा के बिना पात्र",
                "अस्पताल में भर्ती होने पर 100% कैशलेस इलाज"
            ),
            eligibilityMr = listOf(
                "राशन कार्ड किंवा एसईसीसी यादीत नोंद",
                "नवीन: ७० वर्षांवरील सर्व ज्येष्ठ नागरिकांसाठी उत्पन्नाची अट रद्द करून समावेश",
                "रुग्णालयात दाखल झाल्यावर १००% मोफत व कॅशलेस उपचार"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card (linked with mobile for OTP)",
                "Ration Card with all family members listed",
                "Existing PM-JAY letter / State health scheme card"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड (मोबाइल नंबर से लिंक)",
                "राशन कार्ड (जिसमें परिवार के सदस्यों के नाम हों)",
                "पीएम-जय पत्र या राज्य स्वास्थ्य कार्ड"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "रेशन कार्ड (कुटुंबाच्या नोंदीसह)",
                "मोबाईल क्रमांक ओटीपीसाठी"
            ),
            procedureEn = "Visit beneficiary.nha.gov.in or download the Ayushman App. Verify Aadhaar via e-KYC and download Ayushman Golden Card.",
            procedureHi = "beneficiary.nha.gov.in पर जाएं या आयुष्मान ऐप से ई-केवाईसी कर अपना गोल्डन कार्ड डाउनलोड करें।",
            procedureMr = "beneficiary.nha.gov.in वर जाऊन किंवा आयुष्मान ॲपद्वारे ई-केवायसी करा आणि गोल्डन कार्ड डाऊनलोड करा.",
            benefitsEn = "Cashless treatment for 1,949+ medical procedures (surgeries, oncology, ICU, cardiac stenting, medicines, and 15-day post-hospitalization).",
            benefitsHi = "गंभीर बीमारियों, सर्जरी, आईसीयू और दवाइयों सहित 1,900+ उपचारों पर ₹5 लाख का कैशलेस कवर।",
            benefitsMr = "मोठ्या शस्त्रक्रिया, औषधोपचार व तपासण्यांवर वर्षाला ₹५ लाखांपर्यंत पूर्ण मोफत उपचार.",
            officialWebsite = "https://pmjay.gov.in",
            officialSource = "National Health Authority (NHA), Ministry of Health & Family Welfare"
        ),

        // 12. Housing: PM Awas Yojana (PMAY-G & PMAY-U)
        Scheme(
            id = "pmay",
            nameEn = "Pradhan Mantri Awas Yojana (PMAY - Housing for All)",
            nameHi = "प्रधानमंत्री आवास योजना (PMAY - पक्का मकान)",
            nameMr = "पंतप्रधान आवास योजना (PMAY - हक्काचे घरकूल)",
            category = SchemeCategory.HOUSING,
            summaryEn = "Financial assistance of ₹1.20 Lakh to ₹2.50 Lakh directly into bank account to construct a permanent pucca house with toilet and electricity.",
            summaryHi = "कच्चे मकानों में रहने वाले परिवारों को पक्का घर बनाने हेतु ₹1.20 लाख से ₹2.50 लाख की सरकारी आर्थिक सहायता।",
            summaryMr = "कच्च्या घरात राहणाऱ्या गरीब कुटुंबांना स्वतःचे पक्के घर बांधण्यासाठी ₹१.२० लाख ते ₹२.५० लाखांची थेट आर्थिक मदत.",
            beneficiariesEn = "Homeless families and families living in kutcha or dilapidated houses in rural and urban areas.",
            beneficiariesHi = "ग्रामीण और शहरी क्षेत्रों में बेघर या कच्चे व जर्जर मकानों में रहने वाले परिवार।",
            beneficiariesMr = "ग्रामीण व शहरी भागातील बेघर किंवा कच्च्या घरात राहणारी कुटुंबे.",
            eligibilityEn = listOf(
                "Family must not own a pucca house anywhere in India",
                "Listed in Awas+ survey or SECC rural database",
                "Must possess land / plot for construction",
                "Aadhaar linked bank account is mandatory"
            ),
            eligibilityHi = listOf(
                "भारत में कहीं भी पक्का मकान न हो",
                "आवास+ या ग्रामीण आवास सूची में नाम होना चाहिए",
                "मकान निर्माण हेतु भूमि का स्वामित्व",
                "आधार से जुड़ा बैंक खाता अनिवार्य"
            ),
            eligibilityMr = listOf(
                "स्वतःच्या नावावर कुठेही पक्के घर नसावे",
                "आवास प्लस किंवा ग्रामपंचायत गृहनिर्माण यादीत नाव असणे",
                "घर बांधण्यासाठी स्वतःची किंवा वडिलोपार्जित जागा असणे",
                "आधार लिंक बँक खाते"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card of all family members",
                "Land ownership document / Gram Panchayat resolution / Patta",
                "Aadhaar linked Bank Passbook with IFSC",
                "MGNREGA Job Card (for 90-95 days unskilled labor benefit)",
                "Photograph of existing kutcha house with geo-tagging"
            ),
            requiredDocumentsHi = listOf(
                "परिवार के सभी सदस्यों का आधार कार्ड",
                "भूमि का पट्टा या ग्राम पंचायत अनापत्ति प्रमाण पत्र",
                "बैंक खाता पासबुक",
                "मनरेगा जॉब कार्ड",
                "वर्तमान कच्चे मकान का जियो-टैग्ड फोटो"
            ),
            requiredDocumentsMr = listOf(
                "कुटुंबातील सदस्यांचे आधार कार्ड",
                "जागेचा दाखला / ग्रामपंचायत नमुना ८ / जागेचा पट्टा",
                "बँक पासबुक झेरॉक्स",
                "मनरेगा जॉब कार्ड (मजुरी अनुदानासाठी)",
                "सध्याच्या कच्च्या घराचा फोटो"
            ),
            procedureEn = "Register through Gram Panchayat Gram Sabha / Block Awas Coordinator or through pmayg.nic.in / pmaymis.gov.in.",
            procedureHi = "ग्राम सभा में नाम दर्ज कराएं या ब्लॉक आवास समन्वयक अथवा पोर्टल पर ऑनलाइन पंजीकरण करें।",
            procedureMr = "ग्रामसभेत नाव नोंदवा किंवा पंचायत समिती विस्तार अधिकाऱ्यांमार्फत आवास पोर्टलवर नोंदणी करा.",
            benefitsEn = "Direct DBT grant in 3-4 construction installments + ₹12,000 for toilet under Swachh Bharat + 90 days MGNREGA wages.",
            benefitsHi = "मकान निर्माण हेतु ₹1.20 लाख से ₹2.50 लाख सीधे खाते में + ₹12,000 शौचालय हेतु + 90 दिन की मनरेगा मजदूरी।",
            benefitsMr = "घर बांधणीसाठी ₹१.२० लाख ते ₹२.५० लाखांचे हप्ते + ₹१२,००० शौचालय अनुदान + ९० दिवसांची मजुरी.",
            officialWebsite = "https://pmayg.nic.in",
            officialSource = "Ministry of Rural Development / Ministry of Housing & Urban Affairs"
        ),

        // 13. General: Pradhan Mantri Jan Dhan Yojana (PMJDY)
        Scheme(
            id = "pmjdy",
            nameEn = "Pradhan Mantri Jan Dhan Yojana (PMJDY)",
            nameHi = "प्रधानमंत्री जन धन योजना (PMJDY)",
            nameMr = "पंतप्रधान जन धन योजना",
            category = SchemeCategory.GENERAL,
            summaryEn = "National Mission for Financial Inclusion providing zero-balance bank accounts, free RuPay debit card, ₹2 Lakh accidental insurance, and ₹10,000 overdraft.",
            summaryHi = "शून्य बैलेंस बैंक खाता, मुफ्त रूपे डेबिट कार्ड, ₹2 लाख का दुर्घटना बीमा और ₹10,000 ओवरड्राफ्ट सुविधा।",
            summaryMr = "शून्य बॅलन्स बँक खाते, मोफत RuPay डेबिट कार्ड, ₹२ लाखांचा अपघाती विमा आणि ₹१०,००० ओव्हरड्राफ्ट सुविधा.",
            beneficiariesEn = "Any Indian citizen aged 10 and above who does not have a bank account.",
            beneficiariesHi = "10 वर्ष से अधिक आयु का कोई भी भारतीय नागरिक जिसका बैंक खाता नहीं है।",
            beneficiariesMr = "१० वर्षांपेक्षा जास्त वयाचा कोणताही भारतीय नागरिक ज्याचे बँकेत खाते नाही.",
            eligibilityEn = listOf(
                "Indian citizen without an existing basic savings bank account",
                "Aadhaar card as simplified KYC",
                "No minimum balance penalty forever"
            ),
            eligibilityHi = listOf(
                "भारतीय नागरिक",
                "आधार कार्ड से तुरंत खाता खुलता है",
                "खाते में कोई न्यूनतम बैलेंस रखने की बाध्यता नहीं"
            ),
            eligibilityMr = listOf(
                "भारतीय नागरिक",
                "आधार कार्डद्वारे सुलभ केवायसी",
                "किमान शिल्लक ठेवण्याची कोणतीही सक्ती नाही"
            ),
            requiredDocumentsEn = listOf(
                "Aadhaar Card (if available, no other document needed)",
                "Passport size photograph"
            ),
            requiredDocumentsHi = listOf(
                "आधार कार्ड",
                "पासपोर्ट साइज फोटो"
            ),
            requiredDocumentsMr = listOf(
                "आधार कार्ड",
                "पासपोर्ट साईझ फोटो"
            ),
            procedureEn = "Visit any public or private sector commercial bank branch or Bank Mitra (Customer Service Point) with Aadhaar card.",
            procedureHi = "किसी भी बैंक शाखा या बैंक मित्र (CSP केंद्र) पर जाकर जन धन खाता फॉर्म भरें।",
            procedureMr = "कोणत्याही बँकेच्या शाखेत किंवा बँक मित्र केंद्रावर जाऊन जन धन खाते उघडा.",
            benefitsEn = "Zero balance account, ₹2,00,000 accidental insurance with RuPay card, direct DBT of government subsidies, and ₹10,000 overdraft facility.",
            benefitsHi = "शून्य बैलेंस खाता, ₹2 लाख का मुफ्त दुर्घटना बीमा और ₹10,000 तक ओवरड्राफ्ट की सुविधा।",
            benefitsMr = "शून्य शिल्लक खाते, ₹२ लाखांचा मोफत अपघाती विमा आणि सरकारी अनुदाने थेट खात्यात.",
            officialWebsite = "https://pmjdy.gov.in",
            officialSource = "Department of Financial Services, Ministry of Finance"
        )
    )

    fun searchSchemes(query: String, category: SchemeCategory? = null): List<Scheme> {
        val q = query.trim().lowercase()
        return allSchemes.filter { scheme ->
            val matchesCategory = category == null || scheme.category == category
            val matchesQuery = q.isEmpty() ||
                    scheme.nameEn.lowercase().contains(q) ||
                    scheme.nameHi.lowercase().contains(q) ||
                    scheme.nameMr.lowercase().contains(q) ||
                    scheme.summaryEn.lowercase().contains(q) ||
                    scheme.summaryHi.lowercase().contains(q) ||
                    scheme.summaryMr.lowercase().contains(q) ||
                    scheme.category.name.lowercase().contains(q) ||
                    scheme.category.englishLabel.lowercase().contains(q) ||
                    scheme.category.hindiLabel.lowercase().contains(q) ||
                    scheme.category.marathiLabel.lowercase().contains(q) ||
                    scheme.beneficiariesEn.lowercase().contains(q)
            matchesCategory && matchesQuery
        }
    }

    fun getSchemeById(id: String): Scheme? {
        return allSchemes.find { it.id == id }
    }
}
