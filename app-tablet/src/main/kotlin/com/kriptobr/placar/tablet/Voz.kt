package com.kriptobr.placar.tablet

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.TextToSpeech.LANG_MISSING_DATA
import android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED
import com.kriptobr.placar.core.EstadoJogo
import java.util.Locale

/**
 * Chamada falada do placar.
 *
 * Os termos ficam em ingles nos dois idiomas, porque e o vocabulario que os
 * jogadores usam. Apenas os numeros mudam de idioma. Como o motor de voz em
 * portugues pronuncia termos em ingles letra por letra, eles sao escritos
 * foneticamente aqui. Ajuste ouvindo em quadra, e so mexer nestas linhas.
 */
class Voz(private val contexto: Context) {

    companion object {
        private const val ATRASO_MS = 500L

        const val VELOCIDADE_PADRAO = 1.3f
        val VELOCIDADES = listOf(1.0f, 1.15f, 1.3f, 1.5f, 1.75f, 2.0f)
    }

    private val executor = Handler(Looper.getMainLooper())
    private var motor: TextToSpeech? = null
    private var pronto = false
    private var idioma = Textos.EN
    private var anunciarSideOut = false
    private var pendente: Runnable? = null
    private var ultimaFala: String = ""
    private var velocidade = VELOCIDADE_PADRAO

    fun iniciar(aoFicarPronto: () -> Unit = {}) {
        motor = TextToSpeech(contexto) { status ->
            pronto = status == TextToSpeech.SUCCESS
            if (pronto) {
                aplicarIdioma()
                motor?.setSpeechRate(velocidade)
                aoFicarPronto()
            }
        }
    }

    /**
     * "Side out" e o termo oficial e significa apenas que o saque mudou de
     * dupla, nao que a bola saiu. Como isso confunde quem esta jogando,
     * o padrao passou a ser anunciar quem assume o saque, que e inequivoco.
     */
    fun definirEstiloDeTroca(usarSideOut: Boolean) {
        anunciarSideOut = usarSideOut
    }

    fun definirVelocidade(nova: Float) {
        velocidade = nova
        if (pronto) motor?.setSpeechRate(nova)
    }

    /** Um placar de amostra, para ouvir a velocidade que acabou de ser escolhida. */
    fun falarAmostra() = falarAgora("7, 4, 2")

    fun definirIdioma(novo: String) {
        idioma = novo
        aplicarIdioma()
    }

    /** Retorna false quando a voz do idioma nao esta instalada no aparelho. */
    fun disponivel(alvo: String): Boolean {
        val maquina = motor ?: return false
        val resultado = maquina.isLanguageAvailable(localeDe(alvo))
        return resultado != LANG_MISSING_DATA && resultado != LANG_NOT_SUPPORTED
    }

    /**
     * A fala sai com atraso. Se o ponto for desfeito nesse intervalo,
     * o placar errado nunca chega a ser falado.
     */
    fun anunciar(
        anterior: EstadoJogo,
        novo: EstadoJogo,
        nomeSacador: String = "",
        nomesVencedores: String = "",
        proximoJogo: Pair<String, String>? = null
    ) {
        val frase = montarFrase(anterior, novo, nomeSacador, nomesVencedores)
        val texto = if (novo.encerrado && proximoJogo != null) {
            "$frase. ${fraseDoProximo(proximoJogo)}"
        } else {
            frase
        }
        ultimaFala = texto
        agendar(texto)
    }

    /**
     * Desfazer fala o placar que voltou a valer.
     *
     * Antes o desfazer era mudo, e quem estava na quadra so descobria o placar
     * certo olhando para o tablet. Se o ponto desfeito ainda nao tinha sido
     * falado, nada e dito: o placar errado nunca chegou a ninguem.
     */
    fun anunciarDesfazer(antes: EstadoJogo, depois: EstadoJogo, nomeSacador: String) {
        val aindaNaoFalou = pendente != null
        cancelarPendente()
        if (aindaNaoFalou) return
        val partes = mutableListOf(termo("correction"), chamadaFalada(depois))
        val trocouSacador = depois.sacando != antes.sacando || depois.indiceSacador != antes.indiceSacador
        if (trocouSacador && nomeSacador.isNotBlank()) partes.add(anuncioDeSacador(nomeSacador))
        val texto = partes.joinToString(", ")
        ultimaFala = texto
        agendar(texto)
    }

    /** Correcao manual: sempre fala o placar novo e quem saca, porque tudo recomeca dali. */
    fun anunciarCorrecao(estado: EstadoJogo, nomeSacador: String) {
        cancelarPendente()
        val partes = mutableListOf(termo("correction"), chamadaFalada(estado))
        if (nomeSacador.isNotBlank()) partes.add(anuncioDeSacador(nomeSacador))
        val texto = partes.joinToString(", ")
        ultimaFala = texto
        agendar(texto)
    }

    /** Fala na hora quem joga a seguir, para acabar com a duvida na quadra. */
    fun anunciarProximo(proximoJogo: Pair<String, String>) {
        cancelarPendente()
        val texto = fraseDoProximo(proximoJogo)
        ultimaFala = texto
        falarAgora(texto)
    }

    private fun fraseDoProximo(jogo: Pair<String, String>): String = when (idioma) {
        Textos.PT -> "Próximo jogo: ${jogo.first} contra ${jogo.second}"
        else -> "Next game: ${jogo.first} against ${jogo.second}"
    }

    fun repetir() {
        if (ultimaFala.isNotEmpty()) falarAgora(ultimaFala)
    }

    /**
     * Fala um placar de exemplo no idioma pedido, sem alterar o idioma
     * configurado. Usado pelo modo de teste, para ajustar volume e entonacao.
     */
    fun falarExemplo(idiomaAlvo: String) {
        if (!pronto) return
        val guardado = idioma
        idioma = idiomaAlvo
        aplicarIdioma()
        val exemplo = listOf(termo("side_out"), "4, 2, 1", termo("game_point")).joinToString(", ")
        falarAgora(exemplo)
        idioma = guardado
        executor.postDelayed({ aplicarIdioma() }, 3000L)
    }

    fun cancelarPendente() {
        pendente?.let { executor.removeCallbacks(it) }
        pendente = null
    }

    fun liberar() {
        cancelarPendente()
        motor?.stop()
        motor?.shutdown()
        motor = null
    }

    private fun agendar(texto: String) {
        cancelarPendente()
        val tarefa = Runnable {
            pendente = null
            falarAgora(texto)
        }
        pendente = tarefa
        executor.postDelayed(tarefa, ATRASO_MS)
    }

    private fun falarAgora(texto: String) {
        if (!pronto) return
        motor?.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "placar")
    }

    private fun aplicarIdioma() {
        if (!pronto) return
        motor?.language = localeDe(idioma)
    }

    private fun localeDe(alvo: String): Locale =
        if (alvo == Textos.PT) Locale("pt", "BR") else Locale.US

    /**
     * O nome do sacador so entra quando o sacador muda.
     *
     * Falar o nome em todo ponto deixa a chamada lenta e cansa. Falar na
     * troca e exatamente quando a duvida existe.
     */
    private fun montarFrase(
        anterior: EstadoJogo,
        novo: EstadoJogo,
        nomeSacador: String,
        nomesVencedores: String
    ): String {
        val partes = mutableListOf<String>()

        if (novo.encerrado) {
            return fraseDeFim(novo, nomesVencedores)
        }

        if (novo.sacando != anterior.sacando && anunciarSideOut) partes.add(termo("side_out"))

        partes.add(chamadaFalada(novo))

        val trocouSacador = novo.sacando != anterior.sacando ||
            novo.indiceSacador != anterior.indiceSacador
        if (trocouSacador && nomeSacador.isNotBlank()) {
            partes.add(anuncioDeSacador(nomeSacador))
        }

        if (novo.pontoDeJogo) partes.add(termo("game_point"))

        return partes.joinToString(", ")
    }

    /**
     * "Game. Mike and Sarah win, 11 to 7." O placar sai na ordem de quem venceu.
     * Sem nomes cadastrados, fica so o termo e o placar.
     */
    private fun fraseDeFim(estado: EstadoJogo, nomes: String): String {
        val vencedor = estado.vencedor ?: estado.sacando
        val deles = estado.pontosDe(vencedor)
        val outros = estado.pontosDe(vencedor.oposto())
        return when (idioma) {
            Textos.PT -> if (nomes.isBlank()) "${termo("game")}. $deles a $outros"
                else "${termo("game")}. Vitória de $nomes, $deles a $outros"
            else -> if (nomes.isBlank()) "${termo("game")}. $deles to $outros"
                else "${termo("game")}. $nomes win, $deles to $outros"
        }
    }

    private fun anuncioDeSacador(nome: String): String = when (idioma) {
        Textos.PT -> "saque de $nome"
        else -> "$nome to serve"
    }

    /** Numeros separados por virgula, que e o que cria a pausa entre eles. */
    private fun chamadaFalada(estado: EstadoJogo): String =
        "${estado.pontosSacador}, ${estado.pontosRecebedor}, ${estado.sacador}"

    private fun termo(chave: String): String = when (idioma) {
        Textos.PT -> when (chave) {
            "side_out" -> "sáid aut"
            "game_point" -> "guêimi point"
            "game" -> "guêimi"
            "correction" -> "correção"
            else -> chave
        }
        else -> when (chave) {
            "side_out" -> "side out"
            "game_point" -> "game point"
            "game" -> "game"
            "correction" -> "correction"
            else -> chave
        }
    }
}
