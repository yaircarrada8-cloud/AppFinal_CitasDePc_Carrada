package ipn.upiicsa.com.example.citasdepc.ui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.ui.servicios.ServicioAdapter
import kotlinx.coroutines.launch
import android.widget.Button

class AdminServiciosActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ServicioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_servicios)

        recycler = findViewById(R.id.recyclerServiciosAdmin)
        val btnAgregar = findViewById<Button>(R.id.btnAgregarServicio)

        recycler.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)

        adapter = ServicioAdapter(emptyList()) {
            //aqui ya no me acuerdo pero el click lo agregue temporal creo
        }

        recycler.adapter = adapter

        lifecycleScope.launch {
            val servicios = db.servicioDao().obtenerTodos()
            adapter.actualizarLista(servicios)
        }

        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarServicioActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {
            val servicios = db.servicioDao().obtenerTodos()
            adapter.actualizarLista(servicios)
        }
    }
}
