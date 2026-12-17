package com.pinetrack.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.pinetrack.ui.screens.jadwal.ActivityHistoryItem
import com.pinetrack.ui.screens.jadwal.ScheduleItem
import com.pinetrack.ui.screens.komunitas.DiscussionPost
import com.pinetrack.ui.screens.komunitas.ReplyItem

object UserProfileStore {
    var namaLengkap by mutableStateOf("Pak Budi")
    var nomorHp by mutableStateOf("0812-3456-7890")
    var email by mutableStateOf("budi@gmail.com")
    var namaKebun by mutableStateOf("Kebun Nanas Bengkalis")
    var lokasiKebun by mutableStateOf("Bengkalis, Riau")
    var varietas by mutableStateOf("Nanas Madu")
    var jumlahBlok by mutableStateOf("2 Blok (A1, A2)")
    var luasLahan by mutableStateOf("0,5 Hektare")
    var tanggalTanam by mutableStateOf("09/01/2026")
    var jumlahBibit by mutableStateOf("1.500 bibit")
    var avatarPath by mutableStateOf<String?>(null)
}

object ScheduleStore {
    val items = mutableStateListOf(
        ScheduleItem(
            id = "1",
            title = "Pemupukan NPK Cair",
            subtitle = "07:30 WIB · 20 ml/L",
            isDone = false,
            isAuto = true,
            isToday = true,
            time = "07:30 AM",
            date = "06/12/2026",
            frequency = "Tiap 7 Hari",
            careType = "Pupuk"
        ),
        ScheduleItem(
            id = "2",
            title = "Penyiraman Pagi",
            subtitle = "Selesai 06:30 WIB · 15 menit",
            isDone = true,
            isAuto = false,
            isToday = true,
            time = "06:30 AM",
            date = "06/12/2026",
            frequency = "Setiap Hari",
            careType = "Siram"
        ),
        ScheduleItem(
            id = "3",
            title = "Cek Kelembapan Tanah",
            subtitle = "Sabtu, 5 Des · 07:15 WIB",
            isDone = true,
            isAuto = false,
            isToday = false,
            time = "07:15 AM",
            date = "05/12/2026",
            frequency = "Sekali Saja",
            careType = "Siram"
        ),
        ScheduleItem(
            id = "4",
            title = "Pemupukan Organik",
            subtitle = "Rabu, 2 Des · 07:30 WIB · 25 ml/L",
            isDone = true,
            isAuto = true,
            isToday = false,
            time = "07:30 AM",
            date = "02/12/2026",
            frequency = "Tiap 14 Hari",
            careType = "Pupuk"
        ),
        ScheduleItem(
            id = "5",
            title = "Pembersihan Gulma",
            subtitle = "Senin, 30 Nov · 07:00 WIB",
            isDone = true,
            isAuto = false,
            isToday = false,
            time = "07:00 AM",
            date = "30/11/2026",
            frequency = "Tiap 7 Hari",
            careType = "Penyiangan"
        )
    )

    fun findById(id: String): ScheduleItem? = items.firstOrNull { it.id == id }

    fun toggleDone(id: String) {
        val idx = items.indexOfFirst { it.id == id }
        if (idx >= 0) {
            val current = items[idx]
            items[idx] = current.copy(isDone = !current.isDone)
        }
    }

    fun addOrUpdate(
        id: String?,
        title: String,
        careType: String,
        date: String,
        time: String,
        frequency: String
    ) {
        val isAuto = frequency != "Sekali Saja"
        val subtitle = "$time · $frequency"
        if (id == null) {
            val nextId = ((items.maxOfOrNull { it.id.toIntOrNull() ?: 0 } ?: 0) + 1).toString()
            items.add(
                0,
                ScheduleItem(
                    id = nextId,
                    title = title.ifBlank { careType },
                    subtitle = subtitle,
                    isDone = false,
                    isAuto = isAuto,
                    isToday = true,
                    time = time,
                    date = date,
                    frequency = frequency,
                    careType = careType
                )
            )
        } else {
            val idx = items.indexOfFirst { it.id == id }
            if (idx >= 0) {
                val cur = items[idx]
                items[idx] = cur.copy(
                    title = title.ifBlank { cur.title },
                    subtitle = subtitle,
                    isAuto = isAuto,
                    time = time,
                    date = date,
                    frequency = frequency,
                    careType = careType
                )
            }
        }
    }

    fun delete(id: String) {
        items.removeAll { it.id == id }
    }
}

object ActivityHistoryStore {
    val items = mutableStateListOf(
        ActivityHistoryItem(
            id = "1",
            title = "Penyiraman Pagi",
            datetime = "Hari ini · 06:30 WIB · Blok A1",
            type = "Penyiraman",
            detail = "Durasi 15 menit (50 liter). Kondisi tanah lembap merata di baris 1–4."
        ),
        ActivityHistoryItem(
            id = "2",
            title = "Pemupukan NPK Cair",
            datetime = "Kemarin · 07:15 WIB · Blok A1 & A2",
            type = "Pemupukan",
            detail = "Aplikasi kocor dosis 20 ml/L untuk merangsang pembungaan merata."
        )
    )

    fun add(title: String, datetime: String, type: String, detail: String) {
        val nextId = ((items.maxOfOrNull { it.id.toIntOrNull() ?: 0 } ?: 0) + 1).toString()
        items.add(0, ActivityHistoryItem(nextId, title, datetime, type, detail))
    }

    fun update(id: String, title: String, detail: String) {
        val idx = items.indexOfFirst { it.id == id }
        if (idx >= 0) {
            items[idx] = items[idx].copy(title = title, detail = detail)
        }
    }

    fun delete(id: String) {
        items.removeAll { it.id == id }
    }
}

object CommunityStore {
    val posts = mutableStateListOf(
        DiscussionPost(
            id = "1",
            authorInitials = "BS",
            authorName = "Bu Sari",
            location = "Lampung",
            timeAgo = "2 jam lalu",
            topic = "Pertumbuhan",
            content = "Bakal buah di minggu ke-14 mulai mekar merata, bagusnya lanjut pupuk NPK cair atau kurangi penyiraman?",
            replyCount = 2
        ),
        DiscussionPost(
            id = "2",
            authorInitials = "PH",
            authorName = "Pak Hendra",
            location = "Subang",
            timeAgo = "5 jam lalu",
            topic = "Pupuk & Air",
            content = "Rekomendasi takaran kocor NPK untuk nanas madu saat memasuki musim penghujan agar buah tidak cepat membusuk.",
            replyCount = 4
        )
    )

    val repliesByPost = mutableMapOf(
        "1" to mutableStateListOf(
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
                authorInitials = "BS",
                authorName = "Bu Sari",
                location = "Lampung",
                timeAgo = "30 menit lalu",
                content = "Terima kasih banyak pak sarannya! Sangat membantu untuk kebun nanas madu kami."
            )
        ),
        "2" to mutableStateListOf(
            ReplyItem(
                id = "3",
                authorInitials = "PB",
                authorName = "Pak Budi",
                location = "Subang",
                timeAgo = "3 jam lalu",
                content = "Saat musim hujan sebaiknya dosis dikurangi jadi 15 ml/L dan pastikan drainase antar bedengan lancar."
            )
        )
    )

    fun findById(id: String): DiscussionPost? = posts.firstOrNull { it.id == id }

    fun addPost(topic: String, content: String, photoPath: String? = null) {
        val nextId = ((posts.maxOfOrNull { it.id.toIntOrNull() ?: 0 } ?: 0) + 1).toString()
        val name = UserProfileStore.namaLengkap.ifBlank { "Pak Budi" }
        val initials = name.split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercaseChar().toString() }.ifBlank { "PB" }
        posts.add(
            0,
            DiscussionPost(
                id = nextId,
                authorInitials = initials,
                authorName = name,
                location = UserProfileStore.lokasiKebun.substringBefore(","),
                timeAgo = "Baru saja",
                topic = topic,
                content = content,
                replyCount = 0,
                photoPath = photoPath
            )
        )
        repliesByPost[nextId] = mutableStateListOf()
    }

    fun addReply(postId: String, content: String) {
        val list = repliesByPost.getOrPut(postId) { mutableStateListOf() }
        val name = UserProfileStore.namaLengkap.ifBlank { "Pak Budi" }
        val initials = name.split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercaseChar().toString() }.ifBlank { "PB" }
        list.add(
            ReplyItem(
                id = System.currentTimeMillis().toString(),
                authorInitials = initials,
                authorName = name,
                location = UserProfileStore.lokasiKebun.substringBefore(","),
                timeAgo = "Baru saja",
                content = content
            )
        )
        val idx = posts.indexOfFirst { it.id == postId }
        if (idx >= 0) {
            posts[idx] = posts[idx].copy(replyCount = list.size)
        }
    }
}
