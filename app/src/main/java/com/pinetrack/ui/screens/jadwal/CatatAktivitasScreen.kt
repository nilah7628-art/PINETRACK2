package com.pinetrack.ui.screens.jadwal

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.data.ActivityHistoryStore
import com.pinetrack.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatAktivitasScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val now = remember { Date() }
    var jenisPerawatan by remember { mutableStateOf("Siram") }
    var tanggal by remember { mutableStateOf(SimpleDateFormat("dd/MM/yyyy", Locale.US).format(now)) }
    var jam by remember { mutableStateOf(SimpleDateFormat("hh:mm a", Locale.US).format(now)) }

    // Siram Specifics
    var durasiVolume by remember { mutableStateOf("15 menit · 50 liter") }
    var kondisiTanah by remember { mutableStateOf("Lembap") }

    // Pupuk Specifics
    var jenisPupuk by remember { mutableStateOf("NPK Cair") }
    var dosisTakaran by remember { mutableStateOf("20 ml/L") }

    // Penyiangan Specifics
    var kondisiGulma by remember { mutableStateOf("Sedang") }
    var areaDibersihkan by remember { mutableStateOf("Seluruh barisan kebun & pangkal batang") }

    var catatan by remember { mutableStateOf("Penyiraman pagi merata di seluruh barisan Blok A1 & A2.") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catat Aktivitas Kebun", fontWeight = FontWeight.Bold) },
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
                    onClick = { jenisPerawatan = "Siram" },
                    modifier = Modifier.weight(1f)
                )
                PerawatanChip(
                    label = "Pupuk",
                    icon = Icons.Default.Compost,
                    selected = jenisPerawatan == "Pupuk",
                    onClick = { jenisPerawatan = "Pupuk" },
                    modifier = Modifier.weight(1f)
                )
                PerawatanChip(
                    label = "Penyiangan",
                    icon = Icons.Default.Grass,
                    selected = jenisPerawatan == "Penyiangan",
                    onClick = { jenisPerawatan = "Penyiangan" },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = tanggal,
                    onValueChange = { tanggal = it },
                    label = { Text("Tanggal") },
                    leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = jam,
                    onValueChange = { jam = it },
                    label = { Text("Jam") },
                    leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (jenisPerawatan) {
                "Siram" -> {
                    OutlinedTextField(
                        value = durasiVolume,
                        onValueChange = { durasiVolume = it },
                        label = { Text("Durasi / Volume Air") },
                        placeholder = { Text("Contoh: 15 menit atau 50 liter") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Kondisi Tanah Setelah Disiram", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Kering", "Lembap", "Basah").forEach { item ->
                            FilterChip(
                                selected = kondisiTanah == item,
                                onClick = { kondisiTanah = item },
                                label = { Text(item) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                "Pupuk" -> {
                    Text("Jenis Pupuk", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("NPK Cair", "Organik", "Urea").forEach { item ->
                            FilterChip(
                                selected = jenisPupuk == item,
                                onClick = { jenisPupuk = item },
                                label = { Text(item) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = dosisTakaran,
                        onValueChange = { dosisTakaran = it },
                        label = { Text("Dosis & Takaran") },
                        placeholder = { Text("Contoh: 20 ml/L atau 200 gram") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                "Penyiangan" -> {
                    Text("Kondisi Gulma Sebelum Dibersihkan", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Ringan", "Sedang", "Lebat").forEach { item ->
                            FilterChip(
                                selected = kondisiGulma == item,
                                onClick = { kondisiGulma = item },
                                label = { Text(item) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = areaDibersihkan,
                        onValueChange = { areaDibersihkan = it },
                        label = { Text("Area yang Dibersihkan") },
                        placeholder = { Text("Contoh: Seluruh barisan kebun & pangkal batang") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                label = { Text("Catatan Aktivitas (Opsional)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    val (title, type, detailText) = when (jenisPerawatan) {
                        "Pupuk" -> Triple("Pemupukan $jenisPupuk", "Pemupukan", "Dosis $dosisTakaran. $catatan")
                        "Penyiangan" -> Triple("Penyiangan Gulma", "Penyiangan", "Kondisi $kondisiGulma · $areaDibersihkan. $catatan")
                        else -> Triple("Penyiraman Kebun", "Penyiraman", "$durasiVolume · Tanah $kondisiTanah. $catatan")
                    }
                    ActivityHistoryStore.add(
                        title = title,
                        datetime = "$tanggal · $jam",
                        type = type,
                        detail = detailText.trim()
                    )
                    Toast.makeText(context, "Aktivitas berhasil dicatat!", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Simpan Aktivitas", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }
        }
    }
}
