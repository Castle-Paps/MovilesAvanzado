package com.proyect.movilesavanzado

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvUsuario : TextView;
    private lateinit var tvContrasena : TextView;
    private lateinit var btInicio : Button;

    private lateinit var tvRegistrate : TextView;



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvUsuario = findViewById(R.id.tvUsuario)
        tvContrasena = findViewById(R.id.tvContrasena)
        btInicio = findViewById(R.id.btSesion)

        tvRegistrate = findViewById(R.id.tvRegistro)



        btInicio.setOnClickListener {
            val intent = Intent(this, Tienda::class.java)
            if (
                tvUsuario.text.toString() == "usuario" &&
                tvContrasena.text.toString() == "1234"
            ){
                startActivity(intent)
                finish()
            }else{

            }
        }

        tvRegistrate.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}