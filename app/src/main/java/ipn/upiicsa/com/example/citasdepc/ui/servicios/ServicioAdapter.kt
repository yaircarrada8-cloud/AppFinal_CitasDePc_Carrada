package ipn.upiicsa.com.example.citasdepc.ui.servicios

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity

class ServicioAdapter(
    private var servicios: List<ServicioEntity>,
    private val onClick: (ServicioEntity) -> Unit
) : RecyclerView.Adapter<ServicioAdapter.ServicioViewHolder>() {

    fun actualizarLista(nuevaLista: List<ServicioEntity>) {
        servicios = nuevaLista
        notifyDataSetChanged()
    }

    class ServicioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.txtNombreServicio)
        val descripcion: TextView = view.findViewById(R.id.txtDescripcionServicio)
        val precio: TextView = view.findViewById(R.id.txtPrecioServicio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_servicio, parent, false)
        return ServicioViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServicioViewHolder, position: Int) {
        val servicio = servicios[position]

        holder.nombre.text = servicio.nombre
        holder.descripcion.text = servicio.descripcion
        holder.precio.text = "$${servicio.precio}"

        holder.itemView.setOnClickListener {
            onClick(servicio)
        }
    }

    override fun getItemCount(): Int = servicios.size
}
