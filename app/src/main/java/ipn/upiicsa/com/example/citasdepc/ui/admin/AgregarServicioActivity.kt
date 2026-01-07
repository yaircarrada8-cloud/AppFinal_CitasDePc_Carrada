package ipn.upiicsa.com.example.citasdepc.ui.admin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity
import kotlinx.coroutines.launch

class AgregarServicioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_servicio)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtDescripcion = findViewById<EditText>(R.id.edtDescripcion)
        val edtPrecio = findViewById<EditText>(R.id.edtPrecio)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        val db = AppDatabase.getDatabase(this)

        btnGuardar.setOnClickListener {
            val servicio = ServicioEntity(
                nombre = edtNombre.text.toString(),
                descripcion = edtDescripcion.text.toString(),
                precio = edtPrecio.text.toString().toDouble()
            )

            lifecycleScope.launch {
                db.servicioDao().insertar(servicio)
                finish()
            }
        }
    }
}
