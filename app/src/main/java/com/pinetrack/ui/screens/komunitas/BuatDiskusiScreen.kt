package com.pinetrack.ui.screens.komunitas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.R
import com.pinetrack.data.CommunityStore
import com.pinetrack.ui.screens.kebun.PineTrackPhoto
import com.pinetrack.ui.screens.kebun.rememberGalleryImagePicker
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuatDiskusiScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedTopic by remember { mutableStateOf("Pertumbuhan") }
    val topics = listOf("Pertumbuhan", "Pupuk & Air", "Panen")
    var contentText by remember { mutableStateOf("") }
    var attachedPhotoPath by remember { mutableStateOf<String?>(null) }
    val pickPhoto = rememberGalleryImagePicker { path ->
        attachedPhotoPath = path
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buat Diskusi", fontWeight = FontWeight.Bold) },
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
            // Offline Banner
            Surface(
                color = GreenLight,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.WifiOff, contentDescription = null, tint = GreenPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        "Jika sinyal lemah, diskusi disimpan lokal dan terkirim otomatis saat online.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                    )
                }
            }

            Text("Topik Diskusi", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                topics.forEach { topic ->
                    FilterChip(
                        selected = selectedTopic == topic,
                        onClick = { selectedTopic = topic },
                        label = { Text(topic) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = contentText,
                onValueChange = { contentText = it },
                label = { Text("Pertanyaan atau Pengalaman") },
                placeholder = { Text("Ceritakan kondisi tanaman nanas Anda atau tanyakan tips perawatan kepada petani lain...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Lampirkan Foto Tanaman (Opsional)", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            if (attachedPhotoPath != null) {
                PineTrackPhoto(
                    photoPath = attachedPhotoPath,
                    fallbackRes = R.drawable.onboarding_1,
                    contentDescription = "Lampiran Foto",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            OutlinedButton(
                onClick = pickPhoto,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = GreenPrimary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    if (attachedPhotoPath == null) "Pilih Foto dari Galeri Kebun" else "Ganti Foto Lampiran",
                    color = GreenPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (contentText.isBlank()) {
                        Toast.makeText(context, "Tulis pertanyaan atau pengalaman dulu", Toast.LENGTH_SHORT).show()
                    } else {
                        CommunityStore.addPost(selectedTopic, contentText.trim(), attachedPhotoPath)
                        Toast.makeText(context, "Diskusi berhasil dikirim!", Toast.LENGTH_SHORT).show()
                        onNavigateBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Kirim Diskusi", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }
        }
    }
}
