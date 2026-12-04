package com.example.mimovida

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class detalle : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detalle) // Verifica si tu XML se llama 'detalle' o 'activity_detalle'

        val ivImagen = findViewById<ImageView>(R.id.ivDetalleImagen)
        val etTitulo = findViewById<EditText>(R.id.editarTitulo)
        val btnGuardar = findViewById<Button>(R.id.button)
        val btnCancelar = findViewById<Button>(R.id.button2)

        // 1. Recogemos los datos enviados desde MainActivity
        val tituloActual = intent.getStringExtra("TITULO")
        val imagen = intent.getIntExtra("IMAGEN", 0)

        ivImagen.setImageResource(imagen)
        etTitulo.setText(tituloActual)

        // 2. Botón Guardar: devuelve el texto editado y cierra la pantalla
        btnGuardar.setOnClickListener {
            val nuevoTitulo = etTitulo.text.toString()
            val intentResultado = Intent().apply {
                putExtra("NUEVO_TITULO", nuevoTitulo)
            }
            setResult(Activity.RESULT_OK, intentResultado)
            finish()
        }

        // 3. Botón Cancelar: cierra sin aplicar cambios
        btnCancelar.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }
}