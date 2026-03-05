package com.prog7313.sandbox.navigation

object Routes {
    const val ExploreScreen = "explore"
    const val SavedScreen = "saved_screen"
    const val SettingsScreen = "settings_screen"

    const val DetailsScreen = "details_screen"
    const val DetailsArgGemId = "gemId"

    fun detailsRoute(gemId: Int) = "$DetailsScreen/$gemId"
}