package com.pocketdev.panchang

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class FestivalInfo(
    val date: LocalDate,
    val nameEn: String,
    val nameHi: String,
    val isHoliday: Boolean = false
)

data class DayPanchang(
    val tithiHi: String,
    val tithiEn: String,
    val pakshaHi: String,
    val pakshaEn: String,
    val nakshatraHi: String,
    val nakshatraEn: String,
    val yogHi: String,
    val yogEn: String,
    val karanHi: String,
    val karanEn: String,
    val rahuKaal: String,
    val isShukla: Boolean,
    val tithiIndex: Int
)

object Calendar2027Data {
    val festivals: Map<LocalDate, FestivalInfo> = listOf(
        // January 2027 (AstroSage / DrikPanchang)
        FestivalInfo(LocalDate.of(2027, 1, 1), "New Year's Day", "नव वर्ष", false),
        FestivalInfo(LocalDate.of(2027, 1, 3), "Safala Ekadashi", "सफला एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 1, 5), "Masik Shivratri / Pradosh Vrat", "मासिक शिवरात्रि / प्रदोष व्रत", false),
        FestivalInfo(LocalDate.of(2027, 1, 7), "Paush Amavasya", "पौष अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 1, 14), "Lohri", "लोहड़ी", false),
        FestivalInfo(LocalDate.of(2027, 1, 15), "Makar Sankranti / Pongal", "मकर संक्रांति / पोंगल", true),
        FestivalInfo(LocalDate.of(2027, 1, 19), "Pausha Putrada Ekadashi", "पौष पुत्रदा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 1, 20), "Pradosh Vrat", "प्रदोष व्रत", false),
        FestivalInfo(LocalDate.of(2027, 1, 22), "Paush Purnima", "पौष पूर्णिमा", false),
        FestivalInfo(LocalDate.of(2027, 1, 25), "Sakat Chauth / Sankashti", "सकट चौथ / संकष्टी", false),
        FestivalInfo(LocalDate.of(2027, 1, 26), "Republic Day", "गणतंत्र दिवस", true),
        // February 2027
        FestivalInfo(LocalDate.of(2027, 2, 2), "Shattila Ekadashi", "षटतिला एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 2, 6), "Mauni Amavasya", "मौनी अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 2, 11), "Vasant Panchami", "वसंत पंचमी", true),
        FestivalInfo(LocalDate.of(2027, 2, 17), "Jaya / Bhaimi Ekadashi", "जया एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 2, 18), "Pradosh Vrat", "प्रदोष व्रत", false),
        FestivalInfo(LocalDate.of(2027, 2, 20), "Maghi Purnima", "माघी पूर्णिमा", false),
        // March 2027
        FestivalInfo(LocalDate.of(2027, 3, 4), "Vijaya Ekadashi", "विजया एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 3, 6), "Maha Shivaratri", "महाशिवरात्रि", true),
        FestivalInfo(LocalDate.of(2027, 3, 8), "Phalguna Amavasya", "फाल्गुन अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 3, 18), "Amalaki Ekadashi", "आमलकी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 3, 22), "Holika Dahan", "होलिका दहन", false),
        FestivalInfo(LocalDate.of(2027, 3, 23), "Holi", "होली", true),
        FestivalInfo(LocalDate.of(2027, 3, 26), "Good Friday", "गुड फ्राइडे", true),
        // April 2027
        FestivalInfo(LocalDate.of(2027, 4, 2), "Papamochani Ekadashi", "पापमोचनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 4, 6), "Chaitra Amavasya", "चैत्र अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 4, 7), "Chaitra Navratri / Gudi Padwa", "चैत्र नवरात्रि / गुड़ी पड़वा", true),
        FestivalInfo(LocalDate.of(2027, 4, 8), "Cheti Chand", "चेटी चंड", false),
        FestivalInfo(LocalDate.of(2027, 4, 14), "Baisakhi", "बैसाखी", false),
        FestivalInfo(LocalDate.of(2027, 4, 15), "Rama Navami", "राम नवमी", true),
        FestivalInfo(LocalDate.of(2027, 4, 17), "Kamada Ekadashi", "कामदा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 4, 18), "Pradosh Vrat", "प्रदोष व्रत", false),
        FestivalInfo(LocalDate.of(2027, 4, 19), "Mahavir Jayanti", "महावीर जयंती", true),
        FestivalInfo(LocalDate.of(2027, 4, 20), "Hanuman Jayanti / Purnima", "हनुमान जयंती / चैत्र पूर्णिमा", false),
        FestivalInfo(LocalDate.of(2027, 4, 24), "Sankashti Chaturthi", "संकष्टी चतुर्थी", false),
        // May 2027
        FestivalInfo(LocalDate.of(2027, 5, 2), "Varuthini Ekadashi", "वरुथिनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 5, 6), "Vaishakha Amavasya", "वैशाख अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 5, 9), "Akshaya Tritiya", "अक्षय तृतीया", false),
        FestivalInfo(LocalDate.of(2027, 5, 16), "Mohini Ekadashi", "मोहिनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 5, 20), "Buddha Purnima", "बुद्ध पूर्णिमा", true),
        // June 2027
        FestivalInfo(LocalDate.of(2027, 6, 1), "Apara Ekadashi", "अपरा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 6, 4), "Jyeshtha Amavasya / Vat Savitri", "ज्येष्ठ अमावस्या / वट सावित्री", false),
        FestivalInfo(LocalDate.of(2027, 6, 15), "Nirjala Ekadashi", "निर्जला एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 6, 19), "Jyeshtha Purnima", "ज्येष्ठ पूर्णिमा", false),
        // July 2027
        FestivalInfo(LocalDate.of(2027, 7, 1), "Yogini Ekadashi", "योगिनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 7, 4), "Ashadha Amavasya", "आषाढ़ अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 7, 5), "Jagannath Ratha Yatra", "जगन्नाथ रथ यात्रा", false),
        FestivalInfo(LocalDate.of(2027, 7, 14), "Devshayani Ekadashi", "देवशयनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 7, 18), "Guru Purnima", "गुरु पूर्णिमा", false),
        FestivalInfo(LocalDate.of(2027, 7, 30), "Kamika Ekadashi", "कामिका एकादशी", false),
        // August 2027
        FestivalInfo(LocalDate.of(2027, 8, 2), "Shravana Amavasya", "श्रावण अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 8, 4), "Hariyali Teej", "हरियाली तीज", false),
        FestivalInfo(LocalDate.of(2027, 8, 6), "Nag Panchami", "नाग पंचमी", false),
        FestivalInfo(LocalDate.of(2027, 8, 13), "Shravana Putrada Ekadashi", "पुत्रदा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 8, 15), "Independence Day", "स्वतंत्रता दिवस", true),
        FestivalInfo(LocalDate.of(2027, 8, 17), "Raksha Bandhan", "रक्षाबंधन", true),
        FestivalInfo(LocalDate.of(2027, 8, 20), "Kajari Teej", "कजरी तीज", false),
        FestivalInfo(LocalDate.of(2027, 8, 25), "Krishna Janmashtami", "श्रीकृष्ण जन्माष्टमी", true),
        FestivalInfo(LocalDate.of(2027, 8, 28), "Aja Ekadashi", "अजा एकादशी", false),
        // September 2027
        FestivalInfo(LocalDate.of(2027, 9, 1), "Bhadrapada Amavasya", "भाद्रपद अमावस्या", false),
        FestivalInfo(LocalDate.of(2027, 9, 4), "Ganesh Chaturthi", "गणेश चतुर्थी", true),
        FestivalInfo(LocalDate.of(2027, 9, 12), "Parsva Ekadashi", "परिवर्तिनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 9, 15), "Anant Chaturdashi", "अनंत चतुर्दशी", false),
        FestivalInfo(LocalDate.of(2027, 9, 26), "Indira Ekadashi", "इंदिरा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 9, 30), "Sarva Pitru Amavasya", "सर्वपितृ अमावस्या", false),
        // October 2027
        FestivalInfo(LocalDate.of(2027, 10, 1), "Sharad Navratri Begins", "शारदीय नवरात्रि प्रारंभ", false),
        FestivalInfo(LocalDate.of(2027, 10, 2), "Gandhi Jayanti", "गांधी जयंती", true),
        FestivalInfo(LocalDate.of(2027, 10, 7), "Durga Ashtami", "दुर्गा अष्टमी", false),
        FestivalInfo(LocalDate.of(2027, 10, 8), "Maha Navami", "महा नवमी", false),
        FestivalInfo(LocalDate.of(2027, 10, 10), "Dussehra / Vijayadashami", "दशहरा / विजयदशमी", true),
        FestivalInfo(LocalDate.of(2027, 10, 11), "Papankusha Ekadashi", "पापांकुशा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 10, 15), "Sharad Purnima", "शरद पूर्णिमा", false),
        FestivalInfo(LocalDate.of(2027, 10, 18), "Karwa Chauth", "करवा चौथ", false),
        FestivalInfo(LocalDate.of(2027, 10, 26), "Rama Ekadashi", "रमा एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 10, 27), "Dhanteras", "धनतेरस", false),
        FestivalInfo(LocalDate.of(2027, 10, 28), "Narak Chaturdashi", "नरक चतुर्दशी", false),
        FestivalInfo(LocalDate.of(2027, 10, 29), "Diwali / Deepavali", "दीपावली", true),
        FestivalInfo(LocalDate.of(2027, 10, 30), "Govardhan Puja", "गोवर्धन पूजा", false),
        FestivalInfo(LocalDate.of(2027, 10, 31), "Bhai Dooj", "भाई दूज", false),
        // November 2027
        FestivalInfo(LocalDate.of(2027, 11, 4), "Chhath Puja", "छठ पूजा", false),
        FestivalInfo(LocalDate.of(2027, 11, 10), "Devutthana Ekadashi", "देवउठनी एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 11, 14), "Guru Nanak Jayanti / Kartik Purnima", "गुरु नानक जयंती / कार्तिक पूर्णिमा", true),
        FestivalInfo(LocalDate.of(2027, 11, 24), "Utpanna Ekadashi", "उत्पन्ना एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 11, 28), "Margashirsha Amavasya", "मार्गशीर्ष अमावस्या", false),
        // December 2027
        FestivalInfo(LocalDate.of(2027, 12, 9), "Mokshada Ekadashi / Gita Jayanti", "मोक्षदा एकादशी / गीता जयंती", false),
        FestivalInfo(LocalDate.of(2027, 12, 13), "Margashirsha Purnima", "मार्गशीर्ष पूर्णिमा", false),
        FestivalInfo(LocalDate.of(2027, 12, 24), "Saphala Ekadashi", "सफला एकादशी", false),
        FestivalInfo(LocalDate.of(2027, 12, 25), "Christmas", "क्रिसमस", true),
        FestivalInfo(LocalDate.of(2027, 12, 28), "Pausha Amavasya", "पौष अमावस्या", false)
    ).associateBy { it.date }

    val monthNamesEn = listOf(
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    )
    val monthNamesHi = listOf(
        "जनवरी", "फरवरी", "मार्च", "अप्रैल", "मई", "जून",
        "जुलाई", "अगस्त", "सितंबर", "अक्टूबर", "नवंबर", "दिसंबर"
    )
    val hinduMonthsHi = listOf(
        "पौष - माघ", "माघ - फाल्गुन", "फाल्गुन - चैत्र", "चैत्र - वैशाख",
        "वैशाख - ज्येष्ठ", "ज्येष्ठ - आषाढ़", "आषाढ़ - श्रावण", "श्रावण - भाद्रपद",
        "भाद्रपद - आश्विन", "आश्विन - कार्तिक", "कार्तिक - मार्गशीर्ष", "मार्गशीर्ष - पौष"
    )

    val dayHeadersHi = listOf("रवि", "सोम", "मंगल", "बुध", "गुरु", "शुक्र", "शनि")
    val dayHeadersEn = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

    private val tithisShuklaHi = listOf(
        "प्रतिपदा", "द्वितीया", "तृतीया", "चतुर्थी", "पंचमी",
        "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी",
        "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी", "पूर्णिमा"
    )
    private val tithisKrishnaHi = listOf(
        "प्रतिपदा", "द्वितीया", "तृतीया", "चतुर्थी", "पंचमी",
        "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी",
        "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी", "अमावस्या"
    )
    private val tithisShuklaEn = listOf(
        "Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami",
        "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami",
        "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Purnima"
    )
    private val tithisKrishnaEn = listOf(
        "Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami",
        "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami",
        "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Amavasya"
    )

    private val nakshatrasHi = listOf(
        "अश्विनी", "भरणी", "कृत्तिका", "रोहिणी", "मृगशिरा", "आर्द्रा", "पुनर्वसु",
        "पुष्य", "आश्लेषा", "मघा", "पूर्वाफाल्गुनी", "उत्तराफाल्गुनी", "हस्त", "चित्रा",
        "स्वाती", "विशाखा", "अनुराधा", "ज्येष्ठा", "मूल", "पूर्वाषाढ़ा", "उत्तराषाढ़ा",
        "श्रवण", "धनिष्ठा", "शतभिषा", "पूर्व भाद्रपद", "उत्तर भाद्रपद", "रेवती"
    )
    private val nakshatrasEn = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra", "Punarvasu",
        "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni", "Hasta", "Chitra",
        "Swati", "Vishakha", "Anuradha", "Jyeshtha", "Mula", "Purva Ashadha", "Uttara Ashadha",
        "Shravana", "Dhanishta", "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    private val yogasHi = listOf(
        "विष्कुम्भ", "प्रीति", "आयुष्मान", "सौभाग्य", "शोभन", "अतिगण्ड", "सुकर्मा",
        "धृति", "शूल", "गण्ड", "वृद्धि", "ध्रुव", "व्याघात", "हर्षण",
        "वज्र", "सिद्धि", "व्यतीपात", "वरीयान", "परिघ", "शिव", "सिद्ध",
        "साध्य", "शुभ", "शुक्ल", "ब्रह्म", "इन्द्र", "वैधृति"
    )
    private val yogasEn = listOf(
        "Vishkumbha", "Priti", "Ayushman", "Saubhagya", "Shobhana", "Atiganda", "Sukarma",
        "Dhriti", "Shula", "Ganda", "Vriddhi", "Dhruva", "Vyaghata", "Harshana",
        "Vajra", "Siddhi", "Vyatipata", "Variyan", "Parigha", "Shiva", "Siddha",
        "Sadhya", "Shubha", "Shukla", "Brahma", "Indra", "Vaidhriti"
    )

    private val karanasHi = listOf("बव", "बालव", "कौलव", "तैतिल", "गर", "वणिज", "विष्टि")
    private val karanasEn = listOf("Bava", "Balava", "Kaulava", "Taitila", "Gara", "Vanija", "Vishti")

    private val refAmavasya = LocalDate.of(2027, 2, 6)

    fun getPanchangForDate(date: LocalDate): DayPanchang {
        val daysDiff = ChronoUnit.DAYS.between(refAmavasya, date).toDouble()
        val lunarAge = ((daysDiff % 29.53059) + 29.53059) % 29.53059
        val tithiIndex = (((lunarAge / 29.53059) * 30.0).toInt() + 29) % 30
        val isShukla = tithiIndex < 15
        val idx15 = tithiIndex % 15

        val nakDiff = ((daysDiff % 27.32166) + 27.32166) % 27.32166
        val nakIndex = (((nakDiff / 27.32166) * 27.0).toInt() + 21) % 27

        val yogIndex = ((daysDiff.toInt() % 27) + 27) % 27
        val karanIndex = ((daysDiff.toInt() % 7) + 7) % 7

        val rahuKaal = when (date.dayOfWeek) {
            DayOfWeek.SUNDAY -> "04:30 PM - 06:00 PM"
            DayOfWeek.MONDAY -> "07:30 AM - 09:00 AM"
            DayOfWeek.TUESDAY -> "03:00 PM - 04:30 PM"
            DayOfWeek.WEDNESDAY -> "12:00 PM - 01:30 PM"
            DayOfWeek.THURSDAY -> "01:30 PM - 03:00 PM"
            DayOfWeek.FRIDAY -> "10:30 AM - 12:00 PM"
            DayOfWeek.SATURDAY -> "09:00 AM - 10:30 AM"
        }

        val basePanchang = DayPanchang(
            tithiHi = if (isShukla) tithisShuklaHi[idx15] else tithisKrishnaHi[idx15],
            tithiEn = if (isShukla) tithisShuklaEn[idx15] else tithisKrishnaEn[idx15],
            pakshaHi = if (isShukla) "शुक्ल पक्ष" else "कृष्ण पक्ष",
            pakshaEn = if (isShukla) "Shukla Paksha" else "Krishna Paksha",
            nakshatraHi = nakshatrasHi[nakIndex],
            nakshatraEn = nakshatrasEn[nakIndex],
            yogHi = yogasHi[yogIndex],
            yogEn = yogasEn[yogIndex],
            karanHi = karanasHi[karanIndex],
            karanEn = karanasEn[karanIndex],
            rahuKaal = rahuKaal,
            isShukla = isShukla,
            tithiIndex = tithiIndex
        )
        val ov = LivePanchangSync.overrides[date]
        return if (ov == null) basePanchang else basePanchang.copy(
            tithiHi = ov.tithiHi ?: basePanchang.tithiHi,
            tithiEn = ov.tithiEn ?: basePanchang.tithiEn,
            nakshatraHi = ov.nakshatraHi ?: basePanchang.nakshatraHi,
            nakshatraEn = ov.nakshatraEn ?: basePanchang.nakshatraEn
        )
    }

    fun getVikramSamvat(month: Int): Int = if (month >= 4) 2084 else 2083
    fun getShakaSamvat(month: Int): Int = if (month >= 4) 1949 else 1948
}
