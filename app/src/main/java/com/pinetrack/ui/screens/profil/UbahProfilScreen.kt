package com.pinetrack.ui.screens.profil

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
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
import com.pinetrack.data.UserProfileStore
import com.pinetrack.ui.screens.kebun.PineTrackPhoto
import com.pinetrack.ui.screens.kebun.rememberGalleryImagePicker
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UbahProfilScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var namaLengkap by remember { mutableStateOf(UserProfileStore.namaLengkap) }
    var nomorHp by remember { mutableStateOf(UserProfileStore.nomorHp) }
    var email by remember { mutableStateOf(UserProfileStore.email) }
    var namaKebun by remember { mutableStateOf(UserProfileStore.namaKebun) }
    var varietas by remember { mutableStateOf(UserProfileStore.varietas) }
    var avatarPath by remember { mutableStateOf(UserProfileStore.avatarPath) }
    val pickAvatar = rememberGalleryImagePicker { path ->
        avatarPath = path
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ubah Profil", fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Photo Avatar Change
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(GreenLight)
                    .clickable(onClick = pickAvatar),
                contentAlignment = Alignment.Center
            ) {
                if (avatarPath != null) {
                    PineTrackPhoto(
                        photoPath = avatarPath,
                        fallbackRes = R.drawable.logo_pinetrack,
                        contentDescription = "Foto Profil",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(Icons.Default.CameraAlt, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(36.dp))
                }
            }
            TextButton(onClick = pickAvatar) {
                Text("Ganti Foto Profil", color = GreenPrimary, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = namaLengkap,
                onValueChange = { namaLengkap = it },
                label = { Text("Nama Lengkap") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = nomorHp,
                onValueChange = { nomorHp = it },
                label = { Text("Nomor Telepon") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = namaKebun,
                onValueChange = { namaKebun = it },
                label = { Text("Nama Kebun") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = varietas,
                onValueChange = { varietas = it },
                label = { Text("Varietas Nanas") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    UserProfileStore.namaLengkap = namaLengkap.ifBlank { "Pak Budi" }
                    UserProfileStore.nomorHp = nomorHp
                    UserProfileStore.email = email
                    UserProfileStore.namaKebun = namaKebun.ifBlank { "Kebun Nanas Subang" }
                    UserProfileStore.varietas = varietas
                    UserProfileStore.avatarPath = avatarPath
                    Toast.makeText(context, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Simpan Perubahan", style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite))
            }
        }
    }
}
