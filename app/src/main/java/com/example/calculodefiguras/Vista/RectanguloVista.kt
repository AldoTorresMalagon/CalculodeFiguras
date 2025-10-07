package com.example.calculodefiguras.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculodefiguras.Contrato.RectanguloContrato
import com.example.calculodefiguras.MainActivity
import com.example.calculodefiguras.Presentador.RectanguloPresentador
import com.example.calculodefiguras.R

class RectanguloVista: AppCompatActivity(), RectanguloContrato.Vista {
    private lateinit var txtResultado: TextView
    private lateinit var presentador: RectanguloContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangulo_vista)

        // Inicializar
        val edtBase = findViewById<EditText>(R.id.txtBase)
        val edtAltura = findViewById<EditText>(R.id.txtAltura)
        val btnArea = findViewById<Button>(R.id.btnShowArea)
        val btnPerimetro = findViewById<Button>(R.id.btnShowPerimetro)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        txtResultado = findViewById(R.id.txvResultado)

        presentador = RectanguloPresentador(this)

        // Botón Área
        btnArea.setOnClickListener{
            val base = edtBase.text.toString().toFloatOrNull()
            val altura = edtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null)
                presentador.calculaArea(base, altura)
            else mostrarError("Ingresa valores válidos")
        }

        // Botón Perímetro
        btnPerimetro.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull()
            val altura = edtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null)
                presentador.calculaPerimetro(base, altura)
            else mostrarError("Ingresa valores válidos")
        }

        // Botón Validar
        btnValidar.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull()
            val altura = edtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null)
                presentador.validarRectangulo(base, altura)
            else mostrarError("Ingresa valores válidos")
        }

        // Botón Regresar al menú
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
