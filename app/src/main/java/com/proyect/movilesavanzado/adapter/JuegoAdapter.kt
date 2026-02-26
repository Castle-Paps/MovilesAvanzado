package com.proyect.movilesavanzado.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.proyect.movilesavanzado.R
import com.proyect.movilesavanzado.entity.Juegos

class JuegoAdapter(private val listaJuegos: List<Juegos>,) :
    RecyclerView.Adapter<JuegoAdapter.JuegoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuegoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_juego, parent, false)
        return JuegoViewHolder(view)
    }

    override fun onBindViewHolder(holder: JuegoViewHolder, position: Int) {
        val juego = listaJuegos[position]
        holder.tvNombre.text = juego.nombre
        holder.tvPrecio.text = "S/. ${juego.precio}"
    }

    override fun getItemCount() = listaJuegos.size

    inner class JuegoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvPrecio: TextView = itemView.findViewById(R.id.tvPrecio)

        val ivFoto: ImageView = itemView.findViewById(R.id.ivFoto)
    }
}