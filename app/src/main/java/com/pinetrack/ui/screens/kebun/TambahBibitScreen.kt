package com.pinetrack.ui.screens.kebun

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.data.UserProfileStore
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahBibitScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var namaKebun by remember { mutableStateOf(UserProfileStore.namaKebun) }
    var varietas by remember { mutableStateOf("Nanas Madu") }
    var jenisAsalBibit by remember { mutableStateOf("Tunas Mahkota") }
    var tanggalTanam by remember { mutableStateOf("12/08/2026") }
    var jumlahBibit by remember { mutableStateOf("500 Batang") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Bibit Baru", fontWeight = FontWeight.Bold) },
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
            Text(
                "Penambahan Bibit Kebun",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "Catat penanaman bibit baru di Kebun Nanas Subang agar usia tanaman dan jadwal perawatannya terpantau otomatis.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
            )

            OutlinedTextField(
                value = namaKebun,
                onValueChange = { namaKebun = it },
                label = { Text("Nama Kebun / Blok") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = varietas,
                onValueChange = { varietas = it },
                label = { Text("Varietas Nanas") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text("Jenis Asal Bibit", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Tunas Mahkota", "Tunas Batang", "Kultur Jaringan").forEach { item ->
                    FilterChip(
                        selected = jenisAsalBibit == item,
                        onClick = { jenisAsalBibit = item },
                        label = { Text(item) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = tanggalTanam,
                onValueChange = { tanggalTanam = it },
                label = { Text("Tanggal Tanam") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = jumlahBibit,
                onValueChange = { jumlahBibit = it },
                label = { Text("Jumlah Bibit Ditanam") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Bibit baru ($jumlahBibit) berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Simpan Bibit Baru", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }
        }
    }
}
