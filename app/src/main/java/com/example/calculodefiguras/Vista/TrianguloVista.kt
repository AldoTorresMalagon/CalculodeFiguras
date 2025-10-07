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
    //declaramos a txtResultado poder usarlo
    private lateinit var txtResultado: TextView
    //declaramos el presentador que vamos a ocupar en la vista
    private lateinit var presentador: TrianguloContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_triangulo_vista)

        //inicializamos los componentes que vamos a utilizar
        val txtl1=findViewById<EditText>(R.id.edtl1)
        val txtl2=findViewById<EditText>(R.id.edtl2)
        val txtl3=findViewById<EditText>(R.id.edtl3)
        val btnArea=findViewById<Button>(R.id.btnArea)
        val btnPerimetro=findViewById<Button>(R.id.btnPerimetro)
        val btnTipo=findViewById<Button>(R.id.btnTipo)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        txtResultado = findViewById(R.id.txvResultado)

        presentador = TrianguloPresentador(this)

        btnPerimetro.setOnClickListener {
            val l1= txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            val l3=txtl3.text.toString().toFloat()
            presentador.perimetro(l1,l2,l3)
        }

        btnArea.setOnClickListener {
            val l1= txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            val l3=txtl3.text.toString().toFloat()
            presentador.area(l1,l2,l3)
        }

        btnTipo.setOnClickListener {
            val l1= txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            val l3=txtl3.text.toString().toFloat()
            presentador.tipo(l1,l2,l3)
        }

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

    }

    override fun showArea(area: Float)
    {
        txtResultado.text="El area es : ${area}"
    }

    override fun showPerimetro(perimetro: Float)
    {
        txtResultado.text="El perimetro es : ${perimetro}"
    }

    override fun showTipo(tipo: String)
    {
        txtResultado.text="El triangulo es ${tipo}"
    }

    override fun showError(msg: String)
    {
        txtResultado.text=msg
    }
}