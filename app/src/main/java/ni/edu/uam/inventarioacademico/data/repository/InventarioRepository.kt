package ni.edu.uam.inventarioacademico.data.repository

import kotlinx.coroutines.flow.Flow
import ni.edu.uam.inventarioacademico.data.local.dao.EquipoDao
import ni.edu.uam.inventarioacademico.data.local.dao.PrestamoDao
import ni.edu.uam.inventarioacademico.data.local.entity.Equipo
import ni.edu.uam.inventarioacademico.data.local.entity.Prestamo

class InventarioRepository(
    private val equipoDao: EquipoDao,
    private val prestamoDao: PrestamoDao
) {
    // Equipos logic
    val allEquipos: Flow<List<Equipo>> = equipoDao.getAllEquipos()
    val equiposDisponibles: Flow<List<Equipo>> = equipoDao.getEquiposDisponibles()
    val totalEquipos: Flow<Int> = equipoDao.getTotalEquipos()
    val totalDisponibles: Flow<Int> = equipoDao.getEquiposDisponiblesCount()
    val totalPrestados: Flow<Int> = equipoDao.getEquiposPrestadosCount()
    val categoriaPopular: Flow<String?> = equipoDao.getCategoriaMasPopular()

    suspend fun insertEquipo(equipo: Equipo) = equipoDao.insert(equipo)
    suspend fun updateEquipo(equipo: Equipo) = equipoDao.update(equipo)
    suspend fun deleteEquipo(equipo: Equipo) = equipoDao.delete(equipo)
    fun searchEquipos(query: String) = equipoDao.searchEquipos("%$query%")
    fun getEquiposByCategoria(categoria: String) = equipoDao.getEquiposByCategoria(categoria)

    // Prestamos logic
    val allPrestamos: Flow<List<Prestamo>> = prestamoDao.getAllPrestamos()
    val prestamosActivos: Flow<List<Prestamo>> = prestamoDao.getPrestamosActivos()

    suspend fun registrarPrestamo(prestamo: Prestamo) {
        prestamoDao.insert(prestamo)
        // Update equipo availability
        val equipo = prestamoDao.getPrestamoActivoPorEquipo(prestamo.equipoId)?.let {
            // This is just to ensure we have the ID, but we should find the equipo first.
            // Simplified: we need to update the equipo status.
        }
        // Actually we need to update the Equipo object.
    }

    suspend fun registrarPrestamoConActualizacion(prestamo: Prestamo, equipo: Equipo) {
        prestamoDao.insert(prestamo)
        equipoDao.update(equipo.copy(disponible = false))
    }

    suspend fun registrarDevolucion(prestamo: Prestamo, equipo: Equipo, fechaDevolucion: String) {
        prestamoDao.update(prestamo.copy(fechaDevolucion = fechaDevolucion))
        equipoDao.update(equipo.copy(disponible = true))
    }
}