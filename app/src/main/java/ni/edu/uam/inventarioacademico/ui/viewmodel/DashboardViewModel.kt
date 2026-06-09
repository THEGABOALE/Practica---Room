package ni.edu.uam.inventarioacademico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import ni.edu.uam.inventarioacademico.data.repository.InventarioRepository

class DashboardViewModel(repository: InventarioRepository) : ViewModel() {

    val totalEquipos: StateFlow<Int> = repository.totalEquipos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val equiposDisponibles: StateFlow<Int> = repository.totalDisponibles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val equiposPrestados: StateFlow<Int> = repository.totalPrestados
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val categoriaMasPopular: StateFlow<String?> = repository.categoriaPopular
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "N/A")
}