package com.pinetrack.ui.screens.kebun

import androidx.annotation.DrawableRes
import androidx.compose.runtime.mutableStateListOf
import com.pinetrack.R

data class DocumentationItem(
    val id: String,
    val week: String,
    val shortWeek: String,
    val date: String,
    val fullDateTime: String,
    val title: String,
    val phase: String,
    val badgeLabel: String,
    val isDevelopmentCategory: Boolean,
    val harvestEstimate: String,
    val note: String,
    @DrawableRes val imageRes: Int,
    val photoPath: String? = null
)

object DocumentationStore {
    val items = mutableStateListOf(
        DocumentationItem(
            id = "1",
            week = "Minggu ke-14",
            shortWeek = "Minggu 14",
            date = "4 Des",
            fullDateTime = "4 Des 2026 · 08:15 WIB",
            title = "Bakal Buah Mulai Mekar",
            phase = "Berbunga",
            badgeLabel = "Berbunga",
            isDevelopmentCategory = false,
            harvestEstimate = "18 Hari Lagi",
            note = "Daun hijau merata dan bakal buah mulai tumbuh. Lanjutkan penyiraman pagi dan pemupukan NPK tiap 7 hari.",
            imageRes = R.drawable.onboarding_1
        ),
        DocumentationItem(
            id = "2",
            week = "Minggu ke-12",
            shortWeek = "Minggu 12",
            date = "20 Nov",
            fullDateTime = "20 Nov 2026 · 07:45 WIB",
            title = "Daun Rimbun",
            phase = "Vegetatif",
            badgeLabel = "Mingguan",
            isDevelopmentCategory = true,
            harvestEstimate = "32 Hari Lagi",
            note = "Pertumbuhan vegetatif stabil setelah pemupukan NPK cair secara rutin.",
            imageRes = R.drawable.onboarding_2
        ),
        DocumentationItem(
            id = "3",
            week = "Minggu ke-11",
            shortWeek = "Minggu 11",
            date = "12 Nov",
            fullDateTime = "12 Nov 2026 · 08:05 WIB",
            title = "Pertumbuhan Daun",
            phase = "Vegetatif",
            badgeLabel = "Mingguan",
            isDevelopmentCategory = false,
            harvestEstimate = "40 Hari Lagi",
            note = "Daun baru muncul seragam tanpa gejala bercak atau layu.",
            imageRes = R.drawable.onboarding_3
        ),
        DocumentationItem(
            id = "4",
            week = "Minggu ke-9",
            shortWeek = "Minggu 9",
            date = "1 Nov",
            fullDateTime = "1 Nov 2026 · 07:30 WIB",
            title = "Barisan Kebun Pagi",
            phase = "Vegetatif",
            badgeLabel = "Mingguan",
            isDevelopmentCategory = true,
            harvestEstimate = "51 Hari Lagi",
            note = "Barisan kebun tumbuh seragam di seluruh Blok A1 dan A2.",
            imageRes = R.drawable.beranda_header_bg
        )
    )

    fun findById(id: String): DocumentationItem? = items.firstOrNull { it.id == id }

    fun addCapturedPhoto(
        mode: String = "Perkembangan",
        photoPath: String? = null
    ): DocumentationItem {
        val nextId = ((items.maxOfOrNull { it.id.toIntOrNull() ?: 0 } ?: 0) + 1).toString()
        val (title, phase, badge) = when (mode) {
            "Cek Panen" -> Triple("Cek Kematangan Buah", "Pematangan", "Cek Panen")
            "Cek Hama" -> Triple("Pemeriksaan Daun & Hama", "Mitigasi", "Cek Hama")
            else -> Triple("Foto Kebun Terbaru", "Berbunga", "Mingguan")
        }
        val newItem = DocumentationItem(
            id = nextId,
            week = "Minggu ke-14",
            shortWeek = "Minggu 14",
            date = "Hari ini",
            fullDateTime = "Hari ini · Baru saja",
            title = title,
            phase = phase,
            badgeLabel = badge,
            isDevelopmentCategory = mode == "Perkembangan",
            harvestEstimate = "18 Hari Lagi",
            note = "Foto diambil melalui kamera dan tersimpan otomatis secara offline.",
            imageRes = R.drawable.onboarding_1,
            photoPath = photoPath
        )
        items.add(0, newItem)
        return newItem
    }

    fun updateItem(
        id: String,
        title: String,
        week: String,
        phase: String,
        note: String
    ) {
        val idx = items.indexOfFirst { it.id == id }
        if (idx >= 0) {
            val current = items[idx]
            items[idx] = current.copy(
                title = title,
                week = week,
                shortWeek = week.replace("ke-", ""),
                phase = phase,
                badgeLabel = phase,
                note = note
            )
        }
    }

    fun deleteItem(id: String) {
        items.removeAll { it.id == id }
    }
}
