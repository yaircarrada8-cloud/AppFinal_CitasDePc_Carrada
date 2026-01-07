package ipn.upiicsa.com.example.citasdepc.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ipn.upiicsa.com.example.citasdepc.data.dao.CitaDao
import ipn.upiicsa.com.example.citasdepc.data.dao.ServicioDao
import ipn.upiicsa.com.example.citasdepc.data.dao.UsuarioDao
import ipn.upiicsa.com.example.citasdepc.data.entity.CitaEntity
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity
import ipn.upiicsa.com.example.citasdepc.data.entity.UsuarioEntity

@Database(
    entities = [
        ServicioEntity::class,
        UsuarioEntity::class,
        CitaEntity::class
    ],
    version = 5, // Se incrementó la versión para aplicar cambios A ESQUEMA
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun servicioDao(): ServicioDao
    abstract fun usuarioDao(): UsuarioDao
    abstract fun citaDao(): CitaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "citasdepc_db"
                )
                    .fallbackToDestructiveMigration() // Borra y recrea la DB si hay conflictis de versión
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
