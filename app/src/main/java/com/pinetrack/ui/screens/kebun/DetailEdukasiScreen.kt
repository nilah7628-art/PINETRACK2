package com.pinetrack.ui.screens.kebun

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailEdukasiScreen(
    articleId: String,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var isBookmarked by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panduan Budidaya", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            isBookmarked = !isBookmarked
                            Toast.makeText(
                                context,
                                if (isBookmarked) "Panduan disimpan offline" else "Dihapus dari simpanan",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Simpan",
                            tint = GreenPrimary
                        )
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
            Surface(color = PineappleLight, shape = RoundedCornerShape(8.dp)) {
                Text(
                    "Prediksi Panen · 5 menit baca",
                    style = MaterialTheme.typography.labelMedium.copy(color = OrangeBadge, fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text("Mengenal Tanda Nanas Siap Panen", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Menentukan waktu panen yang tepat menjaga rasa manis dan kualitas nanas tetap optimal saat dijual atau dikonsumsi.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            GuideStepCard(
                stepNumber = "1",
                title = "Perubahan Warna Pangkal",
                description = "Mata buah di bagian bawah mulai berubah dari hijau tua ke kuning keemasan sekitar 20%-30% dari tinggi buah."
            )

            Spacer(modifier = Modifier.height(12.dp))

            GuideStepCard(
                stepNumber = "2",
                title = "Aroma Buah Khas",
                description = "Tercium aroma manis nanas madu yang lembut dari sekitar area tajuk mahkota saat pagi hari."
            )

            Spacer(modifier = Modifier.height(12.dp))

            GuideStepCard(
                stepNumber = "3",
                title = "Mata Buah Melebar",
                description = "Lekukan antar mata buah melebar dan terasa agak fleksibel saat ditekan lembut dengan ibu jari."
            )
        }
    }
}

@Composable
fun GuideStepCard(
    stepNumber: String,
    title: String,
    description: String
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
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(GreenPrimary),
                contentAlignment = Alignment.Center
            ) {
                Text(stepNumber, style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite, fontWeight = FontWeight.Bold))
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
