package ipn.upiicsa.com.example.citasdepc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import ipn.upiicsa.com.example.citasdepc.ui.citas.CrearCitaActivity
import ipn.upiicsa.com.example.citasdepc.ui.citas.VerCitasActivity
import ipn.upiicsa.com.example.citasdepc.ui.servicios.ServiciosActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        findViewById<Button>(R.id.btnCrearCita).setOnClickListener {
            startActivity(Intent(this, CrearCitaActivity::class.java))
        }


        findViewById<Button>(R.id.btnVerCitas).setOnClickListener {
            startActivity(Intent(this, VerCitasActivity::class.java))
        }


        findViewById<Button>(R.id.btnServicios).setOnClickListener {
            startActivity(Intent(this, ServiciosActivity::class.java))
        }
    }
}
