package com.pinetrack.ui.screens.kebun

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.ui.theme.*

data class EducationArticle(
    val id: String,
    val category: String,
    val title: String,
    val readTime: String,
    val summary: String
)

val educationArticles = listOf(
    EducationArticle(
        id = "1",
        category = "Panen",
        title = "Mengenal Tanda Nanas Siap Panen",
        readTime = "5 menit baca",
        summary = "Ciri warna kulit, aroma buah, dan perkiraan hari panen dari minggu ke-14 hingga panen."
    ),
    EducationArticle(
        id = "2",
        category = "Pemupukan",
        title = "Dosis Pupuk NPK Fase Berbunga",
        readTime = "4 menit baca",
        summary = "Takaran 20 ml/L setiap 7–14 hari agar pembungaan merata dan bobot buah optimal."
    ),
    EducationArticle(
        id = "3",
        category = "Penyiraman",
        title = "Waktu Penyiraman Saat Cuaca Panas",
        readTime = "3 menit baca",
        summary = "Atur siram pagi pukul 06.30 WIB agar air terserap baik tanpa penguapan tinggi."
    ),
    EducationArticle(
        id = "4",
        category = "Panduan Foto",
        title = "Tips Dokumentasi Perkembangan",
        readTime = "3 menit baca",
        summary = "Panduan sudut pengambilan foto tanaman nanas mingguan agar hasil mudah dibandingkan."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EdukasiScreen(
    onNavigateToDetail: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Semua") }
    val categories = listOf("Semua", "Pemupukan", "Penyiraman", "Panen")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edukasi Tanaman", fontWeight = FontWeight.Bold) },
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
        ) {
            // Offline Guide Banner
            Card(
                colors = CardDefaults.cardColors(containerColor = GreenLight),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.WifiOff, contentDescription = null, tint = GreenPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Panduan Tersimpan di Perangkat", style = MaterialTheme.typography.titleMedium.copy(color = GreenPrimary))
                        Text("Tetap bisa dibaca meski sinyal kebun tidak stabil.", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // Category Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) }
                    )
                }
            }

            // Article List
            val filteredList = if (selectedCategory == "Semua") educationArticles else educationArticles.filter { it.category == selectedCategory }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredList) { article ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToDetail(article.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(color = PineappleLight, shape = RoundedCornerShape(6.dp)) {
                                    Text(
                                        article.category,
                                        style = MaterialTheme.typography.labelMedium.copy(color = OrangeBadge, fontWeight = FontWeight.Bold),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(article.readTime, style = MaterialTheme.typography.labelMedium)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(article.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(article.summary, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
