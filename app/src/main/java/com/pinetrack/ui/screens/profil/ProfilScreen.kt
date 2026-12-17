package com.pinetrack.ui.screens.profil

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.R
import com.pinetrack.data.UserProfileStore
import com.pinetrack.ui.screens.kebun.PineTrackPhoto
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilScreen(
    onNavigateToUbahProfil: () -> Unit,
    onNavigateToUbahKataSandi: () -> Unit,
    onNavigateToBantuan: () -> Unit,
    onLogout: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var autoReminderEnabled by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profil Saya", fontWeight = FontWeight.Bold) },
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
            // Profile Card
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            if (UserProfileStore.avatarPath != null) {
                                PineTrackPhoto(
                                    photoPath = UserProfileStore.avatarPath,
                                    fallbackRes = R.drawable.logo_pinetrack,
                                    contentDescription = "Foto Profil",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                Icon(Icons.Default.Person, contentDescription = null, tint = SurfaceWhite, modifier = Modifier.size(36.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(UserProfileStore.namaLengkap, style = MaterialTheme.typography.titleLarge)
                            Text(UserProfileStore.nomorHp, style = MaterialTheme.typography.bodyMedium)
                            Text(UserProfileStore.email, style = MaterialTheme.typography.bodyMedium)
                        }
                        OutlinedButton(
                            onClick = onNavigateToUbahProfil,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Ubah")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Farm Info Card
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Informasi Kebun", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    InfoRow(label = "Nama Kebun", value = UserProfileStore.namaKebun)
                    InfoRow(label = "Varietas Nanas", value = UserProfileStore.varietas)
                    InfoRow(label = "Mulai Tanam", value = UserProfileStore.tanggalTanam)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Settings Section
            Text("Pengaturan & Informasi", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            var showDevDialog by remember { mutableStateOf(false) }
            var showAboutDialog by remember { mutableStateOf(false) }

            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = GreenPrimary)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Pengingat Otomatis", style = MaterialTheme.typography.titleMedium)
                            Text("Notifikasi harian pukul 07:00 WIB", style = MaterialTheme.typography.bodyMedium)
                        }
                        Switch(
                            checked = autoReminderEnabled,
                            onCheckedChange = { autoReminderEnabled = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = GreenPrimary)
                        )
                    }

                    Divider(color = BorderLight)

                    SettingsMenuItem(
                        title = "Ubah Kata Sandi",
                        icon = Icons.Default.Lock,
                        onClick = onNavigateToUbahKataSandi
                    )

                    Divider(color = BorderLight)

                    SettingsMenuItem(
                        title = "Profil Developer",
                        icon = Icons.Default.Badge,
                        onClick = { showDevDialog = true }
                    )

                    Divider(color = BorderLight)

                    SettingsMenuItem(
                        title = "Tentang Aplikasi",
                        icon = Icons.Default.Info,
                        onClick = { showAboutDialog = true }
                    )

                    Divider(color = BorderLight)

                    SettingsMenuItem(
                        title = "Bantuan & Panduan",
                        icon = Icons.Default.HelpOutline,
                        onClick = onNavigateToBantuan
                    )

                    Divider(color = BorderLight)

                    SettingsMenuItem(
                        title = "Keluar Akun",
                        icon = Icons.Default.ExitToApp,
                        isDanger = true,
                        onClick = onLogout
                    )
                }
            }

            // Modal Dialog Profil Developer
            if (showDevDialog) {
                AlertDialog(
                    onDismissRequest = { showDevDialog = false },
                    shape = RoundedCornerShape(20.dp),
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Group, contentDescription = null, tint = GreenPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Tim Pengembang", fontWeight = FontWeight.Bold)
                        }
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                "Tim Pengembang Aplikasi PineTrack Mobile (Bengkalis, Riau):",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            DeveloperMemberCard(
                                name = "Andi Resti Ramadhani",
                                role = "Frontend Developer",
                                icon = Icons.Default.Code
                            )

                            DeveloperMemberCard(
                                name = "Salsabila Apriyani",
                                role = "Backend Developer",
                                icon = Icons.Default.Storage
                            )

                            DeveloperMemberCard(
                                name = "Nila Narandita",
                                role = "Dokumentator",
                                icon = Icons.Default.Description
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showDevDialog = false }) {
                            Text("Tutup", fontWeight = FontWeight.Bold, color = GreenPrimary)
                        }
                    }
                )
            }

            // Modal Dialog Tentang Aplikasi
            if (showAboutDialog) {
                AlertDialog(
                    onDismissRequest = { showAboutDialog = false },
                    shape = RoundedCornerShape(20.dp),
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = GreenPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Tentang PineTrack", fontWeight = FontWeight.Bold)
                        }
                    },
                    text = {
                        Column {
                            Text("PineTrack Mobile v1.0.0", style = MaterialTheme.typography.titleMedium.copy(color = GreenPrimary, fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "PineTrack adalah aplikasi pendamping harian petani nanas untuk memantau kesehatan kebun, estimasi panen, penjadwalan otomatis, dan forum komunitas.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Fitur Unggulan:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("• 🌤️ Cuaca Realtime BMKG Bengkalis\n• 🍍 Prediksi Panen Nanas Madu\n• 📅 Penjadwalan Otomatis & Catat Perawatan\n• 📸 Dokumentasi Foto & Galeri Offline\n• 📚 Panduan Edukasi Budidaya\n• 💬 Forum Komunitas Petani", style = MaterialTheme.typography.bodyMedium)
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showAboutDialog = false }) {
                            Text("Tutup", fontWeight = FontWeight.Bold, color = GreenPrimary)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Versi 1.0 · PineTrack Mobile",
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = TextPrimary))
    }
}

@Composable
fun SettingsMenuItem(
    title: String,
    icon: ImageVector,
    isDanger: Boolean = false,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = if (isDanger) androidx.compose.ui.graphics.Color.Red else GreenPrimary
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            title,
            style = MaterialTheme.typography.titleMedium.copy(
                color = if (isDanger) androidx.compose.ui.graphics.Color.Red else TextPrimary
            ),
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextMuted)
    }
}

@Composable
fun DeveloperMemberCard(
    name: String,
    role: String,
    icon: ImageVector
) {
    Surface(
        color = GreenLight,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(GreenPrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = SurfaceWhite, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(name, style = MaterialTheme.typography.titleMedium.copy(color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold))
                Text(role, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp, color = TextPrimary))
            }
        }
    }
}
