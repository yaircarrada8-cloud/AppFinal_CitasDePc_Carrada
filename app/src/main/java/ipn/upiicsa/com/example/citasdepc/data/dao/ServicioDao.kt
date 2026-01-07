package ipn.upiicsa.com.example.citasdepc.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity

@Dao
interface ServicioDao {

    @Query("SELECT * FROM servicio")
    suspend fun obtenerTodos(): List<ServicioEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(servicio: ServicioEntity)

    @Query("DELETE FROM servicio")
    suspend fun borrarTodos()
}
