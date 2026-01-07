package ipn.upiicsa.com.example.citasdepc.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.ui.login.LoginActivity
import ipn.upiicsa.com.example.citasdepc.ui.password.CambiarPasswordActivity

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        // Capturamos el ID
        val usuarioIdReal = intent.getIntExtra("USUARIO_ID", -1)


        findViewById<Button>(R.id.btnVerServicios).setOnClickListener {
            val intent = Intent(this, AdminServiciosActivity::class.java)
            startActivity(intent)
        }


        findViewById<Button>(R.id.btnCambiarPassword).setOnClickListener {
            val intent = Intent(this, CambiarPasswordActivity::class.java)
            intent.putExtra("USUARIO_ID", usuarioIdReal)
            startActivity(intent)
        }


        findViewById<Button>(R.id.btnCerrarSesion).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            // Esto limpia el historial de pantallas para que no pueda regresar con el botón atrás
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        }
    }
}