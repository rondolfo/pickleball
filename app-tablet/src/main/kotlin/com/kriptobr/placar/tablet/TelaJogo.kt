package com.kriptobr.placar.tablet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kriptobr.placar.core.EstadoJogo
import com.kriptobr.placar.core.Lado
import com.kriptobr.placar.core.Regras

/**
 * O proximo jogo: quem joga, quem fica de fora e quem saca primeiro.
 *
 * Abre ja preenchida com a sugestao do rodizio. Trocar alguem sao dois
 * toques, um em cada pessoa, esteja ela na quadra ou no banco. Antes era
 * preciso limpar as vagas uma por uma, porque quem ja estava escalado sumia
 * da lista.
 *
 * O que muda aqui e um rascunho. O jogo em andamento so e trocado quando
 * alguem toca em quem saca.
 */
@Composable
fun TelaNovoJogo(
    jogadores: List<Jogador>,
    duplaEsquerda: Dupla,
    duplaDireita: Dupla,
    banco: List<Jogador>,
    jogosHoje: (String) -> Int,
    temOutraSugestao: Boolean,
    idiomaUi: String,
    versaoFotos: Int,
    onMudar: (Dupla, Dupla) -> Unit,
    onOutraSugestao: () -> Unit,
    onAnunciar: () -> Unit,
    onPresenca: () -> Unit,
    onComecar: (Lado) -> Unit,
    onFechar: () -> Unit
) {
    // Vaga escolhida: 0 e 1 na esquerda, 2 e 3 na direita.
    var vagaEscolhida by remember { mutableStateOf<Int?>(null) }
    var doBanco by remember { mutableStateOf<String?>(null) }

    val porId = jogadores.associateBy { it.id }
    val vagas = listOf(duplaEsquerda.a, duplaEsquerda.b, duplaDireita.a, duplaDireita.b)

    fun aplicar(novas: List<String?>) {
        vagaEscolhida = null
        doBanco = null
        onMudar(Dupla(novas[0], novas[1]), Dupla(novas[2], novas[3]))
    }

    fun tocarNaVaga(indice: Int) {
        val entra = doBanco
        val outra = vagaEscolhida
        when {
            entra != null -> aplicar(vagas.toMutableList().also { it[indice] = entra })
            outra == null -> vagaEscolhida = indice
            outra == indice -> vagaEscolhida = null
            else -> aplicar(vagas.toMutableList().also {
                it[indice] = vagas[outra]
                it[outra] = vagas[indice]
            })
        }
    }

    fun tocarNoBanco(id: String) {
        val vaga = vagaEscolhida ?: vagas.indexOf(null).takeIf { it >= 0 }
        when {
            vaga != null -> aplicar(vagas.toMutableList().also { it[vaga] = id })
            doBanco == id -> doBanco = null
            else -> doBanco = id
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFC000000))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(28.dp)
        ) {
            Cabecalho(Textos.get("proximo_jogo", idiomaUi), idiomaUi, onFechar)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                listOf(0 to "esquerda", 2 to "direita").forEach { (primeira, titulo) ->
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            Textos.get(titulo, idiomaUi),
                            color = VERDE,
                            fontSize = 17.sp,
                            letterSpacing = 2.sp
                        )
                        listOf(primeira to "comeca_direita", primeira + 1 to "comeca_esquerda")
                            .forEach { (indice, legenda) ->
                                Text(
                                    Textos.get(legenda, idiomaUi),
                                    color = CINZA_TEXTO,
                                    fontSize = 12.sp,
                                    letterSpacing = 1.5.sp,
                                    modifier = Modifier.padding(start = 4.dp, top = 8.dp, bottom = 3.dp)
                                )
                                VagaDoJogo(
                                    jogador = porId[vagas[indice]],
                                    legenda = vagas[indice]?.let { textoDeJogos(jogosHoje(it), idiomaUi) } ?: "",
                                    escolhida = vagaEscolhida == indice,
                                    idiomaUi = idiomaUi,
                                    versaoFotos = versaoFotos
                                ) { tocarNaVaga(indice) }
                            }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    Textos.get(
                        if (vagaEscolhida != null || doBanco != null) "dica_escolha" else "dica_troca",
                        idiomaUi
                    ),
                    color = if (vagaEscolhida != null || doBanco != null) AMBAR else CINZA_TEXTO,
                    fontSize = 15.sp,
                    modifier = Modifier.weight(1f)
                )
                val vaga = vagaEscolhida
                if (vaga != null && vagas[vaga] != null) {
                    Botao(Textos.get("limpar", idiomaUi), AMBAR) {
                        aplicar(vagas.toMutableList().also { it[vaga] = null })
                    }
                }
            }

            if (banco.isNotEmpty()) {
                Text(
                    Textos.get("banco", idiomaUi),
                    color = CINZA_TEXTO,
                    fontSize = 12.sp,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(start = 4.dp, bottom = 5.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    banco.forEach { jogador ->
                        Row(
                            modifier = Modifier
                                .border(
                                    if (doBanco == jogador.id) 3.dp else 1.dp,
                                    if (doBanco == jogador.id) AMBAR else CINZA_BORDA,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { tocarNoBanco(jogador.id) }
                                .padding(horizontal = 14.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Avatar(jogador, 42.dp, versaoFotos)
                            Box(modifier = Modifier.width(10.dp))
                            Column {
                                Text(jogador.curto, color = Color.White, fontSize = 17.sp, maxLines = 1)
                                Text(
                                    textoDeJogos(jogosHoje(jogador.id), idiomaUi),
                                    color = CINZA_TEXTO,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .horizontalScroll(rememberScrollState())
            ) {
                if (temOutraSugestao) {
                    Botao(Textos.get("outra", idiomaUi)) {
                        vagaEscolhida = null
                        doBanco = null
                        onOutraSugestao()
                    }
                }
                if (duplaEsquerda.completa && duplaDireita.completa) {
                    Botao(Textos.get("anunciar", idiomaUi), CINZA_TEXTO) { onAnunciar() }
                }
                Botao(Textos.get("quem_esta", idiomaUi), CINZA_TEXTO) { onPresenca() }
            }

            Text(
                text = Textos.get("quem_saca", idiomaUi),
                color = Color.White,
                fontSize = 21.sp,
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                textAlign = TextAlign.Center
            )
            Text(
                text = Textos.get("saca_quem_direita", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 8.dp),
                textAlign = TextAlign.Center
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                // O botao ja diz o nome de quem saca, para ninguem ter que
                // traduzir "esquerda" em uma pessoa.
                listOf(Lado.ESQUERDA to vagas[0], Lado.DIREITA to vagas[2]).forEach { (lado, id) ->
                    val lugar = Textos.get(if (lado == Lado.ESQUERDA) "esquerda" else "direita", idiomaUi)
                    val nome = porId[id]?.curto
                    Botao(if (nome != null) "$nome  .  $lugar" else lugar, VERDE) { onComecar(lado) }
                    Box(modifier = Modifier.width(24.dp))
                }
            }
        }
    }
}

@Composable
private fun VagaDoJogo(
    jogador: Jogador?,
    legenda: String,
    escolhida: Boolean,
    idiomaUi: String,
    versaoFotos: Int,
    onClique: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (escolhida) AMBAR.copy(alpha = 0.14f) else Color(0xFF151513),
                RoundedCornerShape(12.dp)
            )
            .border(
                if (escolhida) 3.dp else 1.dp,
                if (escolhida) AMBAR else CINZA_BORDA,
                RoundedCornerShape(12.dp)
            )
            .clickable { onClique() }
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (jogador != null) {
            Avatar(jogador, 52.dp, versaoFotos)
            Box(modifier = Modifier.width(14.dp))
            Text(
                jogador.curto,
                color = Color.White,
                fontSize = 24.sp,
                maxLines = 1,
                modifier = Modifier.weight(1f)
            )
            Text(legenda, color = CINZA_TEXTO, fontSize = 13.sp)
        } else {
            Text(
                text = "+  " + Textos.get("escolher_jogador", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 18.sp,
                modifier = Modifier.padding(vertical = 14.dp)
            )
        }
    }
}

@Composable
fun SlotDeJogador(
    jogador: Jogador?,
    idiomaUi: String,
    versaoFotos: Int,
    onClique: () -> Unit
) {
    Row(
        modifier = Modifier
            .width(320.dp)
            .border(2.dp, CINZA_BORDA, RoundedCornerShape(12.dp))
            .clickable { onClique() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (jogador != null) {
            Avatar(jogador, 44.dp, versaoFotos)
            Box(modifier = Modifier.width(14.dp))
            Text(jogador.nome, color = Color.White, fontSize = 18.sp)
        } else {
            Text(
                text = "+  " + Textos.get("escolher_jogador", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 17.sp
            )
        }
    }
}

@Composable
fun SeletorDeJogador(
    jogadores: List<Jogador>,
    titulo: String,
    idiomaUi: String,
    versaoFotos: Int,
    permitirLimpar: Boolean,
    onEscolher: (Jogador?) -> Unit,
    onFechar: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFA000000)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .background(FUNDO_MENU, RoundedCornerShape(16.dp))
                .border(2.dp, CINZA_BORDA, RoundedCornerShape(16.dp))
                .padding(22.dp)
                .width(440.dp)
        ) {
            Text(titulo, color = CINZA_TEXTO, fontSize = 15.sp, letterSpacing = 2.sp)
            Box(modifier = Modifier.height(10.dp))

            LazyColumn(modifier = Modifier.height(300.dp)) {
                items(jogadores, key = { it.id }) { jogador ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onEscolher(jogador) }
                            .padding(vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Avatar(jogador, 40.dp, versaoFotos)
                        Box(modifier = Modifier.width(14.dp))
                        Text(jogador.nome, color = Color.White, fontSize = 17.sp)
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (permitirLimpar) {
                    Botao(Textos.get("limpar", idiomaUi), AMBAR) { onEscolher(null) }
                } else {
                    Box(modifier = Modifier.width(1.dp))
                }
                Botao(Textos.get("fechar", idiomaUi), CINZA_TEXTO) { onFechar() }
            }
        }
    }
}

/**
 * Substituicao no meio do jogo. O placar nao muda: quem entra assume o
 * lado, e a troca fica registrada com horario para as estatisticas.
 */
@Composable
fun TelaSubstituicao(
    jogadores: List<Jogador>,
    duplaEsquerda: Dupla,
    duplaDireita: Dupla,
    idiomaUi: String,
    versaoFotos: Int,
    onSubstituir: (Lado, Int, Jogador) -> Unit,
    onFechar: () -> Unit
) {
    var saindo by remember { mutableStateOf<Triple<Lado, Int, Jogador>?>(null) }
    val porId = jogadores.associateBy { it.id }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF7000000))
    ) {
        Column(modifier = Modifier.padding(28.dp)) {
            Cabecalho(Textos.get("quem_sai", idiomaUi), idiomaUi, onFechar)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(Textos.get("esquerda", idiomaUi), color = VERDE, fontSize = 16.sp)
                    Box(modifier = Modifier.height(12.dp))
                    listOf(0 to duplaEsquerda.a, 1 to duplaEsquerda.b).forEach { (pos, id) ->
                        val jogador = porId[id]
                        SlotDeJogador(jogador, idiomaUi, versaoFotos) {
                            if (jogador != null) saindo = Triple(Lado.ESQUERDA, pos, jogador)
                        }
                        Box(modifier = Modifier.height(10.dp))
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(Textos.get("direita", idiomaUi), color = VERDE, fontSize = 16.sp)
                    Box(modifier = Modifier.height(12.dp))
                    listOf(0 to duplaDireita.a, 1 to duplaDireita.b).forEach { (pos, id) ->
                        val jogador = porId[id]
                        SlotDeJogador(jogador, idiomaUi, versaoFotos) {
                            if (jogador != null) saindo = Triple(Lado.DIREITA, pos, jogador)
                        }
                        Box(modifier = Modifier.height(10.dp))
                    }
                }
            }
        }
    }

    saindo?.let { (lado, posicao, quemSai) ->
        val emQuadra = duplaEsquerda.ids + duplaDireita.ids
        SeletorDeJogador(
            jogadores = jogadores.filter { !emQuadra.contains(it.id) },
            titulo = Textos.get("quem_entra", idiomaUi) + "   (" + quemSai.curto + ")",
            idiomaUi = idiomaUi,
            versaoFotos = versaoFotos,
            permitirLimpar = false,
            onEscolher = { entrando ->
                if (entrando != null) onSubstituir(lado, posicao, entrando)
                saindo = null
            },
            onFechar = { saindo = null }
        )
    }
}

/**
 * Correcao manual do placar, para quando alguem percebe o erro tarde.
 * O placar corrigido vira o novo ponto de partida do log.
 */
@Composable
fun TelaCorrecao(
    estadoAtual: EstadoJogo,
    duplaEsquerda: Dupla,
    duplaDireita: Dupla,
    jogadores: List<Jogador>,
    idiomaUi: String,
    onAplicar: (EstadoJogo) -> Unit,
    onFechar: () -> Unit
) {
    var esquerda by remember { mutableStateOf(estadoAtual.pontosEsquerda) }
    var direita by remember { mutableStateOf(estadoAtual.pontosDireita) }
    var sacando by remember { mutableStateOf(estadoAtual.sacando) }
    var sacador by remember { mutableStateOf(estadoAtual.sacador) }
    // Quem esta com a bola e a unica coisa que o placar nao diz sozinho.
    // Ao trocar a dupla que saca, o palpite inicial e quem esta na direita.
    var indice by remember { mutableStateOf(estadoAtual.indiceSacador) }
    val porId = jogadores.associateBy { it.id }
    val duplaQueSaca = if (sacando == Lado.ESQUERDA) duplaEsquerda else duplaDireita
    fun nomeDaVaga(i: Int): String {
        val id = if (i == 0) duplaQueSaca.a else duplaQueSaca.b
        return porId[id]?.curto ?: Textos.get(if (i == 0) "vaga_a" else "vaga_b", idiomaUi)
    }
    fun mudarDupla(nova: Lado) {
        if (nova == sacando) return
        sacando = nova
        indice = Regras.naDireitaPeloPlacar(if (nova == Lado.ESQUERDA) esquerda else direita)
    }

    Painel {
        Text(
            Textos.get("corrigir", idiomaUi),
            color = CINZA_TEXTO,
            fontSize = 16.sp,
            letterSpacing = 2.sp
        )
        Box(modifier = Modifier.height(16.dp))

        Contador(Textos.get("pontos_esq", idiomaUi), esquerda) { esquerda = it }
        Contador(Textos.get("pontos_dir", idiomaUi), direita) { direita = it }

        Box(modifier = Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                Textos.get("sacando_agora", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 15.sp
            )
            Botao(
                Textos.get("esquerda", idiomaUi),
                if (sacando == Lado.ESQUERDA) VERDE else CINZA_TEXTO
            ) { mudarDupla(Lado.ESQUERDA) }
            Botao(
                Textos.get("direita", idiomaUi),
                if (sacando == Lado.DIREITA) VERDE else CINZA_TEXTO
            ) { mudarDupla(Lado.DIREITA) }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                Textos.get("com_a_bola", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 15.sp
            )
            Botao(nomeDaVaga(0), if (indice == 0) VERDE else CINZA_TEXTO) { indice = 0 }
            Botao(nomeDaVaga(1), if (indice == 1) VERDE else CINZA_TEXTO) { indice = 1 }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                Textos.get("numero_sacador", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 15.sp
            )
            Botao("1", if (sacador == 1) VERDE else CINZA_TEXTO) { sacador = 1 }
            Botao("2", if (sacador == 2) VERDE else CINZA_TEXTO) { sacador = 2 }
        }

        Box(modifier = Modifier.height(12.dp))
        Text(
            Textos.get("aviso_correcao", idiomaUi),
            color = AMBAR,
            fontSize = 13.sp,
            modifier = Modifier.width(430.dp)
        )

        Box(modifier = Modifier.height(14.dp))
        Row {
            Botao(Textos.get("cancelar", idiomaUi), CINZA_TEXTO) { onFechar() }
            Botao(Textos.get("aplicar", idiomaUi), VERDE) {
                onAplicar(Regras.estadoCorrigido(esquerda, direita, sacando, sacador, indice))
            }
        }
    }
}

@Composable
private fun Contador(rotulo: String, valor: Int, onMudar: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .width(430.dp)
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(rotulo, color = CINZA_TEXTO, fontSize = 16.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Botao("-", AMBAR) { if (valor > 0) onMudar(valor - 1) }
            Text(
                valor.toString(),
                color = Color.White,
                fontSize = 26.sp,
                modifier = Modifier.width(50.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Botao("+", VERDE) { onMudar(valor + 1) }
        }
    }
}
