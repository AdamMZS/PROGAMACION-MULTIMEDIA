package com.example.ud07cp0_1

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val pelicula = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("pelicula", Pelicula::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("pelicula") as? Pelicula
        }

        if (pelicula != null) {
            title = pelicula.titulo
            findViewById<ImageView>(R.id.ivPosterDetalle).setImageResource(pelicula.provider)
            findViewById<TextView>(R.id.tvTituloDetalle).text = pelicula.titulo
            findViewById<TextView>(R.id.tvPaisDetalle).text = pelicula.pais
            findViewById<TextView>(R.id.tvDuracionDetalle).text = "${pelicula.duracion} minutos"
            findViewById<TextView>(R.id.tvAnyoDetalle).text = pelicula.anyo.toString()
            findViewById<TextView>(R.id.tvDescripcionDetalle).text = pelicula.descripcion
        }
    }
}
