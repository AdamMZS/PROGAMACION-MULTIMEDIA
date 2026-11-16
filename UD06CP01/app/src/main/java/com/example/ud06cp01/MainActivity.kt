package com.example.ud06cp01

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var personas: MutableList<Persona>
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        personas = PersonaProvider.cargarPersonas()

        recyclerView = findViewById(R.id.rvPersonas)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = PersonaAdapter(personas)
    }
}