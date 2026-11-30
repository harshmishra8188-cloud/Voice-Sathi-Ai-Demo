package com.example.data.repository

import com.example.data.model.FormFieldDefinition
import com.example.data.model.FormInputType
import com.example.data.model.GovFormDefinition

object FormRepository {

    val sampleForms: List<GovFormDefinition> = listOf(
        // 1. Farmer Assistance (PM-KISAN)
        GovFormDefinition(
            id = "form_farmer_kisan",
            nameEn = "PM-KISAN Farmer Assistance Registration",
            nameHi = "प्रधानमंत्री किसान सम्मान निधि पंजीकरण फॉर्म",
            nameMr = "पंतप्रधान किसान सन्मान निधी शेतकरी नोंदणी अर्ज",
            purposeEn = "Register for ₹6,000 annual direct income support into your bank account.",
            purposeHi = "₹6,000 वार्षिक वित्तीय सहायता सीधे बैंक खाते में पाने हेतु आवेदन।",
            purposeMr = "दरवर्षी ₹६,००० थेट बँक खात्यात मिळवण्यासाठी शेतकरी नोंदणी.",
            targetDepartmentEn = "Ministry of Agriculture & Farmers Welfare",
            targetDepartmentHi = "कृषि एवं किसान कल्याण मंत्रालय",
            targetDepartmentMr = "कृषी व शेतकरी कल्याण मंत्रालय",
            officialPortalUrl = "https://pmkisan.gov.in",
            requiredDocuments = listOf(
                "Aadhaar Card copy",
                "Land Record (7/12 उतारा / Khatauni)",
                "Bank Passbook with active IFSC and NPCI mapping",
                "Active Mobile Number for OTP e-KYC"
            ),
            fields = listOf(
                FormFieldDefinition(
                    id = "farmer_name",
                    titleEn = "Full Name of Farmer (as on Aadhaar)",
                    titleHi = "किसान का पूरा नाम (आधार कार्ड के अनुसार)",
                    titleMr = "शेतकऱ्याचे पूर्ण नाव (आधार कार्डप्रमाणे)",
                    explanationEn = "Speak or enter your exact name as printed on your Aadhaar card.",
                    explanationHi = "अपना वही नाम बताएं या लिखें जो आपके आधार कार्ड पर छपा है।",
                    explanationMr = "तुमच्या आधार कार्डवर जसे नाव छापले आहे तसेच नाव सांगा किंवा लिहा."
                ),
                FormFieldDefinition(
                    id = "aadhaar_number",
                    titleEn = "12-Digit Aadhaar Number",
                    titleHi = "12 अंकों का आधार नंबर",
                    titleMr = "१२ अंकी आधार क्रमांक",
                    explanationEn = "Your 12-digit UIDAI number. It is kept safe and never shared.",
                    explanationHi = "आपका 12 अंकों का आधार नंबर। यह सुरक्षित रहता है।",
                    explanationMr = "तुमचा १२ आकडी आधार नंबर. हा सुरक्षित ठेवला जातो.",
                    inputType = FormInputType.NUMBER,
                    termClarificationTitleEn = "Why is Aadhaar mandatory?",
                    termClarificationTitleHi = "आधार क्यों जरूरी है?",
                    termClarificationTitleMr = "आधार का आवश्यक आहे?",
                    termClarificationBodyEn = "Direct Benefit Transfer (DBT) uses Aadhaar to send money directly to your account without middlemen.",
                    termClarificationBodyHi = "डीबीटी (DBT) के जरिए बिना किसी दलाल के पैसा सीधे आपके खाते में भेजने के लिए आधार जरूरी है।",
                    termClarificationBodyMr = "थेट खात्यात पैसे (DBT) जमा होण्यासाठी आधार क्रमांक आवश्यक आहे."
                ),
                FormFieldDefinition(
                    id = "village_district",
                    titleEn = "Village and District",
                    titleHi = "गांव और जिला",
                    titleMr = "गाव आणि जिल्हा",
                    explanationEn = "Tell us the village and district where your agricultural land is located.",
                    explanationHi = "वह गांव और जिला बताएं जहां आपकी कृषि भूमि स्थित है।",
                    explanationMr = "तुमची शेतजमीन ज्या गावात आणि जिल्ह्यात आहे त्याचे नाव सांगा."
                ),
                FormFieldDefinition(
                    id = "land_survey_no",
                    titleEn = "Land Survey / Gut / Khata Number",
                    titleHi = "खसरा / खतौनी / गट नंबर",
                    titleMr = "जमिनीचा गट नंबर / सर्व्हे नंबर",
                    explanationEn = "Look at your 7/12 extract or Jamabandi. What is the survey or gut number?",
                    explanationHi = "अपनी खतौनी या फर्द देखें। उस पर लिखा खसरा या खाता नंबर बताएं।",
                    explanationMr = "तुमचा ७/१२ उतारा पहा. त्यावरील गट नंबर किंवा सर्व्हे नंबर सांगा.",
                    termClarificationTitleEn = "What is a 7/12 extract (Saat-Baara)?",
                    termClarificationTitleHi = "7/12 उतारा या खतौनी क्या है?",
                    termClarificationTitleMr = "७/१२ (सातबारा) उतारा म्हणजे काय?",
                    termClarificationBodyEn = "It is an official government land registry record proving your ownership, crop details, and total farm acreage.",
                    termClarificationBodyHi = "यह सरकारी भू-अभिलेख है जो आपकी जमीन के मालिकाना हक, फसल और क्षेत्रफल को प्रमाणित करता है।",
                    termClarificationBodyMr = "हा महसूल विभागाचा अधिकृत दस्तऐवज आहे जो जमिनीची मालकी, क्षेत्रफळ आणि पिकांची नोंद सिद्ध करतो."
                ),
                FormFieldDefinition(
                    id = "bank_account_no",
                    titleEn = "Bank Account Number",
                    titleHi = "बैंक खाता संख्या",
                    titleMr = "बँक खाते क्रमांक",
                    explanationEn = "Enter the account number where government installments should be credited.",
                    explanationHi = "वह खाता संख्या दर्ज करें जिसमें सरकारी किस्त जमा होनी चाहिए।",
                    explanationMr = "ज्या खात्यात योजनेचा हप्ता जमा व्हावा तो बँक खाते क्रमांक टाका.",
                    inputType = FormInputType.NUMBER,
                    termClarificationTitleEn = "What is NPCI / Aadhaar Seeding?",
                    termClarificationTitleHi = "आधार सीडेड बैंक खाता क्या है?",
                    termClarificationTitleMr = "आधार लिंक बँक खाते म्हणजे काय?",
                    termClarificationBodyEn = "Your bank account must be mapped with the National Payments Corporation of India (NPCI) for DBT subsidies to reach you.",
                    termClarificationBodyHi = "सरकारी सब्सिडी प्राप्त करने के लिए आपके बैंक खाते का एनपीसीआई (NPCI) से मैप होना अनिवार्य है।",
                    termClarificationBodyMr = "शासकीय अनुदान थेट मिळण्यासाठी बँक खाते आधार आणि NPCI शी जोडलेले असावे लागते."
                ),
                FormFieldDefinition(
                    id = "ifsc_code",
                    titleEn = "Bank Branch IFSC Code",
                    titleHi = "बैंक शाखा का IFSC कोड",
                    titleMr = "बँकेचा IFSC कोड",
                    explanationEn = "11-character code printed on the first page of your passbook or cheque (e.g. SBIN0001234).",
                    explanationHi = "पासबुक के पहले पन्ने पर लिखा 11 अंकों का कोड (जैसे SBIN0001234)।",
                    explanationMr = "पासबुकच्या पहिल्या पानावर छापलेला ११ अक्षरी कोड (उदा. SBIN0001234)."
                )
            )
        ),

        // 2. Student Scholarship
        GovFormDefinition(
            id = "form_scholarship",
            nameEn = "National Student Scholarship Application",
            nameHi = "राष्ट्रीय छात्रवृत्ति आवेदन फॉर्म",
            nameMr = "राष्ट्रीय विद्यार्थी शिष्यवृत्ती अर्ज",
            purposeEn = "Apply for tuition reimbursement and educational maintenance allowance.",
            purposeHi = "ट्यूशन फीस प्रतिपूर्ति और शैक्षिक भत्ते हेतु छात्रवृत्ति आवेदन।",
            purposeMr = "कॉलेज फी परतावा आणि शैक्षणिक निर्वाह भत्ता मिळवण्यासाठी शिष्यवृत्ती अर्ज.",
            targetDepartmentEn = "Ministry of Education & Social Justice",
            targetDepartmentHi = "शिक्षा एवं सामाजिक न्याय मंत्रालय",
            targetDepartmentMr = "शालेय शिक्षण व सामाजिक न्याय विभाग",
            officialPortalUrl = "https://scholarships.gov.in",
            requiredDocuments = listOf(
                "Aadhaar Card",
                "Previous Year Mark Sheet",
                "Bonafide Certificate & Fee Receipt from College",
                "Annual Income Certificate issued by Tehsildar",
                "Caste Certificate (if applying under SC/ST/OBC category)"
            ),
            fields = listOf(
                FormFieldDefinition(
                    id = "student_name",
                    titleEn = "Full Name of Student",
                    titleHi = "छात्र का पूरा नाम",
                    titleMr = "विद्यार्थ्याचे पूर्ण नाव",
                    explanationEn = "Enter the student's legal name matching their 10th marksheet.",
                    explanationHi = "10वीं की अंकतालिका के अनुसार छात्र का नाम दर्ज करें।",
                    explanationMr = "१० वी च्या गुणपत्रिकेनुसार विद्यार्थ्याचे नाव लिहा."
                ),
                FormFieldDefinition(
                    id = "college_name",
                    titleEn = "School / College / Institute Name",
                    titleHi = "स्कूल / कॉलेज / संस्थान का नाम",
                    titleMr = "शाळा / महाविद्यालय / संस्थेचे नाव",
                    explanationEn = "Where is the student currently enrolled?",
                    explanationHi = "वर्तमान में छात्र किस संस्थान में पढ़ रहा है?",
                    explanationMr = "विद्यार्थी सध्या कोणत्या कॉलेज किंवा शाळेत शिकत आहे?"
                ),
                FormFieldDefinition(
                    id = "course_year",
                    titleEn = "Course & Year of Study (e.g., B.Tech 2nd Year)",
                    titleHi = "कोर्स और अध्ययन वर्ष (जैसे: बीए द्वितीय वर्ष)",
                    titleMr = "अभ्यासक्रम व वर्ष (उदा. बी.एस्सी दुसरे वर्ष)",
                    explanationEn = "Mention degree, diploma, or standard and current academic year.",
                    explanationHi = "कक्षा या डिग्री का नाम और वर्तमान वर्ष बताएं।",
                    explanationMr = "शिकत असलेल्या वर्गाचे नाव व वर्ष सांगा."
                ),
                FormFieldDefinition(
                    id = "previous_marks_percentage",
                    titleEn = "Previous Examination Percentage (%)",
                    titleHi = "पिछली कक्षा के प्राप्तांक प्रतिशत (%)",
                    titleMr = "मागील परीक्षेतील गुण टक्केवारी (%)",
                    explanationEn = "Enter overall percentage obtained in the last completed academic year.",
                    explanationHi = "पिछली कक्षा में मिले कुल अंकों का प्रतिशत लिखें।",
                    explanationMr = "मागील वर्षाच्या परीक्षेत मिळालेली टक्केवारी सांगा.",
                    inputType = FormInputType.NUMBER
                ),
                FormFieldDefinition(
                    id = "family_annual_income",
                    titleEn = "Family Annual Income (₹ per year)",
                    titleHi = "पारिवारिक वार्षिक आय (₹ प्रति वर्ष)",
                    titleMr = "कुटुंबाचे वार्षिक उत्पन्न (₹ दरवर्षी)",
                    explanationEn = "State total family income as certified in the official Income Certificate.",
                    explanationHi = "आय प्रमाण पत्र में दर्ज वार्षिक आय लिखें (जैसे: ₹1,20,000)।",
                    explanationMr = "तहसीलदारांच्या उत्पन्नाच्या दाखल्यावर नमूद केलेले वार्षिक उत्पन्न लिहा.",
                    inputType = FormInputType.NUMBER,
                    termClarificationTitleEn = "Who issues the Income Certificate?",
                    termClarificationTitleHi = "आय प्रमाण पत्र कौन जारी करता है?",
                    termClarificationTitleMr = "उत्पन्नाचा दाखला कोण देतो?",
                    termClarificationBodyEn = "The Tehsildar, Sub-Divisional Magistrate (SDM), or Revenue Officer issues the verified income certificate.",
                    termClarificationBodyHi = "तहसीलदार, एसडीएम या राजस्व अधिकारी द्वारा सत्यापित आय प्रमाण पत्र जारी किया जाता है।",
                    termClarificationBodyMr = "तालुक्याचे तहसीलदार किंवा प्रांताधिकारी अधिकृत उत्पन्नाचा दाखला देतात."
                )
            )
        ),

        // 3. Senior Citizen Pension
        GovFormDefinition(
            id = "form_senior_pension",
            nameEn = "Senior Citizen Old Age Pension Assistance",
            nameHi = "वरिष्ठ नागरिक वृद्धावस्था पेंशन सहायता",
            nameMr = "ज्येष्ठ नागरिक वृद्धापकाळ पेन्शन सहाय्यता",
            purposeEn = "Apply for monthly social security pension for seniors aged 60+.",
            purposeHi = "60 वर्ष से अधिक उम्र के बुजुर्गों के लिए मासिक सामाजिक सुरक्षा पेंशन।",
            purposeMr = "६० वर्षे पूर्ण झालेल्या नागरिकांसाठी दरमहा शासकीय पेन्शन.",
            targetDepartmentEn = "Department of Social Justice & Rural Development",
            targetDepartmentHi = "सामाजिक न्याय एवं ग्रामीण विकास विभाग",
            targetDepartmentMr = "सामाजिक न्याय व विशेष सहाय्य विभाग",
            officialPortalUrl = "https://nsap.nic.in",
            requiredDocuments = listOf(
                "Aadhaar Card or Voter ID (Age proof showing 60+ years)",
                "BPL Card / Ration Card",
                "Aadhaar linked Bank Account Passbook",
                "Passport size Photograph"
            ),
            fields = listOf(
                FormFieldDefinition(
                    id = "senior_name",
                    titleEn = "Full Name of Senior Citizen",
                    titleHi = "वरिष्ठ नागरिक का पूरा नाम",
                    titleMr = "ज्येष्ठ नागरिकाचे पूर्ण नाव",
                    explanationEn = "Name as shown on Aadhaar or Voter Identity card.",
                    explanationHi = "आधार या वोटर कार्ड पर लिखा नाम।",
                    explanationMr = "आधार कार्ड किंवा मतदान कार्डावरील नाव."
                ),
                FormFieldDefinition(
                    id = "senior_age",
                    titleEn = "Age in Years (Must be 60 or above)",
                    titleHi = "आयु (वर्षों में - 60 या अधिक)",
                    titleMr = "वय (वर्षे - ६० किंवा जास्त)",
                    explanationEn = "Applicant must have completed at least 60 years of age.",
                    explanationHi = "आवेदक की आयु कम से कम 60 वर्ष पूरी होनी चाहिए।",
                    explanationMr = "अर्जदाराचे वय किमान ६० वर्षे पूर्ण असावे.",
                    inputType = FormInputType.NUMBER
                ),
                FormFieldDefinition(
                    id = "bpl_ration_number",
                    titleEn = "BPL / Antyodaya Ration Card Number",
                    titleHi = "बीपीएल / अंत्योदय राशन कार्ड नंबर",
                    titleMr = "बीपीएल / पिवळे / अंत्योदय रेशन कार्ड नंबर",
                    explanationEn = "Enter the ration card number proving below poverty line status.",
                    explanationHi = "गरीबी रेखा दर्शाने वाला राशन कार्ड नंबर दर्ज करें।",
                    explanationMr = "दारिद्र्यरेषेखालील स्थिती दर्शवणारा रेशन कार्ड नंबर सांगा."
                ),
                FormFieldDefinition(
                    id = "senior_bank_acc",
                    titleEn = "Pension Credit Bank Account Number",
                    titleHi = "पेंशन जमा होने का बैंक खाता नंबर",
                    titleMr = "पेन्शन जमा होणारा बँक खाते क्रमांक",
                    explanationEn = "Personal single bank account in the senior citizen's name.",
                    explanationHi = "वरिष्ठ नागरिक के स्वयं के नाम का बैंक खाता संख्या।",
                    explanationMr = "ज्येष्ठ नागरिकाच्या स्वतःच्या नावाचे बँक खाते.",
                    inputType = FormInputType.NUMBER
                )
            )
        ),

        // 4. Jan Dhan Financial Inclusion
        GovFormDefinition(
            id = "form_jan_dhan",
            nameEn = "PM Jan Dhan Basic Welfare Account Assistance",
            nameHi = "प्रधानमंत्री जन धन कल्याणकारी खाता सहायता",
            nameMr = "पंतप्रधान जन धन जनकल्याण खाते सहाय्यता",
            purposeEn = "Open zero-balance bank account with free RuPay insurance & direct DBT transfer.",
            purposeHi = "शून्य बैलेंस बैंक खाता, मुफ्त रूपे बीमा एवं सीधे सरकारी सब्सिडी हेतु।",
            purposeMr = "शून्य शिल्लक खाते, मोफत RuPay विमा व सर्व सरकारी अनुदाने थेट मिळण्यासाठी.",
            targetDepartmentEn = "Department of Financial Services, Ministry of Finance",
            targetDepartmentHi = "वित्तीय सेवाएं विभाग, वित्त मंत्रालय",
            targetDepartmentMr = "वित्तीय सेवा विभाग, अर्थ मंत्रालय",
            officialPortalUrl = "https://pmjdy.gov.in",
            requiredDocuments = listOf(
                "Aadhaar Card",
                "Passport size Photograph"
            ),
            fields = listOf(
                FormFieldDefinition(
                    id = "applicant_name",
                    titleEn = "Applicant Full Name",
                    titleHi = "आवेदक का पूरा नाम",
                    titleMr = "अर्जदाराचे पूर्ण नाव",
                    explanationEn = "Enter your name as printed on Aadhaar.",
                    explanationHi = "आधार पर लिखा अपना नाम दर्ज करें।",
                    explanationMr = "आधार कार्डवरील आपले नाव लिहा."
                ),
                FormFieldDefinition(
                    id = "mobile_number",
                    titleEn = "Active Mobile Number",
                    titleHi = "सक्रिय मोबाइल नंबर",
                    titleMr = "सध्या चालू असलेला मोबाईल नंबर",
                    explanationEn = "Mobile number for SMS transaction alerts.",
                    explanationHi = "लेनदेन के एसएमएस अलर्ट के लिए मोबाइल नंबर।",
                    explanationMr = "बँकेचे संदेश मिळण्यासाठी मोबाईल नंबर.",
                    inputType = FormInputType.PHONE
                ),
                FormFieldDefinition(
                    id = "nominee_name",
                    titleEn = "Nominee Name (Family Member)",
                    titleHi = "नॉमिनी (वारिस) का नाम",
                    titleMr = "वारसदार (नॉमिनी) चे नाव",
                    explanationEn = "Who should receive the insurance benefit in case of an accident? (e.g. Spouse, Child, Parent).",
                    explanationHi = "दुर्घटना की स्थिति में बीमा लाभ किसे मिलना चाहिए? (जैसे: पत्नी, पुत्र, माता)।",
                    explanationMr = "अपघातासारख्या प्रसंगी विम्याचा लाभ कोणाला मिळावा? (उदा. पती/पत्नी, मुलगा/मुलगी)."
                ),
                FormFieldDefinition(
                    id = "nominee_relationship",
                    titleEn = "Relationship with Nominee",
                    titleHi = "नॉमिनी से संबंध",
                    titleMr = "वारसदाराशी असलेले नाते",
                    explanationEn = "Specify relation (e.g. Spouse, Son, Daughter, Mother, Father).",
                    explanationHi = "वारिस से संबंध बताएं (जैसे: पति/पत्नी, पुत्र, पुत्री, माता)।",
                    explanationMr = "नाते सांगा (उदा. पत्नी, मुलगा, आई, वडील)."
                )
            )
        )
    )

    fun getFormById(id: String): GovFormDefinition? {
        return sampleForms.find { it.id == id }
    }
}
