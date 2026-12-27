package com.kriptobr.placar.tablet

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.KeyEvent
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.kriptobr.placar.core.EstadoJogo
import com.kriptobr.placar.core.Evento
import com.kriptobr.placar.core.Formacao
import com.kriptobr.placar.core.JogoDoDia
import com.kriptobr.placar.core.Lado
import com.kriptobr.placar.core.Origem
import com.kriptobr.placar.core.Regras
import com.kriptobr.placar.core.Rodizio
import com.kriptobr.placar.core.SessaoDoDia
import org.json.JSONObject
import java.net.Inet4Address
import java.net.NetworkInterface
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class MainActivity : ComponentActivity() {

    companion object {
        private const val PREFS = "placar"
        private const val CHAVE_IDIOMA_UI = "idioma_ui"
        private const val CHAVE_IDIOMA_VOZ = "idioma_voz"
        private const val MS_DESTRAVADO = 8_000L
        private const val CHAVE_SIDE_OUT = "dizer_side_out"
        private const val CHAVE_VELOCIDADE = "velocidade_voz"
    }

    private val eventos: SnapshotStateList<Evento> = mutableStateListOf()
    private val jogadores: SnapshotStateList<Jogador> = mutableStateListOf()
    private val escalacoes: SnapshotStateList<Escalacao> = mutableStateListOf()
    private val idsVistos = mutableSetOf<String>()
    private val relogioDeTrava = Handler(Looper.getMainLooper())
    private var tarefaDeTrava: Runnable? = null

    private lateinit var repositorio: Repositorio
    private lateinit var voz: Voz
    private var servidor: ServidorPlacar? = null
    private var servidorBle: ServidorBle? = null
    private lateinit var seletorBackup: ActivityResultLauncher<Array<String>>
    private lateinit var pedidoBluetooth: ActivityResultLauncher<Array<String>>

    private var idPartida by mutableStateOf(UUID.randomUUID().toString())
    private var inicioPartida by mutableStateOf(System.currentTimeMillis())
    private var duplaEsquerda by mutableStateOf(Dupla())
    private var duplaDireita by mutableStateOf(Dupla())
    private var primeiroSaque by mutableStateOf(Lado.ESQUERDA)
    private var estadoBase by mutableStateOf<EstadoJogo?>(null)

    private var sessao by mutableStateOf(SessaoDoDia())
    private var partidasDoDia by mutableStateOf<List<Partida>>(emptyList())
    private var jogosDoDia by mutableStateOf<List<JogoDoDia>>(emptyList())
    private var opcoes by mutableStateOf<List<Formacao>>(emptyList())
    private var opcaoAtual by mutableStateOf(0)

    // O proximo jogo e um rascunho ate alguem escolher quem saca. Mexer nele
    // nao pode alterar o jogo que ainda esta em quadra.
    private var rascunhoEsquerda by mutableStateOf(Dupla())
    private var rascunhoDireita by mutableStateOf(Dupla())

    private var clientes by mutableStateOf(0)
    private var clientesBle by mutableStateOf(0)
    private var bleAtivo by mutableStateOf(false)
    private var ultimoContato by mutableStateOf<Long?>(null)
    private var enderecoLocal by mutableStateOf("")
    private var travado by mutableStateOf(true)
    private var idiomaUi by mutableStateOf(Textos.EN)
    private var idiomaVoz by mutableStateOf(Textos.EN)
    private var vozIndisponivel by mutableStateOf(false)
    private var dizerSideOut by mutableStateOf(false)
    private var velocidadeVoz by mutableStateOf(Voz.VELOCIDADE_PADRAO)
    private var versaoFotos by mutableStateOf(0)
    private var ultimaTecla by mutableStateOf("")
    private var codigoUltimaTecla by mutableStateOf<Int?>(null)
    private var tempoIdaEVolta by mutableStateOf<Long?>(null)

    private var menuAberto by mutableStateOf(false)
    private var telaNovoJogo by mutableStateOf(false)
    private var telaSubstituicao by mutableStateOf(false)
    private var telaJogadores by mutableStateOf(false)
    private var telaPresenca by mutableStateOf(false)
    private var telaDoDia by mutableStateOf(false)
    private var telaHistorico by mutableStateOf(false)
    private var telaEstatisticas by mutableStateOf(false)
    private var telaStatus by mutableStateOf(false)
    private var telaTeste by mutableStateOf(false)
    private var telaBackup by mutableStateOf(false)
    private var telaManual by mutableStateOf(false)
    private var telaRelatorio by mutableStateOf(false)
    private var arquivoRelatorio by mutableStateOf<java.io.File?>(null)
    private var avisoBackup by mutableStateOf("")
    private var telaCorrecao by mutableStateOf(false)
    private var confirmandoNovoGame by mutableStateOf(false)
    private var partidaExibida by mutableStateOf<Partida?>(null)
    private var partidaEncerrada by mutableStateOf<Partida?>(null)
    private var avisoResultado by mutableStateOf("")
    private var historico by mutableStateOf<List<Partida>>(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        // Brilho no maximo so enquanto o placar esta na frente. O tablet fica
        // na tomada e e lido de longe; ao sair do aplicativo, volta ao normal.
        window.attributes = window.attributes.apply {
            screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_FULL
        }
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        pedidoBluetooth = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { iniciarBluetooth() }

        seletorBackup = registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        ) { uri ->
            if (uri != null) {
                val deu = Backup.importar(this, uri)
                avisoBackup = if (deu) Textos.get("backup_ok", idiomaUi)
                else Textos.get("backup_erro", idiomaUi)
                if (deu) recarregarTudo()
            }
        }

        repositorio = Repositorio(this)
        carregarPreferencias()
        jogadores.addAll(repositorio.carregarJogadores())
        sessao = repositorio.carregarSessao()
        enderecoLocal = ipLocal()
        restaurarPartidaEmAndamento()

        voz = Voz(this).also { motor ->
            motor.definirVelocidade(velocidadeVoz)
            motor.iniciar {
                motor.definirIdioma(idiomaVoz)
                motor.definirEstiloDeTroca(dizerSideOut)
                vozIndisponivel = !motor.disponivel(idiomaVoz)
            }
        }

        servidor = ServidorPlacar(
            contexto = this,
            aoReceberRally = { id, vencedor -> registrarRally(vencedor, Origem.RELOGIO, id) },
            aoReceberDesfazer = { runOnUiThread { desfazer() } },
            aoReceberInverter = { runOnUiThread { inverterLados() } },
            estadoJson = { estadoJson() },
            aoMudarClientes = { total -> runOnUiThread { clientes = total } },
            aoReceberEco = { enviado ->
                val agora = System.currentTimeMillis()
                runOnUiThread { tempoIdaEVolta = agora - enviado }
            },
            aoTerContato = {
                val agora = System.currentTimeMillis()
                runOnUiThread { ultimoContato = agora }
            }
        ).also { it.iniciar() }

        pedirPermissoesBluetooth()
        iniciarBluetooth()

        setContent {
            val estado = estadoAtual()

            TelaPlacar(
                estado = estado,
                duplaEsquerda = duplaEsquerda,
                duplaDireita = duplaDireita,
                jogadores = jogadores.toList(),
                versaoFotos = versaoFotos,
                idiomaUi = idiomaUi,
                idiomaVoz = idiomaVoz,
                conectado = clientes + clientesBle > 0,
                endereco = enderecoLocal,
                travado = travado,
                onPonto = { lado -> registrarRally(lado, Origem.TOQUE); adiarTrava() },
                onDesfazer = { desfazer(); adiarTrava() },
                onDestravar = { destravar() },
                onAbrirMenu = { menuAberto = true },
                onTrocarIdiomaVoz = { trocarIdiomaVoz() },
                onRepetir = { voz.repetir() },
                onTrocarParceiros = { lado -> trocarParceiros(lado) }
            )

            if (menuAberto) {
                MenuAjustes(
                    idiomaUi = idiomaUi,
                    idiomaVoz = idiomaVoz,
                    vozIndisponivel = vozIndisponivel,
                    onNovoGame = {
                        menuAberto = false
                        // So pergunta quando ha mesmo um jogo no meio. Depois
                        // do fim, o resultado ja esta salvo.
                        if (emAndamento()) confirmandoNovoGame = true else abrirProximoJogo()
                    },
                    onInverter = { inverterLados(); menuAberto = false },
                    onSubstituir = { menuAberto = false; telaSubstituicao = true },
                    onPresenca = { recarregarDia(); menuAberto = false; telaPresenca = true },
                    onDia = { recarregarDia(); menuAberto = false; telaDoDia = true },
                    velocidadeVoz = velocidadeVoz,
                    onTrocarVelocidade = { trocarVelocidade() },
                    onJogadores = { menuAberto = false; telaJogadores = true },
                    onHistorico = {
                        historico = repositorio.listarPartidas()
                        menuAberto = false
                        telaHistorico = true
                    },
                    onEstatisticas = {
                        historico = repositorio.listarPartidas()
                        menuAberto = false
                        telaEstatisticas = true
                    },
                    onRelatorio = {
                        menuAberto = false
                        gerarRelatorio()
                    },
                    onCorrigir = { menuAberto = false; telaCorrecao = true },
                    onStatus = {
                        historico = repositorio.listarPartidas(1)
                        menuAberto = false
                        telaStatus = true
                    },
                    dizerSideOut = dizerSideOut,
                    onAlternarSideOut = {
                        dizerSideOut = !dizerSideOut
                        voz.definirEstiloDeTroca(dizerSideOut)
                        salvarPreferencias()
                    },
                    onTeste = { menuAberto = false; telaTeste = true },
                    onBackup = { avisoBackup = ""; menuAberto = false; telaBackup = true },
                    onManual = { menuAberto = false; telaManual = true },
                    onTrocarIdiomaVoz = { trocarIdiomaVoz() },
                    onTrocarIdiomaTela = { trocarIdiomaTela() },
                    onRepetir = { voz.repetir(); menuAberto = false },
                    onFechar = { menuAberto = false }
                )
            }

            if (confirmandoNovoGame) {
                DialogoConfirmar(
                    mensagem = Textos.get("confirmar_novo", idiomaUi),
                    textoSim = Textos.get("sim", idiomaUi),
                    textoNao = Textos.get("nao", idiomaUi),
                    onSim = { confirmandoNovoGame = false; abrirProximoJogo() },
                    onNao = { confirmandoNovoGame = false }
                )
            }

            if (telaNovoJogo) {
                TelaNovoJogo(
                    jogadores = jogadores.toList(),
                    duplaEsquerda = rascunhoEsquerda,
                    duplaDireita = rascunhoDireita,
                    banco = bancoDoRascunho(),
                    jogosHoje = { id -> Rodizio.jogosDe(id, jogosDoDia) },
                    temOutraSugestao = opcoes.size > 1,
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onMudar = { esquerda, direita ->
                        rascunhoEsquerda = esquerda
                        rascunhoDireita = direita
                    },
                    onOutraSugestao = { outraSugestao() },
                    onAnunciar = {
                        voz.anunciarProximo(
                            nomesDaDupla(rascunhoEsquerda) to nomesDaDupla(rascunhoDireita)
                        )
                    },
                    onPresenca = { telaNovoJogo = false; telaPresenca = true },
                    onComecar = { saque ->
                        novoGame(saque)
                        telaNovoJogo = false
                    },
                    onFechar = { telaNovoJogo = false }
                )
            }

            if (telaSubstituicao) {
                TelaSubstituicao(
                    // quem esta aqui hoje aparece antes de quem nao veio
                    jogadores = jogadores.sortedByDescending { it.id in sessao.presentes },
                    duplaEsquerda = duplaEsquerda,
                    duplaDireita = duplaDireita,
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onSubstituir = { lado, posicao, entrando ->
                        substituir(lado, posicao, entrando)
                        telaSubstituicao = false
                    },
                    onFechar = { telaSubstituicao = false }
                )
            }

            if (telaPresenca) {
                TelaPresenca(
                    jogadores = jogadores.toList(),
                    sessao = sessao,
                    jogos = jogosDoDia,
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onAlternar = { id -> alternarPresenca(id) },
                    onMesmos = { marcarOsMesmos() },
                    onNovoJogador = { telaJogadores = true },
                    onQuadro = { telaDoDia = true },
                    onProximo = {
                        telaPresenca = false
                        if (emAndamento()) confirmandoNovoGame = true else abrirProximoJogo()
                    },
                    onFechar = { telaPresenca = false }
                )
            }

            if (telaDoDia) {
                TelaDoDia(
                    jogadores = jogadores.toList(),
                    sessao = sessao,
                    jogos = jogosDoDia,
                    partidas = partidasDoDia,
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onProximo = {
                        telaDoDia = false
                        telaPresenca = false
                        if (emAndamento()) confirmandoNovoGame = true else abrirProximoJogo()
                    },
                    onFechar = { telaDoDia = false }
                )
            }

            if (telaJogadores) {
                TelaJogadores(
                    jogadores = jogadores.toList(),
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onSalvar = { salvarJogador(it) },
                    onExcluir = { excluirJogador(it) },
                    onFechar = { telaJogadores = false }
                )
            }

            if (telaHistorico) {
                TelaHistorico(
                    partidas = historico,
                    jogadores = jogadores.toList(),
                    idiomaUi = idiomaUi,
                    onAbrir = { partidaExibida = it },
                    onFechar = { telaHistorico = false }
                )
            }

            if (telaEstatisticas) {
                TelaEstatisticas(
                    jogadores = jogadores.toList(),
                    partidas = historico,
                    idiomaUi = idiomaUi,
                    versaoFotos = versaoFotos,
                    onExportar = { exportarCsv() },
                    onEmailSessao = { doDia -> enviarEmailSessao(doDia) },
                    onFechar = { telaEstatisticas = false }
                )
            }

            if (telaCorrecao) {
                TelaCorrecao(
                    estadoAtual = estadoAtual(),
                    duplaEsquerda = duplaEsquerda,
                    duplaDireita = duplaDireita,
                    jogadores = jogadores.toList(),
                    idiomaUi = idiomaUi,
                    onAplicar = { corrigido ->
                        aplicarCorrecao(corrigido)
                        telaCorrecao = false
                    },
                    onFechar = { telaCorrecao = false }
                )
            }

            if (telaStatus) {
                TelaStatus(
                    idiomaUi = idiomaUi,
                    relogioConectado = clientes + clientesBle > 0,
                    segundosDesdeContato = ultimoContato?.let {
                        (System.currentTimeMillis() - it) / 1000
                    },
                    ultimaTecla = ultimaTecla,
                    vozEnOk = voz.disponivel(Textos.EN),
                    vozPtOk = voz.disponivel(Textos.PT),
                    saidaAudio = saidaDeAudio(),
                    ultimaPartida = historico.firstOrNull()?.let {
                        SimpleDateFormat("dd/MM HH:mm", Locale.US).format(Date(it.inicio))
                    } ?: "",
                    endereco = enderecoLocal,
                    onFechar = { telaStatus = false }
                )
            }

            if (telaTeste) {
                TelaTeste(
                    idiomaUi = idiomaUi,
                    ultimaTecla = ultimaTecla,
                    codigoUltimaTecla = codigoUltimaTecla,
                    tempoIdaEVolta = tempoIdaEVolta,
                    onFalarEn = { voz.falarExemplo(Textos.EN) },
                    onFalarPt = { voz.falarExemplo(Textos.PT) },
                    onMapear = { acao ->
                        codigoUltimaTecla?.let { ControleBluetooth.mapear(this, it, acao) }
                    },
                    onMedir = { tempoIdaEVolta = null; servidor?.medirIdaEVolta() },
                    onDerrubar = { servidor?.derrubarSessoes() },
                    onFechar = { telaTeste = false }
                )
            }

            if (telaBackup) {
                TelaBackup(
                    idiomaUi = idiomaUi,
                    aviso = avisoBackup,
                    onExportar = { exportarBackup() },
                    onImportar = { seletorBackup.launch(arrayOf("*/*")) },
                    onFechar = { telaBackup = false; avisoBackup = "" }
                )
            }

            if (telaRelatorio) {
                TelaRelatorio(
                    arquivo = arquivoRelatorio,
                    idiomaUi = idiomaUi,
                    onCompartilhar = {
                        arquivoRelatorio?.let { RelatorioHtml.compartilhar(this, it) }
                    },
                    onFechar = { telaRelatorio = false }
                )
            }

            if (telaManual) {
                TelaManual(
                    idiomaUi = idiomaUi,
                    onTrocarIdioma = { trocarIdiomaTela() },
                    onFechar = { telaManual = false }
                )
            }

            val paraMostrar = partidaEncerrada ?: partidaExibida
            if (paraMostrar != null) {
                TelaResultado(
                    partida = paraMostrar,
                    jogadores = jogadores.toList(),
                    idiomaUi = idiomaUi,
                    aviso = avisoResultado,
                    mostrarNovoGame = partidaEncerrada != null,
                    proximo = opcoes.getOrNull(opcaoAtual),
                    fora = opcoes.getOrNull(opcaoAtual)
                        ?.let { escolhida -> sessao.presentes.filter { it !in escolhida.todos } }
                        ?: emptyList(),
                    temOutraSugestao = opcoes.size > 1,
                    versaoFotos = versaoFotos,
                    onOutraSugestao = { outraSugestao() },
                    onPresenca = {
                        partidaEncerrada = null
                        avisoResultado = ""
                        telaPresenca = true
                    },
                    onEmail = { enviarEmail(paraMostrar) },
                    onNovoGame = {
                        partidaEncerrada = null
                        avisoResultado = ""
                        // sem recalcular: comeca o jogo que acabou de ser
                        // mostrado e falado
                        usarSugestao()
                        telaNovoJogo = true
                    },
                    onFechar = {
                        partidaEncerrada = null
                        partidaExibida = null
                        avisoResultado = ""
                    }
                )
            }
        }
    }

    /**
     * Bluetooth roda ao lado do Wi-Fi, nao no lugar dele. Se o tablet nao
     * suportar modo periferico, o Wi-Fi continua atendendo normalmente.
     */
    private fun iniciarBluetooth() {
        if (!temPermissoesBluetooth()) return
        if (servidorBle != null) return

        val servico = ServidorBle(
            contexto = this,
            aoReceberRally = { id, vencedor -> registrarRally(vencedor, Origem.RELOGIO, id) },
            aoReceberDesfazer = { runOnUiThread { desfazer() } },
            aoReceberInverter = { runOnUiThread { inverterLados() } },
            estadoJson = { estadoJson() },
            aoMudarClientes = { total -> runOnUiThread { clientesBle = total } },
            aoReceberEco = { enviado ->
                val agora = System.currentTimeMillis()
                runOnUiThread { tempoIdaEVolta = agora - enviado }
            },
            aoTerContato = {
                val agora = System.currentTimeMillis()
                runOnUiThread { ultimoContato = agora }
            }
        )
        val subiu = servico.iniciar()
        servidorBle = if (subiu) servico else null
        bleAtivo = subiu
    }

    private fun temPermissoesBluetooth(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true
        return listOf(
            Manifest.permission.BLUETOOTH_ADVERTISE,
            Manifest.permission.BLUETOOTH_CONNECT
        ).all {
            checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun pedirPermissoesBluetooth() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
        if (temPermissoesBluetooth()) return
        pedidoBluetooth.launch(
            arrayOf(
                Manifest.permission.BLUETOOTH_ADVERTISE,
                Manifest.permission.BLUETOOTH_CONNECT
            )
        )
    }

    override fun onDestroy() {
        servidorBle?.parar()
        tarefaDeTrava?.let { relogioDeTrava.removeCallbacks(it) }
        voz.liberar()
        servidor?.parar()
        servidor = null
        super.onDestroy()
    }

    /**
     * Controle Bluetooth: esses aparelhos se apresentam como teclado.
     * O evento e consumido, senao o botao mexe no volume do sistema junto.
     */
    override fun onKeyDown(codigo: Int, evento: KeyEvent?): Boolean {
        ultimaTecla = ControleBluetooth.nomeDaTecla(codigo)
        codigoUltimaTecla = codigo

        if (telaTeste) return true

        return when (ControleBluetooth.acaoDe(this, codigo)) {
            ControleBluetooth.ACAO_ESQUERDA -> {
                registrarRally(Lado.ESQUERDA, Origem.CONTROLE); true
            }
            ControleBluetooth.ACAO_DIREITA -> {
                registrarRally(Lado.DIREITA, Origem.CONTROLE); true
            }
            ControleBluetooth.ACAO_DESFAZER -> {
                desfazer(); true
            }
            else -> super.onKeyDown(codigo, evento)
        }
    }

    // ---------- jogo ----------

    private fun estadoAtual(): EstadoJogo {
        val base = estadoBase
        return if (base != null) Regras.derivarDe(eventos, base)
        else Regras.derivar(eventos, primeiroSaque)
    }

    private fun registrarRally(
        vencedor: Lado,
        origem: Origem,
        id: String = UUID.randomUUID().toString()
    ) {
        runOnUiThread {
            if (!idsVistos.add(id)) return@runOnUiThread

            val agora = System.currentTimeMillis()
            val ultimo = eventos.lastOrNull()
            if (ultimo != null && agora - ultimo.ts < 1000L) return@runOnUiThread

            val anterior = estadoAtual()
            if (anterior.encerrado) return@runOnUiThread

            eventos.add(Evento(id = id, vencedor = vencedor, origem = origem, ts = agora))
            val novo = estadoAtual()

            // Encerra antes de falar, porque a fala do fim ja diz quem joga
            // a seguir.
            salvarAndamento()
            if (novo.encerrado) encerrarPartida()

            voz.anunciar(
                anterior,
                novo,
                nomeDoSacador(novo),
                novo.vencedor?.let { nomesFalados(it) } ?: "",
                opcoes.getOrNull(opcaoAtual)
                    ?.takeIf { novo.encerrado }
                    ?.let { nomesDosIds(it.esquerda) to nomesDosIds(it.direita) }
            )
            transmitirEstado()
        }
    }

    private fun desfazer() {
        if (eventos.isEmpty()) return
        val antes = estadoAtual()
        val removido = eventos.removeAt(eventos.lastIndex)
        val depois = estadoAtual()
        voz.anunciarDesfazer(antes, depois, nomeDoSacador(depois))
        idsVistos.remove(removido.id)
        partidaEncerrada = null
        transmitirEstado()
        salvarAndamento()
    }

    private fun aplicarCorrecao(corrigido: EstadoJogo) {
        estadoBase = corrigido
        eventos.clear()
        idsVistos.clear()
        voz.anunciarCorrecao(corrigido, nomeDoSacador(corrigido))
        partidaEncerrada = null
        transmitirEstado()
        salvarAndamento()
    }

    private fun encerrarPartida() {
        val partida = montarPartida(fim = System.currentTimeMillis(), completa = true)
        repositorio.salvarPartida(partida)
        repositorio.limparAtual()
        partidaEncerrada = partida
        avisoResultado = ""
        recarregarDia()
        calcularSugestoes()
    }

    private fun emAndamento(): Boolean =
        (eventos.isNotEmpty() || estadoBase != null) && !estadoAtual().encerrado

    private fun novoGame(saqueInicial: Lado) {
        // Se o game ja terminou, encerrarPartida() gravou a versao completa.
        // Regravar aqui sobrescreveria aquele arquivo com uma copia incompleta,
        // porque os dois usam o mesmo id e o mesmo nome de arquivo.
        if (emAndamento()) {
            repositorio.salvarPartida(montarPartida(fim = null, completa = false))
        }
        voz.cancelarPendente()
        eventos.clear()
        idsVistos.clear()
        escalacoes.clear()
        estadoBase = null
        partidaEncerrada = null
        avisoResultado = ""
        idPartida = UUID.randomUUID().toString()
        inicioPartida = System.currentTimeMillis()
        primeiroSaque = saqueInicial
        // So agora o rascunho vira o jogo: o anterior ja foi gravado acima com
        // quem de fato estava jogando.
        duplaEsquerda = rascunhoEsquerda
        duplaDireita = rascunhoDireita
        recarregarDia()
        // Quem entra em quadra esta presente, mesmo que ninguem tenha marcado.
        (duplaEsquerda.ids + duplaDireita.ids).forEach {
            sessao = Rodizio.chegou(sessao, it, jogosDoDia)
        }
        repositorio.salvarSessao(sessao)
        travado = true
        escalacoes.add(Escalacao(inicioPartida, duplaEsquerda, duplaDireita))
        repositorio.limparAtual()
        transmitirEstado()
        salvarAndamento()
    }

    /** Substituicao no meio do jogo. O placar nao muda. */
    private fun substituir(lado: Lado, posicao: Int, entrando: Jogador) {
        if (lado == Lado.ESQUERDA) {
            duplaEsquerda = if (posicao == 0) duplaEsquerda.copy(a = entrando.id)
            else duplaEsquerda.copy(b = entrando.id)
        } else {
            duplaDireita = if (posicao == 0) duplaDireita.copy(a = entrando.id)
            else duplaDireita.copy(b = entrando.id)
        }
        escalacoes.add(Escalacao(System.currentTimeMillis(), duplaEsquerda, duplaDireita))
        sessao = Rodizio.chegou(sessao, entrando.id, jogosDoDia)
        repositorio.salvarSessao(sessao)
        // sem isto o relogio mostrava o nome antigo ate o ponto seguinte
        transmitirEstado()
        salvarAndamento()
    }

    /**
     * Troca os dois parceiros de lugar, sem mexer no placar.
     *
     * O aplicativo sabe quem saca porque sabe quem comecou na direita. Se a
     * dupla se posicionou ao contrario do que esta no tablet, a pessoa errada
     * aparece como sacador. Trocar os dois conserta posicao e sacador juntos.
     */
    private fun trocarParceiros(lado: Lado) {
        val antes = estadoAtual()
        val nomeAntes = nomeDoSacador(antes)
        if (lado == Lado.ESQUERDA) {
            duplaEsquerda = duplaEsquerda.copy(a = duplaEsquerda.b, b = duplaEsquerda.a)
        } else {
            duplaDireita = duplaDireita.copy(a = duplaDireita.b, b = duplaDireita.a)
        }
        escalacoes.add(Escalacao(System.currentTimeMillis(), duplaEsquerda, duplaDireita))
        val nomeDepois = nomeDoSacador(antes)
        if (nomeDepois != nomeAntes) voz.anunciarCorrecao(antes, nomeDepois)
        transmitirEstado()
        salvarAndamento()
    }

    private fun inverterLados() {
        val espelhados = eventos.map { it.copy(vencedor = it.vencedor.oposto()) }
        eventos.clear()
        eventos.addAll(espelhados)
        primeiroSaque = primeiroSaque.oposto()
        // As posicoes da base trocam junto com o placar. Antes so o placar e
        // o saque trocavam, o que so dava certo enquanto as duas duplas tinham
        // a mesma posicao.
        estadoBase = estadoBase?.let { Regras.espelhar(it) }
        val guardada = duplaEsquerda
        duplaEsquerda = duplaDireita
        duplaDireita = guardada
        escalacoes.add(Escalacao(System.currentTimeMillis(), duplaEsquerda, duplaDireita))
        transmitirEstado()
        salvarAndamento()
    }

    private fun montarPartida(fim: Long?, completa: Boolean) = Partida(
        id = idPartida,
        inicio = inicioPartida,
        fim = fim,
        primeiroSaque = primeiroSaque,
        duplaEsquerda = duplaEsquerda,
        duplaDireita = duplaDireita,
        escalacoes = escalacoes.toList(),
        eventos = eventos.toList(),
        base = estadoBase,
        completa = completa
    )

    private fun salvarAndamento() {
        repositorio.salvarAtual(montarPartida(fim = null, completa = false))
    }

    private fun restaurarPartidaEmAndamento() {
        val salva = repositorio.carregarAtual() ?: return
        idPartida = salva.id
        inicioPartida = salva.inicio
        primeiroSaque = salva.primeiroSaque
        duplaEsquerda = salva.duplaEsquerda
        duplaDireita = salva.duplaDireita
        estadoBase = salva.base
        escalacoes.addAll(salva.escalacoes)
        eventos.addAll(salva.eventos)
        salva.eventos.forEach { idsVistos.add(it.id) }
    }

    // ---------- rodizio ----------

    override fun onResume() {
        super.onResume()
        abrirDia()
    }

    /**
     * No primeiro uso de cada dia, a lista de presentes comeca vazia e a tela
     * de presenca abre sozinha. Roda ao voltar para o aplicativo, porque o
     * tablet costuma ficar com ele aberto de um dia para o outro.
     */
    private fun abrirDia() {
        val hoje = diaDeJogo(System.currentTimeMillis())
        val virou = sessao.dia != hoje
        if (virou) {
            sessao = SessaoDoDia(
                dia = hoje,
                ultimaPresenca = sessao.presentes.ifEmpty { sessao.ultimaPresenca }
            )
            repositorio.salvarSessao(sessao)
        }
        recarregarDia()
        if (virou && jogadores.size >= 4 && !emAndamento()) {
            partidaEncerrada = null
            telaPresenca = true
        }
    }

    /** Os jogos de hoje vem sempre das partidas salvas, nunca de uma conta paralela. */
    private fun recarregarDia() {
        val hoje = diaDeJogo(System.currentTimeMillis())
        partidasDoDia = repositorio.listarPartidas(60)
            .filter { diaDeJogo(it.inicio) == hoje && it.contaNoRodizio() }
            .sortedBy { it.inicio }
        jogosDoDia = partidasDoDia.map { it.paraRodizio() }
    }

    private fun calcularSugestoes() {
        val conhecidos = jogadores.map { it.id }.toSet()
        val valida = sessao.copy(presentes = sessao.presentes.filter { it in conhecidos })
        // Montar o proximo com um jogo ainda em quadra: ele ja conta.
        val emQuadra = if (emAndamento()) {
            montarPartida(fim = null, completa = false)
                .takeIf { it.contaNoRodizio() }
                ?.paraRodizio()
        } else null
        // Desfazer o ponto final deixa a partida salva e em quadra ao mesmo
        // tempo. Sem este filtro ela contaria duas vezes.
        val anteriores = partidasDoDia
            .filter { emQuadra == null || it.id != idPartida }
            .map { it.paraRodizio() }
        opcoes = Rodizio.sugestoes(valida, anteriores + listOfNotNull(emQuadra))
        opcaoAtual = 0
    }

    private fun abrirProximoJogo() {
        recarregarDia()
        calcularSugestoes()
        usarSugestao()
        telaNovoJogo = true
    }

    /** Sem sugestao, parte de quem esta em quadra, que e melhor que vazio. */
    private fun usarSugestao() {
        val formacao = opcoes.getOrNull(opcaoAtual)
        rascunhoEsquerda = formacao?.let { Dupla(it.esquerda[0], it.esquerda[1]) } ?: duplaEsquerda
        rascunhoDireita = formacao?.let { Dupla(it.direita[0], it.direita[1]) } ?: duplaDireita
    }

    private fun outraSugestao() {
        if (opcoes.isEmpty()) return
        opcaoAtual = (opcaoAtual + 1) % opcoes.size
        usarSugestao()
    }

    /** Quem pode entrar: os presentes, ou todo mundo se ninguem foi marcado. */
    private fun bancoDoRascunho(): List<Jogador> {
        val escalados = rascunhoEsquerda.ids + rascunhoDireita.ids
        val presentes = sessao.presentes
        return jogadores
            .filter { it.id !in escalados && (presentes.size < 4 || it.id in presentes) }
            .sortedBy { Rodizio.jogosDe(it.id, jogosDoDia) }
    }

    private fun alternarPresenca(id: String) {
        sessao = if (id in sessao.presentes) Rodizio.saiu(sessao, id, jogosDoDia)
            else Rodizio.chegou(sessao, id, jogosDoDia)
        repositorio.salvarSessao(sessao)
    }

    private fun marcarOsMesmos() {
        val conhecidos = jogadores.map { it.id }.toSet()
        sessao.ultimaPresenca.filter { it in conhecidos }.forEach {
            sessao = Rodizio.chegou(sessao, it, jogosDoDia)
        }
        repositorio.salvarSessao(sessao)
    }

    // ---------- jogadores ----------

    private fun salvarJogador(jogador: Jogador) {
        val indice = jogadores.indexOfFirst { it.id == jogador.id }
        if (indice >= 0) jogadores[indice] = jogador else {
            jogadores.add(jogador)
            // Cadastrado a partir da lista de presenca: e porque esta aqui.
            if (telaPresenca) alternarPresenca(jogador.id)
        }
        jogadores.sortBy { it.nome.lowercase() }
        repositorio.salvarJogadores(jogadores.toList())
        versaoFotos += 1
    }

    private fun excluirJogador(jogador: Jogador) {
        jogadores.removeAll { it.id == jogador.id }
        runCatching { repositorio.arquivoFoto(jogador.id).delete() }
        repositorio.salvarJogadores(jogadores.toList())
        if (jogador.id in sessao.presentes) {
            sessao = Rodizio.saiu(sessao, jogador.id, jogosDoDia)
            repositorio.salvarSessao(sessao)
        }
        if (duplaEsquerda.a == jogador.id) duplaEsquerda = duplaEsquerda.copy(a = null)
        if (duplaEsquerda.b == jogador.id) duplaEsquerda = duplaEsquerda.copy(b = null)
        if (duplaDireita.a == jogador.id) duplaDireita = duplaDireita.copy(a = null)
        if (duplaDireita.b == jogador.id) duplaDireita = duplaDireita.copy(b = null)
        versaoFotos += 1
    }

    /**
     * Quem esta com a bola agora. Depende da posicao dos jogadores em quadra,
     * que o nucleo rastreia, e nao apenas de qual dupla saca.
     */
    private fun nomeDoSacador(estado: EstadoJogo): String {
        val dupla = if (estado.sacando == Lado.ESQUERDA) duplaEsquerda else duplaDireita
        val id = if (estado.indiceSacador == 0) dupla.a else dupla.b
        val jogador = jogadores.firstOrNull { it.id == id }
        if (jogador != null) return jogador.curto
        return Textos.get(
            if (estado.sacando == Lado.ESQUERDA) "esquerda" else "direita",
            idiomaUi
        )
    }

    /** "Mike and Sarah" para a voz. O "&" da tela vira palavra no idioma da voz. */
    private fun nomesFalados(lado: Lado): String {
        return nomesDaDupla(if (lado == Lado.ESQUERDA) duplaEsquerda else duplaDireita)
    }

    private fun nomesDaDupla(dupla: Dupla): String = nomesDosIds(dupla.ids)

    private fun nomesDosIds(ids: List<String>): String =
        ids.mapNotNull { id -> jogadores.firstOrNull { it.id == id }?.curto }
            .joinToString(if (idiomaVoz == Textos.PT) " e " else " and ")

    private fun nomeDoLado(lado: Lado): String {
        val dupla = if (lado == Lado.ESQUERDA) duplaEsquerda else duplaDireita
        if (dupla.vazia) {
            return Textos.get(if (lado == Lado.ESQUERDA) "esquerda" else "direita", idiomaUi)
        }
        return ResumoEmail.nomeDupla(dupla, jogadores.toList(), idiomaUi)
    }

    // ---------- saidas ----------

    private fun enviarEmail(partida: Partida) {
        val lista = jogadores.toList()
        if (ResumoEmail.destinatarios(partida, lista).isEmpty()) {
            avisoResultado = Textos.get("sem_email", idiomaUi)
            return
        }
        val abriu = ResumoEmail.abrir(this, partida, lista, idiomaUi)
        avisoResultado = if (abriu) "" else Textos.get("sem_app_email", idiomaUi)
    }

    private fun exportarBackup() {
        runCatching {
            val arquivo = Backup.exportar(this)
            Backup.compartilhar(this, arquivo)
            avisoBackup = ""
        }.onFailure { avisoBackup = Textos.get("backup_erro", idiomaUi) }
    }

    /** Recarrega tudo da pasta do aplicativo depois de restaurar um backup. */
    private fun recarregarTudo() {
        jogadores.clear()
        jogadores.addAll(repositorio.carregarJogadores())

        sessao = repositorio.carregarSessao()

        eventos.clear()
        escalacoes.clear()
        idsVistos.clear()
        estadoBase = null
        restaurarPartidaEmAndamento()

        historico = repositorio.listarPartidas()
        abrirDia()
        versaoFotos += 1
        transmitirEstado()
    }

    private fun enviarEmailSessao(partidasDoDia: List<Partida>) {
        if (partidasDoDia.isEmpty()) return
        ResumoEmail.abrirSessao(this, partidasDoDia, jogadores.toList(), idiomaUi)
    }

    /**
     * Monta o relatorio da temporada e abre dentro do aplicativo.
     * O arquivo fica na pasta de exportacao, pronto para compartilhar.
     */
    private fun gerarRelatorio() {
        historico = repositorio.listarPartidas()
        arquivoRelatorio = runCatching {
            RelatorioHtml.gerar(this, historico, jogadores.toList(), idiomaUi)
        }.getOrNull()
        telaRelatorio = true
    }

    private fun exportarCsv() {
        runCatching {
            val arquivo = Exportacao.gerarCsv(this, historico, jogadores.toList())
            Exportacao.compartilhar(this, arquivo)
        }
    }

    private fun saidaDeAudio(): String {
        val audio = getSystemService(Context.AUDIO_SERVICE) as? AudioManager
            ?: return Textos.get("alto_falante", idiomaUi)
        @Suppress("DEPRECATION")
        val bluetooth = audio.isBluetoothA2dpOn
        return if (bluetooth) Textos.get("caixa_bluetooth", idiomaUi)
        else Textos.get("alto_falante", idiomaUi)
    }

    // ---------- travamento ----------

    private fun destravar() {
        travado = false
        adiarTrava()
    }

    private fun adiarTrava() {
        tarefaDeTrava?.let { relogioDeTrava.removeCallbacks(it) }
        val tarefa = Runnable { travado = true }
        tarefaDeTrava = tarefa
        relogioDeTrava.postDelayed(tarefa, MS_DESTRAVADO)
    }

    // ---------- idiomas ----------

    private fun trocarIdiomaVoz() {
        idiomaVoz = if (idiomaVoz == Textos.EN) Textos.PT else Textos.EN
        voz.definirIdioma(idiomaVoz)
        vozIndisponivel = !voz.disponivel(idiomaVoz)
        salvarPreferencias()
    }

    /** Cada toque passa para a proxima velocidade e fala um placar de amostra. */
    private fun trocarVelocidade() {
        val lista = Voz.VELOCIDADES
        velocidadeVoz = lista[(lista.indexOf(velocidadeVoz) + 1) % lista.size]
        voz.definirVelocidade(velocidadeVoz)
        voz.falarAmostra()
        salvarPreferencias()
    }

    private fun trocarIdiomaTela() {
        idiomaUi = if (idiomaUi == Textos.EN) Textos.PT else Textos.EN
        salvarPreferencias()
        transmitirEstado()
    }

    private fun carregarPreferencias() {
        val prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        idiomaUi = prefs.getString(CHAVE_IDIOMA_UI, Textos.EN) ?: Textos.EN
        idiomaVoz = prefs.getString(CHAVE_IDIOMA_VOZ, Textos.EN) ?: Textos.EN
        dizerSideOut = prefs.getBoolean(CHAVE_SIDE_OUT, false)
        velocidadeVoz = prefs.getFloat(CHAVE_VELOCIDADE, Voz.VELOCIDADE_PADRAO)
    }

    private fun salvarPreferencias() {
        getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(CHAVE_IDIOMA_UI, idiomaUi)
            .putString(CHAVE_IDIOMA_VOZ, idiomaVoz)
            .putBoolean(CHAVE_SIDE_OUT, dizerSideOut)
            .putFloat(CHAVE_VELOCIDADE, velocidadeVoz)
            .apply()
    }

    // ---------- rede ----------

    /** O mesmo estado vai por Wi-Fi e por Bluetooth, para nao importar qual esta em uso. */
    private fun transmitirEstado() {
        val json = estadoJson()
        servidor?.transmitir(json)
        servidorBle?.transmitir(json)
    }

    private fun estadoJson(): String {
        val estado = estadoAtual()
        return JSONObject().apply {
            put("tipo", "ESTADO")
            put("esq", estado.pontosEsquerda)
            put("dir", estado.pontosDireita)
            put("sacando", estado.sacando.name)
            put("sacador", estado.sacador)
            put("chamada", estado.chamada)
            put("encerrado", estado.encerrado)
            put("pontoDeJogo", estado.pontoDeJogo)
            put("idioma", idiomaUi)
            put("sacadorNome", nomeDoSacador(estado))
            put("nomeEsq", nomeDoLado(Lado.ESQUERDA))
            put("nomeDir", nomeDoLado(Lado.DIREITA))
            put("ladoSaque", estado.ladoDoSaque)
        }.toString()
    }

    private fun ipLocal(): String = runCatching {
        NetworkInterface.getNetworkInterfaces()
            .toList()
            .filter { it.isUp && !it.isLoopback }
            .flatMap { it.inetAddresses.toList() }
            .firstOrNull { it is Inet4Address && !it.isLoopbackAddress }
            ?.hostAddress
            ?: "sem rede"
    }.getOrDefault("sem rede")
}
