package com.kriptobr.placar.tablet

import com.kriptobr.placar.core.EstadoJogo
import com.kriptobr.placar.core.Evento
import com.kriptobr.placar.core.JogoDoDia
import com.kriptobr.placar.core.Lado
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Jogador(
    val id: String,
    val nome: String,
    val apelido: String,
    val email: String = "",
    val sexo: String = "",
    val temFoto: Boolean = false
) {
    val iniciais: String
        get() = nome.trim().split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
            .ifEmpty { "?" }

    val curto: String get() = apelido.ifBlank { nome.trim().split(" ").first() }
}

data class Dupla(val a: String? = null, val b: String? = null) {
    val vazia: Boolean get() = a == null && b == null
    val ids: List<String> get() = listOfNotNull(a, b)
    val completa: Boolean get() = a != null && b != null
}

/** Quem estava em quadra a partir de determinado momento. */
data class Escalacao(
    val ts: Long,
    val esquerda: Dupla,
    val direita: Dupla
)

data class Partida(
    val id: String,
    val inicio: Long,
    val fim: Long? = null,
    val primeiroSaque: Lado = Lado.ESQUERDA,
    val duplaEsquerda: Dupla = Dupla(),
    val duplaDireita: Dupla = Dupla(),
    val escalacoes: List<Escalacao> = emptyList(),
    val eventos: List<Evento> = emptyList(),
    val base: EstadoJogo? = null,
    val completa: Boolean = false
) {
    /**
     * Todo mundo que passou pela quadra nesta partida, incluindo quem
     * saiu e quem entrou no lugar. Substituicao nao apaga participacao.
     */
    fun participantes(): Set<String> {
        val doHistorico = escalacoes.flatMap { it.esquerda.ids + it.direita.ids }
        return (doHistorico + duplaEsquerda.ids + duplaDireita.ids).toSet()
    }

    fun ladoDe(idJogador: String): Lado? = when {
        escalacoes.any { it.esquerda.ids.contains(idJogador) } -> Lado.ESQUERDA
        escalacoes.any { it.direita.ids.contains(idJogador) } -> Lado.DIREITA
        duplaEsquerda.ids.contains(idJogador) -> Lado.ESQUERDA
        duplaDireita.ids.contains(idJogador) -> Lado.DIREITA
        else -> null
    }
}

/**
 * Estatisticas desta partida, respeitando o estado base quando houve
 * correcao manual do placar.
 */
fun Partida.estatisticas(): com.kriptobr.placar.core.Estatisticas =
    com.kriptobr.placar.core.Analise.calcular(
        eventos,
        base ?: com.kriptobr.placar.core.Regras.estadoInicial(primeiroSaque)
    )

/**
 * Dia de jogo. Vira as quatro da manha, e nao a meia-noite, para uma noite
 * que passa da meia-noite continuar sendo a mesma noite.
 */
fun diaDeJogo(quando: Long): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(quando - 4L * 60 * 60 * 1000))

private const val PONTOS_PARA_CONTAR = 8

/**
 * Um jogo abandonado so conta como jogado se ja tinha andado: parar em 1 a 0
 * para recomecar nao pode tirar a vez de ninguem.
 */
fun Partida.contaNoRodizio(): Boolean {
    if (participantes().isEmpty()) return false
    if (completa) return true
    val stats = estatisticas()
    return stats.pontosEsquerda + stats.pontosDireita >= PONTOS_PARA_CONTAR
}

/** A partida do ponto de vista do rodizio, contando quem entrou e quem saiu. */
fun Partida.paraRodizio(): JogoDoDia {
    val formacoes = escalacoes.map { it.esquerda to it.direita } + (duplaEsquerda to duplaDireita)
    return JogoDoDia(
        participantes = participantes(),
        duplas = formacoes
            .flatMap { (e, d) -> listOf(e.ids.toSet(), d.ids.toSet()) }
            .filter { it.size == 2 }
            .distinct(),
        confrontos = formacoes
            .flatMap { (e, d) -> e.ids.flatMap { x -> d.ids.map { y -> setOf(x, y) } } }
            .filter { it.size == 2 }
            .distinct()
    )
}
