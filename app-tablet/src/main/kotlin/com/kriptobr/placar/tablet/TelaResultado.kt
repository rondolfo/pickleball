package com.kriptobr.placar.tablet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kriptobr.placar.core.Formacao
import com.kriptobr.placar.core.Lado
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TelaResultado(
    partida: Partida,
    jogadores: List<Jogador>,
    idiomaUi: String,
    aviso: String,
    mostrarNovoGame: Boolean,
    proximo: Formacao?,
    fora: List<String>,
    temOutraSugestao: Boolean,
    versaoFotos: Int,
    onOutraSugestao: () -> Unit,
    onPresenca: () -> Unit,
    onEmail: () -> Unit,
    onNovoGame: () -> Unit,
    onFechar: () -> Unit
) {
    val stats = partida.estatisticas()
    val esq = ResumoEmail.nomeLado(Lado.ESQUERDA, partida, jogadores, idiomaUi)
    val dir = ResumoEmail.nomeLado(Lado.DIREITA, partida, jogadores, idiomaUi)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFA000000)),
        contentAlignment = Alignment.Center
    ) {
      Row(
        modifier = Modifier
            .fillMaxWidth(if (mostrarNovoGame) 0.96f else 0.6f)
            .verticalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // O proximo jogo vem primeiro e maior: e o que o grupo quer saber
        // assim que o game acaba. As estatisticas ficam ao lado.
        if (mostrarNovoGame) {
            ProximoJogo(
                modifier = Modifier.weight(1.15f),
                proximo = proximo,
                fora = fora,
                jogadores = jogadores,
                temOutraSugestao = temOutraSugestao,
                idiomaUi = idiomaUi,
                versaoFotos = versaoFotos,
                onOutraSugestao = onOutraSugestao,
                onPresenca = onPresenca,
                onNovoGame = onNovoGame
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .background(FUNDO_MENU, RoundedCornerShape(16.dp))
                .border(2.dp, CINZA_BORDA, RoundedCornerShape(16.dp))
                .padding(26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (partida.completa) {
                    Textos.get("fim_game", idiomaUi)
                } else {
                    Textos.get("resultado", idiomaUi)
                },
                color = VERDE,
                fontSize = 17.sp,
                letterSpacing = 3.sp
            )

            Box(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LadoResultado(esq, stats.pontosEsquerda, stats.pontosEsquerda > stats.pontosDireita)
                LadoResultado(dir, stats.pontosDireita, stats.pontosDireita > stats.pontosEsquerda)
            }

            Box(modifier = Modifier.height(18.dp))

            partida.fim?.let { fim ->
                val minutos = ((fim - partida.inicio) / 60000L).coerceAtLeast(0)
                Linha(
                    Textos.get("duracao", idiomaUi),
                    "$minutos ${Textos.get("minutos", idiomaUi)}"
                )
            }
            Linha(Textos.get("rallies", idiomaUi), stats.totalRallies.toString())
            Linha(
                Textos.get("rallies_ganhos", idiomaUi),
                "${stats.ralliesEsquerda}  x  ${stats.ralliesDireita}"
            )
            Linha(
                Textos.get("rallies_recebendo", idiomaUi),
                "${stats.ralliesRecebendoEsquerda}  x  ${stats.ralliesRecebendoDireita}"
            )
            Linha(
                Textos.get("turnos_secos", idiomaUi),
                "${stats.turnosSecosEsquerda}  x  ${stats.turnosSecosDireita}"
            )
            Linha(
                Textos.get("maior_sequencia", idiomaUi),
                "${stats.maiorSequenciaEsquerda}  x  ${stats.maiorSequenciaDireita}"
            )
            Linha(Textos.get("viradas", idiomaUi), stats.viradas.toString())

            if (aviso.isNotBlank()) {
                Box(modifier = Modifier.height(12.dp))
                Text(aviso, color = AMBAR, fontSize = 14.sp)
            }

            Box(modifier = Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.Center) {
                Botao(Textos.get("fechar", idiomaUi), CINZA_TEXTO) { onFechar() }
                Botao(Textos.get("enviar_email", idiomaUi), CINZA_TEXTO) { onEmail() }
            }
        }
      }
    }
}

@Composable
private fun ProximoJogo(
    modifier: Modifier,
    proximo: Formacao?,
    fora: List<String>,
    jogadores: List<Jogador>,
    temOutraSugestao: Boolean,
    idiomaUi: String,
    versaoFotos: Int,
    onOutraSugestao: () -> Unit,
    onPresenca: () -> Unit,
    onNovoGame: () -> Unit
) {
    val porId = jogadores.associateBy { it.id }
    Column(
        modifier = modifier
            .background(VERDE.copy(alpha = 0.10f), RoundedCornerShape(16.dp))
            .border(3.dp, VERDE, RoundedCornerShape(16.dp))
            .padding(26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            Textos.get("proximo_jogo", idiomaUi).uppercase(),
            color = VERDE,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 3.sp
        )
        Box(modifier = Modifier.height(14.dp))

        if (proximo == null) {
            Text(
                Textos.get("precisa_quatro", idiomaUi),
                color = Color.White,
                fontSize = 18.sp
            )
            Box(modifier = Modifier.height(14.dp))
        } else {
            DuplaDoProximo(proximo.esquerda, porId, versaoFotos)
            Text(
                Textos.get("contra", idiomaUi),
                color = CINZA_TEXTO,
                fontSize = 17.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            DuplaDoProximo(proximo.direita, porId, versaoFotos)

            val nomesFora = fora.mapNotNull { porId[it]?.curto }
            if (nomesFora.isNotEmpty()) {
                Text(
                    Textos.get("fora", idiomaUi),
                    color = CINZA_TEXTO,
                    fontSize = 12.sp,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(
                    nomesFora.joinToString(", "),
                    color = Color.White,
                    fontSize = 19.sp,
                    textAlign = TextAlign.Center
                )
            }
            Box(modifier = Modifier.height(18.dp))
        }

        Botao(
            Textos.get(if (proximo == null) "novo_game" else "comecar", idiomaUi),
            VERDE
        ) { onNovoGame() }
        Row(horizontalArrangement = Arrangement.Center) {
            if (temOutraSugestao) {
                Botao(Textos.get("outra", idiomaUi), CINZA_TEXTO) { onOutraSugestao() }
            }
            Botao(Textos.get("quem_esta", idiomaUi), CINZA_TEXTO) { onPresenca() }
        }
    }
}

@Composable
private fun DuplaDoProximo(ids: List<String>, porId: Map<String, Jogador>, versaoFotos: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ids.mapNotNull { porId[it] }.forEach { jogador ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Avatar(jogador, 84.dp, versaoFotos)
                Text(
                    jogador.curto,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun LadoResultado(nome: String, pontos: Int, venceu: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = nome,
            color = if (venceu) VERDE else CINZA_TEXTO,
            fontSize = 17.sp
        )
        Text(
            text = pontos.toString(),
            color = if (venceu) Color.White else Color(0xFFB4B2A9),
            fontSize = 72.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
private fun Linha(rotulo: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(rotulo, color = CINZA_TEXTO, fontSize = 15.sp)
        Text(valor, color = Color.White, fontSize = 15.sp, fontFamily = FontFamily.Monospace)
    }
}

@Composable
fun TelaHistorico(
    partidas: List<Partida>,
    jogadores: List<Jogador>,
    idiomaUi: String,
    onAbrir: (Partida) -> Unit,
    onFechar: () -> Unit
) {
    val formato = if (idiomaUi == Textos.PT) {
        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))
    } else {
        SimpleDateFormat("MMM d, yyyy h:mm a", Locale.US)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF7000000))
    ) {
        Column(modifier = Modifier.padding(28.dp)) {
            Cabecalho(Textos.get("historico", idiomaUi), idiomaUi, onFechar)

            if (partidas.isEmpty()) {
                Text(
                    text = Textos.get("sem_partidas", idiomaUi),
                    color = CINZA_TEXTO,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 20.dp)
                )
            }

            LazyColumn {
                items(partidas, key = { it.id }) { partida ->
                    val stats = partida.estatisticas()
                    val esq = ResumoEmail.nomeLado(Lado.ESQUERDA, partida, jogadores, idiomaUi)
                    val dir = ResumoEmail.nomeLado(Lado.DIREITA, partida, jogadores, idiomaUi)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onAbrir(partida) }
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("$esq  x  $dir", color = Color.White, fontSize = 17.sp)
                            Text(
                                text = formato.format(Date(partida.inicio)) +
                                    if (!partida.completa) {
                                        "   .   " + Textos.get("incompleta", idiomaUi)
                                    } else "",
                                color = CINZA_TEXTO,
                                fontSize = 13.sp
                            )
                        }
                        Box(modifier = Modifier.width(20.dp))
                        Text(
                            text = "${stats.pontosEsquerda} x ${stats.pontosDireita}",
                            color = VERDE,
                            fontSize = 20.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}
