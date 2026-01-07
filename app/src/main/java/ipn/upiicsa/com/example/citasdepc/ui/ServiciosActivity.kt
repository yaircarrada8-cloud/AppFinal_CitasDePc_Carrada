package ipn.upiicsa.com.example.citasdepc.ui.servicios

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity
import kotlinx.coroutines.launch



class ServiciosActivity : AppCompatActivity() {

    private lateinit var adapter: ServicioAdapter
    private var listaServicios = listOf<ServicioEntity>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_servicios)

        val recycler = findViewById<RecyclerView>(R.id.recyclerServicios)
        val edtBuscar = findViewById<EditText>(R.id.edtBuscarServicio)

        recycler.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {

            val existentes = db.servicioDao().obtenerTodos()

            if (existentes.isEmpty()) {

                val serviciosIniciales = listOf(

                    ServicioEntity(
                        nombre = "Formateo de PC",
                        descripcion = "Reinstalación completa de Windows",
                        precio = 450.0
                    ),
                    ServicioEntity(
                        nombre = "Limpieza interna",
                        descripcion = "Limpieza física y pasta térmica",
                        precio = 350.0
                    ),
                    ServicioEntity(
                        nombre = "Instalación de Windows",
                        descripcion = "Windows 10 u 11",
                        precio = 300.0
                    ),
                    ServicioEntity(
                        nombre = "Instalación de programas",
                        descripcion = "Office, antivirus, utilidades",
                        precio = 200.0
                    ),
                    ServicioEntity(
                        nombre = "Respaldo de información",
                        descripcion = "Copia de seguridad",
                        precio = 250.0
                    ),
                    ServicioEntity(
                        nombre = "Cambio a SSD",
                        descripcion = "Mejora de velocidad",
                        precio = 500.0
                    ),
                    ServicioEntity(
                        nombre = "Eliminación de virus",
                        descripcion = "Limpieza de malware",
                        precio = 300.0
                    ),
                    ServicioEntity(
                        nombre = "Configuración de impresora",
                        descripcion = "Instalación y pruebas",
                        precio = 200.0
                    ),
                    ServicioEntity(
                        nombre = "Optimización del sistema",
                        descripcion = "Mejor rendimiento",
                        precio = 250.0
                    ),
                    ServicioEntity(
                        nombre = "Diagnóstico general",
                        descripcion = "Revisión completa del equipo",
                        precio = 200.0
                    )
                )



                serviciosIniciales.forEach {
                    db.servicioDao().insertar(it)
                }
            }

            listaServicios = db.servicioDao().obtenerTodos()


            adapter = ServicioAdapter(listaServicios) { servicio ->


                if (callingActivity != null) {
                    val resultIntent = Intent()
                    resultIntent.putExtra("nombreServicio", servicio.nombre)
                    resultIntent.putExtra("precioServicio", servicio.precio)
                    setResult(RESULT_OK, resultIntent)
                    finish()
                }

                else {
                    val irACrearCita = Intent(
                        this@ServiciosActivity,
                        ipn.upiicsa.com.example.citasdepc.ui.citas.CrearCitaActivity::class.java
                    )
                    irACrearCita.putExtra("nombreServicio", servicio.nombre)
                    irACrearCita.putExtra("precioServicio", servicio.precio)
                    startActivity(irACrearCita)
                }
            }





            recycler.adapter = adapter
        }

        edtBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val texto = s.toString().lowercase()
                val filtrados = listaServicios.filter {
                    it.nombre.lowercase().contains(texto)
                }
                adapter.actualizarLista(filtrados)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
