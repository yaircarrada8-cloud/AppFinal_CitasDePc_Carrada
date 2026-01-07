package ipn.upiicsa.com.example.citasdepc.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import ipn.upiicsa.com.example.citasdepc.data.entity.UsuarioEntity

@Dao
interface UsuarioDao {
    @Insert
    suspend fun insertar(usuario: UsuarioEntity)

    @Query("SELECT * FROM usuarios WHERE telefono = :telefono AND password = :password LIMIT 1")
    suspend fun login(telefono: String, password: String): UsuarioEntity?

    @Query("SELECT COUNT(*) FROM usuarios")
    suspend fun contarUsuarios(): Int

    @Query("SELECT * FROM usuarios WHERE id = :id AND password = :password LIMIT 1")
    suspend fun validarPassword(id: Int, password: String): UsuarioEntity?

    @Query("UPDATE usuarios SET password = :nuevaPassword WHERE id = :id")
    suspend fun actualizarPassword(id: Int, nuevaPassword: String)

    //  UN TENET UN PRESTADOR DISPONIBLE
    @Query("SELECT * FROM usuarios WHERE rol = 'PRESTADOR' LIMIT 1")
    suspend fun obtenerPrestadorDisponible(): UsuarioEntity?

}