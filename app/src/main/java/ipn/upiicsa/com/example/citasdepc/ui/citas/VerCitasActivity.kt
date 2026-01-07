package ipn.upiicsa.com.example.citasdepc.ui.citas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import kotlinx.coroutines.launch

class VerCitasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_citas)

        val recycler = findViewById<RecyclerView>(R.id.recyclerCitas)
        recycler.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {

            val citas = db.citaDao().obtenerTodasLasCitas()
            recycler.adapter = CitaAdapter(citas.toMutableList())
        }
    }
}

