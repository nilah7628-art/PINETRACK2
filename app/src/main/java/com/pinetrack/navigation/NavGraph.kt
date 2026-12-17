package com.pinetrack.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pinetrack.ui.components.PineTrackBottomBar
import com.pinetrack.ui.screens.auth.*
import com.pinetrack.ui.screens.home.*
import com.pinetrack.ui.screens.jadwal.*
import com.pinetrack.ui.screens.kebun.*
import com.pinetrack.ui.screens.komunitas.*
import com.pinetrack.ui.screens.profil.*

@Composable
fun PineTrackAppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = listOf(
        Screen.Home.route,
        Screen.Jadwal.route,
        Screen.Komunitas.route,
        Screen.KebunOverview.route,
        Screen.Dokumentasi.route,
        Screen.GaleriDokumentasi.route
    )

    val showBottomBar = currentRoute in bottomBarRoutes
    val isFullBleed = currentRoute == null ||
        currentRoute == Screen.Splash.route ||
        currentRoute == Screen.Onboarding.route ||
        currentRoute == Screen.Login.route ||
        currentRoute == Screen.Register.route ||
        currentRoute == Screen.ForgotPassword.route ||
        currentRoute == Screen.SetupKebun.route ||
        currentRoute == Screen.KameraViewfinder.route ||
        currentRoute?.startsWith("detail_dokumentasi") == true ||
        currentRoute?.startsWith("edit_dokumentasi") == true

    val launchBottomBarCamera = rememberCameraCaptureLauncher(
        onPhotoCaptured = { path ->
            val created = DocumentationStore.addCapturedPhoto(photoPath = path)
            navController.navigate(Screen.DetailDokumentasi.createRoute(created.id))
        },
        onUnavailable = {
            navController.navigate(Screen.KameraViewfinder.route)
        }
    )

    Scaffold(
        containerColor = if (currentRoute in bottomBarRoutes) {
            androidx.compose.ui.graphics.Color(0xFFFDFCF4)
        } else {
            androidx.compose.material3.MaterialTheme.colorScheme.background
        },
        bottomBar = {
            if (showBottomBar) {
                PineTrackBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onCameraClick = launchBottomBarCamera
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = if (isFullBleed) Modifier else Modifier.padding(paddingValues)
        ) {
            // Splash Screen (Logo Pembuka)
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashFinished = {
                        navController.navigate(Screen.Onboarding.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            // Auth & Setup Routes
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinishOnboarding = { navController.navigate(Screen.Login.route) },
                    onSkip = { navController.navigate(Screen.Login.route) }
                )
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = { navController.navigate(Screen.SetupKebun.route) },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = { navController.navigate(Screen.SetupKebun.route) },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onSendCodeSuccess = { },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(Screen.SetupKebun.route) {
                SetupKebunScreen(
                    onSetupComplete = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            // Tab 1: Home
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToNotifications = { navController.navigate(Screen.Notifikasi.route) },
                    onNavigateToProfile = { navController.navigate(Screen.Profil.route) },
                    onNavigateToCatatAktivitas = { navController.navigate(Screen.CatatAktivitas.route) },
                    onNavigateToEdukasi = { navController.navigate(Screen.Edukasi.route) },
                    onNavigateToDokumentasi = { navController.navigate(Screen.Dokumentasi.route) },
                    onNavigateToPrediksiPanen = { navController.navigate(Screen.PrediksiPanen.route) },
                    onNavigateToJadwal = {
                        navController.navigate(Screen.Jadwal.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable(Screen.Notifikasi.route) {
                NotifikasiScreen(onNavigateBack = { navController.popBackStack() })
            }

            // Tab 2: Jadwal
            composable(Screen.Jadwal.route) {
                JadwalScreen(
                    onNavigateToTambahJadwal = { navController.navigate(Screen.TambahEditJadwal.createRoute()) },
                    onNavigateToEditJadwal = { id -> navController.navigate(Screen.TambahEditJadwal.createRoute(id)) },
                    onNavigateToCatatAktivitas = { navController.navigate(Screen.CatatAktivitas.route) },
                    onNavigateToRiwayat = { navController.navigate(Screen.RiwayatAktivitas.route) }
                )
            }
            composable(
                route = Screen.TambahEditJadwal.route,
                arguments = listOf(
                    navArgument("scheduleId") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { backStackEntry ->
                val scheduleId = backStackEntry.arguments?.getString("scheduleId")
                TambahEditJadwalScreen(
                    scheduleId = scheduleId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.CatatAktivitas.route) {
                CatatAktivitasScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.RiwayatAktivitas.route) {
                RiwayatAktivitasScreen(onNavigateBack = { navController.popBackStack() })
            }

            // Tab 3: Komunitas
            composable(Screen.Komunitas.route) {
                KomunitasScreen(
                    onNavigateToDetailDiskusi = { id -> navController.navigate(Screen.DetailDiskusi.createRoute(id)) },
                    onNavigateToBuatDiskusi = { navController.navigate(Screen.BuatDiskusi.route) }
                )
            }
            composable(Screen.DetailDiskusi.route) { backStackEntry ->
                val postId = backStackEntry.arguments?.getString("postId") ?: "1"
                DetailDiskusiScreen(postId = postId, onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.BuatDiskusi.route) {
                BuatDiskusiScreen(onNavigateBack = { navController.popBackStack() })
            }

            // Tab 4: Kebun Overview & Features
            composable(Screen.KebunOverview.route) {
                KebunOverviewScreen(
                    onNavigateToPrediksiPanen = { navController.navigate(Screen.PrediksiPanen.route) },
                    onNavigateToTambahBibit = { navController.navigate(Screen.TambahBibit.route) },
                    onNavigateToUbahKebun = { navController.navigate(Screen.UbahDataKebun.route) },
                    onNavigateToDokumentasi = { navController.navigate(Screen.Dokumentasi.route) },
                    onNavigateToEdukasi = { navController.navigate(Screen.Edukasi.route) }
                )
            }
            composable(Screen.PrediksiPanen.route) {
                PrediksiPanenScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.UbahDataKebun.route) {
                UbahDataKebunScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.TambahBibit.route) {
                TambahBibitScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.Edukasi.route) {
                EdukasiScreen(
                    onNavigateToDetail = { articleId -> navController.navigate(Screen.DetailEdukasi.createRoute(articleId)) },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.DetailEdukasi.route) { backStackEntry ->
                val articleId = backStackEntry.arguments?.getString("articleId") ?: "1"
                DetailEdukasiScreen(articleId = articleId, onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.Dokumentasi.route) {
                DokumentasiScreen(
                    onNavigateToDetailDoc = { id -> navController.navigate(Screen.DetailDokumentasi.createRoute(id)) },
                    onNavigateToGaleri = { navController.navigate(Screen.GaleriDokumentasi.route) },
                    onNavigateToKamera = { navController.navigate(Screen.KameraViewfinder.route) },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.KameraViewfinder.route) {
                KameraViewfinderScreen(
                    onCaptureSuccess = { newId ->
                        navController.navigate(Screen.DetailDokumentasi.createRoute(newId)) {
                            popUpTo(Screen.KameraViewfinder.route) { inclusive = true }
                        }
                    },
                    onOpenGallery = {
                        navController.navigate(Screen.GaleriDokumentasi.route) {
                            popUpTo(Screen.KameraViewfinder.route) { inclusive = true }
                        }
                    },
                    onClose = { navController.popBackStack() }
                )
            }
            composable(Screen.GaleriDokumentasi.route) {
                GaleriDokumentasiScreen(
                    onNavigateToDetailDoc = { id -> navController.navigate(Screen.DetailDokumentasi.createRoute(id)) },
                    onNavigateToKamera = { navController.navigate(Screen.KameraViewfinder.route) },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.DetailDokumentasi.route) { backStackEntry ->
                val docId = backStackEntry.arguments?.getString("docId") ?: "1"
                DetailDokumentasiScreen(
                    docId = docId,
                    onNavigateToEdit = { id -> navController.navigate(Screen.EditDokumentasi.createRoute(id)) },
                    onNavigateToKamera = { navController.navigate(Screen.KameraViewfinder.route) },
                    onNavigateToCatatAktivitas = { navController.navigate(Screen.CatatAktivitas.route) },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.EditDokumentasi.route) { backStackEntry ->
                val docId = backStackEntry.arguments?.getString("docId") ?: "1"
                EditDokumentasiScreen(
                    docId = docId,
                    onSaved = { navController.popBackStack() },
                    onDeleted = {
                        val popped = navController.popBackStack(Screen.GaleriDokumentasi.route, inclusive = false) ||
                            navController.popBackStack(Screen.Dokumentasi.route, inclusive = false)
                        if (!popped) {
                            navController.popBackStack()
                            navController.popBackStack()
                        }
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            // Profil & Settings Routes
            composable(Screen.Profil.route) {
                ProfilScreen(
                    onNavigateToUbahProfil = { navController.navigate(Screen.UbahProfil.route) },
                    onNavigateToUbahKataSandi = { navController.navigate(Screen.UbahKataSandi.route) },
                    onNavigateToBantuan = { navController.navigate(Screen.BantuanPanduan.route) },
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.UbahProfil.route) {
                UbahProfilScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.UbahKataSandi.route) {
                UbahKataSandiScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.BantuanPanduan.route) {
                BantuanPanduanScreen(onNavigateBack = { navController.popBackStack() })
            }
        }
    }
}
