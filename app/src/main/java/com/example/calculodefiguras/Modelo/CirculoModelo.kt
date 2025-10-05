package com.example.calculodefiguras.Modelo

import com.example.calculodefiguras.Contrato.CirculoContrato
import kotlin.math.PI

class CirculoModelo: CirculoContrato.Modelo
{
    override fun calculaArea(radio: Float): Float
    {
        return (PI * radio * radio).toFloat()
    }

    override fun calculaPerimetro(radio: Float): Float
    {
        return (2 * PI * radio).toFloat()
    }

    override fun verificaCirculo(radio: Float): Boolean
    {
        return radio > 0
    }
}