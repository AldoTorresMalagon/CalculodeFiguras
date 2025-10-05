package com.example.calculodefiguras.Contrato

interface RectanguloContrato
{
    interface Modelo
    {
        fun calculaArea(base: Float, altura: Float): Float
        fun calculaPerimetro(base: Float, altura: Float): Float
        fun verificaRectangulo(base: Float, altura: Float): Boolean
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
        fun calculaArea(base: Float, altura: Float)
        fun calculaPerimetro(base: Float, altura: Float)
        fun validarRectangulo(base: Float, altura: Float)
    }
}