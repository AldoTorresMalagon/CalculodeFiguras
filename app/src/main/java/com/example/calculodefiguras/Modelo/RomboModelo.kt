package com.example.calculodefiguras.Modelo

import com.example.calculodefiguras.Contrato.RomboContrato

class RomboModelo: RomboContrato.Modelo
{
    override fun calculaArea(diagonalMayor: Float, diagonalMenor: Float): Float
    {
        return (diagonalMayor * diagonalMenor) / 2
    }

    override fun calculaPerimetro(lado: Float): Float
    {
        return 4 * lado
    }

    override fun verificaRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float): Boolean
    {
        return diagonalMayor > 0 && diagonalMenor > 0 && lado > 0
    }
}