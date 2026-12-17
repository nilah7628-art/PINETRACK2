package com.pinetrack.ui.screens.kebun

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val GaleriBg = Color(0xFFFDFCF4)
private val GaleriDarkGreen = Color(0xFF1F4E1F)
private val GaleriCardBorder = Color(0xFFDCE5D3)
private val GaleriYellowBg = Color(0xFFFAF2B8)
private val GaleriYellowBorder = Color(0xFFEDE29D)
private val GaleriGreenSoft = Color(0xFFEAF6E6)
private val GaleriTextDark = Color(0xFF1A202C)
private val GaleriTextMuted = Color(0xFF64748B)

@Composable
fun GaleriDokumentasiScreen(
    onNavigateToDetailDoc: (String) -> Unit,
    onNavigateToKamera: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf("Semua") }
    val allItems = DocumentationStore.items
    val launchCamera = rememberCameraCaptureLauncher(
        onPhotoCaptured = { path ->
            val created = DocumentationStore.addCapturedPhoto(photoPath = path)
            onNavigateToDetailDoc(created.id)
        },
        onUnavailable = onNavigateToKamera
    )
    val filteredItems = if (selectedTab == "Semua") {
        allItems
    } else {
        allItems.filter { it.isDevelopmentCategory }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GaleriBg)
    ) {
        // Top Bar
        Surface(
            color = Color.White,
            shadowElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Kembali",
                        tint = GaleriTextDark
                    )
                }

                Text(
                    text = if (selectedTab == "Semua") "Galeri Dokumentasi" else "Galeri Foto",
                    color = GaleriTextDark,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Center)
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(GaleriYellowBg)
                        .clickable(onClick = launchCamera),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PhotoCamera,
                        contentDescription = "Ambil Foto",
                        tint = GaleriDarkGreen,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            // Filter Pills
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterPill(
                    label = "Semua (${allItems.size})",
                    selected = selectedTab == "Semua",
                    onClick = { selectedTab = "Semua" }
                )
                FilterPill(
                    label = "Perkembangan",
                    selected = selectedTab == "Perkembangan",
                    onClick = { selectedTab = "Perkembangan" }
                )
            }

            if (selectedTab == "Perkembangan") {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    color = GaleriYellowBg,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, GaleriYellowBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(GaleriDarkGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Minggu 9 → Minggu 14",
                                color = GaleriTextDark,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Pertumbuhan vegetatif stabil 5 minggu",
                                color = Color(0xFF4A5568),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Section Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedTab == "Semua") "Dokumentasi Kebun" else "Foto Perkembangan",
                    color = GaleriTextDark,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (selectedTab == "Semua") "Lihat Detail" else "Lihat Galeri",
                    color = GaleriDarkGreen,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable {
                        if (selectedTab == "Semua") {
                            filteredItems.firstOrNull()?.let { onNavigateToDetailDoc(it.id) }
                        } else {
                            selectedTab = "Semua"
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 2-Column Photo Grid
            val rows = filteredItems.chunked(2)
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        GalleryPhotoCard(
                            item = item,
                            modifier = Modifier.weight(1f),
                            onClick = { onNavigateToDetailDoc(item.id) }
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        color = if (selected) GaleriDarkGreen else Color.White,
        shape = RoundedCornerShape(50),
        border = if (selected) null else BorderStroke(1.dp, GaleriCardBorder),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            color = if (selected) Color.White else GaleriTextDark,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun GalleryPhotoCard(
    item: DocumentationItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isGreenBadge = item.badgeLabel == "Berbunga"
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, GaleriCardBorder),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                PineTrackPhoto(
                    photoPath = item.photoPath,
                    fallbackRes = item.imageRes,
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    color = if (isGreenBadge) GaleriGreenSoft else GaleriYellowBg,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                ) {
                    Text(
                        text = item.badgeLabel,
                        color = if (isGreenBadge) GaleriDarkGreen else Color(0xFF5C4B00),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                color = GaleriTextDark,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${item.date} · ${item.shortWeek}",
                color = GaleriTextMuted,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
