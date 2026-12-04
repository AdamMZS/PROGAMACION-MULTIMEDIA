package com.example.mimovida

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PeliculaAdapter(private val listaPelis: MutableList<Pelicula>,
    private val onClick:(Pelicula)->Unit,//abrir detalle
    private val onLongClick:(View,Int)->Unit) ://abrir menu contextual
RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder>() {
    class PeliculaViewHolder(view: View): RecyclerView.ViewHolder(view){
        val imagen: ImageView=view.findViewById(R.id.imagen)
        val tvTitulo: TextView=view.findViewById(R.id.tvTitulo)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PeliculaAdapter.PeliculaViewHolder {
        val view= LayoutInflater.from(parent.context)
            .inflate(R.layout.item_peliculka,parent,false)
        return PeliculaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PeliculaAdapter.PeliculaViewHolder,
        position: Int
    ) {
        val pelicula=listaPelis[position]
        holder.imagen.setImageResource(pelicula.imagen)
        holder.tvTitulo.text=pelicula.titulo
        holder.itemView.setOnClickListener { onClick(pelicula) }
        holder.itemView.setOnLongClickListener {
            onLongClick(it, position)
            true
        }
    }

    override fun getItemCount(): Int {
        return listaPelis.size
    }
    fun eliminarPelicula(posicion:Int){
        listaPelis.removeAt(posicion)
        notifyItemRemoved(posicion)
    }
    fun actualizarPelicula(posicion:Int,nuevoTitulo:String){
        listaPelis[posicion].titulo=nuevoTitulo
        notifyItemChanged(posicion)
    }
    fun recargarLista(nuevasPelis: List<Pelicula>){
        listaPelis.clear()
        listaPelis.addAll(nuevasPelis)
        notifyDataSetChanged()
    }
    fun limpiarLista() {
        listaPelis.clear()
        notifyDataSetChanged()
    }
}