package ipn.upiicsa.com.example.citasdepc.ui.cliente

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.ui.citas.CrearCitaActivity
import ipn.upiicsa.com.example.citasdepc.ui.citas.VerCitasActivity
import ipn.upiicsa.com.example.citasdepc.ui.servicios.ServiciosActivity
import ipn.upiicsa.com.example.citasdepc.ui.password.CambiarPasswordActivity
import ipn.upiicsa.com.example.citasdepc.ui.login.LoginActivity

class ClienteDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cliente_dashboard)

        val usuarioIdReal = intent.getIntExtra("USUARIO_ID", -1)

        findViewById<Button>(R.id.btnCrearCita).setOnClickListener {
            startActivity(Intent(this, CrearCitaActivity::class.java))
        }
        findViewById<Button>(R.id.btnVerCitas).setOnClickListener {
            startActivity(Intent(this, VerCitasActivity::class.java))
        }
        findViewById<Button>(R.id.btnServicios).setOnClickListener {
            startActivity(Intent(this, ServiciosActivity::class.java))
        }

        findViewById<Button>(R.id.btnCambiarPassword).setOnClickListener {
            val intent = Intent(this, CambiarPasswordActivity::class.java)
            intent.putExtra("USUARIO_ID", usuarioIdReal)
            startActivity(intent)
        }


        findViewById<Button>(R.id.btnCerrarSesion).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        }
    }
}