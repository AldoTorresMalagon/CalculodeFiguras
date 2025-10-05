package com.example.calculodefiguras.Modelo

import com.example.calculodefiguras.Contrato.FigurasContrato
import com.example.calculodefiguras.Contrato.FigurasContrato.*
import kotlin.math.PI
import kotlin.math.sqrt

class FigurasModelo: FigurasContrato.Modelo
{
        override fun calcularAreaRectangulo(base: Float, altura: Float): Float
        {
            return base * altura
        }
        override fun calcularPerimetroRectangulo(base: Float, altura: Float): Float
        {
            return 2 * (base + altura)
        }
        override fun validarRectangulo(base: Float, altura: Float): Boolean
        {
            return base > 0 && altura > 0
        }


        override fun calcularAreaCirculo(radio: Float): Float
        {
            return (PI * radio * radio).toFloat()
        }
        override fun calcularPerimetroCirculo(radio: Float): Float
        {
            return (2 * PI * radio).toFloat()
        }
        override fun validarCirculo(radio: Float): Boolean
        {
            return radio > 0
        }


        override fun calcularAreaTriangulo(lado: Float): Float
        {
            return ((sqrt(3.0) / 4) * lado * lado).toFloat()
        }
        override fun calcularPerimetroTriangulo(lado: Float): Float
        {
            return 3 * lado
        }
        override fun validarTriangulo(lado: Float): Boolean
        {
            return lado > 0
        }


        override fun calcularAreaRombo(diagonalMayor: Float, diagonalMenor: Float): Float
        {
            return (diagonalMayor * diagonalMenor) / 2
        }
        override fun calcularPerimetroRombo(lado: Float): Float
        {
            return 4 * lado
        }
        override fun validarRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float): Boolean
        {
            return diagonalMayor > 0 && diagonalMenor > 0 && lado > 0
        }
}
