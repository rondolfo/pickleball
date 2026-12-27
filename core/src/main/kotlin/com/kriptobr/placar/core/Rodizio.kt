package com.kriptobr.placar.core

import kotlin.random.Random

/** Um jogo que de fato aconteceu hoje: quem jogou, e quem fez dupla com quem. */
data class JogoDoDia(
    val participantes: Set<String>,
    /** Pares que jogaram do mesmo lado. Com substituicao, pode haver mais de dois. */
    val duplas: List<Set<String>>,
    /** Pares que se enfrentaram. */
    val confrontos: List<Set<String>> = emptyList()
)

data class Formacao(
    val esquerda: List<String>,
    val direita: List<String>
) {
    val todos: List<String> get() = esquerda + direita
}

/**
 * Quem esta aqui hoje e desde quando.
 *
 * credito: jogos que quem chegou tarde recebe de presente ao ser marcado,
 * para entrar empatado com quem menos jogou, e nao jogar cinco seguidas ate
 * alcancar o grupo.
 * chegada: quantos jogos ja tinham acontecido quando a pessoa foi marcada,
 * para a espera dela comecar ali, e nao no primeiro jogo do dia.
 */
data class SessaoDoDia(
    val dia: String = "",
    val presentes: List<String> = emptyList(),
    val credito: Map<String, Int> = emptyMap(),
    val chegada: Map<String, Int> = emptyMap(),
    /** Quantos jogos havia quando a pessoa foi desmarcada. */
    val saida: Map<String, Int> = emptyMap(),
    val ultimaPresenca: List<String> = emptyList()
)

/**
 * Rodizio de uma quadra.
 *
 * Nao guarda memoria propria: tudo sai dos jogos salvos do dia. A versao
 * anterior mantinha uma contagem paralela que so crescia quando alguem
 * aceitava a sugestao naquela tela, entao os jogos montados a mao nao
 * contavam, e ela atravessava de um dia para o outro.
 *
 * Prioridades, nesta ordem:
 *   1. ninguem fica tres jogos seguidos de fora (com 11 ou mais, quatro)
 *   2. joga quem jogou menos hoje
 *   3. entre os empatados, a combinacao que menos repete dupla no dia
 *   4. depois, a que menos repete adversario e a que respeita a espera
 *
 * Nivel de jogo nao entra na conta. Foi uma escolha do grupo.
 */
object Rodizio {

    /**
     * Com gente demais para uma quadra, exigir espera de no maximo dois jogos
     * trava os mesmos quatro sempre juntos. A folga cresce com o grupo.
     */
    private fun esperaMaxima(pessoas: Int): Int = maxOf(2, (pessoas + 1) / 4)

    private const val MAXIMO_DE_OPCOES = 12

    /** Jogos de hoje de verdade, sem o credito de chegada. */
    fun jogosDe(id: String, jogos: List<JogoDoDia>): Int =
        jogos.count { id in it.participantes }

    /** Quantos jogos seguidos a pessoa esta de fora agora. */
    fun esperaDe(id: String, jogos: List<JogoDoDia>, sessao: SessaoDoDia): Int {
        val ultimo = jogos.indexOfLast { id in it.participantes }
        val desde = maxOf(ultimo + 1, sessao.chegada[id] ?: 0)
        return (jogos.size - desde).coerceAtLeast(0)
    }

    private fun conta(id: String, jogos: List<JogoDoDia>, sessao: SessaoDoDia): Int =
        jogosDe(id, jogos) + (sessao.credito[id] ?: 0)

    fun vezesJuntos(a: String, b: String, jogos: List<JogoDoDia>): Int {
        val par = setOf(a, b)
        return jogos.count { par in it.duplas }
    }

    /** Marca alguem como presente. Serve para chegada tardia e para quem volta. */
    fun chegou(sessao: SessaoDoDia, id: String, jogos: List<JogoDoDia>): SessaoDoDia {
        if (id in sessao.presentes) return sessao
        // Desmarcou e marcou de novo sem nenhum jogo no meio: foi toque
        // errado, e a pessoa nao pode perder a vez por isso.
        if (sessao.saida[id] == jogos.size && id in sessao.chegada) {
            return sessao.copy(presentes = sessao.presentes + id, saida = sessao.saida - id)
        }
        // Com menos de quatro marcados o grupo ainda esta se formando, e nao
        // ha com quem comparar.
        val menor = if (sessao.presentes.size < 4) 0
            else sessao.presentes.minOf { conta(it, jogos, sessao) }
        val credito = maxOf(sessao.credito[id] ?: 0, menor - jogosDe(id, jogos), 0)
        return sessao.copy(
            presentes = sessao.presentes + id,
            credito = sessao.credito + (id to credito),
            chegada = sessao.chegada + (id to jogos.size),
            saida = sessao.saida - id
        )
    }

    fun saiu(sessao: SessaoDoDia, id: String, jogos: List<JogoDoDia>): SessaoDoDia =
        sessao.copy(
            presentes = sessao.presentes - id,
            saida = sessao.saida + (id to jogos.size)
        )

    /**
     * Todas as formacoes boas para o proximo jogo, da melhor para a pior.
     *
     * Todas respeitam quem tem direito de jogar. Pedir outra sugestao anda
     * nesta lista, entao nunca tira a vez de ninguem.
     */
    fun sugestoes(sessao: SessaoDoDia, jogos: List<JogoDoDia>): List<Formacao> {
        val presentes = sessao.presentes.distinct()
        if (presentes.size < 4) return emptyList()

        // Desempate sorteado, mas fixo para o mesmo momento do dia: a tela
        // pode redesenhar quantas vezes quiser que a sugestao nao muda.
        val sorte = Random(sessao.dia.hashCode() * 31 + jogos.size)
        val ordemSorteada = presentes.sorted().shuffled(sorte)
            .withIndex().associate { (i, id) -> id to i }

        val contas = presentes.associateWith { conta(it, jogos, sessao) }
        val esperas = presentes.associateWith { esperaDe(it, jogos, sessao) }
        val ordem = presentes.sortedWith(
            compareBy<String> { contas.getValue(it) }
                .thenByDescending { esperas.getValue(it) }
                .thenBy { ordemSorteada.getValue(it) }
        )

        val urgentes = ordem.filter { esperas.getValue(it) >= esperaMaxima(presentes.size) }
        val limite = contas.getValue(ordem[3])
        val certos = (urgentes + ordem.filter { contas.getValue(it) < limite && it !in urgentes })
            .take(4)
        val empatados = ordem.filter { it !in certos && contas.getValue(it) <= limite }

        val parceria = mutableMapOf<Set<String>, Int>()
        val rivalidade = mutableMapOf<Set<String>, Int>()
        jogos.forEach { jogo ->
            jogo.duplas.forEach { parceria[it] = (parceria[it] ?: 0) + 1 }
            jogo.confrontos.forEach { rivalidade[it] = (rivalidade[it] ?: 0) + 1 }
        }

        fun custoDaDupla(dupla: List<String>): Int {
            val vezes = parceria[dupla.toSet()] ?: 0
            return 10 * vezes * vezes + 10 * vezes
        }

        val avaliadas = mutableListOf<Triple<Int, Int, Formacao>>()
        combinacoes(empatados, 4 - certos.size).forEach { escolhidos ->
            val q = certos + escolhidos
            val espera = q.sumOf { esperas.getValue(it) }
            listOf(
                listOf(q[0], q[1]) to listOf(q[2], q[3]),
                listOf(q[0], q[2]) to listOf(q[1], q[3]),
                listOf(q[0], q[3]) to listOf(q[1], q[2])
            ).forEach { (a, b) ->
                val rivais = a.sumOf { x -> b.sumOf { y -> rivalidade[setOf(x, y)] ?: 0 } }
                val custo = custoDaDupla(a) + custoDaDupla(b) + rivais - 3 * espera
                avaliadas.add(Triple(custo, sorte.nextInt(), Formacao(a, b)))
            }
        }

        return avaliadas
            .sortedWith(compareBy({ it.first }, { it.second }))
            .take(MAXIMO_DE_OPCOES)
            .map { it.third }
    }

    private fun combinacoes(itens: List<String>, tamanho: Int): List<List<String>> {
        if (tamanho == 0) return listOf(emptyList())
        if (itens.size < tamanho) return emptyList()
        val primeiro = itens.first()
        val resto = itens.drop(1)
        return combinacoes(resto, tamanho - 1).map { listOf(primeiro) + it } +
            combinacoes(resto, tamanho)
    }
}
