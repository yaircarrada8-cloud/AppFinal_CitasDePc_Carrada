package ipn.upiicsa.com.example.citasdepc.ui.prestador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.entity.CitaEntity

class CitasPrestadorAdapter(
    private val citas: List<CitaEntity>
) : RecyclerView.Adapter<CitasPrestadorAdapter.CitaViewHolder>() {

    class CitaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtCliente: TextView = view.findViewById(R.id.txtCliente)
        val txtServicio: TextView = view.findViewById(R.id.txtServicio)

        val txtFechaHora: TextView = view.findViewById(R.id.txtFechaHora)

        val txtPrecio: TextView = view.findViewById(R.id.txtPrecio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita_prestador, parent, false)
        return CitaViewHolder(view)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {
        val cita = citas[position]

        holder.txtCliente.text = "Cliente: ${cita.cliente}"
        holder.txtServicio.text = "Servicio: ${cita.servicio}"

        holder.txtFechaHora.text = "Fecha: ${cita.fecha} - ${cita.hora}"

        holder.txtPrecio.text = "Precio: $${cita.precio}"
    }

    override fun getItemCount(): Int = citas.size
}