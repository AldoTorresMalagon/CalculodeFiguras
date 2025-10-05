package com.example.calculodefiguras.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculodefiguras.Contrato.TrianguloContrato
import com.example.calculodefiguras.MainActivity
import com.example.calculodefiguras.Presentador.TrianguloPresentador
import com.example.calculodefiguras.R

class TrianguloVista: AppCompatActivity(), TrianguloContrato.Vista
{
    private lateinit var txtResultado: TextView
    private lateinit var presentador: TrianguloContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_triangulo_vista)

        val edtLado = findViewById<EditText>(R.id.txtLado)
        val btnArea = findViewById<Button>(R.id.btnShowArea)
        val btnPerimetro = findViewById<Button>(R.id.btnShowPerimetro)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        txtResultado = findViewById(R.id.txvResultado)

        presentador = TrianguloPresentador(this)

        btnArea.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.calculaArea(lado)
            else mostrarError("Ingresa un lado válido")
        }

        btnPerimetro.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.calculaPerimetro(lado)
            else mostrarError("Ingresa un lado válido")
        }

        btnValidar.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.validarTriangulo(lado)
            else mostrarError("Ingresa un lado")
        }

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun mostrarArea(area: Float)
    {
        txtResultado.text = "Área: $area"
    }

    override fun mostrarPerimetro(perimetro: Float)
    {
        txtResultado.text = "Perímetro: $perimetro"
    }

    override fun mostrarValidacion(valido: Boolean)
    {
        txtResultado.text = if (valido) "Lado válido" else "Lado inválido"
    }

    override fun mostrarError(msg: String)
    {
        txtResultado.text = msg
    }
}