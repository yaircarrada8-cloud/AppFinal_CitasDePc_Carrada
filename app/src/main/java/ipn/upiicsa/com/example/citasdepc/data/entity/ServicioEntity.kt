package ipn.upiicsa.com.example.citasdepc.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "servicio")
data class ServicioEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val descripcion: String,
    val precio: Double
)
