package com.pinetrack.ui.screens.jadwal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pinetrack.data.ActivityHistoryStore
import com.pinetrack.ui.theme.*

data class ActivityHistoryItem(
    val id: String,
    val title: String,
    val datetime: String,
    val type: String,
    val detail: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RiwayatAktivitasScreen(
    onNavigateBack: () -> Unit
) {
    val historyList = ActivityHistoryStore.items
    var itemToDelete by remember { mutableStateOf<ActivityHistoryItem?>(null) }
    var itemToEdit by remember { mutableStateOf<ActivityHistoryItem?>(null) }
    var editTitle by remember { mutableStateOf("") }
    var editDetail by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Riwayat Aktivitas", fontWeight = FontWeight.Bold) },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(historyList) { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            Surface(color = GreenLight, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    item.type,
                                    style = MaterialTheme.typography.labelMedium.copy(color = GreenPrimary, fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.datetime, style = MaterialTheme.typography.labelMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(item.detail, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = {
                                    editTitle = item.title
                                    editDetail = item.detail
                                    itemToEdit = item
                                }
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            TextButton(onClick = { itemToDelete = item }) {
                                Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Hapus", color = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal Confirmation Delete (Page 9 from PDF)
    itemToDelete?.let { history ->
        AlertDialog(
            onDismissRequest = { itemToDelete = null },
            title = { Text("Hapus Catatan?") },
            text = { Text("Catatan ${history.title} pada ${history.datetime} akan dihapus dari riwayat aktivitas kebun.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        ActivityHistoryStore.delete(history.id)
                        itemToDelete = null
                    }
                ) {
                    Text("Hapus", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { itemToDelete = null }) {
                    Text("Batal")
                }
            }
        )
    }

    itemToEdit?.let { history ->
        AlertDialog(
            onDismissRequest = { itemToEdit = null },
            title = { Text("Edit Catatan Aktivitas") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = editTitle,
                        onValueChange = { editTitle = it },
                        label = { Text("Judul") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editDetail,
                        onValueChange = { editDetail = it },
                        label = { Text("Detail Aktivitas") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        ActivityHistoryStore.update(history.id, editTitle, editDetail)
                        itemToEdit = null
                    }
                ) {
                    Text("Simpan", color = GreenPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { itemToEdit = null }) {
                    Text("Batal")
                }
            }
        )
    }
}
