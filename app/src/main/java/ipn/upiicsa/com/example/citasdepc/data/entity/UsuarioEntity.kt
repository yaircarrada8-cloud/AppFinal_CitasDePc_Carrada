package ipn.upiicsa.com.example.citasdepc.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val password: String,
    val rol: String // ADMIN, PRESTADOR, CLIENTE
)
