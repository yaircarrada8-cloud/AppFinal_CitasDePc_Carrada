package ipn.upiicsa.com.example.citasdepc.ui.citas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.database.AppDatabase
import ipn.upiicsa.com.example.citasdepc.data.entity.CitaEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CitaAdapter(
    private val citas: MutableList<CitaEntity>
) : RecyclerView.Adapter<CitaAdapter.CitaViewHolder>() {

    class CitaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtInfo: TextView = view.findViewById(R.id.txtInfoCita)
        val txtEstado: TextView = view.findViewById(R.id.txtEstado)
        val btnPagado: Button = view.findViewById(R.id.btnPagado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita, parent, false)
        return CitaViewHolder(view)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {
        val cita = citas[position]
        val context = holder.itemView.context

        // Mostrar unainformación de la cita
        holder.txtInfo.text = "${cita.cliente}\n${cita.servicio}\n${cita.fecha} ${cita.hora}\n$${cita.precio}"

        // Leer el rol
        val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)
        val rol = prefs.getString("rol", "CLIENTE")

        if (cita.pagado) {
            holder.txtEstado.text = "Estado: PAGADO"
            holder.txtEstado.setTextColor(context.getColor(android.R.color.holo_green_dark))
            holder.btnPagado.visibility = View.GONE
        } else {
            holder.txtEstado.text = "Estado: PENDIENTE"
            holder.txtEstado.setTextColor(context.getColor(android.R.color.holo_red_dark))

            //  Solo el PRESTADOR ve el botón de pagar
            if (rol == "PRESTADOR" || rol == "ADMIN") {
                holder.btnPagado.visibility = View.VISIBLE
                holder.btnPagado.setOnClickListener {
                    actualizarEstadoPago(context, cita, position)
                }
            } else {
                holder.btnPagado.visibility = View.GONE
            }
        }
    }

    private fun actualizarEstadoPago(context: Context, cita: CitaEntity, position: Int) {
        val db = AppDatabase.getDatabase(context)
        CoroutineScope(Dispatchers.IO).launch {
            // Actualizq en la base de datos Room
            db.citaDao().marcarComoPagada(cita.id)

            // Crea una copia del objeto con el estado cambiado
            val citaActualizada = cita.copy(pagado = true)

            // Regresa para actualizar la lista visual
            CoroutineScope(Dispatchers.Main).launch {
                citas[position] = citaActualizada
                notifyItemChanged(position)
            }
        }
    }

    override fun getItemCount(): Int = citas.size
}