package com.pinetrack.ui.screens.komunitas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.data.CommunityStore

private val KomBg = Color(0xFFFDFCF4)
private val KomDarkGreen = Color(0xFF1F4E1F)
private val KomCardBorder = Color(0xFFDCE5D3)
private val KomGreenSoft = Color(0xFFEAF6E6)
private val KomGreenBorder = Color(0xFFD0E8C9)
private val KomYellowBg = Color(0xFFFAF2B8)
private val KomTextDark = Color(0xFF1A202C)
private val KomTextMuted = Color(0xFF64748B)

data class DiscussionPost(
    val id: String,
    val authorInitials: String,
    val authorName: String,
    val location: String,
    val timeAgo: String,
    val topic: String,
    val content: String,
    val replyCount: Int,
    val photoPath: String? = null
)

@Composable
fun KomunitasScreen(
    onNavigateToDetailDiskusi: (String) -> Unit,
    onNavigateToBuatDiskusi: () -> Unit
) {
    var selectedTopic by remember { mutableStateOf("Semua") }
    val topics = listOf("Semua", "Pertumbuhan", "Pupuk & Air", "Panen")
    val allPosts = CommunityStore.posts
    val filteredList = if (selectedTopic == "Semua") {
        allPosts
    } else {
        allPosts.filter { it.topic == selectedTopic }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(KomBg)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(14.dp))

        // Header with top-right + button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Komunitas Petani",
                    color = KomTextDark,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Diskusi & berbagi pengalaman perawatan kebun",
                    color = KomTextMuted,
                    fontSize = 12.sp
                )
            }

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(KomDarkGreen)
                    .clickable(onClick = onNavigateToBuatDiskusi),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Buat Diskusi",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Offline Sync Banner
        Surface(
            color = KomGreenSoft,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, KomGreenBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.WifiOff,
                    contentDescription = null,
                    tint = KomDarkGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Tetap Terbuka Saat Sinyal Lemah",
                        color = KomDarkGreen,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Diskusi tersimpan lokal dan dikirim otomatis saat online.",
                        color = KomTextMuted,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Topic Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            topics.forEach { topic ->
                val isSelected = selectedTopic == topic
                Surface(
                    color = if (isSelected) KomDarkGreen else Color.White,
                    shape = RoundedCornerShape(50),
                    border = if (isSelected) null else BorderStroke(1.dp, KomCardBorder),
                    modifier = Modifier.clickable { selectedTopic = topic }
                ) {
                    Text(
                        text = topic,
                        color = if (isSelected) Color.White else KomTextDark,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filteredList) { post ->
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, KomCardBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToDetailDiskusi(post.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(KomDarkGreen),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = post.authorInitials,
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${post.authorName} · ${post.location}",
                                    color = KomTextDark,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = post.timeAgo,
                                    color = KomTextMuted,
                                    fontSize = 11.sp
                                )
                            }
                            Surface(
                                color = KomYellowBg,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = post.topic,
                                    color = Color(0xFF5C4B00),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = post.content,
                            color = KomTextDark,
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = KomCardBorder)
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.ChatBubbleOutline,
                                contentDescription = null,
                                tint = KomTextMuted,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${post.replyCount} Balasan",
                                color = KomTextMuted,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
