package com.example.calculodefiguras.Contrato

interface CirculoContrato
{
    interface Modelo
    {
        fun calculaArea(radio: Float): Float
        fun calculaPerimetro(radio: Float): Float
        fun verificaCirculo(radio: Float): Boolean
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
        fun calculaArea(radio: Float)
        fun calculaPerimetro(radio: Float)
        fun validarCirculo(radio: Float)
    }
}