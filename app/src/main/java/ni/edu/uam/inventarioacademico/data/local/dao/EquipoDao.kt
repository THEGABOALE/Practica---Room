package ni.edu.uam.inventarioacademico.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import ni.edu.uam.inventarioacademico.data.local.entity.Equipo

@Dao
interface EquipoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(equipo: Equipo)

    @Update
    suspend fun update(equipo: Equipo)

    @Delete
    suspend fun delete(equipo: Equipo)

    @Query("SELECT * FROM equipos ORDER BY nombre ASC")
    fun getAllEquipos(): Flow<List<Equipo>>

    @Query("SELECT * FROM equipos WHERE nombre LIKE :search OR numeroSerie LIKE :search")
    fun searchEquipos(search: String): Flow<List<Equipo>>

    @Query("SELECT * FROM equipos WHERE categoria = :categoria")
    fun getEquiposByCategoria(categoria: String): Flow<List<Equipo>>

    @Query("SELECT * FROM equipos WHERE disponible = 1")
    fun getEquiposDisponibles(): Flow<List<Equipo>>

    @Query("SELECT COUNT(*) FROM equipos")
    fun getTotalEquipos(): Flow<Int>

    @Query("SELECT COUNT(*) FROM equipos WHERE disponible = 1")
    fun getEquiposDisponiblesCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM equipos WHERE disponible = 0")
    fun getEquiposPrestadosCount(): Flow<Int>

    @Query("SELECT categoria FROM equipos GROUP BY categoria ORDER BY COUNT(*) DESC LIMIT 1")
    fun getCategoriaMasPopular(): Flow<String?>
}