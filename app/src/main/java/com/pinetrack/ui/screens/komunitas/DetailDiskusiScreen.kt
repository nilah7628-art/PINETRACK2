package com.pinetrack.ui.screens.komunitas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.data.CommunityStore
import com.pinetrack.ui.theme.*

data class ReplyItem(
    val id: String,
    val authorInitials: String,
    val authorName: String,
    val location: String,
    val timeAgo: String,
    val content: String
)

val repliesList = listOf(
    ReplyItem(
        id = "1",
        authorInitials = "PH",
        authorName = "Pak Hendra",
        location = "Subang",
        timeAgo = "1 jam lalu",
        content = "Lanjut NPK cair dosis 20 ml/L tiap 7 hari Bu, lalu siram pagi secukupnya saja supaya akar tidak tergenang."
    ),
    ReplyItem(
        id = "2",
        authorInitials = "PB",
        authorName = "Pak Budi",
        location = "Subang",
        timeAgo = "30 menit lalu",
        content = "Terima kasih banyak pak sarannya! Sangat membantu untuk kebun nanas madu kami."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailDiskusiScreen(
    postId: String,
    onNavigateBack: () -> Unit
) {
    val post = CommunityStore.findById(postId) ?: CommunityStore.posts.first()
    var newReply by remember { mutableStateOf("") }
    val replies = CommunityStore.repliesByPost[post.id] ?: emptyList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diskusi Petani", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SurfaceWhite)
            )
        },
        bottomBar = {
            Surface(
                color = SurfaceWhite,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newReply,
                        onValueChange = { newReply = it },
                        placeholder = { Text("Tulis balasan...") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (newReply.isNotBlank()) {
                                CommunityStore.addReply(post.id, newReply.trim())
                                newReply = ""
                            }
                        },
                        colors = IconButtonDefaults.iconButtonColors(containerColor = GreenPrimary, contentColor = SurfaceWhite)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = "Kirim")
                    }
                }
            }
        },
        containerColor = BackgroundLight
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Main Post
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(GreenPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(post.authorInitials, style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite, fontWeight = FontWeight.Bold))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${post.authorName} · ${post.location}", style = MaterialTheme.typography.titleMedium)
                                Text(post.timeAgo, style = MaterialTheme.typography.labelMedium)
                            }
                            Surface(color = PineappleLight, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    post.topic,
                                    style = MaterialTheme.typography.labelMedium.copy(color = OrangeBadge, fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            post.content,
                            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 16.sp)
                        )
                    }
                }
            }

            item {
                Text("Balasan (${replies.size})", style = MaterialTheme.typography.titleMedium)
            }

            items(replies) { reply ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(PineappleYellow),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(reply.authorInitials, style = MaterialTheme.typography.labelMedium.copy(color = TextPrimary, fontWeight = FontWeight.Bold))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("${reply.authorName} · ${reply.location}", style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp))
                                Text(reply.timeAgo, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(reply.content, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
