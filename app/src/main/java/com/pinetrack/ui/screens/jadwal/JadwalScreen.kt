package com.pinetrack.ui.screens.jadwal

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.data.ScheduleStore
import com.pinetrack.data.UserProfileStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val JadwalBg = Color(0xFFFDFCF4)
private val JadwalDarkGreen = Color(0xFF1F4E1F)
private val JadwalCardBorder = Color(0xFFDCE5D3)
private val JadwalYellowBg = Color(0xFFFAF2B8)
private val JadwalYellowBorder = Color(0xFFEDE29D)
private val JadwalGreenSoft = Color(0xFFEAF6E6)
private val JadwalGreenBorder = Color(0xFFD0E8C9)
private val JadwalTextDark = Color(0xFF1A202C)
private val JadwalTextMuted = Color(0xFF64748B)

data class ScheduleItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val isDone: Boolean,
    val isAuto: Boolean,
    val isToday: Boolean,
    val time: String = "07:30 AM",
    val date: String = "06/12/2026",
    val frequency: String = "Tiap 7 Hari",
    val careType: String = "Pupuk"
)

@Composable
fun JadwalScreen(
    onNavigateToTambahJadwal: () -> Unit,
    onNavigateToEditJadwal: (String) -> Unit,
    onNavigateToCatatAktivitas: () -> Unit,
    onNavigateToRiwayat: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabTitles = listOf("Semua", "Otomatis", "Selesai")
    var autoReminderEnabled by remember { mutableStateOf(true) }
    val schedules = ScheduleStore.items

    val filtered = when (selectedTab) {
        1 -> schedules.filter { it.isAuto }
        2 -> schedules.filter { it.isDone }
        else -> schedules.toList()
    }
    val todayItems = filtered.filter { it.isToday }
    val historyItems = filtered.filter { !it.isToday }
    val doneCount = schedules.count { it.isDone }
    val completionPercent = if (selectedTab == 2) 100 else if (schedules.isNotEmpty()) (doneCount * 100) / schedules.size else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JadwalBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Header with top-right + button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Jadwal Perawatan",
                    color = JadwalTextDark,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Penjadwalan otomatis & pengingat harian",
                    color = JadwalTextMuted,
                    fontSize = 12.sp
                )
            }

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(JadwalDarkGreen)
                    .clickable(onClick = onNavigateToTambahJadwal),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Tambah Jadwal",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Yellow Auto Reminder Card
        Surface(
            color = JadwalYellowBg,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, JadwalYellowBorder),
            modifier = Modifier.fillMaxWidth()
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
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = null,
                        tint = JadwalTextDark,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Pengingat Otomatis",
                            color = JadwalTextDark,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (autoReminderEnabled) "Aktif setiap pukul 07:00 WIB" else "Pengingat dinonaktifkan",
                            color = Color(0xFF4A5568),
                            fontSize = 11.sp
                        )
                    }
                }

                Switch(
                    checked = autoReminderEnabled,
                    onCheckedChange = { autoReminderEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = JadwalDarkGreen,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color(0xFFCBD5E1),
                        uncheckedBorderColor = Color.Transparent
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Filter Pills
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabTitles.forEachIndexed { index, title ->
                val isSelected = selectedTab == index
                Surface(
                    color = if (isSelected) JadwalDarkGreen else Color.White,
                    shape = RoundedCornerShape(50),
                    border = if (isSelected) null else BorderStroke(1.dp, JadwalCardBorder),
                    modifier = Modifier.clickable { selectedTab = index }
                ) {
                    Text(
                        text = title,
                        color = if (isSelected) Color.White else JadwalTextDark,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Summary Banner Card
        Surface(
            color = JadwalGreenSoft,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, JadwalGreenBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(JadwalDarkGreen),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircleOutline,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "$doneCount Perawatan Selesai",
                            color = JadwalTextDark,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Minggu ini · ${UserProfileStore.namaKebun}",
                            color = JadwalTextMuted,
                            fontSize = 11.sp
                        )
                    }
                }

                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, JadwalGreenBorder)
                ) {
                    Text(
                        text = "$completionPercent%",
                        color = JadwalDarkGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        val todayDateText = remember {
            val sdf = SimpleDateFormat("EEEE, d MMM", Locale("id", "ID"))
            "Hari Ini · " + sdf.format(Date())
        }

        if (todayItems.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = todayDateText,
                color = JadwalTextDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            todayItems.forEach { item ->
                JadwalTaskCard(
                    item = item,
                    onToggleDone = { ScheduleStore.toggleDone(item.id) },
                    onClick = { onNavigateToEditJadwal(item.id) }
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        if (historyItems.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Riwayat Sebelumnya",
                    color = JadwalTextDark,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Lihat semua",
                    color = JadwalDarkGreen,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onNavigateToRiwayat)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            historyItems.forEach { item ->
                JadwalTaskCard(
                    item = item,
                    onToggleDone = { ScheduleStore.toggleDone(item.id) },
                    onClick = { onNavigateToEditJadwal(item.id) }
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun JadwalTaskCard(
    item: ScheduleItem,
    onToggleDone: () -> Unit,
    onClick: () -> Unit
) {
    val badgeText = when {
        item.isDone -> "Selesai"
        item.isAuto -> "Otomatis"
        else -> "Terjadwal"
    }
    Surface(
        color = if (item.isDone) Color(0xFFF5F8F1) else Color.White,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, JadwalCardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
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
                        .background(if (item.isDone) JadwalDarkGreen else Color.Transparent)
                        .border(1.5.dp, JadwalDarkGreen, RoundedCornerShape(6.dp))
                        .clickable(onClick = onToggleDone),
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
                        color = JadwalTextDark,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = item.subtitle,
                        color = JadwalTextMuted,
                        fontSize = 11.sp
                    )
                }
            }

            Surface(
                color = if (item.isDone) JadwalGreenSoft else JadwalYellowBg,
                shape = RoundedCornerShape(50),
                border = BorderStroke(
                    1.dp,
                    if (item.isDone) JadwalGreenBorder else JadwalYellowBorder
                )
            ) {
                Text(
                    text = badgeText,
                    color = if (item.isDone) JadwalDarkGreen else Color(0xFF5C4B00),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}
