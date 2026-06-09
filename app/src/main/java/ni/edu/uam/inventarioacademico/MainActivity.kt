package ni.edu.uam.inventarioacademico

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import ni.edu.uam.inventarioacademico.data.local.database.AppDatabase
import ni.edu.uam.inventarioacademico.data.repository.InventarioRepository
import ni.edu.uam.inventarioacademico.ui.navigation.AppNavigation
import ni.edu.uam.inventarioacademico.ui.theme.InventarioacademicoTheme
import ni.edu.uam.inventarioacademico.ui.viewmodel.DashboardViewModel
import ni.edu.uam.inventarioacademico.ui.viewmodel.EquipoViewModel
import ni.edu.uam.inventarioacademico.ui.viewmodel.PrestamoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicialización de base de datos y repositorio
        val database = AppDatabase.getDatabase(this)
        val repository = InventarioRepository(database.equipoDao(), database.prestamoDao())
        
        // Factory para inyectar el repositorio en los ViewModels
        val viewModelFactory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return when {
                    modelClass.isAssignableFrom(EquipoViewModel::class.java) -> EquipoViewModel(repository) as T
                    modelClass.isAssignableFrom(PrestamoViewModel::class.java) -> PrestamoViewModel(repository) as T
                    modelClass.isAssignableFrom(DashboardViewModel::class.java) -> DashboardViewModel(repository) as T
                    else -> throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
                }
            }
        }

        enableEdgeToEdge()
        setContent {
            InventarioacademicoTheme {
                val navController = rememberNavController()
                
                val equipoViewModel: EquipoViewModel = viewModel(factory = viewModelFactory)
                val prestamoViewModel: PrestamoViewModel = viewModel(factory = viewModelFactory)
                val dashboardViewModel: DashboardViewModel = viewModel(factory = viewModelFactory)

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Se utiliza la navegación definida en AppNavigation
                    // El padding se puede pasar a las pantallas si es necesario, 
                    // pero AppNavigation manejará el NavHost.
                    AppNavigation(
                        navController = navController,
                        dashboardViewModel = dashboardViewModel,
                        equipoViewModel = equipoViewModel,
                        prestamoViewModel = prestamoViewModel
                    )
                }
            }
        }
    }
}
