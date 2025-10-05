package com.example.calculodefiguras.Presentador

import com.example.calculodefiguras.Contrato.RomboContrato
import com.example.calculodefiguras.Contrato.TrianguloContrato
import com.example.calculodefiguras.Modelo.TrianguloModelo

class TrianguloPresentador(private val vista: TrianguloContrato.Vista): TrianguloContrato.Presentador
{
    private val modelo: TrianguloContrato.Modelo = TrianguloModelo()

    override fun calculaArea(lado: Float)
    {
        if (modelo.verificaTriangulo(lado))
        {
            val area = modelo.calculaArea(lado)
            vista.mostrarArea(area)
        }
        else vista.mostrarError("Lado inválido")
    }

    override fun calculaPerimetro(lado: Float)
    {
        if (modelo.verificaTriangulo(lado))
        {
            val perimetro = modelo.calculaPerimetro(lado)
            vista.mostrarPerimetro(perimetro)
        }
        else vista.mostrarError("Lado inválido")
    }

    override fun validarTriangulo(lado: Float)
    {
        val valido = modelo.verificaTriangulo(lado)
        vista.mostrarValidacion(valido)
    }
}