package ipn.upiicsa.com.example.citasdepc.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "citas")
data class CitaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cliente: String,
    val servicio: String,
    val fecha: String,
    val hora: String,
    val precio: Double,
    val pagado: Boolean,
    val prestadorId: Int? = null
)