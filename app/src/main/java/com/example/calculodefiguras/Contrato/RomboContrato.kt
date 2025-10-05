package com.example.calculodefiguras.Contrato

interface RomboContrato
{
    interface Modelo
    {
        fun calculaArea(diagonalMayor: Float, diagonalMenor: Float): Float
        fun calculaPerimetro(lado: Float): Float
        fun verificaRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float): Boolean
    }

    interface Vista
    {
        fun mostrarArea(area: Float)
        fun mostrarPerimetro(perimetro: Float)
        fun mostrarValidacion(valido: Boolean)
        fun mostrarError(msg: String)
    }

    interface Presentador
    {
        fun calculaArea(diagonalMayor: Float, diagonalMenor: Float)
        fun calculaPerimetro(lado: Float)
        fun validarRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float)
    }
}