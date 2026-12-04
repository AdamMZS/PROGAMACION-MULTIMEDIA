package com.example.ud07cp0_1

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var listaPeliculas: MutableList<Pelicula>
    private lateinit var adapter: PeliculaAdapter
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var recyclerView: RecyclerView

    private val editarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val nuevoNombre = result.data?.getStringExtra("nuevo_titulo")
            val posicion = result.data?.getIntExtra("posicion", -1) ?: -1
            if (posicion != -1 && !nuevoNombre.isNullOrEmpty()) {
                listaPeliculas[posicion].titulo = nuevoNombre
                adapter.notifyItemChanged(posicion)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "UD07CP01"

        swipeRefreshLayout = this.findViewById(R.id.swipeRefreshLayout)
        recyclerView = this.findViewById(R.id.recyclerViewPeliculas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        listaPeliculas = PeliculaProvider.cargarPeliculas()
        adapter = PeliculaAdapter(listaPeliculas) { pelicula ->
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("pelicula", pelicula)
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        swipeRefreshLayout.setOnRefreshListener {
            recargarLista()
            swipeRefreshLayout.isRefreshing = false
        }
    }

    private fun recargarLista() {
        listaPeliculas.clear()
        listaPeliculas.addAll(PeliculaProvider.cargarPeliculas())
        adapter.notifyDataSetChanged()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_limpiar -> {
                AlertDialog.Builder(this)
                    .setTitle("Eliminar todas las películas")
                    .setMessage("¿Estás seguro de que quieres eliminar la lista completa?")
                    .setPositiveButton("ACEPTAR") { _, _ ->
                        listaPeliculas.clear()
                        adapter.notifyDataSetChanged()
                        Snackbar.make(recyclerView, "Se ha eliminado la lista completa", Snackbar.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("CERRAR", null)
                    .show()
                true
            }
            R.id.action_recargar -> {
                recargarLista()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val pos = adapter.posicionSeleccionada
        if (pos == -1) return super.onContextItemSelected(item)

        val seleccionada = listaPeliculas[pos]

        return when (item.itemId) {
            101 -> { // Eliminar
                AlertDialog.Builder(this)
                    .setTitle("Eliminar ${seleccionada.titulo}")
                    .setMessage("¿Estás seguro de que quieres eliminar ${seleccionada.titulo}?")
                    .setPositiveButton("ACEPTAR") { _, _ ->
                        listaPeliculas.removeAt(pos)
                        adapter.notifyItemRemoved(pos)
                    }
                    .setNegativeButton("CERRAR", null)
                    .show()
                true
            }
            102 -> { // Editar
                val intent = Intent(this, EditarActivity::class.java).apply {
                    putExtra("pelicula", seleccionada)
                    putExtra("posicion", pos)
                }
                editarLauncher.launch(intent)
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}