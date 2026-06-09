package ni.edu.uam.inventarioacademico.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import ni.edu.uam.inventarioacademico.data.local.entity.Equipo
import ni.edu.uam.inventarioacademico.data.repository.InventarioRepository

class EquipoViewModel(private val repository: InventarioRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategoria = MutableStateFlow<String?>(null)
    val selectedCategoria: StateFlow<String?> = _selectedCategoria

    val equipos: StateFlow<List<Equipo>> = combine(
        _searchQuery,
        _selectedCategoria,
        repository.allEquipos
    ) { query, categoria, allEquipos ->
        allEquipos.filter { equipo ->
            val matchesQuery = equipo.nombre.contains(query, ignoreCase = true) ||
                    equipo.numeroSerie.contains(query, ignoreCase = true)
            val matchesCategoria = categoria == null || equipo.categoria == categoria
            matchesQuery && matchesCategoria
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategoria(categoria: String?) {
        _selectedCategoria.value = categoria
    }

    fun saveEquipo(equipo: Equipo) {
        viewModelScope.launch {
            if (equipo.id == 0) {
                repository.insertEquipo(equipo)
            } else {
                repository.updateEquipo(equipo)
            }
        }
    }

    fun deleteEquipo(equipo: Equipo) {
        viewModelScope.launch {
            repository.deleteEquipo(equipo)
        }
    }
}