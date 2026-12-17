package com.pinetrack.ui.screens.kebun

import android.widget.Toast
import androidx.compose.foundation.background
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
fun UbahDataKebunScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var namaKebun by remember { mutableStateOf(UserProfileStore.namaKebun) }
    var lokasiKebun by remember { mutableStateOf(UserProfileStore.lokasiKebun) }
    var varietas by remember { mutableStateOf(UserProfileStore.varietas) }
    var jumlahBlok by remember { mutableStateOf(UserProfileStore.jumlahBlok) }
    var luasLahan by remember { mutableStateOf(UserProfileStore.luasLahan) }
    var tanggalTanam by remember { mutableStateOf(UserProfileStore.tanggalTanam) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ubah Data Kebun", fontWeight = FontWeight.Bold) },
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
            OutlinedTextField(
                value = namaKebun,
                onValueChange = { namaKebun = it },
                label = { Text("Nama Kebun") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = lokasiKebun,
                onValueChange = { lokasiKebun = it },
                label = { Text("Lokasi Kebun") },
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

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = jumlahBlok,
                    onValueChange = { jumlahBlok = it },
                    label = { Text("Jumlah Blok") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = luasLahan,
                    onValueChange = { luasLahan = it },
                    label = { Text("Luas Lahan") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = tanggalTanam,
                onValueChange = { tanggalTanam = it },
                label = { Text("Tanggal Mulai Tanam") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                color = PineappleLight,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Perkiraan Panen Otomatis", style = MaterialTheme.typography.labelMedium.copy(color = OrangeBadge, fontWeight = FontWeight.Bold))
                    Text("24 Des 2026 (Minggu ke-17)", style = MaterialTheme.typography.titleMedium.copy(color = TextPrimary))
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    UserProfileStore.namaKebun = namaKebun.ifBlank { UserProfileStore.namaKebun }
                    UserProfileStore.lokasiKebun = lokasiKebun.ifBlank { UserProfileStore.lokasiKebun }
                    UserProfileStore.varietas = varietas
                    UserProfileStore.jumlahBlok = jumlahBlok
                    UserProfileStore.luasLahan = luasLahan
                    UserProfileStore.tanggalTanam = tanggalTanam
                    Toast.makeText(context, "Data kebun disimpan", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Simpan Data Kebun", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }
        }
    }
}
