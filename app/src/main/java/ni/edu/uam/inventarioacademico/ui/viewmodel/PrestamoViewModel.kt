package ni.edu.uam.inventarioacademico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ni.edu.uam.inventarioacademico.data.local.entity.Equipo
import ni.edu.uam.inventarioacademico.data.local.entity.Prestamo
import ni.edu.uam.inventarioacademico.data.repository.InventarioRepository
import java.text.SimpleDateFormat
import java.util.*

class PrestamoViewModel(private val repository: InventarioRepository) : ViewModel() {

    val equiposDisponibles: StateFlow<List<Equipo>> = repository.equiposDisponibles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val historialPrestamos: StateFlow<List<Prestamo>> = repository.allPrestamos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun registrarPrestamo(equipo: Equipo, solicitante: String) {
        viewModelScope.launch {
            val fechaActual = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
            val prestamo = Prestamo(
                equipoId = equipo.id,
                solicitante = solicitante,
                fechaPrestamo = fechaActual
            )
            repository.registrarPrestamoConActualizacion(prestamo, equipo)
        }
    }

    fun registrarDevolucion(prestamo: Prestamo) {
        viewModelScope.launch {
            val fechaActual = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
            // We need the equipo object to update its availability. 
            // We can get it from the repository's allEquipos flow.
            val allEquipos = repository.allEquipos.first()
            val equipo = allEquipos.find { it.id == prestamo.equipoId }
            
            if (equipo != null) {
                repository.registrarDevolucion(prestamo, equipo, fechaActual)
            }
        }
    }
}