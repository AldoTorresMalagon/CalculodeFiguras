package com.example.calculodefiguras.Modelo

import com.example.calculodefiguras.Contrato.RectanguloContrato

class RectanguloModelo: RectanguloContrato.Modelo
{
    override fun calculaArea(base: Float, altura: Float): Float
    {
        return base * altura
    }

    override fun calculaPerimetro(base: Float, altura: Float): Float
    {
        return 2 * (base + altura)
    }

    override fun verificaRectangulo(base: Float, altura: Float): Boolean
    {
        return base > 0 && altura > 0
    }

}