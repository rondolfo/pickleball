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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kriptobr.placar.core.JogoDoDia
import com.kriptobr.placar.core.Lado
import com.kriptobr.placar.core.Rodizio
import com.kriptobr.placar.core.SessaoDoDia

/** "3 games", "1 game" ou "has not played". */
fun textoDeJogos(jogos: Int, idiomaUi: String): String = when (jogos) {
    0 -> Textos.get("nao_jogou", idiomaUi)
    1 -> "1 " + Textos.get("um_jogo", idiomaUi)
    else -> "$jogos " + Textos.get("jogos", idiomaUi)
}

/**
 * Quem esta aqui hoje. Abre sozinha no primeiro uso do dia.
 *
 * Um toque na foto marca ou desmarca, a qualquer hora: quem chega tarde
 * entra na fila no mesmo ponto de quem jogou menos, e quem vai embora some
 * das sugestoes.
 */
@Composable
fun TelaPresenca(
    jogadores: List<Jogador>,
    sessao: SessaoDoDia,
    jogos: List<JogoDoDia>,
    idiomaUi: String,
    versaoFotos: Int,
    onAlternar: (String) -> Unit,
    onMesmos: () -> Unit,
    onNovoJogador: () -> Unit,
    onQuadro: () -> Unit,
    onProximo: () -> Unit,
    onFechar: () -> Unit
) {
    val presentes = sessao.presentes.toSet()
    val conhecidos = jogadores.map { it.id }.toSet()
    val daUltimaVez = sessao.ultimaPresenca.filter { it in conhecidos }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFC000000))) {
        Column(modifier = Modifier.fillMaxSize().padding(28.dp)) {
            Cabecalho(Textos.get("quem_esta", idiomaUi), idiomaUi, onFechar)

            if (jogadores.isEmpty()) {
                Text(
                    Textos.get("sem_jogadores", idiomaUi),
                    color = CINZA_TEXTO,
                    fontSize = 17.sp,
                    modifier = Modifier.padding(vertical = 20.dp)
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(150.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(jogadores, key = { it.id }) { jogador ->
                    val presente = jogador.id in presentes
                    val feitos = Rodizio.jogosDe(jogador.id, jogos)
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onAlternar(jogador.id) }
                            .background(if (presente) VERDE.copy(alpha = 0.14f) else Color(0xFF151513))
                            .border(
                                if (presente) 3.dp else 1.dp,
                                if (presente) VERDE else CINZA_BORDA,
                                RoundedCornerShape(14.dp)
                            )
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(modifier = Modifier.alpha(if (presente) 1f else 0.45f)) {
                            Avatar(jogador, 78.dp, versaoFotos)
                        }
                        Box(modifier = Modifier.height(8.dp))
                        Text(
                            jogador.curto,
                            color = if (presente) Color.White else CINZA_TEXTO,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            // Enquanto ninguem jogou, a legenda so repetiria a mesma frase.
                            if ((presente || feitos > 0) && jogos.isNotEmpty()) textoDeJogos(feitos, idiomaUi) else " ",
                            color = if (presente && feitos == 0) AMBAR else CINZA_TEXTO,
                            fontSize = 13.sp,
                            maxLines = 1
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "${presentes.size} " + Textos.get("aqui_hoje", idiomaUi),
                    color = if (presentes.size >= 4) VERDE else CINZA_TEXTO,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(end = 18.dp)
                )
                if (presentes.isEmpty() && daUltimaVez.isNotEmpty()) {
                    Botao(Textos.get("mesmos", idiomaUi) + " (${daUltimaVez.size})", AMBAR) { onMesmos() }
                }
                Botao("+ " + Textos.get("novo_jogador", idiomaUi), CINZA_TEXTO) { onNovoJogador() }
                if (jogos.isNotEmpty()) {
                    Botao(Textos.get("quadro_dia", idiomaUi), CINZA_TEXTO) { onQuadro() }
                }
                if (presentes.size >= 4) {
                    Botao(Textos.get("proximo_jogo", idiomaUi), VERDE) { onProximo() }
                } else {
                    Text(
                        Textos.get("precisa_quatro", idiomaUi),
                        color = CINZA_TEXTO,
                        fontSize = 15.sp,
                        modifier = Modifier.padding(start = 10.dp)
                    )
                }
            }
        }
    }
}

/**
 * O dia inteiro numa tela: quantos jogos cada um fez, quem esta esperando e
 * quem ja fez dupla com quem. Responde a discussao da beira da quadra.
 */
@Composable
fun TelaDoDia(
    jogadores: List<Jogador>,
    sessao: SessaoDoDia,
    jogos: List<JogoDoDia>,
    partidas: List<Partida>,
    idiomaUi: String,
    versaoFotos: Int,
    onProximo: () -> Unit,
    onFechar: () -> Unit
) {
    val envolvidos = sessao.presentes.toSet() + jogos.flatMap { it.participantes }
    val lista = jogadores
        .filter { it.id in envolvidos }
        .sortedWith(
            compareBy<Jogador> { Rodizio.jogosDe(it.id, jogos) }.thenBy { it.curto.lowercase() }
        )

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFC000000))) {
        Column(modifier = Modifier.fillMaxSize().padding(28.dp)) {
            Cabecalho(Textos.get("quadro_dia", idiomaUi), idiomaUi, onFechar)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (lista.isEmpty()) {
                    Text(
                        Textos.get("sem_jogos_hoje", idiomaUi),
                        color = CINZA_TEXTO,
                        fontSize = 17.sp,
                        modifier = Modifier.padding(vertical = 20.dp)
                    )
                } else {
                    Column(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        Text(
                            Textos.get("juntos", idiomaUi),
                            color = CINZA_TEXTO,
                            fontSize = 12.sp,
                            letterSpacing = 1.5.sp,
                            modifier = Modifier.padding(start = 330.dp, bottom = 4.dp)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.width(330.dp))
                            lista.forEach { coluna ->
                                Text(
                                    coluna.curto,
                                    color = CINZA_TEXTO,
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.width(78.dp)
                                )
                            }
                        }
                        lista.forEach { pessoa ->
                            LinhaDoDia(pessoa, lista, sessao, jogos, idiomaUi, versaoFotos)
                        }
                    }

                    Box(modifier = Modifier.height(20.dp))
                    partidas.forEachIndexed { indice, partida ->
                        val stats = partida.estatisticas()
                        Text(
                            "${indice + 1}.  " +
                                ResumoEmail.nomeLado(Lado.ESQUERDA, partida, jogadores, idiomaUi) +
                                "   ${stats.pontosEsquerda} x ${stats.pontosDireita}   " +
                                ResumoEmail.nomeLado(Lado.DIREITA, partida, jogadores, idiomaUi) +
                                if (partida.completa) "" else "   .   " + Textos.get("incompleta", idiomaUi),
                            color = Color.White,
                            fontSize = 17.sp,
                            modifier = Modifier.padding(vertical = 5.dp)
                        )
                    }
                }
            }

            if (sessao.presentes.size >= 4) {
                Row(modifier = Modifier.padding(top = 10.dp)) {
                    Botao(Textos.get("proximo_jogo", idiomaUi), VERDE) { onProximo() }
                }
            }
        }
    }
}

@Composable
private fun LinhaDoDia(
    pessoa: Jogador,
    colunas: List<Jogador>,
    sessao: SessaoDoDia,
    jogos: List<JogoDoDia>,
    idiomaUi: String,
    versaoFotos: Int
) {
    val feitos = Rodizio.jogosDe(pessoa.id, jogos)
    val presente = pessoa.id in sessao.presentes
    val espera = if (presente) Rodizio.esperaDe(pessoa.id, jogos, sessao) else 0

    Row(
        modifier = Modifier.padding(vertical = 4.dp).alpha(if (presente) 1f else 0.5f),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(modifier = Modifier.width(330.dp), verticalAlignment = Alignment.CenterVertically) {
            Avatar(pessoa, 42.dp, versaoFotos)
            Box(modifier = Modifier.width(12.dp))
            Column {
                Text(pessoa.curto, color = Color.White, fontSize = 18.sp, maxLines = 1)
                Text(
                    textoDeJogos(feitos, idiomaUi) +
                        if (espera > 0) {
                            "   .   " + Textos.get("espera_curta", idiomaUi) + " $espera"
                        } else "",
                    color = if (feitos == 0 || espera > 1) AMBAR else CINZA_TEXTO,
                    fontSize = 14.sp
                )
            }
        }
        colunas.forEach { outra ->
            val vezes = if (outra.id == pessoa.id) -1 else Rodizio.vezesJuntos(pessoa.id, outra.id, jogos)
            Text(
                when (vezes) {
                    -1 -> ""
                    0 -> "-"
                    else -> vezes.toString()
                },
                color = when {
                    vezes >= 3 -> AMBAR
                    vezes > 0 -> Color.White
                    else -> CINZA_TEXTO
                },
                fontSize = 19.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(78.dp)
                    .padding(2.dp)
                    .background(
                        if (vezes < 0) Color.Transparent else Color(0xFF1A1A18),
                        RoundedCornerShape(6.dp)
                    )
                    .padding(vertical = 7.dp)
            )
        }
    }
}
