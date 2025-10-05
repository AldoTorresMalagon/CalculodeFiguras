package com.example.calculodefiguras.Presentador

import com.example.calculodefiguras.Contrato.RomboContrato
import com.example.calculodefiguras.Modelo.RomboModelo

class RomboPresentador(private val vista: RomboContrato.Vista): RomboContrato.Presentador
{
    private val modelo: RomboContrato.Modelo = RomboModelo()

    override fun calculaArea(diagonalMayor: Float, diagonalMenor: Float)
    {
        if (modelo.verificaRombo(diagonalMayor, diagonalMenor, 1f))
        {
            val area = modelo.calculaArea(diagonalMayor, diagonalMenor)
            vista.mostrarArea(area)
        }
        else vista.mostrarError("Datos inválidos")
    }

    override fun calculaPerimetro(lado: Float) {
        if (modelo.verificaRombo(1f, 1f, lado))
        {
            val perimetro = modelo.calculaPerimetro(lado)
            vista.mostrarPerimetro(perimetro)
        }
        else vista.mostrarError("Lado inválido")
    }

    override fun validarRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float)
    {
        val valido = modelo.verificaRombo(diagonalMayor, diagonalMenor, lado)
        vista.mostrarValidacion(valido)
    }
}