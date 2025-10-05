package com.example.calculodefiguras.Contrato

interface TrianguloContrato
{
    interface Modelo
    {
        fun calculaArea(lado: Float): Float
        fun calculaPerimetro(lado: Float): Float
        fun verificaTriangulo(lado: Float): Boolean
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
        fun calculaArea(lado: Float)
        fun calculaPerimetro(lado: Float)
        fun validarTriangulo(lado: Float)
    }
}