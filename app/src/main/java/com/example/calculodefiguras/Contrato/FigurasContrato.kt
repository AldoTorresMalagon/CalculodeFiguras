package com.example.calculodefiguras.Contrato

interface FigurasContrato
{
    interface Modelo
    {

        fun calcularAreaRectangulo(base: Float, altura: Float): Float
        fun calcularPerimetroRectangulo(base: Float, altura: Float): Float
        fun validarRectangulo(base: Float, altura: Float): Boolean

        fun calcularAreaCirculo(radio: Float): Float
        fun calcularPerimetroCirculo(radio: Float): Float
        fun validarCirculo(radio: Float): Boolean

        fun calcularAreaTriangulo(lado: Float): Float
        fun calcularPerimetroTriangulo(lado: Float): Float
        fun validarTriangulo(lado: Float): Boolean

        fun calcularAreaRombo(diagonalMayor: Float, diagonalMenor: Float): Float
        fun calcularPerimetroRombo(lado: Float): Float
        fun validarRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float): Boolean
    }

    interface Vista
    {
        fun mostrarResultado(resultado: String)
        fun mostrarError(msg: String)
    }

    interface Presentador
    {
        fun calcularRectangulo(base: Float, altura: Float)
        fun calcularCirculo(radio: Float)
        fun calcularTriangulo(lado: Float)
        fun calcularRombo(diagonalMayor: Float, diagonalMenor: Float, lado: Float)
    }
}