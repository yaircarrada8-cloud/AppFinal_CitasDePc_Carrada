package ipn.upiicsa.com.example.citasdepc.ui.citas

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.CitaEntity
import ipn.upiicsa.com.example.citasdepc.ui.servicios.ServiciosActivity
import kotlinx.coroutines.launch
import java.util.Calendar

class CrearCitaActivity : AppCompatActivity() {

    private lateinit var edtCliente: EditText
    private lateinit var edtServicio: EditText
    private lateinit var edtPrecio: EditText
    private lateinit var edtFecha: EditText
    private lateinit var edtHora: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crear_cita)

        edtCliente = findViewById(R.id.edtCliente)
        edtServicio = findViewById(R.id.edtServicio)
        edtPrecio = findViewById(R.id.edtPrecio)
        edtFecha = findViewById(R.id.edtFecha)
        edtHora = findViewById(R.id.edtHora)

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnElegirServicio = findViewById<Button>(R.id.btnElegirServicio)

        val db = AppDatabase.getDatabase(this)

        intent?.let {
            val nombreServicio = it.getStringExtra("nombreServicio")
            val precioServicio = it.getDoubleExtra("precioServicio", -1.0)

            if (!nombreServicio.isNullOrEmpty()) {
                edtServicio.setText(nombreServicio)
            }
            if (precioServicio >= 0) {
                edtPrecio.setText(precioServicio.toString())
            }
        }

        val elegirServicioLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    result.data?.let { data ->
                        edtServicio.setText(data.getStringExtra("nombreServicio"))
                        edtPrecio.setText(
                            data.getDoubleExtra("precioServicio", 0.0).toString()
                        )
                    }
                }
            }

        btnElegirServicio.setOnClickListener {
            elegirServicioLauncher.launch(
                Intent(this, ServiciosActivity::class.java)
            )
        }

        edtFecha.setOnClickListener {
            val c = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, y, m, d ->
                    edtFecha.setText(String.format("%04d-%02d-%02d", y, m + 1, d))
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        edtHora.setOnClickListener {
            val c = Calendar.getInstance()
            TimePickerDialog(
                this,
                { _, h, m ->
                    val hora = String.format("%02d:%02d", h, m)
                    lifecycleScope.launch {

                        val existe = db.citaDao()
                            .existeCitaEnHorario(edtFecha.text.toString(), hora)

                        runOnUiThread {
                            if (existe) {
                                Toast.makeText(
                                    this@CrearCitaActivity,
                                    "Ese horario ya está ocupado",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                edtHora.setText(hora)
                            }
                        }
                    }
                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true
            ).show()
        }

        btnGuardar.setOnClickListener {
            if (
                edtCliente.text.isEmpty() ||
                edtServicio.text.isEmpty() ||
                edtPrecio.text.isEmpty() ||
                edtFecha.text.isEmpty() ||
                edtHora.text.isEmpty()
            ) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val prestador = db.usuarioDao().obtenerPrestadorDisponible()

                if (prestador == null) {
                    runOnUiThread {
                        Toast.makeText(
                            this@CrearCitaActivity,
                            "No hay prestadores disponibles",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }

                val cita = CitaEntity(
                    cliente = edtCliente.text.toString(),
                    servicio = edtServicio.text.toString(),
                    fecha = edtFecha.text.toString(),
                    hora = edtHora.text.toString(),
                    precio = edtPrecio.text.toString().toDouble(),
                    pagado = false,
                    prestadorId = prestador.id
                )


                db.citaDao().insertarCita(cita)

                runOnUiThread {
                    Toast.makeText(
                        this@CrearCitaActivity,
                        "Cita creada y asignada correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }
}

