package edu.utfpr.truco.entity

data class Partida(
    val id: Int,
    val vencedor: String,
    val pontosVencedor: Int,
    val pontosPerdedor: Int
)
