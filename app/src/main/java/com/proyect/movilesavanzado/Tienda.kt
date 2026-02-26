package com.proyect.movilesavanzado

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText
import com.proyect.movilesavanzado.adapter.JuegoAdapter
import com.proyect.movilesavanzado.entity.Juegos

class Tienda : AppCompatActivity() {

    private var listaCompras = mutableListOf<String>()

    private lateinit var listAdapter : ArrayAdapter<String>

    private lateinit var TipRoducto : TextInputEditText

    private lateinit var Bbuscar : Button

    private lateinit var LVlistado : ListView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tienda)


        val rvJuegos = findViewById<RecyclerView>(R.id.rvJuegos)

        val lista = listOf(
            Juegos("GTA V", 80.0),
            Juegos("Minecraft", 50.0),
            Juegos("FIFA 24", 120.0),
            Juegos("Cyberpunk", 200.0),
            Juegos("The Binding of Isaac", 120.0),
            Juegos("Wonderlands", 90.0),
            Juegos("Batman : Arkham", 60.0),
            Juegos("Constantinopla", 50.0)
        )

        rvJuegos.layoutManager = LinearLayoutManager(this)

        val adapter = JuegoAdapter(lista)

        rvJuegos.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}