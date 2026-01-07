package ipn.upiicsa.com.example.citasdepc.ui.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.UsuarioEntity
import ipn.upiicsa.com.example.citasdepc.ui.admin.AdminDashboardActivity
import ipn.upiicsa.com.example.citasdepc.ui.cliente.ClienteDashboardActivity
import ipn.upiicsa.com.example.citasdepc.ui.prestador.PrestadorDashboardActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val edtTelefono = findViewById<EditText>(R.id.edtTelefono)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegistro = findViewById<Button>(R.id.btnRegistro)
        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {
            if (db.usuarioDao().contarUsuarios() == 0) {
                db.usuarioDao().insertar(UsuarioEntity(nombre = "Admin", telefono = "1111111111", password = "1234", rol = "ADMIN"))
                db.usuarioDao().insertar(UsuarioEntity(nombre = "Prestador", telefono = "2222222222", password = "1234", rol = "PRESTADOR"))
                db.usuarioDao().insertar(UsuarioEntity(nombre = "Cliente", telefono = "3333333333", password = "1234", rol = "CLIENTE"))
            }
        }

        btnLogin.setOnClickListener {
            val telefono = edtTelefono.text.toString()
            val password = edtPassword.text.toString()

            if (telefono.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val usuario = db.usuarioDao().login(telefono, password)

                if (usuario == null) {
                    runOnUiThread {
                        Toast.makeText(this@LoginActivity, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                    }
                } else {

                    // Guardamos el rol
                    val prefs = getSharedPreferences("sesion", Context.MODE_PRIVATE).edit()
                    prefs.putString("rol", usuario.rol)
                    prefs.putInt("usuario_id", usuario.id)
                    prefs.apply()

                    val destino = when (usuario.rol) {
                        "ADMIN" -> AdminDashboardActivity::class.java
                        "PRESTADOR" -> PrestadorDashboardActivity::class.java
                        else -> ClienteDashboardActivity::class.java
                    }

                    val intent = Intent(this@LoginActivity, destino).apply {
                        putExtra("USUARIO_ID", usuario.id)
                    }

                    runOnUiThread {
                        startActivity(intent)
                        finish()
                    }
                }
            }
        }

        btnRegistro.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }
}
