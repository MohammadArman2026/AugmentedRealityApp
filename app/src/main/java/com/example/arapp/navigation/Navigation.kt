package com.example.arapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.arapp.ui.screens.ARScreen
import com.example.arapp.ui.screens.DescriptionScreen
import com.example.arapp.ui.screens.HomeScreen

@Composable
fun Navigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = homeScreen
    ) {

        composable<homeScreen> {
            HomeScreen(navController)
        }

        composable<descriptionScreen> {
            val drill=it.toRoute<descriptionScreen>().drill
            DescriptionScreen(navController,drill)

        }

        composable <arScreen>{
            val drill=it.toRoute<arScreen>().drill
            ARScreen(drill)
        }

    }
}