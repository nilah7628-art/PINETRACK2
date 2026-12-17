package com.pinetrack.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.R
import com.pinetrack.data.ScheduleStore
import com.pinetrack.data.UserProfileStore
import com.pinetrack.data.WeatherCategory
import com.pinetrack.data.WeatherRepository
import com.pinetrack.ui.screens.kebun.DocumentationStore
import com.pinetrack.ui.screens.kebun.PineTrackPhoto
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private val BerandaBg = Color(0xFFFDFCF4)
private val BerandaDarkGreen = Color(0xFF1F4E1F)
private val BerandaCardBorder = Color(0xFFDCE5D3)
private val BerandaYellowBg = Color(0xFFFAF2B8)
private val BerandaYellowBorder = Color(0xFFEDE29D)
private val BerandaGreenSoft = Color(0xFFEAF6E6)
private val BerandaTextDark = Color(0xFF1A202C)
private val BerandaTextMuted = Color(0xFF64748B)

@Composable
fun HomeScreen(
    onNavigateToNotifications: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToCatatAktivitas: () -> Unit,
    onNavigateToEdukasi: () -> Unit,
    onNavigateToDokumentasi: () -> Unit,
    onNavigateToPrediksiPanen: () -> Unit,
    onNavigateToJadwal: () -> Unit = {}
) {
    val todaySchedules = ScheduleStore.items.filter { it.isToday }
    val pendingCount = todaySchedules.count { !it.isDone }
    val latestDoc = DocumentationStore.items.firstOrNull()
    var weatherInfo by remember { mutableStateOf(WeatherRepository.defaultBengkalisWeather()) }
    var isRefreshingWeather by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        weatherInfo = WeatherRepository.fetchBengkalisWeather()
    }

    val currentHour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val isNight = currentHour >= 18 || currentHour < 6
    val greetingText = remember(currentHour) {
        when (currentHour) {
            in 4..10 -> "Selamat pagi,"
            in 11..14 -> "Selamat siang,"
            in 15..17 -> "Selamat sore,"
            else -> "Selamat malam,"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BerandaBg)
            .verticalScroll(rememberScrollState())
    ) {
        // Header with Faded Pineapple Field Background
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.beranda_header_bg),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                alignment = BiasAlignment(0f, -0.15f),
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to BerandaBg.copy(alpha = 0.94f),
                            0.45f to BerandaBg.copy(alpha = 0.72f),
                            1.0f to BerandaBg.copy(alpha = 0.12f)
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.60f to BerandaBg.copy(alpha = 0.35f),
                            1.0f to BerandaBg
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                // Top Bar: Logo + Title | Notification + Profile
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .border(1.dp, BerandaCardBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo_pinetrack),
                                contentDescription = "Logo PineTrack",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "PineTrack",
                                color = BerandaDarkGreen,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Monitoring Kebun Nanas",
                                color = BerandaTextMuted,
                                fontSize = 11.sp
                            )
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(BerandaYellowBg)
                                .clickable(onClick = onNavigateToNotifications),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifikasi",
                                tint = BerandaTextDark,
                                modifier = Modifier.size(19.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-3).dp, y = 3.dp)
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFA16207))
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .border(1.dp, BerandaCardBorder, CircleShape)
                                .clickable(onClick = onNavigateToProfile),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profil",
                                tint = BerandaDarkGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Greeting
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = greetingText,
                        color = BerandaTextDark,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = if (isNight) Icons.Default.NightsStay else Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = if (isNight) Color(0xFF475569) else Color(0xFFB48300),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = UserProfileStore.namaLengkap,
                    color = BerandaDarkGreen,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Location & Offline Status Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = BerandaDarkGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = UserProfileStore.namaKebun,
                            color = BerandaTextMuted,
                            fontSize = 12.sp
                        )
                    }

                    Surface(
                        color = BerandaGreenSoft,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, Color(0xFFD0E8C9))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircleOutline,
                                contentDescription = null,
                                tint = BerandaDarkGreen,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Tersedia Offline",
                                color = BerandaDarkGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {

        // Weather Card (Bengkalis live weather)
        val nightMode = weatherInfo.isNight || isNight
        val weatherIcon = when (weatherInfo.weatherCategory) {
            WeatherCategory.SUNNY, WeatherCategory.PARTLY_CLOUDY ->
                if (nightMode) Icons.Default.NightsStay else Icons.Default.WbSunny
            WeatherCategory.CLOUDY -> Icons.Default.Cloud
            WeatherCategory.RAIN -> Icons.Default.Grain
            WeatherCategory.STORM -> Icons.Default.Thunderstorm
        }
        Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BerandaCardBorder),
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    if (!isRefreshingWeather) {
                        scope.launch {
                            isRefreshingWeather = true
                            weatherInfo = WeatherRepository.fetchBengkalisWeather()
                            isRefreshingWeather = false
                        }
                    }
                }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(BerandaYellowBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = weatherIcon,
                            contentDescription = null,
                            tint = BerandaTextDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isRefreshingWeather) "Memperbarui cuaca..." else weatherInfo.condition,
                                color = BerandaTextDark,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = weatherInfo.detailText,
                            color = BerandaTextMuted,
                            fontSize = 11.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${weatherInfo.currentTempC}°C",
                    color = BerandaDarkGreen,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Two Stat Cards: Estimasi Panen & Kondisi Kebun
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Left: Estimasi Panen
            Surface(
                color = BerandaYellowBg,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BerandaYellowBorder),
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onNavigateToPrediksiPanen)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Estimasi Panen",
                            color = Color(0xFF4A5568),
                            fontSize = 12.sp
                        )
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = Color(0xFF4A5568),
                            modifier = Modifier.size(15.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    val harvestDateText = remember {
                        val cal = Calendar.getInstance()
                        cal.add(Calendar.DAY_OF_YEAR, 18)
                        SimpleDateFormat("d MMM yyyy", Locale("id", "ID")).format(cal.time)
                    }
                    Text(
                        text = "18 Hari",
                        color = BerandaTextDark,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = harvestDateText,
                        color = Color(0xFF4A5568),
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.78f)
                                .fillMaxHeight()
                                .clip(CircleShape)
                                .background(BerandaDarkGreen)
                        )
                    }
                }
            }

            // Right: Kondisi Kebun
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BerandaCardBorder),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Kondisi Kebun",
                            color = Color(0xFF4A5568),
                            fontSize = 12.sp
                        )
                        Surface(
                            color = BerandaGreenSoft,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Sehat",
                                color = BerandaDarkGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "96%",
                        color = BerandaDarkGreen,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Fase berbunga",
                        color = Color(0xFF4A5568),
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Minggu ke-14",
                        color = BerandaDarkGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Catat Aktivitas Button
        Button(
            onClick = onNavigateToCatatAktivitas,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BerandaDarkGreen)
        ) {
            Icon(
                imageVector = Icons.Default.EditNote,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Catat Aktivitas",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Edukasi Tanaman Card
        Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BerandaCardBorder),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onNavigateToEdukasi)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(BerandaGreenSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = BerandaDarkGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Edukasi Tanaman",
                            color = BerandaTextDark,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Panduan kebun & perawatan nanas",
                            color = BerandaTextMuted,
                            fontSize = 11.sp
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = BerandaTextMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Jadwal Hari Ini Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Jadwal Hari Ini",
                    color = BerandaTextDark,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                if (pendingCount > 0) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFACC15)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = pendingCount.toString(),
                            color = BerandaTextDark,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Text(
                text = "Lihat semua",
                color = BerandaDarkGreen,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clickable(onClick = onNavigateToJadwal)
                    .padding(vertical = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Schedule Items
        todaySchedules.forEach { item ->
            val badgeText = when {
                item.isDone -> "Selesai"
                item.isAuto -> "Otomatis"
                else -> "Terjadwal"
            }
            Surface(
                color = if (item.isDone) Color(0xFFF5F8F1) else Color.White,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BerandaCardBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { ScheduleStore.toggleDone(item.id) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (item.isDone) BerandaDarkGreen else Color.Transparent)
                                .border(
                                    width = 1.5.dp,
                                    color = BerandaDarkGreen,
                                    shape = RoundedCornerShape(6.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (item.isDone) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = item.title,
                                color = if (item.isDone) BerandaTextMuted else BerandaTextDark,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = if (item.isDone) TextDecoration.LineThrough else TextDecoration.None
                            )
                            Text(
                                text = item.subtitle,
                                color = BerandaTextMuted,
                                fontSize = 11.sp
                            )
                        }
                    }

                    Surface(
                        color = if (item.isDone) BerandaGreenSoft else BerandaYellowBg,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            if (item.isDone) Color(0xFFD0E8C9) else BerandaYellowBorder
                        )
                    ) {
                        Text(
                            text = badgeText,
                            color = if (item.isDone) BerandaDarkGreen else Color(0xFF5C4B00),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Dokumentasi Tanaman Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Dokumentasi Tanaman",
                color = BerandaTextDark,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Riwayat",
                color = BerandaDarkGreen,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clickable(onClick = onNavigateToDokumentasi)
                    .padding(vertical = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Dokumentasi Card
        Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BerandaCardBorder),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onNavigateToDokumentasi)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PineTrackPhoto(
                    photoPath = latestDoc?.photoPath,
                    fallbackRes = latestDoc?.imageRes ?: R.drawable.onboarding_1,
                    contentDescription = "Dokumentasi Kebun",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${latestDoc?.date ?: "4 Des"} · ${latestDoc?.week ?: "Minggu ke-14"}",
                        color = BerandaDarkGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = latestDoc?.title ?: "Bakal buah mulai mekar",
                        color = BerandaTextDark,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = latestDoc?.note ?: "Pertumbuhan buah normal & sehat",
                        color = BerandaTextMuted,
                        fontSize = 12.sp,
                        maxLines = 1
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
