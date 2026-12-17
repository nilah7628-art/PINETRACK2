package com.pinetrack.ui.screens.jadwal

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Compost
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.data.ScheduleStore
import com.pinetrack.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahEditJadwalScreen(
    scheduleId: String? = null,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val existing = remember(scheduleId) { scheduleId?.let { ScheduleStore.findById(it) } }
    val now = remember { Date() }
    val defaultDate = remember { SimpleDateFormat("dd/MM/yyyy", Locale.US).format(now) }
    var jenisPerawatan by remember { mutableStateOf(existing?.careType ?: "Pupuk") }
    var namaJadwal by remember { mutableStateOf(existing?.title ?: "") }
    var tanggalMulai by remember { mutableStateOf(existing?.date ?: defaultDate) }
    var jamPengingat by remember { mutableStateOf(existing?.time ?: "07:30 AM") }
    var pengulangan by remember { mutableStateOf(existing?.frequency ?: "Tiap 7 Hari") }

    val frequencies = listOf("Sekali Saja", "Setiap Hari", "Tiap 7 Hari", "Tiap 14 Hari")

    val infoText = when (pengulangan) {
        "Sekali Saja" -> "Jadwal Berjalan Sekali Saja: Pengingat hanya aktif pada tanggal terpilih pukul $jamPengingat."
        "Setiap Hari" -> "Jadwal Berulang Setiap Hari: Pengingat aktif setiap hari pukul $jamPengingat."
        "Tiap 7 Hari" -> "Jadwal Berulang Tiap 7 Hari: Pengingat aktif setiap 7 hari pukul $jamPengingat."
        else -> "Jadwal Berulang Tiap 14 Hari: Pengingat aktif setiap 14 hari pukul $jamPengingat."
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (scheduleId == null) "Tambah Jadwal" else "Edit Jadwal", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SurfaceWhite)
            )
        },
        containerColor = BackgroundLight
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Jenis Perawatan Segment Selector
            Text("Jenis Perawatan", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PerawatanChip(
                    label = "Siram",
                    icon = Icons.Default.WaterDrop,
                    selected = jenisPerawatan == "Siram",
                    onClick = { jenisPerawatan = "Siram"; if (namaJadwal.isEmpty()) namaJadwal = "Penyiraman Pagi" },
                    modifier = Modifier.weight(1f)
                )
                PerawatanChip(
                    label = "Pupuk",
                    icon = Icons.Default.Compost,
                    selected = jenisPerawatan == "Pupuk",
                    onClick = { jenisPerawatan = "Pupuk"; if (namaJadwal.isEmpty()) namaJadwal = "Pemupukan NPK Cair" },
                    modifier = Modifier.weight(1f)
                )
                PerawatanChip(
                    label = "Penyiangan",
                    icon = Icons.Default.Grass,
                    selected = jenisPerawatan == "Penyiangan",
                    onClick = { jenisPerawatan = "Penyiangan"; if (namaJadwal.isEmpty()) namaJadwal = "Penyiangan Gulma Rutin" },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Nama Jadwal
            OutlinedTextField(
                value = namaJadwal,
                onValueChange = { namaJadwal = it },
                label = { Text("Nama Jadwal") },
                placeholder = { Text("Contoh: Pemupukan NPK Cair") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = tanggalMulai,
                    onValueChange = { tanggalMulai = it },
                    label = { Text("Tanggal Mulai") },
                    leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = jamPengingat,
                    onValueChange = { jamPengingat = it },
                    label = { Text("Jam Pengingat") },
                    leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Pengulangan Otomatis", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            // Frequency Filter Chips Grid
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    frequencies.take(2).forEach { freq ->
                        FilterChip(
                            selected = pengulangan == freq,
                            onClick = { pengulangan = freq },
                            label = { Text(freq) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    frequencies.drop(2).forEach { freq ->
                        FilterChip(
                            selected = pengulangan == freq,
                            onClick = { pengulangan = freq },
                            label = { Text(freq) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Info Box
            Surface(
                color = GreenLight,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = infoText,
                    style = MaterialTheme.typography.bodyMedium.copy(color = GreenPrimary, fontWeight = FontWeight.SemiBold),
                    modifier = Modifier.padding(14.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    ScheduleStore.addOrUpdate(
                        id = scheduleId,
                        title = namaJadwal,
                        careType = jenisPerawatan,
                        date = tanggalMulai,
                        time = jamPengingat,
                        frequency = pengulangan
                    )
                    Toast.makeText(
                        context,
                        if (scheduleId == null) "Jadwal berhasil ditambahkan" else "Jadwal berhasil diperbarui",
                        Toast.LENGTH_SHORT
                    ).show()
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Simpan Jadwal", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }

            if (existing != null) {
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {
                        ScheduleStore.delete(existing.id)
                        Toast.makeText(context, "Jadwal dihapus", Toast.LENGTH_SHORT).show()
                        onNavigateBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Hapus Jadwal", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PerawatanChip(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (selected) GreenPrimary else SurfaceWhite,
        contentColor = if (selected) SurfaceWhite else TextPrimary,
        shape = RoundedCornerShape(12.dp),
        border = if (!selected) CardDefaults.outlinedCardBorder() else null,
        modifier = modifier.clickable { onClick() }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(12.dp)
        ) {
            Icon(imageVector = icon, contentDescription = label)
            Spacer(modifier = Modifier.height(4.dp))
            Text(label, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}
