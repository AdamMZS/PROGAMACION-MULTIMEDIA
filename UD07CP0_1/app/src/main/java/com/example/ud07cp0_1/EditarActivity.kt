package com.example.ud07cp0_1

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar)

        title = "Editar película"

        val pelicula = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("pelicula", Pelicula::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("pelicula") as? Pelicula
        }
        val posicion = intent.getIntExtra("posicion", -1)

        val etTitulo = findViewById<EditText>(R.id.etTituloEditar)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarEditar)

        pelicula?.let {
            etTitulo.setText(it.titulo)
        }

        btnGuardar.setOnClickListener {
            val nuevoTitulo = etTitulo.text.toString().trim()
            if (nuevoTitulo.isNotEmpty()) {
                val resultIntent = Intent().apply {
                    putExtra("nuevo_titulo", nuevoTitulo)
                    putExtra("posicion", posicion)
                }
                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}
