package com.shilpakala.showcase.ui.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.shilpakala.showcase.ui.screens.admin.*
import com.shilpakala.showcase.ui.screens.artist.*
import com.shilpakala.showcase.ui.screens.artisans.ArtisansScreen
import com.shilpakala.showcase.ui.screens.auth.*
import com.shilpakala.showcase.ui.screens.detail.DetailScreen
import com.shilpakala.showcase.ui.screens.explore.ExploreScreen
import com.shilpakala.showcase.ui.screens.home.HomeScreen
import com.shilpakala.showcase.ui.screens.main.MainScreen
import com.shilpakala.showcase.ui.screens.onboarding.LandingScreen
import com.shilpakala.showcase.ui.screens.onboarding.OnboardingScreen
import com.shilpakala.showcase.ui.screens.splash.SplashScreen
import com.shilpakala.showcase.ui.screens.collections.CollectionsScreen

sealed class Screen(val route: String) {
    // Auth & Launch
    object Splash : Screen("splash")
    object Landing : Screen("landing")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object ForgotPassword : Screen("forgot_password")
    
    // Main Tabs (Bottom Nav)
    object Home : Screen("home")
    object Gallery : Screen("gallery")
    object Collections : Screen("collections")
    object Profile : Screen("profile")

    // Detail & Profile
    object Detail : Screen("detail/{id}") {
        fun createRoute(id: String) = "detail/$id"
    }
    object Artist : Screen("artist/{id}") {
        fun createRoute(id: String) = "artist/$id"
    }
    
    // Artisan Studio
    object ArtisanDashboard : Screen("artisan/dashboard")
    object ArtistProfileEdit : Screen("artist_profile_edit")
    object AddSculpture : Screen("admin/add_sculpture")
    object EditSculpture : Screen("admin/edit_sculpture/{id}") {
        fun createRoute(id: String) = "admin/edit_sculpture/$id"
    }

    // Admin
    object AdminDashboard : Screen("admin/dashboard")
    object AddArtist : Screen("admin/add_artist")

    // Additional
    object Artisans : Screen("artisans")
    object Search : Screen("search")
}

@Composable
fun ShilpaKalaNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Splash.route
) {
    MainScreen(navController = navController) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(paddingValues)
        ) {
            // ─── Launch ──────────────────────────────────────────────────────────
            composable(Screen.Splash.route) {
                SplashScreen(
                    onNavigateToOnboarding = {
                        navController.navigate(Screen.Landing.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    },
                    onNavigateToHome = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Landing.route) {
                LandingScreen(
                    onExploreGallery = { navController.navigate(Screen.Gallery.route) },
                    onContinueWithGoogle = { /* Implement Google Sign In */ },
                    onSignIn = { navController.navigate(Screen.Login.route) },
                    onBecomeArtisan = { navController.navigate(Screen.Signup.route) }
                )
            }

            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }

            // ─── Auth ─────────────────────────────────────────────────────────────
            composable(Screen.Login.route) {
                LoginScreen(
                    onNavigateToSignup = { navController.navigate(Screen.Signup.route) },
                    onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) },
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Signup.route) {
                SignupScreen(
                    onNavigateToLogin = { navController.popBackStack() },
                    onSignupSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Signup.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }

            // ─── Main Tabs ────────────────────────────────────────────────────────
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToExplore = { navController.navigate(Screen.Gallery.route) },
                    onNavigateToArtisans = { navController.navigate(Screen.Artisans.route) },
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onNavigateToArtist = { id -> navController.navigate(Screen.Artist.createRoute(id)) },
                    onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
                )
            }

            composable(Screen.Gallery.route) {
                ExploreScreen(
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.Artisans.route) {
                ArtisansScreen(
                    onNavigateToArtist = { id -> navController.navigate(Screen.Artist.createRoute(id)) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.Collections.route) {
                CollectionsScreen(
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) }
                )
            }


            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    },
                    onNavigateToArtistEdit = { navController.navigate(Screen.ArtistProfileEdit.route) },
                    onNavigateToArtisanDashboard = { navController.navigate(Screen.ArtisanDashboard.route) },
                    onNavigateToAddSculpture = { navController.navigate(Screen.AddSculpture.route) },
                    onNavigateToGallery = { navController.navigate(Screen.Gallery.route) }
                )
            }

            // ─── Detail ───────────────────────────────────────────────────────────
            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")
                DetailScreen(
                    sculptureId = id,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToArtist = { artistId -> navController.navigate(Screen.Artist.createRoute(artistId)) },
                    onNavigateToEdit = { sculptureId -> navController.navigate(Screen.EditSculpture.createRoute(sculptureId)) }
                )
            }

            // ─── Artist ───────────────────────────────────────────────────────────
            composable(
                route = Screen.Artist.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")
                ArtistScreen(
                    artistId = id,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToDetail = { sculptureId -> navController.navigate(Screen.Detail.createRoute(sculptureId)) },
                    onNavigateToEditProfile = { navController.navigate(Screen.ArtistProfileEdit.route) }
                )
            }

            composable(Screen.ArtistProfileEdit.route) {
                ArtistProfileEditScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            // ─── Artisan Studio ──────────────────────────────────────────────────
            composable(Screen.ArtisanDashboard.route) {
                ArtisanDashboardScreen(
                    onNavigateToAddSculpture = { navController.navigate(Screen.AddSculpture.route) },
                    onNavigateToEditSculpture = { id -> navController.navigate(Screen.EditSculpture.createRoute(id)) },
                    onNavigateToProfileEdit = { navController.navigate(Screen.ArtistProfileEdit.route) },
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            // ─── Admin ───────────────────────────────────────────────────────────
            composable(Screen.AdminDashboard.route) {
                AdminDashboardScreen(
                    onNavigateToAddSculpture = { navController.navigate(Screen.AddSculpture.route) },
                    onNavigateToAddArtist = { navController.navigate(Screen.AddArtist.route) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.AddSculpture.route) {
                AddSculptureScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AddArtist.route) {
                AddArtistScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.EditSculpture.route) {
                EditSculptureScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
