package com.example.calculodefiguras

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculodefiguras.Contrato.FigurasContrato
import com.example.calculodefiguras.Presentador.FigurasPresentador

class MainActivity : AppCompatActivity(), FigurasContrato.Vista {
    private lateinit var txtResultado: TextView
    private lateinit var presentador: FigurasContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializar
        val spnFigura = findViewById<Spinner>(R.id.spnFigura)
        val edtBase = findViewById<EditText>(R.id.edtBase)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)
        val edtLadoRadio = findViewById<EditText>(R.id.edtLadoRadio)
        val edtDiagonalMayor = findViewById<EditText>(R.id.edtDiagonalMayor)
        val edtDiagonalMenor = findViewById<EditText>(R.id.edtDiagonalMenor)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        txtResultado = findViewById(R.id.txvRes)

        presentador = FigurasPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        spnFigura.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                actualizarCampos(parent.getItemAtPosition(position).toString(),
                    edtBase, edtAltura, edtLadoRadio, edtDiagonalMayor, edtDiagonalMenor)
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
        // Botón Calcular
        btnCalcular.setOnClickListener {
            val figura = spnFigura.selectedItem.toString()
            when (figura) {
                "Rectángulo" -> {
                    val base = edtBase.text.toString().toFloatOrNull()
                    val altura = edtAltura.text.toString().toFloatOrNull()
                    if (base != null && altura != null) presentador.calcularRectangulo(base, altura)
                    else mostrarError("Ingresa base y altura válidas")
                }
                "Círculo" -> {
                    val radio = edtLadoRadio.text.toString().toFloatOrNull()
                    if (radio != null) presentador.calcularCirculo(radio)
                    else mostrarError("Ingresa radio válido")
                }
                "Triángulo" -> {
                    val lado = edtLadoRadio.text.toString().toFloatOrNull()
                    if (lado != null) presentador.calcularTriangulo(lado)
                    else mostrarError("Ingresa lado válido")
                }
                "Rombo" -> {
                    val diagonalMayor = edtDiagonalMayor.text.toString().toFloatOrNull()
                    val diagonalMenor = edtDiagonalMenor.text.toString().toFloatOrNull()
                    val lado = edtLadoRadio.text.toString().toFloatOrNull()
                    if (diagonalMayor != null && diagonalMenor != null && lado != null)
                        presentador.calcularRombo(diagonalMayor, diagonalMenor, lado)
                    else mostrarError("Ingresa todos los datos del rombo")
                }
            }
        }
    }

    // Función para mostrar u ocultar EditText
    private fun actualizarCampos(figura: String, edtBase: EditText, edtAltura: EditText,
                                 edtLadoRadio: EditText, edtDiagonalMayor: EditText, edtDiagonalMenor: EditText) {

        edtBase.visibility = View.GONE
        edtAltura.visibility = View.GONE
        edtLadoRadio.visibility = View.GONE
        edtDiagonalMayor.visibility = View.GONE
        edtDiagonalMenor.visibility = View.GONE

        when (figura)
        {
            "Rectángulo" -> { edtBase.visibility = View.VISIBLE; edtAltura.visibility = View.VISIBLE }
            "Círculo", "Triángulo" -> { edtLadoRadio.visibility = View.VISIBLE }
            "Rombo" -> {
                edtLadoRadio.visibility = View.VISIBLE
                edtDiagonalMayor.visibility = View.VISIBLE
                edtDiagonalMenor.visibility = View.VISIBLE
            }
        }

        txtResultado.text = "Resultado:"
    }

    // Métodos de la Vista
    override fun mostrarResultado(resultado: String)
    {
        txtResultado.text = resultado
    }
    override fun mostrarError(msg: String)
    {
        txtResultado.text = msg
    }
}