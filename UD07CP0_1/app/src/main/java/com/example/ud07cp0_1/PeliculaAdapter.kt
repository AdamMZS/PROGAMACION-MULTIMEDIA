package com.example.ud07cp0_1

import android.media.Image
import android.view.ContextMenu
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PeliculaAdapter (

    private val peliculas: MutableList<Pelicula>,
    private val onPeliculaClick: (Pelicula) -> Unit
): RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder>(){
    //Le dice a Android que esta clase es un adaptador y que va a usar una caja interna llamada PeliculaViewHolder para guardar las vistas de cada tarjeta.

    var posicionSeleccionada: Int = -1
        private set

    //Paso 2: Crear el ViewHolder (La "caja" de vistas)
    inner class PeliculaViewHolder(ItemView: View): RecyclerView.ViewHolder(ItemView),
    View.OnCreateContextMenuListener{
        val ivPoster: ImageView = itemView.findViewById(R.id.ivPoster)
        val tvTitulo: TextView = itemView.findViewById(R.id.tvTitulo)
        val tvPais: TextView = itemView.findViewById(R.id.tvPais)
        val tvDuracion: TextView = itemView.findViewById(R.id.tvDuracion)
        val tvAnyo: TextView = itemView.findViewById(R.id.tvAnyo)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tvDescripcion)

            init{
                itemView.setOnCreateContextMenuListener (this)
        }

        override fun onCreateContextMenu(
            menu: ContextMenu?,
            v: View?,
            menuInfo: ContextMenu.ContextMenuInfo?
        ) {
            val pos=bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION){
                menu?.setHeaderTitle(peliculas[pos].titulo)
                menu?.add(0, 1, 0, "Editar")
                menu?.add(0, 2, 1, "Eliminar")
            }
        }
    }

    //Paso 3: Los 3 métodos obligatorios del Adapter
    override fun getItemCount(): Int {
        return peliculas.size
    }

    //generate methods lo hace automatico
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PeliculaViewHolder {
        val vista= LayoutInflater.from(parent.context).inflate(R.layout.item_pelicula,parent,false)
        return PeliculaViewHolder(vista)
    }

    override fun onBindViewHolder(
        holder: PeliculaViewHolder,
        position: Int
    ) {
        val peliculaActual = peliculas[position]
        holder.ivPoster.setImageResource(peliculaActual.provider)
        holder.tvTitulo.text = peliculaActual.titulo
        holder.tvPais.text = peliculaActual.pais
        holder.tvDuracion.text = "${peliculaActual.duracion} minutos"
        holder.tvAnyo.text = peliculaActual.anyo.toString()
        holder.tvDescripcion.text = peliculaActual.descripcion
        holder.itemView.setOnClickListener {
            posicionSeleccionada = position
            onPeliculaClick(peliculaActual)
        }
        holder.itemView.setOnLongClickListener {
            posicionSeleccionada = position
            false
        }
    }

    fun eliminar(pelicula: Pelicula) {
        val posicion = peliculas.indexOf(pelicula)
        if (posicion != -1) {
            peliculas.removeAt(posicion)
            notifyItemRemoved(posicion)
        }
    }
}