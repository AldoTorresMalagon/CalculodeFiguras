package com.example.calculodefiguras.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculodefiguras.Contrato.CirculoContrato
import com.example.calculodefiguras.Contrato.RectanguloContrato
import com.example.calculodefiguras.MainActivity
import com.example.calculodefiguras.Presentador.CirculoPresentador
import com.example.calculodefiguras.Presentador.RectanguloPresentador
import com.example.calculodefiguras.R

class CirculoVista: AppCompatActivity(), CirculoContrato.Vista
{
    private lateinit var txtResultado: TextView
    private lateinit var presentador: CirculoContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circulo_vista)

        val edtRadio = findViewById<EditText>(R.id.txtRadio)
        val btnArea = findViewById<Button>(R.id.btnShowArea)
        val btnPerimetro = findViewById<Button>(R.id.btnShowPerimetro)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        txtResultado = findViewById(R.id.txvResultado)

        presentador = CirculoPresentador(this)

        btnArea.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.calculaArea(radio)
            else mostrarError("Ingresa un radio válido")
        }

        btnPerimetro.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.calculaPerimetro(radio)
            else mostrarError("Ingresa un radio válido")
        }

        btnValidar.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.validarCirculo(radio)
            else mostrarError("Ingresa un radio válido")
        }

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun mostrarArea(area: Float)
    {
        txtResultado.text = "Área: ${area}"
    }

    override fun mostrarPerimetro(perimetro: Float)
    {
        txtResultado.text = "Perímetro: ${perimetro}"
    }

    override fun mostrarValidacion(valido: Boolean)
    {
        txtResultado.text = if (valido) "Datos válidos" else "Datos inválidos"
    }

    override fun mostrarError(msg: String)
    {
        txtResultado.text = msg
    }
}