package com.guilhermesantos.carteirinhadigital.core.util

private val abreviacoes = mapOf(
    "SEGUNDA" to "Seg",
    "TERCA" to "Ter",
    "TERÇA" to "Ter",
    "QUARTA" to "Qua",
    "QUINTA" to "Qui",
    "SEXTA" to "Sex",
    "SABADO" to "Sáb",
    "SÁBADO" to "Sáb",
    "DOMINGO" to "Dom"
)

fun List<String>.formatarDiasSemana(): String {
    return joinToString(" • ") { dia ->
        abreviacoes[dia.uppercase()] ?: dia
    }
}