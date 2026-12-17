package com.pinetrack.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object SetupKebun : Screen("setup_kebun")

    // Tab Utama
    object Home : Screen("home")
    object Jadwal : Screen("jadwal")
    object Komunitas : Screen("komunitas")
    object KebunOverview : Screen("kebun_overview")

    // Detail & Form Screens
    object Notifikasi : Screen("notifikasi")
    object TambahEditJadwal : Screen("tambah_edit_jadwal?scheduleId={scheduleId}") {
        fun createRoute(scheduleId: String? = null) =
            if (scheduleId == null) "tambah_edit_jadwal" else "tambah_edit_jadwal?scheduleId=$scheduleId"
    }
    object CatatAktivitas : Screen("catat_aktivitas")
    object RiwayatAktivitas : Screen("riwayat_aktivitas")

    object PrediksiPanen : Screen("prediksi_panen")
    object UbahDataKebun : Screen("ubah_data_kebun")
    object TambahBibit : Screen("tambah_bibit")

    object Edukasi : Screen("edukasi")
    object DetailEdukasi : Screen("detail_edukasi/{articleId}") {
        fun createRoute(articleId: String) = "detail_edukasi/$articleId"
    }

    object Dokumentasi : Screen("dokumentasi")
    object KameraViewfinder : Screen("kamera_viewfinder")
    object GaleriDokumentasi : Screen("galeri_dokumentasi")
    object DetailDokumentasi : Screen("detail_dokumentasi/{docId}") {
        fun createRoute(docId: String) = "detail_dokumentasi/$docId"
    }
    object EditDokumentasi : Screen("edit_dokumentasi/{docId}") {
        fun createRoute(docId: String) = "edit_dokumentasi/$docId"
    }

    object DetailDiskusi : Screen("detail_diskusi/{postId}") {
        fun createRoute(postId: String) = "detail_diskusi/$postId"
    }
    object BuatDiskusi : Screen("buat_diskusi")

    object Profil : Screen("profil")
    object UbahProfil : Screen("ubah_profil")
    object UbahKataSandi : Screen("ubah_kata_sandi")
    object BantuanPanduan : Screen("bantuan_panduan")
}
