package ni.edu.uam.inventarioacademico.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import ni.edu.uam.inventarioacademico.data.local.entity.Prestamo

@Dao
interface PrestamoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(prestamo: Prestamo)

    @Update
    suspend fun update(prestamo: Prestamo)

    @Query("SELECT * FROM prestamos ORDER BY id DESC")
    fun getAllPrestamos(): Flow<List<Prestamo>>

    @Query("SELECT * FROM prestamos WHERE fechaDevolucion IS NULL")
    fun getPrestamosActivos(): Flow<List<Prestamo>>

    @Query("SELECT * FROM prestamos WHERE equipoId = :equipoId AND fechaDevolucion IS NULL LIMIT 1")
    suspend fun getPrestamoActivoPorEquipo(equipoId: Int): Prestamo?
}