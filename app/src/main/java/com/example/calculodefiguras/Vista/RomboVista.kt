package com.example.calculodefiguras.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculodefiguras.Contrato.RomboContrato
import com.example.calculodefiguras.MainActivity
import com.example.calculodefiguras.Presentador.RomboPresentador
import com.example.calculodefiguras.R

class RomboVista: AppCompatActivity(), RomboContrato.Vista {
    private lateinit var txtResultado: TextView
    private lateinit var presentador: RomboContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rombo_vista)

        val edtDiagonalMayor = findViewById<EditText>(R.id.txtDiagonalMayor)
        val edtDiagonalMenor = findViewById<EditText>(R.id.txtDiagonalMenor)
        val edtLado = findViewById<EditText>(R.id.txtLado)
        val btnArea = findViewById<Button>(R.id.btnShowArea)
        val btnPerimetro = findViewById<Button>(R.id.btnShowPerimetro)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        txtResultado = findViewById<Button>(R.id.txvResultado)

        presentador = RomboPresentador(this)

        btnArea.setOnClickListener {
            val dMayor = edtDiagonalMayor.text.toString().toFloatOrNull()
            val dMenor = edtDiagonalMenor.text.toString().toFloatOrNull()
            if (dMayor != null && dMenor != null) presentador.calculaArea(dMayor, dMenor)
            else mostrarError("Ingresa diagonales válidas")
        }

        btnPerimetro.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.calculaPerimetro(lado)
            else mostrarError("Ingresa un lado válido")
        }

        btnValidar.setOnClickListener {
            val dMayor = edtDiagonalMayor.text.toString().toFloatOrNull()
            val dMenor = edtDiagonalMenor.text.toString().toFloatOrNull()
            val lado = edtLado.text.toString().toFloatOrNull()
            if (dMayor != null && dMenor != null && lado != null)
                presentador.validarRombo(dMayor, dMenor, lado)
            else mostrarError("Ingresa todos los datos")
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