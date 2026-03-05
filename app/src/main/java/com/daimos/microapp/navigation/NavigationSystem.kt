package com.prog7313.sandbox.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.prog7313.sandbox.ui.DetailsScreen
import com.prog7313.sandbox.ui.ExploreScreen
import com.prog7313.sandbox.ui.SavedScreen
import com.prog7313.sandbox.ui.SettingsScreen
import com.prog7313.sandbox.viewmodel.AppThemeViewModel
import com.prog7313.sandbox.viewmodel.GemsViewModel

@Composable
fun NavigationSystem(
    onExit: () -> Unit,
    themeVm: AppThemeViewModel
) {
    val navController = rememberNavController()
    val gemsVm = viewModel<GemsViewModel>()

    AppScaffold(
        navController = navController,
        onExit = onExit
    ) { contentModifier ->
        NavHost(
            navController = navController,
            startDestination = Routes.ExploreScreen,
            modifier = contentModifier
        ) {
            composable(Routes.ExploreScreen) {
                ExploreScreen(
                    gemsVm = gemsVm,
                    onOpenSettingsScreen = { navController.navigate(Routes.SettingsScreen) },
                    onOpenSavedScreen = { navController.navigate(Routes.SavedScreen) },
                    onOpenDetails = { gemId -> navController.navigate(Routes.detailsRoute(gemId)) },
                    onExit = onExit
                )
            }

            composable(Routes.SavedScreen) {
                SavedScreen(
                    gemsVm = gemsVm,
                    onOpenDetails = { gemId -> navController.navigate(Routes.detailsRoute(gemId)) }
                )
            }

            composable(
                route = "${Routes.DetailsScreen}/{${Routes.DetailsArgGemId}}",
                arguments = listOf(navArgument(Routes.DetailsArgGemId) { type = NavType.IntType })
            ) { backStackEntry ->
                val gemId = backStackEntry.arguments?.getInt(Routes.DetailsArgGemId) ?: -1
                DetailsScreen(
                    gemsVm = gemsVm,
                    gemId = gemId
                )
            }

            composable(Routes.SettingsScreen) {
                SettingsScreen(themeVm = themeVm)
            }
        }
    }
}