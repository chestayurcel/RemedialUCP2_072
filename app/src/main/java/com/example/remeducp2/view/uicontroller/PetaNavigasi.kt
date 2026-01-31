package com.example.remeducp2.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.remeducp2.view.pages.HalamanDetail
import com.example.remeducp2.view.pages.HalamanEntry
import com.example.remeducp2.view.pages.HalamanHome
import com.example.remeducp2.view.pages.HalamanUpdate
import com.example.remeducp2.view.route.DestinasiDetail
import com.example.remeducp2.view.route.DestinasiEntry
import com.example.remeducp2.view.route.DestinasiHome
import com.example.remeducp2.view.route.DestinasiUpdate

@Composable
fun PetaNavigasi(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(
            route = DestinasiHome.route
        ) {
            HalamanHome(
                onNavigateToAdd = {
                    navController.navigate(DestinasiEntry.route)
                },
                onDetailClick = { idBuku ->
                    navController.navigate("${DestinasiDetail.route}/$idBuku")
                },
            )
        }

        composable(
            route = DestinasiEntry.route
        ) {
            HalamanEntry(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.idBuku) {
                    type = NavType.StringType
                }
            )
        ) {
            HalamanDetail(
                navigateBack = {
                    navController.popBackStack()
                },
                navigateToEdit = { idBuku ->
                    navController.navigate("${DestinasiUpdate.route}/$idBuku")
                }
            )
        }

        composable(
            route = DestinasiUpdate.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiUpdate.idBuku) {
                    type = NavType.StringType
                }
            )
        ) {
            HalamanUpdate(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}