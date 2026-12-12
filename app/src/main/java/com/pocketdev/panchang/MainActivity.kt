package com.pocketdev.panchang

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Calendar2027App()
        }
    }
}

// Kishore Jantri (Panchang) Printed-Paper Palette
private val BrightSaffron = Color(0xFFC62828) // Jantri Red
private val DeepOrange = Color(0xFF111111)    // Jantri Ink Black
private val SoftBg = Color(0xFFFFFFFF)        // Crisp Paper White
private val CardWhite = Color(0xFFFFFFFF)
private val CellBorder = Color(0xFF222222)    // Sharp Black Grid Lines
private val FestivalBg = Color(0xFFFFF5F5)    // Subtle Red Tint for Holidays
private val HolidayRed = Color(0xFFC62828)    // Jantri Red for Sundays & Holidays
private val NoteBlue = Color(0xFF1565C0)

private val weekdayColors = listOf(
    Color(0xFFC62828), // रविवार - Red
    Color(0xFF111111), // सोमवार - Black
    Color(0xFF111111), // मंगलवार - Black
    Color(0xFF111111), // बुधवार - Black
    Color(0xFF111111), // गुरुवार - Black
    Color(0xFF111111), // शुक्रवार - Black
    Color(0xFF111111)  // शनिवार - Black
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Calendar2027App() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("panchang_notes_2027", Context.MODE_PRIVATE) }

    var selectedTab by remember { mutableStateOf(0) } // 0: Calendar, 1: Festivals, 2: About
    var currentMonth by remember { mutableStateOf(1) } // Jan 2027 default
    var selectedDate by remember { mutableStateOf(LocalDate.of(2027, 1, 1)) }
    var isHindi by remember { mutableStateOf(true) }
    var notesVersion by remember { mutableStateOf(0) }
    var liveVersion by remember { mutableStateOf(0) }
    var showNoteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        LivePanchangSync.loadCached(context)
        liveVersion++
        LivePanchangSync.fetchInBackground(context) {
            liveVersion++
        }
    }

    val getNote: (LocalDate) -> String = { date ->
        // read notesVersion so Compose recomposes on save
        val v = notesVersion
        prefs.getString(date.toString(), "") ?: ""
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = BrightSaffron,
            background = SoftBg,
            surface = CardWhite
        )
    ) {
        Scaffold(
            containerColor = SoftBg,
            topBar = {
                SmallTopAppBar(
                    title = {
                        Text(
                            text = if (isHindi) "कैलेंडर 2027" else "Calendar 2027",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    },
                    colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = BrightSaffron),
                    actions = {
                        TextButton(onClick = { isHindi = !isHindi }) {
                            Text(
                                text = if (isHindi) "EN" else "हिन्दी",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar(containerColor = CardWhite) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Text("📅", fontSize = 18.sp) },
                        label = { Text(if (isHindi) "कैलेंडर" else "Calendar", fontSize = 12.sp) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Text("🪔", fontSize = 18.sp) },
                        label = { Text(if (isHindi) "पर्व / व्रत" else "Festivals", fontSize = 12.sp) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Text("ℹ️", fontSize = 18.sp) },
                        label = { Text(if (isHindi) "जानकारी" else "About", fontSize = 12.sp) }
                    )
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (selectedTab) {
                    0 -> CalendarTab(
                        currentMonth = currentMonth,
                        onMonthChange = { m ->
                            currentMonth = m
                            selectedDate = LocalDate.of(2027, m, 1)
                        },
                        selectedDate = selectedDate,
                        onSelectDate = { selectedDate = it },
                        isHindi = isHindi,
                        getNote = getNote,
                        onEditNote = { showNoteDialog = true },
                        onShareDate = { date, panchang, fest, note ->
                            shareDateInfo(context, date, panchang, fest, note, isHindi)
                        }
                    )
                    1 -> FestivalsTab(
                        isHindi = isHindi,
                        onSelectFestivalDate = { date ->
                            currentMonth = date.monthValue
                            selectedDate = date
                            selectedTab = 0
                        }
                    )
                    2 -> AboutTab(
                        isHindi = isHindi,
                        onShareApp = { shareApp(context, isHindi) }
                    )
                }
            }
        }

        if (showNoteDialog) {
            var noteText by remember(selectedDate) { mutableStateOf(getNote(selectedDate)) }
            AlertDialog(
                onDismissRequest = { showNoteDialog = false },
                title = {
                    Text(
                        text = if (isHindi) "नोट जोड़ें (${selectedDate.dayOfMonth}/${selectedDate.monthValue}/2027)"
                        else "Add Note (${selectedDate.dayOfMonth}/${selectedDate.monthValue}/2027)",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    OutlinedTextField(
                        value = noteText,
                        onValueChange = { noteText = it },
                        placeholder = {
                            Text(if (isHindi) "अपना नोट यहाँ लिखें..." else "Write your note here...")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 4
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            prefs.edit().putString(selectedDate.toString(), noteText.trim()).apply()
                            notesVersion++
                            showNoteDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrightSaffron)
                    ) {
                        Text(if (isHindi) "सेव करें" else "Save")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showNoteDialog = false }) {
                        Text(if (isHindi) "रद्द करें" else "Cancel")
                    }
                }
            )
        }
    }
}

@Composable
private fun CalendarTab(
    currentMonth: Int,
    onMonthChange: (Int) -> Unit,
    selectedDate: LocalDate,
    onSelectDate: (LocalDate) -> Unit,
    isHindi: Boolean,
    getNote: (LocalDate) -> String,
    onEditNote: () -> Unit,
    onShareDate: (LocalDate, DayPanchang, FestivalInfo?, String) -> Unit
) {
    val yearMonth = YearMonth.of(2027, currentMonth)
    val daysInMonth = yearMonth.lengthOfMonth()
    val firstDayOffset = yearMonth.atDay(1).dayOfWeek.value % 7
    val totalWeeks = (firstDayOffset + daysInMonth + 6) / 7

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
    ) {
        // Month Header Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { if (currentMonth > 1) onMonthChange(currentMonth - 1) },
                        enabled = currentMonth > 1
                    ) {
                        Text("◀", fontSize = 18.sp, color = if (currentMonth > 1) BrightSaffron else Color.LightGray)
                    }

                    val monthTitle = if (isHindi) {
                        "${Calendar2027Data.monthNamesHi[currentMonth - 1]} 2027"
                    } else {
                        "${Calendar2027Data.monthNamesEn[currentMonth - 1]} 2027"
                    }
                    Text(
                        text = monthTitle,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepOrange
                    )

                    IconButton(
                        onClick = { if (currentMonth < 12) onMonthChange(currentMonth + 1) },
                        enabled = currentMonth < 12
                    ) {
                        Text("▶", fontSize = 18.sp, color = if (currentMonth < 12) BrightSaffron else Color.LightGray)
                    }
                }

                val samvatInfo = if (isHindi) {
                    "विक्रम संवत् ${Calendar2027Data.getVikramSamvat(currentMonth)} • शाक ${Calendar2027Data.getShakaSamvat(currentMonth)} • ${Calendar2027Data.hinduMonthsHi[currentMonth - 1]}"
                } else {
                    "Vikram Samvat ${Calendar2027Data.getVikramSamvat(currentMonth)} • Shaka ${Calendar2027Data.getShakaSamvat(currentMonth)}"
                }
                Text(
                    text = samvatInfo,
                    fontSize = 11.sp,
                    color = Color(0xFF616161),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Vertical-Week Traditional Calendar Grid
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, CellBorder, RoundedCornerShape(8.dp))
        ) {
            for (weekday in 0 until 7) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(82.dp)
                        .border(0.5.dp, CellBorder)
                ) {
                    Box(
                        modifier = Modifier
                            .width(44.dp)
                            .fillMaxHeight()
                            .background(weekdayColors[weekday]),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isHindi) Calendar2027Data.dayHeadersHi[weekday] else Calendar2027Data.dayHeadersEn[weekday],
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    for (week in 0 until totalWeeks) {
                        val dayNum = week * 7 + weekday - firstDayOffset + 1
                        if (dayNum in 1..daysInMonth) {
                            val date = LocalDate.of(2027, currentMonth, dayNum)
                            val panchang = Calendar2027Data.getPanchangForDate(date)
                            val festival = Calendar2027Data.festivals[date]
                            val hasNote = getNote(date).isNotEmpty()
                            val isSelected = date == selectedDate

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(if (festival != null) FestivalBg else CardWhite)
                                    .then(
                                        if (isSelected) Modifier.border(2.dp, BrightSaffron)
                                        else Modifier.border(0.5.dp, CellBorder)
                                    )
                                    .clickable { onSelectDate(date) }
                                    .padding(horizontal = 2.dp, vertical = 3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(5.dp)
                                                .clip(CircleShape)
                                                .background(if (panchang.isShukla) BrightSaffron else Color(0xFF424242))
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                        Text(
                                            text = if (isHindi) panchang.tithiHi else panchang.tithiEn,
                                            fontSize = 8.sp,
                                            color = Color(0xFF5D4037),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (hasNote) {
                                            Spacer(modifier = Modifier.width(2.dp))
                                            Box(
                                                modifier = Modifier
                                                    .size(5.dp)
                                                    .clip(CircleShape)
                                                    .background(NoteBlue)
                                            )
                                        }
                                    }

                                    Text(
                                        text = dayNum.toString(),
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (weekday == 0 || festival?.isHoliday == true) HolidayRed else Color(0xFF1A1A1A)
                                    )

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = if (isHindi) panchang.nakshatraHi else panchang.nakshatraEn,
                                            fontSize = 8.sp,
                                            color = Color(0xFF757575),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (festival != null) {
                                            Text(
                                                text = if (isHindi) festival.nameHi else festival.nameEn,
                                                fontSize = 7.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DeepOrange,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(Color(0xFFF5EFE6))
                                    .border(0.5.dp, CellBorder)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Selected Date Detail + Note + Share Card
        val selPanchang = Calendar2027Data.getPanchangForDate(selectedDate)
        val selFestival = Calendar2027Data.festivals[selectedDate]
        val selNote = getNote(selectedDate)
        val dayName = selectedDate.dayOfWeek.getDisplayName(
            TextStyle.FULL,
            if (isHindi) Locale("hi", "IN") else Locale.ENGLISH
        )
        val monthName = if (isHindi) {
            Calendar2027Data.monthNamesHi[selectedDate.monthValue - 1]
        } else {
            Calendar2027Data.monthNamesEn[selectedDate.monthValue - 1]
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "${selectedDate.dayOfMonth} $monthName 2027 • $dayName",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrightSaffron
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHindi) "${selPanchang.pakshaHi} • तिथि: ${selPanchang.tithiHi}"
                    else "${selPanchang.pakshaEn} • Tithi: ${selPanchang.tithiEn}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF212121)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isHindi) "नक्षत्र: ${selPanchang.nakshatraHi} | योग: ${selPanchang.yogHi} | करण: ${selPanchang.karanHi}"
                    else "Nakshatra: ${selPanchang.nakshatraEn} | Yog: ${selPanchang.yogEn} | Karan: ${selPanchang.karanEn}",
                    fontSize = 12.sp,
                    color = Color(0xFF616161)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isHindi) "राहुकाल: ${selPanchang.rahuKaal}" else "Rahu Kaal: ${selPanchang.rahuKaal}",
                    fontSize = 12.sp,
                    color = Color(0xFF616161)
                )
                if (selFestival != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isHindi) "🪔 व्रत / पर्व: ${selFestival.nameHi}" else "🪔 Vrat / Festival: ${selFestival.nameEn}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepOrange
                    )
                }
                if (selNote.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isHindi) "📝 नोट: $selNote" else "📝 Note: $selNote",
                        fontSize = 13.sp,
                        color = NoteBlue,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onEditNote,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = if (selNote.isEmpty()) {
                                if (isHindi) "📝 नोट जोड़ें" else "📝 Add Note"
                            } else {
                                if (isHindi) "✏️ नोट बदलें" else "✏️ Edit Note"
                            },
                            fontSize = 13.sp,
                            color = BrightSaffron
                        )
                    }
                    Button(
                        onClick = { onShareDate(selectedDate, selPanchang, selFestival, selNote) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BrightSaffron)
                    ) {
                        Text(
                            text = if (isHindi) "📤 शेयर करें" else "📤 Share",
                            fontSize = 13.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FestivalsTab(
    isHindi: Boolean,
    onSelectFestivalDate: (LocalDate) -> Unit
) {
    var filterIndex by remember { mutableStateOf(0) } // 0: All, 1: Holidays, 2: Ekadashi, 3: Purnima/Amavasya
    val filtersHi = listOf("सभी", "छुट्टियां", "एकादशी", "पूर्णिमा / अमावस्या")
    val filtersEn = listOf("All", "Holidays", "Ekadashi", "Purnima / Amavasya")

    val allFestivals = remember { Calendar2027Data.festivals.values.sortedBy { it.date } }
    val filtered = remember(filterIndex) {
        when (filterIndex) {
            1 -> allFestivals.filter { it.isHoliday }
            2 -> allFestivals.filter { it.nameEn.contains("Ekadashi", ignoreCase = true) }
            3 -> allFestivals.filter {
                it.nameEn.contains("Purnima", ignoreCase = true) ||
                    it.nameEn.contains("Amavasya", ignoreCase = true)
            }
            else -> allFestivals
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val labels = if (isHindi) filtersHi else filtersEn
            labels.forEachIndexed { idx, label ->
                val selected = filterIndex == idx
                Button(
                    onClick = { filterIndex = idx },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) BrightSaffron else CardWhite,
                        contentColor = if (selected) Color.White else Color(0xFF424242)
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filtered) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectFestivalDate(item.date) },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isHindi) item.nameHi else item.nameEn,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (item.isHoliday) HolidayRed else Color(0xFF212121)
                            )
                            if (item.isHoliday) {
                                Text(
                                    text = if (isHindi) "सार्वजनिक अवकाश" else "Public Holiday",
                                    fontSize = 11.sp,
                                    color = HolidayRed
                                )
                            }
                        }
                        val mName = if (isHindi) Calendar2027Data.monthNamesHi[item.date.monthValue - 1]
                        else Calendar2027Data.monthNamesEn[item.date.monthValue - 1]
                        Text(
                            text = "${item.date.dayOfMonth} $mName",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrightSaffron
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AboutTab(
    isHindi: Boolean,
    onShareApp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (isHindi) "कैलेंडर 2027 (पंचांग)" else "Calendar 2027 (Panchang)",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrightSaffron
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHindi) {
                        "• 100% मुफ्त और ऑफलाइन (बिना इंटरनेट)\n" +
                            "• कोई लॉगिन या साइनअप नहीं\n" +
                            "• कोई विज्ञापन (No Ads) नहीं\n" +
                            "• आपके नोट्स केवल आपके फ़ोन में सुरक्षित रहते हैं"
                    } else {
                        "• 100% Free & Offline\n" +
                            "• No Login or Signup required\n" +
                            "• Completely Ad-Free\n" +
                            "• Your notes are saved locally on your phone"
                    },
                    fontSize = 14.sp,
                    color = Color(0xFF424242),
                    lineHeight = 22.sp
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (isHindi) "गोपनीयता नीति (Privacy Policy)" else "Privacy Policy",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHindi) {
                        "यह ऐप आपका कोई भी व्यक्तिगत डेटा एकत्र या शेयर नहीं करता है। सभी पंचांग गणना और नोट्स पूरी तरह ऑफलाइन आपके डिवाइस पर ही रहते हैं।"
                    } else {
                        "This app does not collect, track, or share any personal data. All calendar calculations and personal notes stay 100% offline on your device."
                    },
                    fontSize = 13.sp,
                    color = Color(0xFF616161),
                    lineHeight = 19.sp
                )
            }
        }

        Button(
            onClick = onShareApp,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrightSaffron)
        ) {
            Text(
                text = if (isHindi) "📤 दोस्तों के साथ शेयर करें" else "📤 Share App with Friends",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

private fun shareDateInfo(
    context: Context,
    date: LocalDate,
    panchang: DayPanchang,
    festival: FestivalInfo?,
    note: String,
    isHindi: Boolean
) {
    val monthName = if (isHindi) Calendar2027Data.monthNamesHi[date.monthValue - 1]
    else Calendar2027Data.monthNamesEn[date.monthValue - 1]
    val text = buildString {
        append("📅 ${date.dayOfMonth} $monthName 2027\n")
        if (isHindi) {
            append("${panchang.pakshaHi} • तिथि: ${panchang.tithiHi}\n")
            append("नक्षत्र: ${panchang.nakshatraHi} | राहुकाल: ${panchang.rahuKaal}\n")
            if (festival != null) append("🪔 पर्व: ${festival.nameHi}\n")
            if (note.isNotEmpty()) append("📝 नोट: $note\n")
        } else {
            append("${panchang.pakshaEn} • Tithi: ${panchang.tithiEn}\n")
            append("Nakshatra: ${panchang.nakshatraEn} | Rahu Kaal: ${panchang.rahuKaal}\n")
            if (festival != null) append("🪔 Festival: ${festival.nameEn}\n")
            if (note.isNotEmpty()) append("📝 Note: $note\n")
        }
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, if (isHindi) "शेयर करें" else "Share"))
}

private fun shareApp(context: Context, isHindi: Boolean) {
    val msg = if (isHindi) {
        "कैलेंडर 2027 (पंचांग, व्रत, त्योहार और नोट्स) - 100% मुफ्त और ऑफलाइन ऐप!"
    } else {
        "Calendar 2027 (Panchang, Vrat, Festivals & Notes) - 100% Free & Offline App!"
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, msg)
    }
    context.startActivity(Intent.createChooser(intent, if (isHindi) "ऐप शेयर करें" else "Share App"))
}
