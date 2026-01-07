package ipn.upiicsa.com.example.citasdepc.ui.admin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ipn.upiicsa.com.example.citasdepc.R
import ipn.upiicsa.com.example.citasdepc.data.entity.ServicioEntity

class AdminServicioAdapter(
    private val servicios: List<ServicioEntity>
) : RecyclerView.Adapter<AdminServicioAdapter.ServicioViewHolder>() {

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
    }

    override fun getItemCount(): Int = servicios.size
}
