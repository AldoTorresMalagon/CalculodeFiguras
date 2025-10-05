package com.example.calculodefiguras.Presentador

import com.example.calculodefiguras.Contrato.FigurasContrato
import com.example.calculodefiguras.Modelo.FigurasModelo

class FigurasPresentador(private val vista: FigurasContrato.Vista): FigurasContrato.Presentador
{
    private val modelo: FigurasContrato.Modelo = FigurasModelo()

    override fun calcularRectangulo(base: Float, altura: Float)
    {
        if (modelo.validarRectangulo(base, altura))
        {
            val area = modelo.calcularAreaRectangulo(base, altura)
            val perimetro = modelo.calcularPerimetroRectangulo(base, altura)
            vista.mostrarResultado("Rectángulo\nÁrea: $area\nPerímetro: $perimetro")
        } else vista.mostrarError("Datos inválidos para Rectángulo")
    }

    override fun calcularCirculo(radio: Float)
    {
        if (modelo.validarCirculo(radio))
        {
            val area = modelo.calcularAreaCirculo(radio)
            val perimetro = modelo.calcularPerimetroCirculo(radio)
            vista.mostrarResultado("Círculo\nÁrea: $area\nPerímetro: $perimetro")

        }
        else vista.mostrarError("Datos inválidos para Círculo")
    }

    override fun calcularTriangulo(lado: Float)
    {
        if (modelo.validarTriangulo(lado))
        {
            val area = modelo.calcularAreaTriangulo(lado)
            val perimetro = modelo.calcularPerimetroTriangulo(lado)
            vista.mostrarResultado("Triángulo\nÁrea: $area\nPerímetro: $perimetro")

        }
        else vista.mostrarError("Datos inválidos para Triángulo")
    }

    override fun calcularRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float)
    {
        if (modelo.validarRombo(diagonalMayor, diagonalMenor, lado))
        {
            val area = modelo.calcularAreaRombo(diagonalMayor, diagonalMenor)
            val perimetro = modelo.calcularPerimetroRombo(lado)
            vista.mostrarResultado("Rombo\nÁrea: $area\nPerímetro: $perimetro")
        }
        else vista.mostrarError("Datos inválidos para Rombo")
    }
}