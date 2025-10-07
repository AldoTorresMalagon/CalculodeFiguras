package com.example.calculodefiguras

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculodefiguras.Vista.CirculoVista
import com.example.calculodefiguras.Vista.RectanguloVista
import com.example.calculodefiguras.Vista.RomboVista
import com.example.calculodefiguras.Vista.TrianguloVista

class MainActivity : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val spnFigura = findViewById<Spinner>(R.id.spnFigura)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnEntrar.setOnClickListener {
            val opcionSeleccionada = spnFigura.selectedItem?.toString()?.trim()
            when (opcionSeleccionada) {
                "Rectángulo" -> startActivity(Intent(this, RectanguloVista::class.java))
                "Círculo" -> startActivity(Intent(this, CirculoVista::class.java))
                "Triángulo" -> startActivity(Intent(this, TrianguloVista::class.java))
                "Rombo" -> startActivity(Intent(this, RomboVista::class.java))
                else -> Toast.makeText(this, "Selecciona una figura válida", Toast.LENGTH_SHORT).show()
            }
        }
    }
}