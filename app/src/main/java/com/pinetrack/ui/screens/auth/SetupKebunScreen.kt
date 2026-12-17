package com.pinetrack.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.data.UserProfileStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupKebunScreen(
    onSetupComplete: () -> Unit,
    onNavigateBack: () -> Unit = {}
) {
    val todayDateFormatted = remember { SimpleDateFormat("dd/MM/yyyy", Locale.US).format(Date()) }
    var namaKebun by remember { mutableStateOf("") }
    var lokasiKebun by remember { mutableStateOf("") }
    var varietas by remember { mutableStateOf("Nanas Madu") }
    var varietasExpanded by remember { mutableStateOf(false) }
    var tanggalPembibitan by remember { mutableStateOf(todayDateFormatted) }
    var jumlahBlok by remember { mutableStateOf("") }
    var luasLahan by remember { mutableStateOf("") }
    var jumlahBibitAwal by remember { mutableStateOf("") }

    val varietasOptions = listOf("Nanas Madu", "Nanas Queen", "Nanas Smooth Cayenne", "Nanas MD2")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthCreamBg)
            .navigationBarsPadding()
    ) {
        // White Top Bar
        Surface(
            color = Color.White,
            shadowElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Kembali",
                            tint = AuthTitleColor
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Atur Kebun Pertama",
                        color = AuthTitleColor,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Surface(
                    color = Color(0xFFE6F4EA),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Langkah Awal",
                        color = AuthDarkGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Text(
                text = "Data Kebun & Mulai Pembibitan",
                color = AuthTitleColor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Isi data lahan dan tanggal mulai pembibitan agar PineTrack dapat menghitung usia tanaman dan prediksi panen otomatis.",
                color = AuthSubtitleColor,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            LabeledInputField(
                label = "Nama Kebun",
                value = namaKebun,
                onValueChange = { namaKebun = it },
                placeholder = "Contoh: Kebun Nanas Bengkalis"
            )

            Spacer(modifier = Modifier.height(12.dp))

            LabeledInputField(
                label = "Lokasi Kebun",
                value = lokasiKebun,
                onValueChange = { lokasiKebun = it },
                placeholder = "Contoh: Bengkalis, Riau"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Varietas Nanas Dropdown
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Varietas Nanas",
                    color = AuthTitleColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                ExposedDropdownMenuBox(
                    expanded = varietasExpanded,
                    onExpandedChange = { varietasExpanded = !varietasExpanded }
                ) {
                    OutlinedTextField(
                        value = varietas,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = AuthSubtitleColor
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = AuthDarkGreen,
                            unfocusedBorderColor = AuthInputBorder,
                            focusedTextColor = AuthTitleColor,
                            unfocusedTextColor = AuthTitleColor
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = varietasExpanded,
                        onDismissRequest = { varietasExpanded = false },
                        containerColor = Color.White
                    ) {
                        varietasOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option, color = AuthTitleColor, fontSize = 14.sp) },
                                onClick = {
                                    varietas = option
                                    varietasExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LabeledInputField(
                label = "Tanggal Mulai Pembibitan",
                value = tanggalPembibitan,
                onValueChange = { tanggalPembibitan = it },
                placeholder = "DD/MM/YYYY"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LabeledInputField(
                    label = "Jumlah Blok",
                    value = jumlahBlok,
                    onValueChange = { jumlahBlok = it },
                    placeholder = "Contoh: 2 Blok",
                    modifier = Modifier.weight(1f)
                )
                LabeledInputField(
                    label = "Luas Lahan",
                    value = luasLahan,
                    onValueChange = { luasLahan = it },
                    placeholder = "Contoh: 0,5 Ha",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LabeledInputField(
                label = "Jumlah Bibit Awal",
                value = jumlahBibitAwal,
                onValueChange = { jumlahBibitAwal = it },
                placeholder = "Contoh: 1.500 bibit",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Info Card: Prediksi Panen Otomatis
            Surface(
                color = Color(0xFFFBF2B9),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFFEBDFA0)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.EventNote,
                            contentDescription = null,
                            tint = AuthTitleColor,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Prediksi Panen Otomatis",
                            color = AuthTitleColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Estimasi panen dan jadwal perawatan rutin akan dibuat otomatis sejak tanggal pembibitan.",
                        color = AuthSubtitleColor,
                        fontSize = 12.sp,
                        lineHeight = 17.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (namaKebun.isNotBlank()) UserProfileStore.namaKebun = namaKebun
                    if (lokasiKebun.isNotBlank()) UserProfileStore.lokasiKebun = lokasiKebun
                    UserProfileStore.varietas = varietas
                    if (tanggalPembibitan.isNotBlank()) UserProfileStore.tanggalTanam = tanggalPembibitan
                    if (jumlahBlok.isNotBlank()) UserProfileStore.jumlahBlok = jumlahBlok
                    if (luasLahan.isNotBlank()) UserProfileStore.luasLahan = luasLahan
                    if (jumlahBibitAwal.isNotBlank()) UserProfileStore.jumlahBibit = jumlahBibitAwal
                    onSetupComplete()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AuthDarkGreen)
            ) {
                Text(
                    text = "Simpan",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
