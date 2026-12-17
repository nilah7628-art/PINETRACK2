package com.pinetrack.ui.screens.profil

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BantuanPanduanScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bantuan & Panduan", fontWeight = FontWeight.Bold) },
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
            Card(
                colors = CardDefaults.cardColors(containerColor = GreenPrimary),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.HelpOutline, contentDescription = null, tint = SurfaceWhite, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text("Panduan Singkat Kebun", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
                        Text("Langkah mudah menggunakan fitur PineTrack", style = MaterialTheme.typography.bodyMedium.copy(color = SurfaceWhite.copy(alpha = 0.8f)))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Cara Menggunakan Aplikasi", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(12.dp))

            HelpCard(
                title = "Dokumentasi Tanaman",
                description = "Buka menu Kamera untuk memotret perkembangan daun dan buah nanas secara berkala, tetap bisa diakses saat sinyal lemah.",
                icon = Icons.Default.CameraAlt,
                bgColor = GreenLight,
                iconTint = GreenPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpCard(
                title = "Atur Jadwal & Pengingat",
                description = "Masuk ke tab Jadwal untuk menambah pengingat otomatis pemupukan NPK dan penyiraman harian.",
                icon = Icons.Default.CalendarMonth,
                bgColor = PineappleLight,
                iconTint = OrangeBadge
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpCard(
                title = "Diskusi Komunitas Petani",
                description = "Gunakan tab Komunitas untuk bertanya dan berbagi pengalaman budidaya dengan sesama petani nanas.",
                icon = Icons.Default.Forum,
                bgColor = Color(0xFFE0F2FE),
                iconTint = Color(0xFF0284C7)
            )
        }
    }
}

@Composable
fun HelpCard(
    title: String,
    description: String,
    icon: ImageVector,
    bgColor: androidx.compose.ui.graphics.Color,
    iconTint: androidx.compose.ui.graphics.Color
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
