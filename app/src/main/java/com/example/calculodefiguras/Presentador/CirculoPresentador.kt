package com.example.calculodefiguras.Presentador

import com.example.calculodefiguras.Contrato.CirculoContrato
import com.example.calculodefiguras.Modelo.CirculoModelo

class CirculoPresentador(private val vista: CirculoContrato.Vista): CirculoContrato.Presentador
{
    private val modelo: CirculoContrato.Modelo = CirculoModelo()

    override fun calculaArea(radio: Float)
    {
        if (modelo.verificaCirculo(radio))
        {
            val area = modelo.calculaArea(radio)
            vista.mostrarArea(area)
        }
        else vista.mostrarError("Radio inválido")
    }

    override fun calculaPerimetro(radio: Float)
    {
        if (modelo.verificaCirculo(radio))
        {
            val perimetro = modelo.calculaPerimetro(radio)
            vista.mostrarPerimetro(perimetro)
        }
        else vista.mostrarError("Radio inválido")
    }

    override fun validarCirculo(radio: Float)
    {
        val valido = modelo.verificaCirculo(radio)
        vista.mostrarValidacion(valido)
    }
}