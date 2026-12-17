package com.pinetrack.ui.screens.auth

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.R

data class OnboardingPage(
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val borderColor: Color
)

val onboardingPages = listOf(
    OnboardingPage(
        title = "Kelola Kebun Nanas Lebih Mudah",
        description = "Pendamping harian untuk merawat tanaman nanas dari masa tanam hingga panen dalam satu genggaman.",
        imageRes = R.drawable.onboarding_1,
        borderColor = Color(0xFFF3E8A6)
    ),
    OnboardingPage(
        title = "Jadwal & Pengingat Otomatis",
        description = "Tak perlu takut lupa menyiram atau memupuk. PineTrack mengingatkan perawatan harian secara otomatis tepat waktu.",
        imageRes = R.drawable.onboarding_2,
        borderColor = Color(0xFFD1E5B8)
    ),
    OnboardingPage(
        title = "Dokumentasi & Prediksi Panen",
        description = "Simpan foto perkembangan tiap minggu, baca panduan edukasi, diskusi di komunitas petani, dan pantau prediksi panen meski sinyal lemah.",
        imageRes = R.drawable.onboarding_3,
        borderColor = Color(0xFFF3E8A6)
    ),
    OnboardingPage(
        title = "Deteksi & Mitigasi Hama Penyakit",
        description = "Kenali gejala penyakit dan serangan hama pada tanaman nanas lebih dini, lengkap dengan langkah mitigasi dan penanganannya.",
        imageRes = R.drawable.onboarding_4,
        borderColor = Color(0xFFD1E5B8)
    )
)

@Composable
fun OnboardingScreen(
    onFinishOnboarding: () -> Unit,
    onSkip: () -> Unit
) {
    var currentPage by remember { mutableIntStateOf(0) }
    val page = onboardingPages[currentPage]
    val creamBg = Color(0xFFFCF6DB)
    val darkGreen = Color(0xFF1F4E1F)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (currentPage == 0) {
                Text(
                    text = "PineTrack",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = darkGreen,
                        fontWeight = FontWeight.Bold
                    )
                )
            } else {
                IconButton(
                    onClick = { currentPage-- },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Kembali",
                        tint = Color(0xFF2D3748)
                    )
                }
            }

            if (currentPage < onboardingPages.size - 1) {
                TextButton(onClick = onSkip) {
                    Text(
                        text = "Lewati",
                        color = Color(0xFF4A5568),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {
                Text(
                    text = "Langkah Terakhir",
                    color = Color(0xFF6B7280),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }

        // Center Illustration & Text
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(210.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(
                        width = 4.dp,
                        color = page.borderColor,
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                Image(
                    painter = painterResource(id = page.imageRes),
                    contentDescription = page.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = page.title,
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Color(0xFF1A202C),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = page.description,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF4A5568),
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }

        // Action Button & Bottom Dots
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        ) {
            Button(
                onClick = {
                    if (currentPage < onboardingPages.size - 1) {
                        currentPage++
                    } else {
                        onFinishOnboarding()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = darkGreen)
            ) {
                Text(
                    text = if (currentPage == onboardingPages.size - 1) "Mulai Sekarang" else "Lanjut",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Indicator dots
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                onboardingPages.indices.forEach { index ->
                    val isSelected = index == currentPage
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 3.dp)
                            .width(if (isSelected) 22.dp else 6.dp)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) darkGreen
                                else Color(0xFFC5C9B8)
                            )
                    )
                }
            }
        }
    }
}
