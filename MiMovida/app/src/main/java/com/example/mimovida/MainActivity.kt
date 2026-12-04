package com.example.mimovida

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.jlara.ud06cp01.provider.PeliculaProvider

class MainActivity : AppCompatActivity() {
    // 1. Declaramos el adapter aquí arriba para poder llamarlo desde cualquier sitio luego
    private lateinit var adapter: PeliculaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // 2. Creamos la lista inicial de películas (ajusta los campos a tu clase Pelicula)
       val listaPelicula = PeliculaProvider.listaCarga.toMutableList()

// 3. Inicializamos el Adapter pasando qué pasa al hacer clic normal y clic largo
        adapter= PeliculaAdapter(
            listaPelicula,
            onClick = { pelicula ->
                val intent = Intent(this, detalle::class.java).apply {
                    putExtra("TITULO", pelicula.titulo)
                    putExtra("IMAGEN", pelicula.imagen)
                }
                startActivity(intent)
            },
            onLongClick = { vistaFila, posicion ->
                mostrarMenuContextual(vistaFila, posicion)
            }
        )
        val recyclerView = findViewById<RecyclerView>(R.id.rvPeliculas)
        recyclerView.layoutManager= LinearLayoutManager(this)
        recyclerView.adapter=adapter
        //recargar la lalista

        val swipeRefresh= findViewById<SwipeRefreshLayout>(R.id.swipeRefresh)
        adapter.recargarLista(PeliculaProvider.listaCarga)
        swipeRefresh.setOnRefreshListener {
            adapter.recargarLista(PeliculaProvider.listaCarga)
            swipeRefresh.isRefreshing = false
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId){
            R.id.action_recargar ->{
                adapter.recargarLista(PeliculaProvider.listaCarga)
                true
            }
            R.id.action_limpiar ->{
                adapter.limpiarLista()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    // MENÚ CONTEXTUAL AL MANTENER PULSADO (Editar y Eliminar) con cada uno sus xml
    private fun mostrarMenuContextual(vistaFila: View, posicion: Int) {
        val popup = PopupMenu(this, vistaFila)
        popup.menuInflater.inflate(R.menu.menu_contextual, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_editar -> {
                    Toast.makeText(this, "Siguiente paso: abrir EditarActivity", Toast.LENGTH_SHORT)
                        .show()
                    true
                }

                R.id.action_eliminar -> {
                    AlertDialog.Builder(this)
                        .setTitle("Eliminar película")
                        .setMessage("¿Seguro que quieres eliminar esta película?")
                        .setPositiveButton("Sí") { _, _ -> adapter.eliminarPelicula(posicion) }
                        .setNegativeButton("Cancelar", null)
                        .show()
                    true
                }

                else -> false
            }
        }
        popup.show()
    }
}