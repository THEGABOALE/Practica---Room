package ni.edu.uam.inventarioacademico.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ni.edu.uam.inventarioacademico.ui.screens.*
import ni.edu.uam.inventarioacademico.ui.viewmodel.DashboardViewModel
import ni.edu.uam.inventarioacademico.ui.viewmodel.EquipoViewModel
import ni.edu.uam.inventarioacademico.ui.viewmodel.PrestamoViewModel

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Equipos : Screen("equipos")
    object EquipoForm : Screen("equipo_form?equipoId={equipoId}") {
        fun createRoute(equipoId: Int?) = "equipo_form?equipoId=$equipoId"
    }
    object Prestamos : Screen("prestamos")
    object Historial : Screen("historial")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    dashboardViewModel: DashboardViewModel,
    equipoViewModel: EquipoViewModel,
    prestamoViewModel: PrestamoViewModel
) {
    NavHost(navController = navController, startDestination = Screen.Dashboard.route) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                viewModel = dashboardViewModel,
                onNavigateToEquipos = { navController.navigate(Screen.Equipos.route) },
                onNavigateToPrestamos = { navController.navigate(Screen.Prestamos.route) },
                onNavigateToHistorial = { navController.navigate(Screen.Historial.route) }
            )
        }
        composable(Screen.Equipos.route) {
            EquiposScreen(
                viewModel = equipoViewModel,
                onNavigateToForm = { equipoId ->
                    navController.navigate(Screen.EquipoForm.createRoute(equipoId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.EquipoForm.route,
            arguments = listOf(navArgument("equipoId") { 
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val equipoIdStr = backStackEntry.arguments?.getString("equipoId")
            val equipoId = equipoIdStr?.toIntOrNull()
            
            val equipos by equipoViewModel.equipos.collectAsState()
            val equipoToEdit = equipos.find { it.id == equipoId }

            EquipoFormScreen(
                viewModel = equipoViewModel,
                equipoToEdit = equipoToEdit,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Prestamos.route) {
            PrestamosScreen(
                viewModel = prestamoViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Historial.route) {
            HistorialScreen(
                viewModel = prestamoViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
