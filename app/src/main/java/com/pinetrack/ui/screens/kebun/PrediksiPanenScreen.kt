package com.pinetrack.ui.screens.kebun

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrediksiPanenScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prediksi Panen", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(GreenLight)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.WifiOff, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Offline", style = MaterialTheme.typography.labelMedium.copy(color = GreenPrimary))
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
            // Harvest Card Banner
            Card(
                colors = CardDefaults.cardColors(containerColor = GreenPrimary),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Perkiraan Siap Panen", style = MaterialTheme.typography.labelMedium.copy(color = SurfaceWhite.copy(alpha = 0.8f)))
                    Text("18 Hari Lagi", style = MaterialTheme.typography.headlineLarge.copy(color = PineappleYellow))
                    Text("24 Des 2026 · Minggu ke-17 · Blok A1 & A2", style = MaterialTheme.typography.bodyMedium.copy(color = SurfaceWhite))

                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = SurfaceWhite.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Estimasi Hasil", style = MaterialTheme.typography.labelMedium.copy(color = SurfaceWhite.copy(alpha = 0.8f)))
                            Text("1,8 Ton", style = MaterialTheme.typography.titleLarge.copy(color = SurfaceWhite))
                        }
                        Column {
                            Text("Bobot Rata-rata", style = MaterialTheme.typography.labelMedium.copy(color = SurfaceWhite.copy(alpha = 0.8f)))
                            Text("1,4 kg / buah", style = MaterialTheme.typography.titleLarge.copy(color = SurfaceWhite))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Tahapan Pertumbuhan Nanas", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            // Growth Stage Timeline Items
            MilestoneItem(
                title = "Tanam Bibit",
                subtitle = "1 Sep 2026 · Minggu ke-1",
                isCompleted = true,
                isActive = false
            )
            MilestoneItem(
                title = "Fase Vegetatif",
                subtitle = "Minggu ke-4 s.d. ke-11",
                isCompleted = true,
                isActive = false
            )
            MilestoneItem(
                title = "Fase Berbunga",
                subtitle = "Minggu ke-12 s.d. ke-15 (Saat Ini)",
                isCompleted = false,
                isActive = true
            )
            MilestoneItem(
                title = "Panen Optimum",
                subtitle = "24 Des 2026 · Minggu ke-17",
                isCompleted = false,
                isActive = false
            )
        }
    }
}

@Composable
fun MilestoneItem(
    title: String,
    subtitle: String,
    isCompleted: Boolean,
    isActive: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(
                    if (isCompleted) GreenPrimary
                    else if (isActive) PineappleYellow
                    else BorderLight
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isCompleted) {
                Icon(Icons.Default.Check, contentDescription = null, tint = SurfaceWhite, modifier = Modifier.size(20.dp))
            } else if (isActive) {
                Icon(Icons.Default.Spa, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(20.dp))
            } else {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(TextMuted)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = if (isActive || isCompleted) FontWeight.Bold else FontWeight.Normal,
                    color = if (isActive) GreenPrimary else TextPrimary
                )
            )
            Text(subtitle, style = MaterialTheme.typography.bodyMedium)
        }

        if (isActive) {
            Surface(color = GreenLight, shape = RoundedCornerShape(8.dp)) {
                Text(
                    "Aktif",
                    style = MaterialTheme.typography.labelMedium.copy(color = GreenPrimary, fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}
