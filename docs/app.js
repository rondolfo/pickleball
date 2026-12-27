// Placar Pickleball, versao web. Independente do aplicativo Android:
// mesmas regras, dados proprios, tudo guardado no proprio navegador.

// ---------- textos ----------
const T = {
  en: {
    esquerda:"LEFT", direita:"RIGHT", sacador:"SERVER",
    saque_direita:"SERVE RIGHT", saque_esquerda:"SERVE LEFT",
    fim_game:"GAME OVER", ponto_de_jogo:"GAME POINT", venceu:"WINNER",
    desfazer:"undo", travado:"locked, tap to unlock", destravado:"unlocked, tap to lock",
    menu:"Settings", novo_game:"New game", inverter:"Swap sides",
    substituir:"Substitute a player", corrigir:"Fix the score", quem_esta:"Who is here today?",
    aqui_hoje:"here today", mesmos:"Same as last time", proximo_jogo:"Next game",
    fora:"SITTING OUT", banco:"NOT PLAYING THIS ONE", outra:"Another suggestion",
    anunciar:"Say it out loud", dica_troca:"Tap two people to swap them.",
    dica_escolha:"Now tap who takes this place.", quadro_dia:"Today's games",
    juntos:"TIMES AS PARTNERS TODAY", nao_jogou:"has not played", um_jogo:"game",
    espera_curta:"out for", contra:"against", comecar:"Start",
    jogadores:"Players", historico:"Match history", ranking:"Leaderboard",
    idioma_tela:"Screen language", side_out:'Say "side out"', backup:"Backup",
    manual:"How to use", fechar:"Close", salvar:"Save", excluir:"Delete",
    limpar:"Clear", cancelar:"Cancel", voltar:"Back",
    iniciar_jogo:"Start a game", quem_saca:"Who serves first?",
    escolher_jogador:"Choose a player", novo_jogador:"Add player",
    nome:"Full name", apelido:"Short name", email:"Email",
    tirar_foto:"Take a photo", escolher_foto:"Choose from gallery",
    quem_sai:"Who is leaving?", quem_entra:"Who is coming in?",
    sem_jogadores:"No players yet. Add the people you play with.",
    sem_partidas:"No matches saved yet.", sem_jogos_hoje:"No games played today.",
    sem_dados:"No finished matches yet.", incompleta:"unfinished",
    resultado:"Result", enviar_email:"Email the summary",
    email_sessao:"Email today's summary", exportar:"Export to CSV",
    sem_email:"No player has an email saved.",
    hoje:"Today", sempre:"All time", jogos:"games", vitorias:"W", derrotas:"L",
    saldo:"diff", duracao:"Duration", minutos:"min", rallies:"Total rallies",
    rallies_ganhos:"Rallies won", rallies_recebendo:"Rallies won while receiving",
    turnos_secos:"Service turns without scoring", maior_sequencia:"Longest point streak",
    viradas:"Lead changes",
    precisa_quatro:"Mark at least four people as here today.",
    confirmar_novo:"Start a new game? The one in progress will be kept as unfinished.",
    aviso_correcao:"Fixing the score restarts the log from here, so undo will not go back past this point.",
    aviso_backup:"The backup holds players, matches and rotation. Save it somewhere safe after you enter everyone. Restoring replaces what is on this device.",
    backup_ok:"Done.", backup_erro:"That file could not be read.",
    pontos_esq:"Left points", pontos_dir:"Right points",
    sacando_agora:"Serving", numero_sacador:"Server number", aplicar:"Apply",
    voz:"Voice", velocidade:"Speed", testar:"Test", voz_padrao:"System default",
    sugerida:"suggested", sem_vozes:"No voice installed for this language on this device.",
    com_a_bola:"Has the ball", vaga_a:"Started right", vaga_b:"Started left",
    comeca_direita:"STARTS ON THE RIGHT", comeca_esquerda:"STARTS ON THE LEFT",
    saca_quem_direita:"Whoever starts on the right serves first"
  },
  pt: {
    esquerda:"ESQUERDA", direita:"DIREITA", sacador:"SACADOR",
    saque_direita:"SAQUE PELA DIREITA", saque_esquerda:"SAQUE PELA ESQUERDA",
    fim_game:"FIM DE GAME", ponto_de_jogo:"PONTO DE JOGO", venceu:"VENCEU",
    desfazer:"desfazer", travado:"travado, toque para destravar",
    destravado:"destravado, toque para travar",
    menu:"Ajustes", novo_game:"Novo game", inverter:"Inverter lados",
    substituir:"Substituir jogador", corrigir:"Corrigir o placar", quem_esta:"Quem esta aqui hoje?",
    aqui_hoje:"aqui hoje", mesmos:"Os mesmos da ultima vez", proximo_jogo:"Proximo jogo",
    fora:"FICA DE FORA", banco:"NAO JOGA ESTE", outra:"Outra sugestao",
    anunciar:"Falar em voz alta", dica_troca:"Toque em duas pessoas para trocar uma pela outra.",
    dica_escolha:"Agora toque em quem fica neste lugar.", quadro_dia:"Jogos de hoje",
    juntos:"VEZES COMO DUPLA HOJE", nao_jogou:"ainda nao jogou", um_jogo:"jogo",
    espera_curta:"fora ha", contra:"contra", comecar:"Comecar",
    jogadores:"Jogadores", historico:"Historico de partidas", ranking:"Ranking",
    idioma_tela:"Idioma da tela", side_out:'Falar "side out"', backup:"Backup",
    manual:"Como usar", fechar:"Fechar", salvar:"Salvar", excluir:"Excluir",
    limpar:"Limpar", cancelar:"Cancelar", voltar:"Voltar",
    iniciar_jogo:"Iniciar um jogo", quem_saca:"Quem saca primeiro?",
    escolher_jogador:"Escolher jogador", novo_jogador:"Novo jogador",
    nome:"Nome completo", apelido:"Nome curto", email:"E-mail",
    tirar_foto:"Tirar foto", escolher_foto:"Escolher da galeria",
    quem_sai:"Quem esta saindo?", quem_entra:"Quem entra no lugar?",
    sem_jogadores:"Nenhum jogador cadastrado. Cadastre quem joga com voce.",
    sem_partidas:"Nenhuma partida salva ainda.", sem_jogos_hoje:"Nenhum jogo hoje ainda.",
    sem_dados:"Nenhuma partida encerrada ainda.", incompleta:"incompleta",
    resultado:"Resultado", enviar_email:"Enviar resumo por e-mail",
    email_sessao:"Enviar o resumo de hoje", exportar:"Exportar em CSV",
    sem_email:"Nenhum jogador tem e-mail cadastrado.",
    hoje:"Hoje", sempre:"Sempre", jogos:"jogos", vitorias:"v", derrotas:"d",
    saldo:"saldo", duracao:"Duracao", minutos:"min", rallies:"Total de rallies",
    rallies_ganhos:"Rallies ganhos", rallies_recebendo:"Rallies ganhos recebendo",
    turnos_secos:"Turnos de saque sem pontuar", maior_sequencia:"Maior sequencia de pontos",
    viradas:"Viradas no placar",
    precisa_quatro:"Marque pelo menos quatro pessoas como presentes.",
    confirmar_novo:"Comecar um novo game? O que esta em andamento fica salvo como incompleto.",
    aviso_correcao:"Corrigir o placar reinicia o log a partir daqui, entao o desfazer nao volta alem deste ponto.",
    aviso_backup:"O backup guarda jogadores, partidas e rodizio. Guarde num lugar seguro depois de cadastrar todo mundo. Restaurar substitui o que esta neste aparelho.",
    backup_ok:"Pronto.", backup_erro:"Nao foi possivel ler esse arquivo.",
    pontos_esq:"Pontos da esquerda", pontos_dir:"Pontos da direita",
    sacando_agora:"Sacando", numero_sacador:"Numero do sacador", aplicar:"Aplicar",
    voz:"Voz", velocidade:"Velocidade", testar:"Testar", voz_padrao:"Padrao do sistema",
    sugerida:"sugerida", sem_vozes:"Nenhuma voz deste idioma instalada neste aparelho.",
    com_a_bola:"Com a bola", vaga_a:"Comecou na direita", vaga_b:"Comecou na esquerda",
    comeca_direita:"COMECA NA DIREITA", comeca_esquerda:"COMECA NA ESQUERDA",
    saca_quem_direita:"Saca primeiro quem comeca na direita"
  }
};
const t = (k) => (T[P.idiomaUi] && T[P.idiomaUi][k]) || T.en[k] || k;

// ---------- armazenamento ----------
const CHAVES = { jogadores:"pb_jogadores", partidas:"pb_partidas",
                 atual:"pb_atual", rodizio:"pb_rodizio", prefs:"pb_prefs" };

const ler = (chave, padrao) => {
  try { const v = localStorage.getItem(chave); return v ? JSON.parse(v) : padrao; }
  catch (e) { return padrao; }
};
const gravar = (chave, valor) => {
  try { localStorage.setItem(chave, JSON.stringify(valor)); }
  catch (e) { console.warn("armazenamento cheio", e); }
};

let jogadores = ler(CHAVES.jogadores, []);
let partidas  = ler(CHAVES.partidas, []);
// O formato antigo nao tinha dia. Dele so se aproveita quem estava marcado,
// que vira a sugestao de "os mesmos da ultima vez".
const lerSessao = (o) => (o && o.dia
  ? { ...sessaoNova(o.dia), ...o }
  : sessaoNova("", (o && o.presentes) || []));
let sessao    = lerSessao(ler(CHAVES.rodizio, null));
let P         = ler(CHAVES.prefs, { idiomaUi:"en", idiomaVoz:"en", sideOut:false, travado:false });
// A fala ficou mais rapida na 1.2. Quem nunca mexeu na velocidade ainda tem o
// padrao antigo guardado, e passa para o novo uma vez so.
if (P.velocidade === undefined || (P.velocidade === 1.15 && !P.vozRapida)) P.velocidade = 1.3;
P.vozRapida = true;
if (P.vozEn === undefined) P.vozEn = null;
if (P.vozPt === undefined) P.vozPt = null;

const partidaVazia = () => ({
  id: String(Date.now()) + Math.random().toString(16).slice(2),
  inicio: Date.now(), fim: null, primeiroSaque: ESQ,
  duplaEsq: [null, null], duplaDir: [null, null],
  escalacoes: [], eventos: [], base: null, completa: false
});
let atual = ler(CHAVES.atual, null) || partidaVazia();

const salvarAtual   = () => gravar(CHAVES.atual, atual);
const salvarTudo    = () => { gravar(CHAVES.jogadores, jogadores); gravar(CHAVES.partidas, partidas);
                              salvarSessao(); gravar(CHAVES.prefs, P); salvarAtual(); };
const salvarSessao  = () => gravar(CHAVES.rodizio, sessao);

// ---------- estado do jogo ----------
const baseAtual = () => atual.base || estadoInicial(atual.primeiroSaque);
const estado    = () => derivarDe(atual.eventos, baseAtual());
const stats     = (p) => analisar(p.eventos, p.base || estadoInicial(p.primeiroSaque));

const acharJogador = (id) => jogadores.find((j) => j.id === id) || null;
const curto = (id) => {
  const j = acharJogador(id);
  if (!j) return null;
  return (j.apelido && j.apelido.trim()) || j.nome.trim().split(" ")[0];
};
const nomeDupla = (dupla) => {
  const nomes = dupla.map(curto).filter(Boolean);
  return nomes.length ? nomes.join(" & ") : null;
};
const nomeDoLado = (lado) => {
  const d = lado === ESQ ? atual.duplaEsq : atual.duplaDir;
  return nomeDupla(d) || t(lado === ESQ ? "esquerda" : "direita");
};
const nomeDoSacador = (e) => {
  const d = e.sacando === ESQ ? atual.duplaEsq : atual.duplaDir;
  return curto(d[e.indiceSacador]) || t(e.sacando === ESQ ? "esquerda" : "direita");
};

// ---------- voz ----------
let vozPendente = null, ultimaFala = "";
const vozLiberada = { ok:false };

function liberarVoz() {
  // o iOS so permite falar depois de um toque do usuario
  if (vozLiberada.ok || !window.speechSynthesis) return;
  try {
    const u = new SpeechSynthesisUtterance(" ");
    u.volume = 0; speechSynthesis.speak(u); vozLiberada.ok = true;
  } catch (e) {}
}

// A API do navegador nao informa o sexo da voz, entao a unica forma honesta
// e listar o que existe no aparelho e deixar pre-selecionada uma das
// conhecidas como femininas em cada idioma.
const VOZES_SUGERIDAS = {
  en: ["Samantha","Karen","Moira","Tessa","Victoria","Allison","Ava","Susan","Zoe",
       "Serena","Fiona","Google US English","Microsoft Aria","Microsoft Zira","Microsoft Jenny"],
  pt: ["Luciana","Joana","Fernanda","Google portugues do Brasil",
       "Google português do Brasil","Microsoft Maria","Microsoft Francisca"]
};

function vozesDoIdioma(idioma) {
  if (!window.speechSynthesis) return [];
  const prefixo = idioma === "pt" ? "pt" : "en";
  return speechSynthesis.getVoices().filter((v) => (v.lang || "").toLowerCase().startsWith(prefixo));
}

const ehSugerida = (nome, idioma) =>
  (VOZES_SUGERIDAS[idioma] || []).some((s) => (nome || "").toLowerCase().includes(s.toLowerCase()));

function vozEscolhida(idioma) {
  const lista = vozesDoIdioma(idioma);
  if (!lista.length) return null;
  const salva = idioma === "pt" ? P.vozPt : P.vozEn;
  if (salva) {
    const achada = lista.find((v) => v.name === salva);
    if (achada) return achada;
  }
  return lista.find((v) => ehSugerida(v.name, idioma)) || null;
}

function falarAgora(texto) {
  if (!window.speechSynthesis || !texto) return;
  try {
    speechSynthesis.cancel();
    const u = new SpeechSynthesisUtterance(texto);
    u.lang = P.idiomaVoz === "pt" ? "pt-BR" : "en-US";
    u.rate = P.velocidade || 1.3;
    const escolhida = vozEscolhida(P.idiomaVoz);
    if (escolhida) u.voice = escolhida;
    speechSynthesis.speak(u);
  } catch (e) {}
}

// no iOS a lista de vozes chega depois, entao vale redesenhar quando chegar
if (window.speechSynthesis) {
  speechSynthesis.onvoiceschanged = () => {
    if ($("telaVoz") && $("telaVoz").classList.contains("aberta")) desenharVozes();
  };
}

// Termos ficam em ingles nos dois idiomas, porque e o que os jogadores usam.
// Em portugues sao escritos foneticamente para o motor nao soletrar.
const termo = (k) => {
  if (P.idiomaVoz === "pt") {
    return { side_out:"sáid aut", game_point:"guêimi point", game:"guêimi", correction:"correção" }[k] || k;
  }
  return { side_out:"side out", game_point:"game point", game:"game", correction:"correction" }[k] || k;
};

// "Mike and Sarah" para a voz: o "&" da tela vira palavra no idioma da voz.
const nomesDosIds = (ids) => ids.map(curto).filter(Boolean).join(P.idiomaVoz === "pt" ? " e " : " and ");
const nomesFalados = (lado) => nomesDosIds(lado === ESQ ? atual.duplaEsq : atual.duplaDir);
const fraseDoProximo = (f) => (P.idiomaVoz === "pt"
  ? `Próximo jogo: ${nomesDosIds(f.esq)} contra ${nomesDosIds(f.dir)}`
  : `Next game: ${nomesDosIds(f.esq)} against ${nomesDosIds(f.dir)}`);
const chamadaFalada = (e) => `${pontosSacador(e)}, ${pontosRecebedor(e)}, ${e.sacador}`;
const anuncioDeSacador = (nome) => (P.idiomaVoz === "pt" ? `saque de ${nome}` : `${nome} to serve`);

// A fala sai com atraso. vozPendente volta a null quando ela sai, e e assim
// que o desfazer sabe se o placar errado chegou a ser falado.
function agendarFala(texto) {
  ultimaFala = texto;
  clearTimeout(vozPendente);
  vozPendente = setTimeout(() => { vozPendente = null; falarAgora(texto); }, 500);
}

function anunciar(anterior, novo) {
  const partes = [];
  if (novo.encerrado) {
    // "Game. Mike and Sarah win, 11 to 7", com o placar na ordem de quem venceu
    const v = novo.vencedor || novo.sacando;
    const deles = pontosDe(novo, v), outros = pontosDe(novo, oposto(v));
    const nomes = nomesFalados(v);
    partes.push(P.idiomaVoz === "pt"
      ? (nomes ? `${termo("game")}. Vitória de ${nomes}, ${deles} a ${outros}` : `${termo("game")}. ${deles} a ${outros}`)
      : (nomes ? `${termo("game")}. ${nomes} win, ${deles} to ${outros}` : `${termo("game")}. ${deles} to ${outros}`));
  } else {
    if (novo.sacando !== anterior.sacando && P.sideOut) partes.push(termo("side_out"));
    partes.push(`${pontosSacador(novo)}, ${pontosRecebedor(novo)}, ${novo.sacador}`);
    const trocou = novo.sacando !== anterior.sacando ||
                   novo.indiceSacador !== anterior.indiceSacador;
    if (trocou) {
      const nome = nomeDoSacador(novo);
      partes.push(P.idiomaVoz === "pt" ? `saque de ${nome}` : `${nome} to serve`);
    }
    if (pontoDeJogo(novo)) partes.push(termo("game_point"));
  }
  // atraso curto: se o ponto for desfeito, o placar errado nunca e falado
  const proximo = novo.encerrado ? opcoes[opcaoAtual] : null;
  agendarFala(partes.join(", ") + (proximo ? ". " + fraseDoProximo(proximo) : ""));
}

// Correcao manual ou troca de parceiros: fala o placar e quem saca.
function anunciarCorrecao(e) {
  agendarFala([termo("correction"), chamadaFalada(e), anuncioDeSacador(nomeDoSacador(e))].join(", "));
}

// ---------- desenho da tela ----------
const $ = (id) => document.getElementById(id);

function desenhar() {
  const e = estado();
  desenharPalco(e);

  const chamadaTexto = `${pontosSacador(e)} . ${pontosRecebedor(e)} . ${e.sacador}`;
  $("chamada").textContent = pontoDeJogo(e)
    ? chamadaTexto + "   " + t("ponto_de_jogo") : chamadaTexto;
  $("chamada").className = "chamada" + (pontoDeJogo(e) ? " jogo" : "");

  $("btIdiomaVoz").textContent = P.idiomaVoz.toUpperCase();
  $("btDesfazer").textContent = t("desfazer");
  $("estadoTrava").textContent = P.travado ? t("travado") : t("destravado");
  $("pontinho").className = "pontinho" + (P.travado ? "" : " on");
  document.body.classList.toggle("travado", P.travado);
}

// ---------- palco: a quadra inteira na tela ----------
// Mesma geometria do aplicativo Android e do prototipo Placar na Quadra.
// A largura da grade e fixa. A altura acompanha a tela: no iPad, que e mais
// quadrado que um tablet Android, o palco cresce para baixo em vez de deixar
// faixas pretas, e as linhas dos jogadores se espalham na mesma proporcao.
const PALCO_L = 1280, PALCO_A_BASE = 754;
let PALCO_A = PALCO_A_BASE;
const linhaY = (cima) => PALCO_A * (cima ? 205 : 535) / PALCO_A_BASE;
const TAM = { sacador: 220, recebedor: 168, outro: 124 };
const COL_X = { [ESQ]: 146, [DIR]: 1134 };
const NUM_X = { [ESQ]: 452, [DIR]: 828 };
const NUM_L = 330;
const PAINEL_X = { [ESQ]: 8, [DIR]: 648 };

const esc = (s) => String(s).replace(/[&<>"]/g, (c) => ({ "&":"&amp;", "<":"&lt;", ">":"&gt;", '"':"&quot;" }[c]));
const duplaDoLado = (lado) => (lado === ESQ ? atual.duplaEsq : atual.duplaDir);

// Cada dupla encara a rede em sentido contrario: a quadra da direita fica
// embaixo para a dupla da esquerda e em cima para a da direita. E isso que
// poe sacador e recebedor na diagonal.
function montarQuadra(e) {
  const vagasDe = (lado) => {
    const nd = naDireitaDe(e, lado);
    return lado === ESQ
      ? [{ lado, cima: true, indice: 1 - nd }, { lado, cima: false, indice: nd }]
      : [{ lado, cima: true, indice: nd }, { lado, cima: false, indice: 1 - nd }];
  };
  const vagas = vagasDe(ESQ).concat(vagasDe(DIR));
  vagas.forEach((v) => { v.x = COL_X[v.lado]; v.y = linhaY(v.cima); });
  if (e.encerrado) return { vagas, sacador: null, recebedor: null };
  const sacador = vagas.find((v) => v.lado === e.sacando && v.indice === e.indiceSacador);
  const daDireita = e.indiceSacador === naDireitaDe(e, e.sacando);
  const outro = oposto(e.sacando);
  const idxRec = daDireita ? naDireitaDe(e, outro) : 1 - naDireitaDe(e, outro);
  const recebedor = vagas.find((v) => v.lado === outro && v.indice === idxRec);
  return { vagas, sacador, recebedor };
}

function diametroDe(v, q, e) {
  if (v === q.sacador) return TAM.sacador;
  if (v === q.recebedor) return TAM.recebedor;
  if (e.encerrado && e.vencedor === v.lado) return TAM.recebedor;
  return TAM.outro;
}

// Sem o verde de quem saca, sem o ambar do ponto de jogo e sem verde oliva:
// um circulo dessas cores sumia dentro do proprio anel de destaque.
function corDe(j) {
  const cores = ["#6BA6D6","#D07A9E","#9B8ADB","#4FB3A5","#D4694A","#7F8FA6","#A97C5B","#C8B68E"];
  let soma = 0; for (const c of j.id) soma = (soma * 31 + c.charCodeAt(0)) % 9973;
  return cores[soma % cores.length];
}

function avatarPalco(j, d, extra) {
  if (!j) return `<div style="width:${d}px;height:${d}px;border-radius:50%;background:#2A2A27;${extra}"></div>`;
  const iniciais = j.nome.trim().split(" ").filter(Boolean).slice(0, 2).map((p) => p[0].toUpperCase()).join("") || "?";
  const fundo = j.foto ? `background:${corDe(j)} url(${j.foto}) center/cover no-repeat;` : `background:${corDe(j)};`;
  const letras = j.foto ? "" : `<span style="font:700 ${Math.round(d * 0.36)}px/1 var(--condensada);color:#14140F">${esc(iniciais)}</span>`;
  return `<div style="width:${d}px;height:${d}px;border-radius:50%;${fundo}display:flex;align-items:center;justify-content:center;${extra}">${letras}</div>`;
}

const pontoDaBola = (s) => {
  const r = TAM.sacador / 2;
  return { x: s.lado === ESQ ? s.x + r * 0.72 : s.x - r * 0.72, y: s.y - r * 0.78 };
};
const naCurva = (a, b, t) => {
  const c = { x: (a.x + b.x) / 2, y: Math.min(a.y, b.y) - 150 }, u = 1 - t;
  return { x: u * u * a.x + 2 * u * t * c.x + t * t * b.x, y: u * u * a.y + 2 * u * t * c.y + t * t * b.y };
};

let chaveDesenhada = null, animacaoBola = 0;

function desenharPalco(e) {
  const q = montarQuadra(e);
  const gp = pontoDeJogo(e);
  const acento = gp ? "var(--ambar)" : "var(--verde)";
  let html = "";

  for (const lado of [ESQ, DIR]) {
    const x = PAINEL_X[lado];
    const sacando = e.sacando === lado && !e.encerrado;
    const venceu = e.vencedor === lado;
    const destacado = sacando || venceu;
    const ac = sacando ? acento : "var(--verde)";
    const fundo = destacado ? `color-mix(in srgb, ${ac} 11%, transparent)` : "rgba(255,255,255,.045)";
    const borda = destacado ? `6px solid ${ac}` : "2px solid var(--borda)";
    html += `<div style="position:absolute;left:${x}px;top:8px;width:624px;height:${PALCO_A - 16}px;box-sizing:border-box;border-radius:16px;background:${fundo};border:${borda}"></div>`;
    html += `<div class="numeroPalco" style="position:absolute;left:${NUM_X[lado] - NUM_L / 2}px;width:${NUM_L}px;top:${PALCO_A * 370 / PALCO_A_BASE - 220}px;height:440px;display:flex;align-items:center;justify-content:center;font:700 372px/1 var(--condensada);letter-spacing:-6px;color:${destacado ? "#fff" : "var(--apagado)"};white-space:nowrap">${pontosDe(e, lado)}</div>`;
    const rotulo = venceu ? "GAME" : (sacando && gp ? "GAME POINT" : "");
    if (rotulo) html += `<div style="position:absolute;left:${x + 20}px;width:584px;top:30px;text-align:center;font:700 50px/1 var(--condensada);letter-spacing:5px;color:${venceu ? "var(--verde)" : "var(--ambar)"}">${rotulo}</div>`;
  }

  for (const v of q.vagas) {
    const j = acharJogador(duplaDoLado(v.lado)[v.indice]);
    const ehSacador = v === q.sacador, ehRecebedor = v === q.recebedor;
    const venceu = e.encerrado && e.vencedor === v.lado;
    const d = diametroDe(v, q, e);
    let extra;
    // o respiro preto de 4 px garante o anel visivel sobre qualquer foto
    if (ehSacador) extra = `box-shadow:0 0 0 4px #000, 0 0 0 12px ${acento}, 0 0 46px 16px color-mix(in srgb, ${acento} 45%, transparent);`;
    else if (ehRecebedor) extra = "box-shadow:0 0 0 4px #000, 0 0 0 9px #fff;";
    else if (venceu) extra = "box-shadow:0 0 0 4px #000, 0 0 0 9px var(--verde);";
    else extra = "opacity:.42;";
    html += `<div style="position:absolute;left:${v.x - d / 2}px;top:${v.y - d / 2}px">${avatarPalco(j, d, extra)}</div>`;
    if (ehSacador) {
      const bx = v.lado === ESQ ? v.x + d / 2 - 54 : v.x - d / 2 - 38;
      html += `<div style="position:absolute;left:${bx}px;top:${v.y + d / 2 - 82}px;width:92px;height:92px;border-radius:50%;background:#000;box-shadow:0 0 0 6px ${acento};display:flex;align-items:center;justify-content:center;font:700 66px/1 var(--condensada);color:${acento}">${e.sacador}</div>`;
    }
    if (j) {
      const fonte = ehSacador ? "700 46px" : (ehRecebedor || venceu) ? "700 32px" : "500 24px";
      const cor = ehSacador ? acento : (ehRecebedor || venceu) ? "#fff" : "var(--cinza)";
      html += `<div style="position:absolute;left:${v.x - 150}px;width:300px;top:${v.y + d / 2 + (ehSacador ? 24 : 16)}px;text-align:center;font:${fonte}/1 var(--condensada);letter-spacing:2px;color:${cor};white-space:nowrap;overflow:hidden">${esc(curto(j.id).toUpperCase())}</div>`;
    }
  }
  $("camada").innerHTML = html;
  ajustarNumeros();

  // linha pontilhada da diagonal do saque
  const raia = $("raia");
  raia.innerHTML = "";
  if (q.sacador && q.recebedor) {
    const a = pontoDaBola(q.sacador), b = q.recebedor;
    const mx = (a.x + b.x) / 2, my = Math.min(a.y, b.y) - 150;
    raia.innerHTML = `<path d="M ${a.x} ${a.y} Q ${mx} ${my} ${b.x} ${b.y}" fill="none" stroke="${gp ? "#EF9F27" : "#97C459"}" stroke-opacity=".38" stroke-width="12" stroke-linecap="round" stroke-dasharray="2 30"/>`;
  }

  // a bola anima quando a situacao do saque muda; nos outros redesenhos fica parada
  const chave = JSON.stringify([e, atual.duplaEsq, atual.duplaDir]);
  const animar = chave !== chaveDesenhada;
  chaveDesenhada = chave;
  if (animar) sacar(q); else bolaParada(q, false);
}

// Um digito usa o tamanho cheio; dois encolhem so o necessario, medindo com
// a fonte que o aparelho realmente tem.
function ajustarNumeros() {
  document.querySelectorAll("#camada .numeroPalco").forEach((el) => {
    let tamanho = 372;
    el.style.fontSize = tamanho + "px";
    while (el.scrollWidth > el.clientWidth && tamanho > 200) { tamanho -= 8; el.style.fontSize = tamanho + "px"; }
  });
}

function bolaHtml(d) {
  return `<svg width="${d}" height="${d}" viewBox="0 0 60 60" style="display:block;filter:drop-shadow(0 6px 10px rgba(0,0,0,.6))">
    <circle cx="30" cy="30" r="28" fill="#E4EF4C"/>
    <g fill="#B9C234"><circle cx="30" cy="12" r="3.6"/><circle cx="30" cy="48" r="3.6"/><circle cx="12" cy="30" r="3.6"/><circle cx="48" cy="30" r="3.6"/><circle cx="30" cy="30" r="3.6"/><circle cx="18" cy="18" r="3"/><circle cx="42" cy="18" r="3"/><circle cx="18" cy="42" r="3"/><circle cx="42" cy="42" r="3"/></g>
  </svg>`;
}

const semMovimento = () => window.matchMedia && matchMedia("(prefers-reduced-motion: reduce)").matches;

function bolaParada(q, comPulo) {
  cancelAnimationFrame(animacaoBola);
  const efeitos = $("efeitos");
  efeitos.innerHTML = "";
  if (!q.sacador) return;
  const p = pontoDaBola(q.sacador);
  const el = document.createElement("div");
  el.style.cssText = `position:absolute;left:${p.x - 32}px;top:${p.y - 32}px`;
  el.innerHTML = bolaHtml(64);
  efeitos.appendChild(el);
  if (comPulo && !semMovimento() && el.animate) {
    el.animate([{ transform: "scale(0)" }, { transform: "scale(1.18)" }, { transform: "scale(1)" }], { duration: 360, easing: "ease-out" });
  }
}

// A bola aparece com o sacador, voa ate quem recebe e volta para o sacador.
function sacar(q) {
  cancelAnimationFrame(animacaoBola);
  if (!q.sacador || !q.recebedor || semMovimento()) { bolaParada(q, false); return; }
  const efeitos = $("efeitos");
  efeitos.innerHTML = "";
  const a = pontoDaBola(q.sacador), b = { x: q.recebedor.x, y: q.recebedor.y };
  const bola = document.createElement("div");
  bola.style.cssText = "position:absolute;left:0;top:0;will-change:transform";
  bola.innerHTML = bolaHtml(64);
  efeitos.appendChild(bola);
  const espera = 420, voo = 1000, t0 = performance.now();
  let ultimoRastro = -1;
  const passo = (agora) => {
    const dt = agora - t0;
    if (dt < espera) {
      const s = Math.min(1, dt / 260);
      bola.style.transform = `translate(${a.x - 32}px, ${a.y - 32}px) scale(${0.2 + 0.8 * s})`;
    } else if (dt < espera + voo) {
      const u = (dt - espera) / voo;
      const tt = u < 0.5 ? 2 * u * u : 1 - Math.pow(-2 * u + 2, 2) / 2;
      const p = naCurva(a, b, tt);
      bola.style.transform = `translate(${p.x - 32}px, ${p.y - 32}px) scale(${1 + 0.75 * Math.sin(Math.PI * tt)})`;
      const marco = Math.floor(tt * 9);
      if (marco !== ultimoRastro && marco > 0 && marco < 9 && bola.animate) {
        ultimoRastro = marco;
        const ponto = document.createElement("div");
        ponto.style.cssText = `position:absolute;left:${p.x - 14}px;top:${p.y - 14}px;width:28px;height:28px;border-radius:50%;background:#E4EF4C`;
        efeitos.insertBefore(ponto, bola);
        ponto.animate([{ opacity: 0.55, transform: "scale(1)" }, { opacity: 0, transform: "scale(.4)" }], { duration: 900, fill: "forwards" });
      }
    } else { bolaParada(q, true); return; }
    animacaoBola = requestAnimationFrame(passo);
  };
  animacaoBola = requestAnimationFrame(passo);
}

function escalarPalco() {
  const m = $("palcoMoldura");
  if (!m.clientWidth || !m.clientHeight) return;
  let s = m.clientWidth / PALCO_L;
  let altura = m.clientHeight / s;
  if (altura < PALCO_A_BASE) { altura = PALCO_A_BASE; s = m.clientHeight / PALCO_A_BASE; }
  altura = Math.min(altura, 1000);
  if (Math.round(altura) !== Math.round(PALCO_A)) {
    PALCO_A = altura;
    $("palco").style.height = PALCO_A + "px";
    const raia = $("raia");
    raia.setAttribute("height", PALCO_A);
    raia.setAttribute("viewBox", `0 0 ${PALCO_L} ${PALCO_A}`);
    desenhar();
  }
  const ox = (m.clientWidth - PALCO_L * s) / 2, oy = (m.clientHeight - PALCO_A * s) / 2;
  $("palco").style.transform = `translate(${ox}px, ${oy}px) scale(${s})`;
}
if (window.ResizeObserver) new ResizeObserver(escalarPalco).observe($("palcoMoldura"));
window.addEventListener("resize", escalarPalco);

// Converte um toque na tela para a grade do palco.
function naGrade(ev) {
  const r = $("palco").getBoundingClientRect();
  return { x: (ev.clientX - r.left) / r.width * PALCO_L, y: (ev.clientY - r.top) / r.height * PALCO_A };
}

// ---------- acoes do jogo ----------
function marcarPonto(lado) {
  liberarVoz();
  const anterior = estado();
  if (anterior.encerrado) return;

  const agora = Date.now();
  const ultimo = atual.eventos[atual.eventos.length - 1];
  if (ultimo && agora - ultimo.ts < 1000) return; // toque acidental

  atual.eventos.push({ id: String(agora), vencedor: lado, ts: agora });
  const novo = estado();
  salvarAtual();
  desenhar();
  // encerra antes de falar: a fala do fim ja diz quem joga a seguir
  if (novo.encerrado) encerrarPartida();
  anunciar(anterior, novo);
}

// Desfazer fala o placar que voltou a valer, a nao ser que o ponto desfeito
// ainda nem tivesse sido falado.
function desfazer() {
  if (!atual.eventos.length) return;
  const antes = estado();
  const aindaNaoFalou = vozPendente !== null;
  clearTimeout(vozPendente);
  vozPendente = null;
  atual.eventos.pop();
  atual.completa = false;
  const depois = estado();
  if (!aindaNaoFalou) {
    const partes = [termo("correction"), chamadaFalada(depois)];
    if (depois.sacando !== antes.sacando || depois.indiceSacador !== antes.indiceSacador) {
      partes.push(anuncioDeSacador(nomeDoSacador(depois)));
    }
    agendarFala(partes.join(", "));
  }
  salvarAtual();
  desenhar();
}

// O aplicativo sabe quem saca porque sabe quem comecou na direita. Se a dupla
// se posicionou ao contrario, trocar os dois conserta posicao e sacador juntos.
function trocarParceiros(lado) {
  const antes = estado();
  const nomeAntes = nomeDoSacador(antes);
  const d = duplaDoLado(lado);
  const guarda = d[0]; d[0] = d[1]; d[1] = guarda;
  atual.escalacoes.push({ ts: Date.now(), esq: atual.duplaEsq.slice(), dir: atual.duplaDir.slice() });
  if (nomeDoSacador(antes) !== nomeAntes) anunciarCorrecao(antes);
  salvarAtual();
  desenhar();
}

// Desfazer o ponto final e terminar de novo grava a mesma partida outra vez.
// Pelo id ela substitui a anterior em vez de aparecer duas vezes no historico.
function guardarPartida() {
  const copia = JSON.parse(JSON.stringify(atual));
  const i = partidas.findIndex((p) => p.id === copia.id);
  if (i >= 0) partidas[i] = copia; else partidas.push(copia);
  gravar(CHAVES.partidas, partidas);
}

const emAndamento = () => (atual.eventos.length > 0 || !!atual.base) && !estado().encerrado;

function encerrarPartida() {
  atual.fim = Date.now();
  atual.completa = true;
  guardarPartida();
  salvarAtual();
  calcularSugestoes();
  mostrarResultado(atual, true);
}

function novoGame(saqueInicial) {
  if (emAndamento()) { atual.completa = false; atual.fim = null; guardarPartida(); }
  clearTimeout(vozPendente);
  vozPendente = null;
  // So agora o rascunho vira o jogo: o anterior ja foi gravado acima com quem
  // de fato estava jogando.
  const duplaEsq = rascunho.slice(0, 2), duplaDir = rascunho.slice(2, 4);
  atual = partidaVazia();
  atual.primeiroSaque = saqueInicial;
  atual.duplaEsq = duplaEsq;
  atual.duplaDir = duplaDir;
  atual.escalacoes = [{ ts: Date.now(), esq: duplaEsq.slice(), dir: duplaDir.slice() }];
  // quem entra em quadra esta presente, mesmo que ninguem tenha marcado
  const jogos = jogosDoDia();
  rascunho.filter(Boolean).forEach((id) => { sessao = Rodizio.chegou(sessao, id, jogos); });
  salvarSessao();
  salvarAtual();
  desenhar();
}

// Espelha o log inteiro: placar, saque e posicoes acompanham a troca de ponta.
function inverterLados() {
  atual.eventos = atual.eventos.map((ev) => ({ ...ev, vencedor: oposto(ev.vencedor) }));
  atual.primeiroSaque = oposto(atual.primeiroSaque);
  if (atual.base) {
    const b = atual.base;
    atual.base = { ...b,
      pontosEsquerda: b.pontosDireita, pontosDireita: b.pontosEsquerda,
      sacando: oposto(b.sacando),
      naDireitaEsquerda: b.naDireitaDireita, naDireitaDireita: b.naDireitaEsquerda };
  }
  const guarda = atual.duplaEsq; atual.duplaEsq = atual.duplaDir; atual.duplaDir = guarda;
  atual.escalacoes.push({ ts: Date.now(), esq: atual.duplaEsq.slice(), dir: atual.duplaDir.slice() });
  salvarAtual();
  desenhar();
}

// ---------- telas ----------
const abrir  = (id) => $(id).classList.add("aberta");
const fechar = (id) => $(id).classList.remove("aberta");
const aberta = (id) => $(id).classList.contains("aberta");
document.querySelectorAll("[data-fechar]").forEach((b) =>
  b.addEventListener("click", () => fechar(b.dataset.fechar)));

function avatarHtml(j, tamanho) {
  const iniciais = j.nome.trim().split(" ").filter(Boolean).slice(0,2)
    .map((p) => p[0].toUpperCase()).join("") || "?";
  const estilo = j.foto
    ? `background-image:url(${j.foto})`
    : `background:${corDe(j)}`;
  const dim = tamanho ? `width:${tamanho}px;height:${tamanho}px;font-size:${Math.round(tamanho*0.36)}px;` : "";
  return `<div class="av" style="${dim}${estilo}">${j.foto ? "" : iniciais}</div>`;
}

function traduzirTelas() {
  const mapa = {
    tMenu:"menu", tNovoJogo:"proximo_jogo", tJogadores:"jogadores", tSeletor:"escolher_jogador",
    tSubstituir:"quem_sai", tCorrigir:"corrigir", tPresenca:"quem_esta", tDia:"quadro_dia", tHistorico:"historico",
    tRanking:"ranking", tBackup:"backup", tManual:"manual", tResultado:"resultado",
    tQuemSaca:"quem_saca", tTirarFoto:"tirar_foto", tEscolherFoto:"escolher_foto",
    mNovoJogo:"novo_game", mInverter:"inverter", mSubstituir:"substituir", mCorrigir:"corrigir",
    mPresenca:"quem_esta", mDia:"quadro_dia", mJogadores:"jogadores", mHistorico:"historico", mRanking:"ranking",
    mIdiomaTela:"idioma_tela", mBackup:"backup", mManual:"manual", mVoz:"voz",
    btNovoJogador:"novo_jogador", btSalvarJogador:"salvar", btExcluirJogador:"excluir",
    btLimparSlot:"limpar", btAplicarCorrecao:"aplicar", btHoje:"hoje", btSempre:"sempre",
    btEmailSessao:"email_sessao", btCsv:"exportar", btEmailPartida:"enviar_email",
    tImportarBackup:"backup", tAvisoCorrecao:"aviso_correcao",
    tAvisoBackup:"aviso_backup", tSacaQuemDireita:"saca_quem_direita"
  };
  for (const [id, chave] of Object.entries(mapa)) { const el = $(id); if (el) el.textContent = t(chave); }
  $("mSideOut").textContent = t("side_out") + "   " + (P.sideOut ? "ON" : "OFF");
  $("mIdiomaTela").textContent = t("idioma_tela") + "   " + P.idiomaUi.toUpperCase();
  $("campoNome").placeholder = t("nome");
  $("campoApelido").placeholder = t("apelido");
  $("campoEmail").placeholder = t("email");
  document.querySelectorAll("[data-fechar]").forEach((b) => b.textContent = t("fechar"));
  document.documentElement.lang = P.idiomaUi;
}

// ---------- jogadores ----------
let editando = null, slotAlvo = null;

function listarJogadores() {
  const alvo = $("listaJogadores");
  if (!jogadores.length) { alvo.innerHTML = `<p class="vazio">${t("sem_jogadores")}</p>`; return; }
  alvo.innerHTML = jogadores.map((j) => `
    <button class="linha" data-jogador="${j.id}">
      ${avatarHtml(j)}
      <span><div>${j.nome}</div>${j.email ? `<div class="mini">${j.email}</div>` : ""}</span>
    </button>`).join("");
  alvo.querySelectorAll("[data-jogador]").forEach((b) =>
    b.addEventListener("click", () => abrirFormulario(acharJogador(b.dataset.jogador))));
}

function abrirFormulario(j) {
  editando = j ? { ...j } : { id: "j" + Date.now(), nome:"", apelido:"", email:"", foto:null };
  $("campoNome").value = editando.nome;
  $("campoApelido").value = editando.apelido;
  $("campoEmail").value = editando.email;
  $("avatarForm").outerHTML = avatarHtml(editando, 70).replace('class="av"', 'class="av" id="avatarForm"');
  $("btExcluirJogador").style.display = j ? "" : "none";
  abrir("telaFormulario");
}

function reduzirFoto(arquivo, aoTerminar) {
  const leitor = new FileReader();
  leitor.onload = () => {
    const img = new Image();
    img.onload = () => {
      const maior = Math.max(img.width, img.height) || 1;
      const escala = Math.min(1, 256 / maior);
      const c = document.createElement("canvas");
      c.width = Math.max(1, Math.round(img.width * escala));
      c.height = Math.max(1, Math.round(img.height * escala));
      c.getContext("2d").drawImage(img, 0, 0, c.width, c.height);
      aoTerminar(c.toDataURL("image/jpeg", 0.85));
    };
    img.src = leitor.result;
  };
  leitor.readAsDataURL(arquivo);
}

function ligarFoto(idInput) {
  $(idInput).addEventListener("change", (ev) => {
    const arquivo = ev.target.files && ev.target.files[0];
    if (!arquivo || !editando) return;
    reduzirFoto(arquivo, (dados) => {
      editando.foto = dados;
      $("avatarForm").outerHTML = avatarHtml(editando, 70).replace('class="av"', 'class="av" id="avatarForm"');
    });
    ev.target.value = "";
  });
}
ligarFoto("fotoCamera"); ligarFoto("fotoGaleria");

$("btSalvarJogador").addEventListener("click", () => {
  if (!editando || !$("campoNome").value.trim()) return;
  editando.nome = $("campoNome").value.trim();
  editando.apelido = $("campoApelido").value.trim();
  editando.email = $("campoEmail").value.trim();
  const i = jogadores.findIndex((j) => j.id === editando.id);
  if (i >= 0) jogadores[i] = editando; else {
    jogadores.push(editando);
    // cadastrado a partir da lista de presenca: e porque esta aqui
    if (aberta("telaPresenca")) { sessao = Rodizio.chegou(sessao, editando.id, jogosDoDia()); salvarSessao(); }
  }
  jogadores.sort((a, b) => a.nome.toLowerCase().localeCompare(b.nome.toLowerCase()));
  gravar(CHAVES.jogadores, jogadores);
  fechar("telaFormulario"); listarJogadores(); desenhar();
  if (aberta("telaPresenca")) desenharPresenca();
});

$("btExcluirJogador").addEventListener("click", () => {
  if (!editando) return;
  jogadores = jogadores.filter((j) => j.id !== editando.id);
  sessao = Rodizio.saiu(sessao, editando.id, jogosDoDia());
  [atual.duplaEsq, atual.duplaDir].forEach((d) => {
    for (let i = 0; i < 2; i++) if (d[i] === editando.id) d[i] = null;
  });
  gravar(CHAVES.jogadores, jogadores); salvarSessao(); salvarAtual();
  fechar("telaFormulario"); listarJogadores(); desenhar();
  if (aberta("telaPresenca")) desenharPresenca();
});

// ---------- selecao de jogadores ----------
function abrirSeletor(lado, posicao, excluir, aoEscolher) {
  slotAlvo = { lado, posicao, aoEscolher };
  // quem esta aqui hoje aparece antes de quem nao veio
  const veio = (j) => (sessao.presentes.includes(j.id) ? 0 : 1);
  const disponiveis = jogadores.filter((j) => !(excluir || []).includes(j.id))
    .sort((a, b) => veio(a) - veio(b));
  $("listaSeletor").innerHTML = disponiveis.length
    ? disponiveis.map((j) => `<button class="linha" data-sel="${j.id}">${avatarHtml(j)}<span>${j.nome}</span></button>`).join("")
    : `<p class="vazio">${t("sem_jogadores")}</p>`;
  $("listaSeletor").querySelectorAll("[data-sel]").forEach((b) =>
    b.addEventListener("click", () => { escolherSlot(acharJogador(b.dataset.sel)); }));
  abrir("telaSeletor");
}
function escolherSlot(j) {
  if (slotAlvo && slotAlvo.aoEscolher) slotAlvo.aoEscolher(j);
  fechar("telaSeletor");
}
$("btLimparSlot").addEventListener("click", () => escolherSlot(null));

// A vaga de cima e quem comeca na quadra da direita: e dai que o aplicativo
// tira quem saca.
function slotsHtml(idContainer, duplaEsq, duplaDir) {
  const bloco = (titulo, dupla, lado) => `
    <div style="flex:1;min-width:200px">
      <div style="color:var(--verde);letter-spacing:2px;font-size:14px;margin-bottom:8px">${titulo}</div>
      ${[0,1].map((i) => {
        const j = acharJogador(dupla[i]);
        return `<div class="mini" style="letter-spacing:1.5px;margin:0 0 4px 4px">${t(i === 0 ? "comeca_direita" : "comeca_esquerda")}</div>
          <button class="linha" data-slot="${lado}:${i}" style="border:1px solid var(--borda);border-radius:12px;padding:12px;margin-bottom:8px">
          ${j ? avatarHtml(j) : ""}<span>${j ? j.nome : "+ " + t("escolher_jogador")}</span></button>`;
      }).join("")}
    </div>`;
  $(idContainer).innerHTML = `<div style="display:flex;gap:16px;flex-wrap:wrap">
    ${bloco(t("esquerda"), duplaEsq, "E")}${bloco(t("direita"), duplaDir, "D")}</div>`;
}

function abrirSubstituicao() {
  const render = () => {
    slotsHtml("slotsSubstituir", atual.duplaEsq, atual.duplaDir);
    $("slotsSubstituir").querySelectorAll("[data-slot]").forEach((b) => {
      b.addEventListener("click", () => {
        const [lado, i] = b.dataset.slot.split(":");
        const emQuadra = atual.duplaEsq.concat(atual.duplaDir).filter(Boolean);
        abrirSeletor(lado, +i, emQuadra, (j) => {
          if (!j) return;
          const dupla = lado === "E" ? atual.duplaEsq : atual.duplaDir;
          dupla[+i] = j.id; // o placar nao muda: so a escalacao
          atual.escalacoes.push({ ts: Date.now(),
            esq: atual.duplaEsq.slice(), dir: atual.duplaDir.slice() });
          sessao = Rodizio.chegou(sessao, j.id, jogosDoDia()); salvarSessao();
          salvarAtual(); render(); desenhar();
        });
      });
    });
  };
  render();
  abrir("telaSubstituir");
}

// ---------- correcao manual ----------
function abrirCorrecao() {
  const e = estado();
  let c = { esq: e.pontosEsquerda, dir: e.pontosDireita,
            sacando: e.sacando, sacador: e.sacador, idx: e.indiceSacador };
  const nomeDaVaga = (i) => curto(duplaDoLado(c.sacando)[i]) || t(i === 0 ? "vaga_a" : "vaga_b");
  const render = () => {
    $("controlesCorrecao").innerHTML = `
      <div style="display:flex;justify-content:space-between;align-items:center;padding:8px 0">
        <span>${t("pontos_esq")}</span>
        <span><button class="bt alerta" data-c="esq-">-</button>
        <b style="padding:0 14px;font-size:22px">${c.esq}</b>
        <button class="bt ok" data-c="esq+">+</button></span></div>
      <div style="display:flex;justify-content:space-between;align-items:center;padding:8px 0">
        <span>${t("pontos_dir")}</span>
        <span><button class="bt alerta" data-c="dir-">-</button>
        <b style="padding:0 14px;font-size:22px">${c.dir}</b>
        <button class="bt ok" data-c="dir+">+</button></span></div>
      <div style="display:flex;justify-content:space-between;align-items:center;padding:8px 0">
        <span>${t("sacando_agora")}</span>
        <span><button class="bt ${c.sacando===ESQ?"ativo":""}" data-c="sacE">${t("esquerda")}</button>
        <button class="bt ${c.sacando===DIR?"ativo":""}" data-c="sacD">${t("direita")}</button></span></div>
      <div style="display:flex;justify-content:space-between;align-items:center;padding:8px 0">
        <span>${t("numero_sacador")}</span>
        <span><button class="bt ${c.sacador===1?"ativo":""}" data-c="s1">1</button>
        <button class="bt ${c.sacador===2?"ativo":""}" data-c="s2">2</button></span></div>
      <div style="display:flex;justify-content:space-between;align-items:center;padding:8px 0">
        <span>${t("com_a_bola")}</span>
        <span><button class="bt ${c.idx===0?"ativo":""}" data-c="j0">${esc(nomeDaVaga(0))}</button>
        <button class="bt ${c.idx===1?"ativo":""}" data-c="j1">${esc(nomeDaVaga(1))}</button></span></div>`;
    $("controlesCorrecao").querySelectorAll("[data-c]").forEach((b) =>
      b.addEventListener("click", () => {
        const a = b.dataset.c;
        if (a === "esq+") c.esq++; if (a === "esq-") c.esq = Math.max(0, c.esq - 1);
        if (a === "dir+") c.dir++; if (a === "dir-") c.dir = Math.max(0, c.dir - 1);
        // ao trocar a dupla que saca, o palpite e quem esta na direita pelo placar
        if (a === "sacE" && c.sacando !== ESQ) { c.sacando = ESQ; c.idx = c.esq % 2; }
        if (a === "sacD" && c.sacando !== DIR) { c.sacando = DIR; c.idx = c.dir % 2; }
        if (a === "j0") c.idx = 0; if (a === "j1") c.idx = 1;
        if (a === "s1") c.sacador = 1; if (a === "s2") c.sacador = 2;
        render();
      }));
  };
  render();
  $("btAplicarCorrecao").onclick = () => {
    // Antes a correcao guardava as posicoes de antes dela, que deixavam de
    // bater com o jogo quando o placar ou a dupla que saca mudava.
    atual.base = estadoCorrigido(c.esq, c.dir, c.sacando, c.sacador, c.idx);
    atual.eventos = [];
    anunciarCorrecao(atual.base);
    salvarAtual(); fechar("telaCorrigir"); desenhar();
  };
  abrir("telaCorrigir");
}

// ---------- o dia: quem esta aqui, proximo jogo e quadro ----------
// Dia de jogo vira as quatro da manha, para uma noite que passa da meia-noite
// continuar sendo a mesma noite.
function diaDeJogo(ms) {
  const d = new Date(ms - 4 * 3600 * 1000);
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, "0")}-${String(d.getDate()).padStart(2, "0")}`;
}

const elencoDe = (p) => [...new Set((p.escalacoes || []).flatMap((e) => e.esq.concat(e.dir))
  .concat(p.duplaEsq, p.duplaDir).filter(Boolean))];

// Um jogo abandonado so conta se ja tinha andado: parar em 1 a 0 para
// recomecar nao pode tirar a vez de ninguem.
function contaNoRodizio(p) {
  if (!elencoDe(p).length) return false;
  if (p.completa) return true;
  const s = stats(p);
  return s.pontosEsquerda + s.pontosDireita >= 8;
}

function paraRodizio(p) {
  const formacoes = (p.escalacoes || []).map((e) => [e.esq, e.dir]).concat([[p.duplaEsq, p.duplaDir]]);
  const unicos = (pares) => {
    const vistos = {};
    pares.forEach(([a, b]) => { if (a && b && a !== b) vistos[chavePar(a, b)] = [a, b]; });
    return Object.values(vistos);
  };
  return {
    participantes: elencoDe(p),
    duplas: unicos(formacoes.flatMap(([e, d]) => [e, d])),
    confrontos: unicos(formacoes.flatMap(([e, d]) => e.flatMap((x) => d.map((y) => [x, y])))),
  };
}

function partidasDoDia() {
  const hoje = diaDeJogo(Date.now()), porId = {};
  partidas.forEach((p) => { if (diaDeJogo(p.inicio) === hoje && contaNoRodizio(p)) porId[p.id] = p; });
  return Object.values(porId).sort((a, b) => a.inicio - b.inicio);
}
const jogosDoDia = () => partidasDoDia().map(paraRodizio);

// Na lista de presentes so valem os que ainda estao cadastrados.
const presentesValidos = () => sessao.presentes.filter(acharJogador);

let opcoes = [], opcaoAtual = 0;
// O proximo jogo e um rascunho ate alguem escolher quem saca: mexer nele nao
// altera o jogo que ainda esta em quadra. 0 e 1 na esquerda, 2 e 3 na direita.
let rascunho = [null, null, null, null];
let vagaEscolhida = null, doBanco = null;

function calcularSugestoes() {
  // Montar o proximo com um jogo ainda em quadra: ele ja conta, e uma vez so,
  // mesmo que o ponto final tenha sido desfeito depois de gravado.
  const emQuadra = emAndamento() && contaNoRodizio({ ...atual, completa: false });
  const lista = partidasDoDia().filter((p) => !emQuadra || p.id !== atual.id).map(paraRodizio);
  if (emQuadra) lista.push(paraRodizio(atual));
  opcoes = Rodizio.sugestoes({ ...sessao, presentes: presentesValidos() }, lista);
  opcaoAtual = 0;
}

function usarSugestao() {
  const f = opcoes[opcaoAtual];
  rascunho = f ? f.esq.concat(f.dir) : atual.duplaEsq.concat(atual.duplaDir);
  vagaEscolhida = null; doBanco = null;
}

function outraSugestao() {
  if (!opcoes.length) return;
  opcaoAtual = (opcaoAtual + 1) % opcoes.length;
  usarSugestao();
}

function abrirProximoJogo() {
  calcularSugestoes();
  usarSugestao();
  desenharProximo();
  abrir("telaNovoJogo");
}

// So pergunta quando ha mesmo um jogo no meio.
function pedirProximoJogo() {
  if (emAndamento() && !confirm(t("confirmar_novo"))) return;
  ["telaMenu", "telaPresenca", "telaDia"].forEach(fechar);
  abrirProximoJogo();
}

const textoDeJogos = (n) => (n === 0 ? t("nao_jogou") : n === 1 ? "1 " + t("um_jogo") : n + " " + t("jogos"));

function desenharProximo() {
  const jogos = jogosDoDia();
  const esperandoToque = vagaEscolhida !== null || doBanco !== null;
  const vaga = (i, legenda) => {
    const j = acharJogador(rascunho[i]);
    return `<div class="mini" style="letter-spacing:1.5px;margin:8px 0 3px 4px">${t(legenda)}</div>
      <button class="vaga${vagaEscolhida === i ? " escolhida" : ""}" data-vaga="${i}">
      ${j ? `${avatarHtml(j, 50)}<span class="nome">${esc(curto(j.id))}</span>
             <span class="mini">${textoDeJogos(Rodizio.jogosDe(j.id, jogos))}</span>`
          : `<span style="color:var(--cinza)">+ ${t("escolher_jogador")}</span>`}</button>`;
  };
  $("slotsNovo").innerHTML = `<div class="colunas">
    <div><div class="lado">${t("esquerda")}</div>${vaga(0, "comeca_direita")}${vaga(1, "comeca_esquerda")}</div>
    <div><div class="lado">${t("direita")}</div>${vaga(2, "comeca_direita")}${vaga(3, "comeca_esquerda")}</div></div>
    <div style="display:flex;align-items:center;justify-content:space-between;min-height:50px;margin-top:8px">
      <span style="font-size:14px;color:var(--${esperandoToque ? "ambar" : "cinza"})">${t(esperandoToque ? "dica_escolha" : "dica_troca")}</span>
      ${vagaEscolhida !== null && rascunho[vagaEscolhida] ? `<button class="bt alerta" id="btLimparVaga">${t("limpar")}</button>` : ""}
    </div>`;

  // quem pode entrar: os presentes, ou todo mundo se ninguem foi marcado
  const presentes = presentesValidos();
  const banco = jogadores
    .filter((j) => !rascunho.includes(j.id) && (presentes.length < 4 || presentes.includes(j.id)))
    .sort((a, b) => Rodizio.jogosDe(a.id, jogos) - Rodizio.jogosDe(b.id, jogos));
  $("bancoNovo").innerHTML = banco.length
    ? `<div class="mini" style="letter-spacing:1.5px;margin:0 0 5px 4px">${t("banco")}</div><div class="banco">` +
      banco.map((j) => `<button class="vaga${doBanco === j.id ? " escolhida" : ""}" data-banco="${j.id}">
        ${avatarHtml(j, 40)}<span><div>${esc(curto(j.id))}</div>
        <div class="mini">${textoDeJogos(Rodizio.jogosDe(j.id, jogos))}</div></span></button>`).join("") + "</div>"
    : "";

  const completo = rascunho.every((id) => acharJogador(id));
  $("acoesNovo").innerHTML =
    (opcoes.length > 1 ? `<button class="bt" id="btOutra">${t("outra")}</button>` : "") +
    (completo ? `<button class="bt" id="btAnunciar">${t("anunciar")}</button>` : "") +
    `<button class="bt" id="btQuemEsta">${t("quem_esta")}</button>`;

  // o botao ja diz o nome de quem saca
  const rotulo = (id, lado) => (curto(id) ? curto(id) + "  .  " : "") + t(lado);
  $("comecarEsq").textContent = rotulo(rascunho[0], "esquerda");
  $("comecarDir").textContent = rotulo(rascunho[2], "direita");

  const aplicar = (mudar) => { mudar(rascunho); vagaEscolhida = null; doBanco = null; desenharProximo(); };
  $("slotsNovo").querySelectorAll("[data-vaga]").forEach((b) => b.addEventListener("click", () => {
    const i = +b.dataset.vaga, outra = vagaEscolhida, entra = doBanco;
    if (entra !== null) aplicar((r) => { r[i] = entra; });
    else if (outra === null) { vagaEscolhida = i; desenharProximo(); }
    else aplicar((r) => { const guarda = r[i]; r[i] = r[outra]; r[outra] = guarda; });
  }));
  $("bancoNovo").querySelectorAll("[data-banco]").forEach((b) => b.addEventListener("click", () => {
    const id = b.dataset.banco;
    const alvo = vagaEscolhida !== null ? vagaEscolhida : rascunho.findIndex((x) => !acharJogador(x));
    if (alvo >= 0) aplicar((r) => { r[alvo] = id; });
    else { doBanco = doBanco === id ? null : id; desenharProximo(); }
  }));
  if ($("btLimparVaga")) $("btLimparVaga").addEventListener("click", () => {
    const i = vagaEscolhida; aplicar((r) => { r[i] = null; });
  });
  if ($("btOutra")) $("btOutra").addEventListener("click", () => { outraSugestao(); desenharProximo(); });
  if ($("btAnunciar")) $("btAnunciar").addEventListener("click", () => {
    liberarVoz(); clearTimeout(vozPendente); vozPendente = null;
    ultimaFala = fraseDoProximo({ esq: rascunho.slice(0, 2), dir: rascunho.slice(2, 4) });
    falarAgora(ultimaFala);
  });
  $("btQuemEsta").addEventListener("click", () => { fechar("telaNovoJogo"); abrirPresenca(); });
}

function abrirPresenca() { desenharPresenca(); abrir("telaPresenca"); }

function desenharPresenca() {
  const jogos = jogosDoDia(), presentes = presentesValidos();
  const daUltimaVez = sessao.ultimaPresenca.filter(acharJogador);
  $("gradePresenca").innerHTML = jogadores.length ? jogadores.map((j) => {
    const p = presentes.includes(j.id), n = Rodizio.jogosDe(j.id, jogos);
    // enquanto ninguem jogou, a legenda so repetiria a mesma frase
    const legenda = (p || n) && jogos.length ? textoDeJogos(n) : "&nbsp;";
    return `<button class="cartao${p ? " presente" : ""}" data-pres="${j.id}" aria-pressed="${p}">
      ${avatarHtml(j, 72)}<span class="nome">${esc(curto(j.id))}</span>
      <span class="mini"${p && !n ? ' style="color:var(--ambar)"' : ""}>${legenda}</span></button>`;
  }).join("") : `<p class="vazio">${t("sem_jogadores")}</p>`;

  $("acoesPresenca").innerHTML =
    `<b style="color:var(--${presentes.length >= 4 ? "verde" : "cinza"});font-size:18px;font-weight:500">${presentes.length} ${t("aqui_hoje")}</b>` +
    (!presentes.length && daUltimaVez.length ? `<button class="bt alerta" id="btMesmos">${t("mesmos")} (${daUltimaVez.length})</button>` : "") +
    `<button class="bt" id="btNovoDaqui">+ ${t("novo_jogador")}</button>` +
    (jogos.length ? `<button class="bt" id="btVerDia">${t("quadro_dia")}</button>` : "") +
    (presentes.length >= 4 ? `<button class="bt ativo" id="btIrProximo">${t("proximo_jogo")}</button>`
                           : `<span class="mini" style="font-size:14px">${t("precisa_quatro")}</span>`);

  $("gradePresenca").querySelectorAll("[data-pres]").forEach((b) => b.addEventListener("click", () => {
    const id = b.dataset.pres;
    sessao = sessao.presentes.includes(id) ? Rodizio.saiu(sessao, id, jogos) : Rodizio.chegou(sessao, id, jogos);
    salvarSessao(); desenharPresenca();
  }));
  if ($("btMesmos")) $("btMesmos").addEventListener("click", () => {
    daUltimaVez.forEach((id) => { sessao = Rodizio.chegou(sessao, id, jogos); });
    salvarSessao(); desenharPresenca();
  });
  $("btNovoDaqui").addEventListener("click", () => abrirFormulario(null));
  if ($("btVerDia")) $("btVerDia").addEventListener("click", abrirDia);
  if ($("btIrProximo")) $("btIrProximo").addEventListener("click", pedirProximoJogo);
}

// O dia inteiro numa tela: quantos jogos cada um fez, quem esta esperando e
// quem ja fez dupla com quem.
function abrirDia() {
  const lista = partidasDoDia(), jogos = lista.map(paraRodizio);
  const envolvidos = new Set(sessao.presentes.concat(jogos.flatMap((j) => j.participantes)));
  const pessoas = jogadores.filter((j) => envolvidos.has(j.id)).sort((a, b) =>
    Rodizio.jogosDe(a.id, jogos) - Rodizio.jogosDe(b.id, jogos) || curto(a.id).localeCompare(curto(b.id)));
  const linha = (j) => {
    const n = Rodizio.jogosDe(j.id, jogos), presente = sessao.presentes.includes(j.id);
    const espera = presente ? Rodizio.esperaDe(j.id, jogos, sessao) : 0;
    return `<tr${presente ? "" : ' style="opacity:.5"'}>
      <th scope="row"><div>${avatarHtml(j, 38)}<span>${esc(curto(j.id))}
        <div class="mini"${!n || espera > 1 ? ' style="color:var(--ambar)"' : ""}>${textoDeJogos(n)}${espera ? "  .  " + t("espera_curta") + " " + espera : ""}</div></span></div></th>
      ${pessoas.map((o) => {
        if (o.id === j.id) return "<td></td>";
        const v = Rodizio.vezesJuntos(j.id, o.id, jogos);
        return `<td class="caixa${v >= 3 ? " muito" : v ? "" : " zero"}">${v || "-"}</td>`;
      }).join("")}</tr>`;
  };
  $("corpoDia").innerHTML = pessoas.length ? `
    <div style="overflow-x:auto"><table class="dia">
      <caption>${t("juntos")}</caption>
      <tr><td></td>${pessoas.map((j) => `<th scope="col">${esc(curto(j.id))}</th>`).join("")}</tr>
      ${pessoas.map(linha).join("")}</table></div>
    <ol class="jogosDia">${lista.map((p) => { const s = stats(p);
      return `<li>${esc(nomeDuplaDe(p, ESQ))} <b>${s.pontosEsquerda} x ${s.pontosDireita}</b> ${esc(nomeDuplaDe(p, DIR))}${p.completa ? "" : ` <span class="mini">${t("incompleta")}</span>`}</li>`; }).join("")}</ol>`
    : `<p class="vazio">${t("sem_jogos_hoje")}</p>`;
  $("btDiaProximo").textContent = t("proximo_jogo");
  $("btDiaProximo").style.display = presentesValidos().length >= 4 ? "" : "none";
  abrir("telaDia");
}

// No primeiro uso de cada dia a lista comeca vazia e a tela abre sozinha.
function verificarDia() {
  const hoje = diaDeJogo(Date.now());
  if (sessao.dia === hoje) return;
  sessao = sessaoNova(hoje, sessao.presentes.length ? sessao.presentes : sessao.ultimaPresenca);
  salvarSessao();
  if (jogadores.length >= 4 && !emAndamento()) { fechar("telaResultado"); abrirPresenca(); }
}

// ---------- historico, ranking e saidas ----------
const mesmoDia = (a, b) => {
  const x = new Date(a), y = new Date(b);
  return x.getFullYear() === y.getFullYear() && x.getMonth() === y.getMonth() &&
         x.getDate() === y.getDate();
};
const partidasDeHoje = () => partidas.filter((p) => mesmoDia(p.inicio, Date.now()));
const dataTexto = (ms) => new Date(ms).toLocaleString(P.idiomaUi === "pt" ? "pt-BR" : "en-US",
  { day:"2-digit", month:"2-digit", year:"numeric", hour:"2-digit", minute:"2-digit" });

const nomeDuplaDe = (p, lado) => {
  const d = lado === ESQ ? p.duplaEsq : p.duplaDir;
  return nomeDupla(d) || t(lado === ESQ ? "esquerda" : "direita");
};

function resumoJogador(lista, id) {
  let jogos = 0, vit = 0, feitos = 0, sofridos = 0;
  const conta = {}, ganhos = {};
  lista.filter((p) => p.completa).forEach((p) => {
    const todos = (p.escalacoes || []).flatMap((e) => e.esq.concat(e.dir))
      .concat(p.duplaEsq, p.duplaDir).filter(Boolean);
    if (!todos.includes(id)) return;
    const lado = p.duplaEsq.includes(id) ||
      (p.escalacoes || []).some((e) => e.esq.includes(id)) ? ESQ : DIR;
    jogos++;
    const s = stats(p);
    const venceuEsq = s.pontosEsquerda > s.pontosDireita;
    const venceu = (lado === ESQ && venceuEsq) || (lado === DIR && !venceuEsq);
    if (venceu) vit++;
    if (lado === ESQ) { feitos += s.pontosEsquerda; sofridos += s.pontosDireita; }
    else { feitos += s.pontosDireita; sofridos += s.pontosEsquerda; }
    const minha = lado === ESQ ? p.duplaEsq : p.duplaDir;
    minha.filter((x) => x && x !== id).forEach((parc) => {
      conta[parc] = (conta[parc] || 0) + 1;
      if (venceu) ganhos[parc] = (ganhos[parc] || 0) + 1;
    });
  });
  const maisFreq = Object.entries(conta).sort((a, b) => b[1] - a[1])[0];
  return { id, jogos, vitorias: vit, derrotas: jogos - vit,
           aproveitamento: jogos ? Math.round((vit * 100) / jogos) : 0,
           saldo: feitos - sofridos,
           parceiro: maisFreq ? maisFreq[0] : null, vezes: maisFreq ? maisFreq[1] : 0 };
}

const ranking = (lista) => jogadores.map((j) => resumoJogador(lista, j.id))
  .filter((r) => r.jogos > 0)
  .sort((a, b) => b.aproveitamento - a.aproveitamento || b.saldo - a.saldo || b.jogos - a.jogos);

let rankingHoje = true;
function desenharRanking() {
  const lista = rankingHoje ? partidasDeHoje() : partidas;
  const r = ranking(lista);
  $("btHoje").className = "bt" + (rankingHoje ? " ativo" : "");
  $("btSempre").className = "bt" + (rankingHoje ? "" : " ativo");
  $("listaRanking").innerHTML = r.length ? r.map((x, i) => {
    const j = acharJogador(x.id); if (!j) return "";
    const parc = x.parceiro ? curto(x.parceiro) : null;
    return `<div class="linha">
      <b style="width:30px;color:${i < 3 ? "var(--verde)" : "var(--cinza)"};font-family:monospace">${i+1}</b>
      ${avatarHtml(j)}
      <span style="flex:1"><div>${j.nome}</div>
      ${parc ? `<div class="mini">${parc} (${x.vezes})</div>` : ""}</span>
      <span style="text-align:right">
        <div class="mini">${x.vitorias}${t("vitorias")} . ${x.derrotas}${t("derrotas")}
        . ${t("saldo")} ${x.saldo >= 0 ? "+" : ""}${x.saldo}</div>
        <div style="color:var(--verde);font-size:20px;font-family:monospace">${x.aproveitamento}%</div>
      </span></div>`;
  }).join("") : `<p class="vazio">${rankingHoje ? t("sem_jogos_hoje") : t("sem_dados")}</p>`;
}

function desenharHistorico() {
  const ordenadas = partidas.slice().sort((a, b) => b.inicio - a.inicio);
  $("listaHistorico").innerHTML = ordenadas.length ? ordenadas.map((p) => {
    const s = stats(p);
    return `<button class="linha" data-partida="${p.id}">
      <span style="flex:1"><div>${nomeDuplaDe(p, ESQ)}  x  ${nomeDuplaDe(p, DIR)}</div>
      <div class="mini">${dataTexto(p.inicio)}${p.completa ? "" : "  .  " + t("incompleta")}</div></span>
      <b style="color:var(--verde);font-family:monospace;font-size:19px">${s.pontosEsquerda} x ${s.pontosDireita}</b>
    </button>`;
  }).join("") : `<p class="vazio">${t("sem_partidas")}</p>`;
  $("listaHistorico").querySelectorAll("[data-partida]").forEach((b) =>
    b.addEventListener("click", () => {
      const p = partidas.find((x) => x.id === b.dataset.partida);
      if (p) mostrarResultado(p, false);
    }));
}

let partidaExibida = null;
function mostrarResultado(p, recemEncerrada) {
  partidaExibida = p;
  const s = stats(p);
  const dur = p.fim ? Math.max(0, Math.round((p.fim - p.inicio) / 60000)) : null;
  const linha = (r, v) => `<div style="display:flex;justify-content:space-between;padding:4px 0">
    <span style="color:var(--cinza);font-size:14px">${r}</span>
    <span style="font-family:monospace;font-size:14px">${v}</span></div>`;
  $("tResultado").textContent = p.completa ? t("fim_game") : t("resultado");
  $("corpoResultado").innerHTML = `
    <div style="display:flex;justify-content:space-around;text-align:center;margin-bottom:14px">
      <div><div style="color:${s.pontosEsquerda>s.pontosDireita?"var(--verde)":"var(--cinza)"}">${nomeDuplaDe(p,ESQ)}</div>
        <div style="font-size:52px;font-family:monospace">${s.pontosEsquerda}</div></div>
      <div><div style="color:${s.pontosDireita>s.pontosEsquerda?"var(--verde)":"var(--cinza)"}">${nomeDuplaDe(p,DIR)}</div>
        <div style="font-size:52px;font-family:monospace">${s.pontosDireita}</div></div>
    </div>
    ${dur !== null ? linha(t("duracao"), dur + " " + t("minutos")) : ""}
    ${linha(t("rallies"), s.totalRallies)}
    ${linha(t("rallies_ganhos"), `${s.ralliesEsquerda}  x  ${s.ralliesDireita}`)}
    ${linha(t("rallies_recebendo"), `${s.ralliesRecebendoEsquerda}  x  ${s.ralliesRecebendoDireita}`)}
    ${linha(t("turnos_secos"), `${s.turnosSecosEsquerda}  x  ${s.turnosSecosDireita}`)}
    ${linha(t("maior_sequencia"), `${s.maiorSequenciaEsquerda}  x  ${s.maiorSequenciaDireita}`)}
    ${linha(t("viradas"), s.viradas)}`;
  $("telaResultado").classList.toggle("comProximo", recemEncerrada);
  if (recemEncerrada) desenharProximoNoFim();
  abrir("telaResultado");
}

// O proximo jogo vem primeiro e maior: e o que o grupo quer saber assim que o
// game acaba. As estatisticas ficam ao lado.
function desenharProximoNoFim() {
  const f = opcoes[opcaoAtual];
  const dupla = (ids) => `<div class="duplaProxima">${ids.map((id) =>
    `<div>${avatarHtml(acharJogador(id), 84)}<span>${esc(curto(id))}</span></div>`).join("")}</div>`;
  const fora = f ? presentesValidos().filter((id) => !f.esq.concat(f.dir).includes(id)) : [];
  $("painelProximo").innerHTML = `<h2>${t("proximo_jogo")}</h2>` +
    (f ? `${dupla(f.esq)}<div style="color:var(--cinza);margin:8px 0">${t("contra")}</div>${dupla(f.dir)}
          ${fora.length ? `<div class="mini" style="letter-spacing:1.5px;margin-top:16px">${t("fora")}</div>
            <div style="font-size:19px">${fora.map((id) => esc(curto(id))).join(", ")}</div>` : ""}`
       : `<p>${t("precisa_quatro")}</p>`) +
    `<div class="acoes"><button class="bt ativo" id="btNovoAposGame">${t(f ? "comecar" : "novo_game")}</button></div>
     <div class="acoes">${opcoes.length > 1 ? `<button class="bt" id="btOutraNoFim">${t("outra")}</button>` : ""}
     <button class="bt" id="btPresencaNoFim">${t("quem_esta")}</button></div>`;
  $("btNovoAposGame").addEventListener("click", () => {
    // sem recalcular: comeca o jogo que acabou de ser mostrado e falado
    fechar("telaResultado"); usarSugestao(); desenharProximo(); abrir("telaNovoJogo");
  });
  if ($("btOutraNoFim")) $("btOutraNoFim").addEventListener("click", () => { outraSugestao(); desenharProximoNoFim(); });
  $("btPresencaNoFim").addEventListener("click", () => { fechar("telaResultado"); abrirPresenca(); });
}

function emailsDe(lista) {
  const ids = new Set();
  lista.forEach((p) => p.duplaEsq.concat(p.duplaDir).filter(Boolean).forEach((i) => ids.add(i)));
  return [...ids].map((i) => (acharJogador(i) || {}).email).filter((e) => e && e.includes("@"));
}

function abrirEmail(assunto, corpo, destinos) {
  if (!destinos.length) { alert(t("sem_email")); return; }
  const url = `mailto:${destinos.join(",")}?subject=${encodeURIComponent(assunto)}&body=${encodeURIComponent(corpo)}`;
  window.location.href = url;
}

function corpoDaPartida(p) {
  const pt = P.idiomaUi === "pt", s = stats(p);
  const L = [];
  L.push(pt ? "Resumo do jogo" : "Game summary", "", dataTexto(p.inicio));
  if (p.fim) L.push((pt ? "Duracao: " : "Duration: ") + Math.round((p.fim - p.inicio)/60000) + " min");
  L.push("", `${nomeDuplaDe(p,ESQ)}  ${s.pontosEsquerda}`, `${nomeDuplaDe(p,DIR)}  ${s.pontosDireita}`, "");
  L.push(pt ? "Numeros da partida" : "Match numbers");
  L.push(`${t("rallies")}: ${s.totalRallies}`);
  L.push(`${t("rallies_ganhos")}: ${s.ralliesEsquerda} x ${s.ralliesDireita}`);
  L.push(`${t("rallies_recebendo")}: ${s.ralliesRecebendoEsquerda} x ${s.ralliesRecebendoDireita}`);
  L.push(`${t("turnos_secos")}: ${s.turnosSecosEsquerda} x ${s.turnosSecosDireita}`);
  L.push(`${t("maior_sequencia")}: ${s.maiorSequenciaEsquerda} x ${s.maiorSequenciaDireita}`);
  L.push(`${t("viradas")}: ${s.viradas}`);
  return L.join("\n");
}

function corpoDaSessao(lista) {
  const pt = P.idiomaUi === "pt", L = [];
  L.push(pt ? "Resumo da noite" : "Session summary", "", dataTexto(lista[0].inicio));
  L.push((pt ? "Partidas: " : "Games played: ") + lista.length, "");
  L.push(pt ? "Resultados" : "Results");
  lista.slice().sort((a,b) => a.inicio - b.inicio).forEach((p) => {
    const s = stats(p);
    L.push(`${nomeDuplaDe(p,ESQ)} ${s.pontosEsquerda}  x  ${s.pontosDireita} ${nomeDuplaDe(p,DIR)}`);
  });
  const r = ranking(lista);
  if (r.length) {
    L.push("", pt ? "Ranking do dia" : "Standings");
    r.forEach((x, i) => L.push(`${i+1}. ${curto(x.id)}  ${x.vitorias}${t("vitorias")} ${x.derrotas}${t("derrotas")}  ${x.aproveitamento}%  ${t("saldo")} ${x.saldo>=0?"+":""}${x.saldo}`));
  }
  return L.join("\n");
}

function baixar(nome, conteudo, tipo) {
  const blob = new Blob([conteudo], { type: tipo });
  const a = document.createElement("a");
  a.href = URL.createObjectURL(blob);
  a.download = nome;
  document.body.appendChild(a); a.click();
  setTimeout(() => { URL.revokeObjectURL(a.href); a.remove(); }, 1000);
}

function exportarCsv() {
  const linhas = ["data,esquerda,direita,pontos_esq,pontos_dir,completa,rallies,recebendo_esq,recebendo_dir,secos_esq,secos_dir,seq_esq,seq_dir,viradas"];
  partidas.slice().sort((a,b) => a.inicio - b.inicio).forEach((p) => {
    const s = stats(p);
    const esc = (x) => (String(x).includes(",") ? `"${x}"` : x);
    linhas.push([new Date(p.inicio).toISOString(), esc(nomeDuplaDe(p,ESQ)), esc(nomeDuplaDe(p,DIR)),
      s.pontosEsquerda, s.pontosDireita, p.completa ? "sim" : "nao", s.totalRallies,
      s.ralliesRecebendoEsquerda, s.ralliesRecebendoDireita, s.turnosSecosEsquerda,
      s.turnosSecosDireita, s.maiorSequenciaEsquerda, s.maiorSequenciaDireita, s.viradas].join(","));
  });
  baixar("pickleball.csv", linhas.join("\n"), "text/csv");
}

// ---------- manual ----------
const MANUAL = {
  en: [
    ["In short", [
      "The screen shows the score and calls it out loud. Tap the side that won the rally.",
      "Never think about the rules: serve changes, second server and side outs are handled for you.",
      "Everything is stored on this device. No account, no cloud, no internet needed after the first load."]],
    ["Starting a game", [
      "Tap the gear at the bottom right, then New game. The next four are already filled in.",
      "To change someone, tap one person and then the other: they swap, whether they are on court or sitting out. No need to clear anything first.",
      "The top slot of each team is whoever starts on the right, and that is who serves first.",
      "Tap who serves first and the game starts. Until then the game on court is not touched.",
      "Games go to 11, win by 2, traditional doubles: only the serving team scores."]],
    ["Scoring", [
      "Tap either half of the screen. Undo is in the footer.",
      "A Bluetooth clicker paired to this device also works: arrow or page keys score, Enter undoes.",
      "Tap the status text in the footer to lock the screen against accidental touches."]],
    ["Reading the screen", [
      "Each half of the screen is one team's side, and each player sits in the service court they are in.",
      "The server is the big photo with the green ring and the 1 or 2 on it. The receiver has a white ring. They are always diagonal.",
      "After each point the ball flies from the server to the receiver, then rests with the server.",
      "Amber instead of green means game point: this point ends the game.",
      "If the wrong person shows as serving, press and hold their photo: the two partners swap places.",
      "The three small numbers are the official call: server score, receiver score, server number."]],
    ["Voice", [
      "Tap EN or PT in the footer to switch the voice language.",
      "The new server's name is announced whenever the serve changes hands.",
      "Undo says the score that counts again. At the end it says who won.",
      "Tap the small call at the bottom to repeat the last announcement.",
      "On iPhone and iPad the voice only starts after your first tap on the screen.",
      "Gear, then Voice, to pick which voice speaks and how fast. The list shows whatever voices this device has installed."]],
    ["Players and rotation", [
      "Gear, then Players. Only the full name is required. Photo and email are optional.",
      "The first time you open the app each day it asks who is here. Tap the photos, or Same as last time. Four people are enough to start.",
      "When a game ends, the next one is already on the screen and the voice says it: who plays, against whom, and who sits out.",
      "Whoever played least today plays next. Among those tied, it picks the pairs that repeated the least.",
      "Another suggestion changes the pairs without taking anyone's turn.",
      "Someone arrived late or left? Open Who is here today and tap the photo. A late arrival joins level with whoever played least.",
      "Today's games shows how many each person played, who has not played, and how many times each two were partners.",
      "A game stopped before 8 points in total does not count as played."]],
    ["After playing", [
      "Every finished game is saved by itself.",
      "Leaderboard shows standings by player, today or all time.",
      "Email today's summary sends one message at the end with every result and the standings."]],
    ["Important", [
      "Add this page to your home screen. On iPhone and iPad, Safari may erase the data of sites not added to the home screen after a few weeks of no use.",
      "Use Backup regularly and keep the file somewhere safe.",
      "The Galaxy Watch remote only works with the Android version, not with this one."]]
  ],
  pt: [
    ["Em resumo", [
      "A tela mostra o placar e fala em voz alta. Toque na dupla que ganhou o rally.",
      "Nunca pense na regra: troca de sacador, segundo sacador e troca de saque sao automaticos.",
      "Tudo fica guardado neste aparelho. Sem conta, sem nuvem, sem internet depois da primeira abertura."]],
    ["Comecar um jogo", [
      "Toque na engrenagem no canto inferior direito e escolha Novo game. Os quatro proximos ja aparecem preenchidos.",
      "Para mudar alguem, toque em uma pessoa e depois na outra: as duas trocam, esteja ela na quadra ou de fora. Nao precisa limpar nada antes.",
      "A vaga de cima de cada dupla e quem comeca na direita, e e quem saca primeiro.",
      "Toque em quem saca primeiro e o jogo comeca. Ate la, o jogo que esta em quadra nao muda.",
      "Game ate 11, com vantagem de 2, no formato tradicional: so pontua quem saca."]],
    ["Marcar ponto", [
      "Toque em qualquer metade da tela. O desfazer fica no rodape.",
      "Um controle Bluetooth pareado tambem funciona: setas ou teclas de pagina marcam ponto, Enter desfaz.",
      "Toque no texto de status no rodape para travar a tela contra toque acidental."]],
    ["Ler a tela", [
      "Cada metade da tela e o lado de uma dupla, e cada jogador aparece na quadra de saque em que esta.",
      "Quem saca e a foto grande com anel verde e o 1 ou 2 em cima. Quem recebe tem anel branco. Os dois sempre ficam na diagonal.",
      "A cada ponto a bola voa de quem saca ate quem recebe e depois fica com quem saca.",
      "Ambar no lugar do verde e ponto de jogo: este ponto encerra o game.",
      "Se a pessoa errada aparecer sacando, segure o dedo na foto dela: os dois parceiros trocam de lugar.",
      "Os tres numeros pequenos sao a chamada oficial: pontos de quem saca, de quem recebe e o numero do sacador."]],
    ["Voz", [
      "Toque em EN ou PT no rodape para trocar o idioma da voz.",
      "O nome de quem assume o saque e anunciado sempre que o saque muda de dupla.",
      "O desfazer fala o placar que voltou a valer. No fim, a voz diz quem ganhou.",
      "Toque na chamada pequena do rodape para repetir o ultimo anuncio.",
      "No iPhone e no iPad a voz so comeca depois do seu primeiro toque na tela.",
      "Engrenagem e depois Voz, para escolher qual voz fala e a velocidade. A lista mostra as vozes instaladas neste aparelho."]],
    ["Jogadores e rodizio", [
      "Engrenagem e depois Jogadores. So o nome completo e obrigatorio. Foto e e-mail sao opcionais.",
      "Na primeira vez que o aplicativo abre no dia, ele pergunta quem esta aqui. Toque nas fotos, ou em Os mesmos da ultima vez. Com quatro pessoas ja da para comecar.",
      "Quando um jogo acaba, o proximo ja esta na tela e a voz avisa: quem joga, contra quem, e quem fica de fora.",
      "Joga quem jogou menos hoje. Entre os empatados, entram as duplas que menos se repetiram.",
      "Outra sugestao muda as duplas sem tirar a vez de ninguem.",
      "Alguem chegou depois ou foi embora? Abra Quem esta aqui hoje e toque na foto. Quem chega tarde entra empatado com quem jogou menos.",
      "Jogos de hoje mostra quantos jogos cada um fez, quem ainda nao jogou, e quantas vezes cada dois foram dupla.",
      "Jogo interrompido antes de 8 pontos somados nao conta como jogado."]],
    ["Depois de jogar", [
      "Toda partida encerrada e salva sozinha.",
      "O ranking mostra a classificacao por jogador, de hoje ou de sempre.",
      "Enviar o resumo de hoje manda uma mensagem so no fim, com todos os resultados e o ranking."]],
    ["Importante", [
      "Adicione esta pagina a tela de inicio. No iPhone e no iPad, o Safari pode apagar os dados de sites que nao estao na tela de inicio depois de algumas semanas sem uso.",
      "Use o backup com frequencia e guarde o arquivo num lugar seguro.",
      "O controle pelo Galaxy Watch funciona apenas na versao Android, nao nesta."]]
  ]
};

function desenharManual() {
  $("corpoManual").innerHTML = (MANUAL[P.idiomaUi] || MANUAL.en)
    .map(([titulo, itens]) => `<h3>${titulo}</h3><ul>${itens.map((i) => `<li>${i}</li>`).join("")}</ul>`)
    .join("");
}

// ---------- tela de voz ----------
let idiomaVozEditando = null;

function desenharVozes() {
  const idioma = idiomaVozEditando || P.idiomaVoz;
  $("abaEn").className = "bt" + (idioma === "en" ? " ativo" : "");
  $("abaPt").className = "bt" + (idioma === "pt" ? " ativo" : "");

  const lista = vozesDoIdioma(idioma);
  const salva = idioma === "pt" ? P.vozPt : P.vozEn;
  const atualEscolhida = vozEscolhida(idioma);

  if (!lista.length) {
    $("listaVozes").innerHTML = `<p class="vazio">${t("sem_vozes")}</p>`;
  } else {
    $("listaVozes").innerHTML = lista.map((v) => {
      const marcada = atualEscolhida && v.name === atualEscolhida.name;
      return `<button class="linha" data-voz="${v.name}">
        <span style="width:18px;height:18px;flex:none;border-radius:50%;
          border:2px solid ${marcada ? "var(--verde)" : "var(--borda)"};
          background:${marcada ? "var(--verde)" : "transparent"}"></span>
        <span style="flex:1"><div>${v.name}</div>
        <div class="mini">${v.lang}${ehSugerida(v.name, idioma) ? "  .  " + t("sugerida") : ""}</div></span>
      </button>`;
    }).join("");
    $("listaVozes").querySelectorAll("[data-voz]").forEach((b) =>
      b.addEventListener("click", () => {
        if (idioma === "pt") P.vozPt = b.dataset.voz; else P.vozEn = b.dataset.voz;
        gravar(CHAVES.prefs, P);
        desenharVozes();
        P.idiomaVoz = idioma; desenhar();
        falarAgora(idioma === "pt" ? "4, 2, 1, saque de Jeff" : "4, 2, 1, Jeff to serve");
      }));
  }

  $("tVoz").textContent = t("voz");
  $("tVelocidade").textContent = t("velocidade");
  $("btTestarVoz").textContent = t("testar");
  $("valorVelocidade").textContent = (P.velocidade || 1.3).toFixed(2);
  $("velocidade").value = P.velocidade || 1.3;
}

function abrirVoz() {
  idiomaVozEditando = P.idiomaVoz;
  liberarVoz();
  desenharVozes();
  abrir("telaVoz");
}

// ---------- backup ----------
function exportarBackup() {
  const pacote = { versao: 1, quando: Date.now(), jogadores, partidas, rodizio: sessao, prefs: P };
  const carimbo = new Date().toISOString().slice(0, 16).replace(/[:T]/g, "");
  baixar(`pickleball-backup-${carimbo}.json`, JSON.stringify(pacote), "application/json");
}

$("arquivoBackup").addEventListener("change", (ev) => {
  const arquivo = ev.target.files && ev.target.files[0];
  if (!arquivo) return;
  const leitor = new FileReader();
  leitor.onload = () => {
    try {
      const d = JSON.parse(leitor.result);
      if (!d || !Array.isArray(d.jogadores)) throw new Error("formato");
      jogadores = d.jogadores;
      partidas = Array.isArray(d.partidas) ? d.partidas : [];
      sessao = lerSessao(d.rodizio);
      if (d.prefs) P = { ...P, ...d.prefs };
      salvarTudo();
      $("avisoBackup").textContent = t("backup_ok");
      traduzirTelas(); listarJogadores(); desenhar();
    } catch (e) {
      $("avisoBackup").textContent = t("backup_erro");
    }
  };
  leitor.readAsText(arquivo);
  ev.target.value = "";
});

// ---------- eventos ----------
// Toque em qualquer metade marca o ponto daquela dupla. Toque longo numa foto
// troca os parceiros daquela dupla, para quando alguem diz "nao sou eu que saco".
let pressaoLonga = null, foiLongo = false;
$("palco").addEventListener("pointerdown", (ev) => {
  foiLongo = false;
  const g = naGrade(ev);
  clearTimeout(pressaoLonga);
  pressaoLonga = setTimeout(() => {
    const e = estado(), q = montarQuadra(e);
    const v = q.vagas.find((x) => Math.hypot(g.x - x.x, g.y - x.y) <= diametroDe(x, q, e) / 2 + 24);
    if (!v) return;
    foiLongo = true;
    if (navigator.vibrate) navigator.vibrate(30);
    trocarParceiros(v.lado);
  }, 550);
});
["pointerup", "pointercancel", "pointerleave"].forEach((tipo) =>
  $("palco").addEventListener(tipo, () => clearTimeout(pressaoLonga)));
$("palco").addEventListener("contextmenu", (ev) => ev.preventDefault());
$("palco").addEventListener("click", (ev) => {
  if (foiLongo) { foiLongo = false; return; }
  if (P.travado) return;
  marcarPonto(naGrade(ev).x < PALCO_L / 2 ? ESQ : DIR);
});
$("btDesfazer").addEventListener("click", desfazer);
$("chamada").addEventListener("click", () => { liberarVoz(); falarAgora(ultimaFala); });
$("estadoTrava").addEventListener("click", () => { P.travado = !P.travado; gravar(CHAVES.prefs, P); desenhar(); });
$("btIdiomaVoz").addEventListener("click", () => {
  P.idiomaVoz = P.idiomaVoz === "en" ? "pt" : "en"; gravar(CHAVES.prefs, P); desenhar();
});
$("btMenu").addEventListener("click", () => abrir("telaMenu"));

$("mNovoJogo").addEventListener("click", pedirProximoJogo);
$("mInverter").addEventListener("click", () => { inverterLados(); fechar("telaMenu"); });
$("mSubstituir").addEventListener("click", () => { fechar("telaMenu"); abrirSubstituicao(); });
$("mCorrigir").addEventListener("click", () => { fechar("telaMenu"); abrirCorrecao(); });
$("mPresenca").addEventListener("click", () => { fechar("telaMenu"); abrirPresenca(); });
$("mDia").addEventListener("click", () => { fechar("telaMenu"); abrirDia(); });
$("btDiaProximo").addEventListener("click", pedirProximoJogo);
$("mJogadores").addEventListener("click", () => { fechar("telaMenu"); listarJogadores(); abrir("telaJogadores"); });
$("mHistorico").addEventListener("click", () => { fechar("telaMenu"); desenharHistorico(); abrir("telaHistorico"); });
$("mRanking").addEventListener("click", () => { fechar("telaMenu"); desenharRanking(); abrir("telaRanking"); });
$("mVoz").addEventListener("click", () => { fechar("telaMenu"); abrirVoz(); });
$("abaEn").addEventListener("click", () => { idiomaVozEditando = "en"; desenharVozes(); });
$("abaPt").addEventListener("click", () => { idiomaVozEditando = "pt"; desenharVozes(); });
$("velocidade").addEventListener("input", (ev) => {
  P.velocidade = parseFloat(ev.target.value);
  $("valorVelocidade").textContent = P.velocidade.toFixed(2);
});
$("velocidade").addEventListener("change", () => { gravar(CHAVES.prefs, P); });
$("btTestarVoz").addEventListener("click", () => {
  const idioma = idiomaVozEditando || P.idiomaVoz;
  const guarda = P.idiomaVoz;
  P.idiomaVoz = idioma;
  falarAgora(idioma === "pt" ? "sáid aut, 4, 2, 1, saque de Jeff, guêimi point"
                             : "side out, 4, 2, 1, Jeff to serve, game point");
  P.idiomaVoz = guarda;
});

$("mBackup").addEventListener("click", () => { fechar("telaMenu"); $("avisoBackup").textContent = ""; abrir("telaBackup"); });
$("mManual").addEventListener("click", () => { fechar("telaMenu"); desenharManual(); abrir("telaManual"); });
$("mIdiomaTela").addEventListener("click", () => {
  P.idiomaUi = P.idiomaUi === "en" ? "pt" : "en";
  gravar(CHAVES.prefs, P); traduzirTelas(); desenhar();
});
$("mSideOut").addEventListener("click", () => {
  P.sideOut = !P.sideOut; gravar(CHAVES.prefs, P); traduzirTelas();
});

$("btNovoJogador").addEventListener("click", () => abrirFormulario(null));
$("comecarEsq").addEventListener("click", () => { novoGame(ESQ); fechar("telaNovoJogo"); });
$("comecarDir").addEventListener("click", () => { novoGame(DIR); fechar("telaNovoJogo"); });
$("btHoje").addEventListener("click", () => { rankingHoje = true; desenharRanking(); });
$("btSempre").addEventListener("click", () => { rankingHoje = false; desenharRanking(); });
$("btExportarBackup").addEventListener("click", exportarBackup);
$("btCsv").addEventListener("click", exportarCsv);
$("btEmailSessao").addEventListener("click", () => {
  const lista = partidasDeHoje();
  if (!lista.length) { alert(t("sem_jogos_hoje")); return; }
  const assunto = (P.idiomaUi === "pt" ? "Resumo da noite de pickleball, " : "Pickleball session summary, ")
    + dataTexto(lista[0].inicio);
  abrirEmail(assunto, corpoDaSessao(lista), emailsDe(lista));
});
$("btEmailPartida").addEventListener("click", () => {
  if (!partidaExibida) return;
  const assunto = (P.idiomaUi === "pt" ? "Placar do jogo: " : "Pickleball result: ")
    + nomeDuplaDe(partidaExibida, ESQ) + " x " + nomeDuplaDe(partidaExibida, DIR);
  abrirEmail(assunto, corpoDaPartida(partidaExibida), emailsDe([partidaExibida]));
});

// Controle Bluetooth: o aparelho o enxerga como teclado, entao basta ouvir teclas.
document.addEventListener("keydown", (ev) => {
  if (document.querySelector(".tela.aberta")) return;
  const k = ev.key;
  if (["ArrowLeft","PageUp","a","A"].includes(k)) { ev.preventDefault(); marcarPonto(ESQ); }
  else if (["ArrowRight","PageDown","d","D"].includes(k)) { ev.preventDefault(); marcarPonto(DIR); }
  else if (["Enter"," ","Backspace"].includes(k)) { ev.preventDefault(); desfazer(); }
});

// Mantem a tela acesa enquanto o jogo acontece.
let travaDeTela = null;
async function manterAcesa() {
  try { if ("wakeLock" in navigator) travaDeTela = await navigator.wakeLock.request("screen"); }
  catch (e) {}
}
document.addEventListener("visibilitychange", () => {
  // o aparelho costuma ficar com a pagina aberta de um dia para o outro
  if (document.visibilityState === "visible") { manterAcesa(); verificarDia(); }
});
document.body.addEventListener("click", () => { liberarVoz(); manterAcesa(); }, { once: true });

if ("serviceWorker" in navigator) {
  window.addEventListener("load", () => navigator.serviceWorker.register("sw.js").catch(() => {}));
}

traduzirTelas();
desenhar();
verificarDia();
