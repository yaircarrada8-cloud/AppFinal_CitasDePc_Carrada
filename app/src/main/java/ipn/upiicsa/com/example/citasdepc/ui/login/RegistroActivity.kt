package ipn.upiicsa.com.example.citasdepc.ui.login

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.UsuarioEntity
import kotlinx.coroutines.launch

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtTelefono = findViewById<EditText>(R.id.edtTelefono)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val edtToken = findViewById<EditText>(R.id.edtToken)
        val spinnerRol = findViewById<Spinner>(R.id.spinnerRol)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        val db = AppDatabase.getDatabase(this)

        // ROLES
        val roles = listOf("CLIENTE", "PRESTADOR", "ADMIN")
        spinnerRol.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        )

        // MOSTRAR TOKEN AL ADMIN NOMAS
        spinnerRol.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                edtToken.visibility =
                    if (roles[position] == "ADMIN") View.VISIBLE else View.GONE
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        btnRegistrar.setOnClickListener {

            val nombre = edtNombre.text.toString()
            val telefono = edtTelefono.text.toString()
            val password = edtPassword.text.toString()
            val rol = spinnerRol.selectedItem.toString()
            val token = edtToken.text.toString()

            if (nombre.isEmpty() || telefono.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // VALIDACIÓN DE MI TOKEN
            if (rol == "ADMIN" && token != "12345") {
                Toast.makeText(this, "Token de administrador incorrecto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                db.usuarioDao().insertar(
                    UsuarioEntity(
                        nombre = nombre,
                        telefono = telefono,
                        password = password,
                        rol = rol
                    )
                )

                runOnUiThread {
                    Toast.makeText(
                        this@RegistroActivity,
                        "Usuario registrado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }
}

