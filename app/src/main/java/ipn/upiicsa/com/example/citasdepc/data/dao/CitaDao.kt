package ipn.upiicsa.com.example.citasdepc.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import ipn.upiicsa.com.example.citasdepc.data.entity.CitaEntity

@Dao
interface CitaDao {

    @Insert
    suspend fun insertarCita(cita: CitaEntity)

    @Query("""
        SELECT COUNT(*) > 0 
        FROM citas 
        WHERE fecha = :fecha AND hora = :hora
    """)
    suspend fun existeCitaEnHorario(fecha: String, hora: String): Boolean


    @Query("SELECT * FROM citas ORDER BY fecha, hora")
    suspend fun obtenerTodasLasCitas(): List<CitaEntity>

    // Marcar como pagada
    @Query("UPDATE citas SET pagado = 1 WHERE id = :id")
    suspend fun marcarComoPagada(id: Int)
}

