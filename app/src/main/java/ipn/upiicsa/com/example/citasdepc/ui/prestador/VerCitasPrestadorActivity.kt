package ipn.upiicsa.com.example.citasdepc.ui.prestador

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.ui.citas.CitaAdapter
import kotlinx.coroutines.launch

class VerCitasPrestadorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_citas) // Usa el XML que me pasaste

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerCitas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {
            // Obtenemos todas las citas
            val listaCitas = db.citaDao().obtenerTodasLasCitas().toMutableList()

            //  Pasamos la lista al adaptador
            val adapter = CitaAdapter(listaCitas)
            recyclerView.adapter = adapter
        }
    }
}