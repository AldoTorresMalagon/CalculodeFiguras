package com.example.calculodefiguras.Modelo

import com.example.calculodefiguras.Contrato.TrianguloContrato
import kotlin.math.sqrt

class TrianguloModelo: TrianguloContrato.Modelo
{
    override fun calculaArea(lado: Float): Float
    {

        return ((sqrt(3.0) / 4) * lado * lado).toFloat()
    }

    override fun calculaPerimetro(lado: Float): Float
    {
        return 3 * lado
    }

    override fun verificaTriangulo(lado: Float): Boolean
    {
        return lado > 0
    }
}