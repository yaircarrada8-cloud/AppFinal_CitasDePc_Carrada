package ipn.upiicsa.com.example.citasdepc.ui.password

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import kotlinx.coroutines.launch

class CambiarPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cambiar_password)

        val edtActual = findViewById<EditText>(R.id.edtPasswordActual)
        val edtNueva = findViewById<EditText>(R.id.edtPasswordNueva)
        val btnCambiar = findViewById<Button>(R.id.btnCambiarPassword)

        val usuarioId = intent.getIntExtra("USUARIO_ID", -1)

        if (usuarioId == -1) {
            Toast.makeText(this, "Error de sesión", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val db = AppDatabase.getDatabase(this)

        btnCambiar.setOnClickListener {
            val actual = edtActual.text.toString()
            val nueva = edtNueva.text.toString()

            if (actual.isEmpty() || nueva.isEmpty()) {
                Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val usuarioValido = db.usuarioDao().validarPassword(usuarioId, actual)
                if (usuarioValido == null) {
                    runOnUiThread {
                        Toast.makeText(this@CambiarPasswordActivity, "Contraseña actual incorrecta", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    db.usuarioDao().actualizarPassword(usuarioId, nueva)
                    runOnUiThread {
                        Toast.makeText(this@CambiarPasswordActivity, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }
    }
}