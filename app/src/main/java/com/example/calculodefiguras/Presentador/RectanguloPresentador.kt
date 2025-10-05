package com.example.calculodefiguras.Presentador

import com.example.calculodefiguras.Contrato.RectanguloContrato
import com.example.calculodefiguras.Modelo.RectanguloModelo

class RectanguloPresentador(private val vista: RectanguloContrato.Vista): RectanguloContrato.Presentador
{
    private val modelo: RectanguloContrato.Modelo = RectanguloModelo()

    override fun calculaArea(base: Float, altura: Float)
    {
        if (modelo.verificaRectangulo(base, altura))
        {
            val area = modelo.calculaArea(base, altura)
            vista.mostrarArea(area)
        }
        else vista.mostrarError("Datos inválidos para el rectángulo")
    }

    override fun calculaPerimetro(base: Float, altura: Float)
    {
        if (modelo.verificaRectangulo(base, altura))
        {
            val perimetro = modelo.calculaPerimetro(base, altura)
            vista.mostrarPerimetro(perimetro)
        }
        else vista.mostrarError("Datos inválidos para el rectángulo")
    }

    override fun validarRectangulo(base: Float, altura: Float)
    {
        val valido = modelo.verificaRectangulo(base, altura)
        vista.mostrarValidacion(valido)
    }
}