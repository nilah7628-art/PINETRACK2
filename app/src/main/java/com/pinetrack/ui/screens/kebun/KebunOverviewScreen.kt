package com.pinetrack.ui.screens.kebun

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.data.UserProfileStore
import com.pinetrack.ui.theme.*

@Composable
fun KebunOverviewScreen(
    onNavigateToPrediksiPanen: () -> Unit,
    onNavigateToTambahBibit: () -> Unit,
    onNavigateToUbahKebun: () -> Unit,
    onNavigateToDokumentasi: () -> Unit,
    onNavigateToEdukasi: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Text("Manajemen Kebun", style = MaterialTheme.typography.headlineMedium)
        Text("Pantau usia tanaman, bibit & estimasi panen", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Main Farm Card
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(UserProfileStore.namaKebun, style = MaterialTheme.typography.titleLarge)
                        Text("Pemilik: ${UserProfileStore.namaLengkap} · ${UserProfileStore.varietas}", style = MaterialTheme.typography.bodyMedium)
                    }
                    IconButton(onClick = onNavigateToUbahKebun) {
                        Icon(Icons.Default.Edit, contentDescription = "Ubah Kebun", tint = GreenPrimary)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider(color = BorderLight)
                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = PineappleLight, shape = RoundedCornerShape(12.dp)) {
                        Icon(Icons.Default.Park, contentDescription = null, tint = OrangeBadge, modifier = Modifier.padding(12.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Usia Tanaman", style = MaterialTheme.typography.labelMedium)
                        Text("Minggu ke-14 · Fase Berbunga", style = MaterialTheme.typography.titleMedium.copy(color = GreenPrimary))
                        Text("Mulai tanam: 1 Sep 2026 · Panen: 24 Des 2026", style = MaterialTheme.typography.bodyMedium)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onNavigateToPrediksiPanen,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.TrendingUp, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Prediksi Panen", style = MaterialTheme.typography.labelMedium.copy(color = SurfaceWhite, fontWeight = FontWeight.Bold))
                    }

                    OutlinedButton(
                        onClick = onNavigateToTambahBibit,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Tambah Bibit", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Feature Navigation List
        Text("Fitur Perawatan & Monitoring", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))

        MenuNavigationCard(
            title = "Dokumentasi & Galeri Foto",
            subtitle = "Pantau perkembangan nanas dari minggu ke minggu",
            icon = Icons.Default.CameraAlt,
            bgColor = GreenLight,
            iconTint = GreenPrimary,
            onClick = onNavigateToDokumentasi
        )

        Spacer(modifier = Modifier.height(10.dp))

        MenuNavigationCard(
            title = "Panduan Edukasi Offline",
            subtitle = "Dosis pupuk, tips penyiraman & ciri nanas siap panen",
            icon = Icons.Default.MenuBook,
            bgColor = PineappleLight,
            iconTint = OrangeBadge,
            onClick = onNavigateToEdukasi
        )
    }
}

@Composable
fun MenuNavigationCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    bgColor: androidx.compose.ui.graphics.Color,
    iconTint: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextMuted)
        }
    }
}
