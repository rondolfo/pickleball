// Regras do pickleball em duplas tradicional.
// Porte fiel do modulo core do aplicativo Android: mesma logica, mesmos nomes.

const ESQ = "ESQUERDA";
const DIR = "DIREITA";
const oposto = (l) => (l === ESQ ? DIR : ESQ);

const PONTOS_PARA_VENCER = 11;
const VANTAGEM_MINIMA = 2;

function estadoInicial(primeiroSaque = ESQ) {
  return {
    pontosEsquerda: 0,
    pontosDireita: 0,
    sacando: primeiroSaque,
    sacador: 2,
    encerrado: false,
    vencedor: null,
    naDireitaEsquerda: 0,
    naDireitaDireita: 0,
    indiceSacador: 0,
  };
}

const pontosDe = (e, lado) => (lado === ESQ ? e.pontosEsquerda : e.pontosDireita);
const naDireitaDe = (e, lado) => (lado === ESQ ? e.naDireitaEsquerda : e.naDireitaDireita);
const pontosSacador = (e) => pontosDe(e, e.sacando);
const pontosRecebedor = (e) => pontosDe(e, oposto(e.sacando));

// Direita quando quem saca esta na quadra da direita.
const ladoDoSaque = (e) =>
  e.indiceSacador === naDireitaDe(e, e.sacando) ? "direita" : "esquerda";

const chamada = (e) => `${pontosSacador(e)}-${pontosRecebedor(e)}-${e.sacador}`;

const pontoDeJogo = (e) =>
  !e.encerrado &&
  pontosSacador(e) >= PONTOS_PARA_VENCER - 1 &&
  pontosSacador(e) - pontosRecebedor(e) >= VANTAGEM_MINIMA - 1;

// Ponto para quem saca: os parceiros trocam de lado e o mesmo jogador continua.
function pontuar(e) {
  const novo = { ...e };
  if (e.sacando === ESQ) {
    novo.pontosEsquerda += 1;
    novo.naDireitaEsquerda = 1 - e.naDireitaEsquerda;
  } else {
    novo.pontosDireita += 1;
    novo.naDireitaDireita = 1 - e.naDireitaDireita;
  }
  const meus = pontosDe(novo, e.sacando);
  const deles = pontosDe(novo, oposto(e.sacando));
  if (meus >= PONTOS_PARA_VENCER && meus - deles >= VANTAGEM_MINIMA) {
    novo.encerrado = true;
    novo.vencedor = e.sacando;
  }
  return novo;
}

// Sacador 1 perde: a bola vai para o parceiro, ninguem troca de lado.
// Sacador 2 perde: troca de saque, e saca quem estiver na quadra da direita.
function perderSaque(e) {
  if (e.sacador === 1) {
    return { ...e, sacador: 2, indiceSacador: 1 - e.indiceSacador };
  }
  const entrando = oposto(e.sacando);
  return {
    ...e,
    sacando: entrando,
    sacador: 1,
    indiceSacador: naDireitaDe(e, entrando),
  };
}

function aplicar(estado, evento) {
  if (estado.encerrado) return estado;
  return evento.vencedor === estado.sacando ? pontuar(estado) : perderSaque(estado);
}

// Estado de uma correcao manual. O lado de cada jogador vem do placar: um
// parceiro so troca de lado quando a propria dupla pontua sacando, entao quem
// comecou na direita esta na direita sempre que o placar da dupla e par.
// O que o placar nao diz e quem esta com a bola, e isso vem de fora.
function estadoCorrigido(pontosEsquerda, pontosDireita, sacando, sacador, indiceSacador) {
  return {
    pontosEsquerda, pontosDireita, sacando, sacador,
    encerrado: false, vencedor: null,
    naDireitaEsquerda: pontosEsquerda % 2,
    naDireitaDireita: pontosDireita % 2,
    indiceSacador,
  };
}

// O estado nunca e editado: e sempre recalculado a partir do log.
function derivarDe(eventos, base) {
  return eventos.reduce((acc, ev) => aplicar(acc, ev), base);
}

function derivar(eventos, primeiroSaque = ESQ) {
  return derivarDe(eventos, estadoInicial(primeiroSaque));
}

// Estatisticas da partida, derivadas do mesmo log.
function analisar(eventos, base) {
  let estado = base;
  let rEsq = 0, rDir = 0, recEsq = 0, recDir = 0;
  let secEsq = 0, secDir = 0, seqEsq = 0, seqDir = 0;
  let maiorEsq = 0, maiorDir = 0, viradas = 0;
  let noTurno = 0, liderAnterior = null;

  for (const evento of eventos) {
    const sacandoAntes = estado.sacando;
    if (evento.vencedor === ESQ) rEsq++; else rDir++;
    if (evento.vencedor !== sacandoAntes) {
      if (evento.vencedor === ESQ) recEsq++; else recDir++;
    }

    const depois = aplicar(estado, evento);
    const pontuou = pontosDe(depois, sacandoAntes) > pontosDe(estado, sacandoAntes);

    if (pontuou) {
      noTurno++;
      if (sacandoAntes === ESQ) {
        seqEsq++; seqDir = 0;
        if (seqEsq > maiorEsq) maiorEsq = seqEsq;
      } else {
        seqDir++; seqEsq = 0;
        if (seqDir > maiorDir) maiorDir = seqDir;
      }
    }

    if (depois.sacando !== sacandoAntes) {
      if (noTurno === 0) {
        if (sacandoAntes === ESQ) secEsq++; else secDir++;
      }
      noTurno = 0;
    }

    let lider = null;
    if (depois.pontosEsquerda > depois.pontosDireita) lider = ESQ;
    else if (depois.pontosDireita > depois.pontosEsquerda) lider = DIR;
    if (lider && liderAnterior && lider !== liderAnterior) viradas++;
    if (lider) liderAnterior = lider;

    estado = depois;
  }

  return {
    pontosEsquerda: estado.pontosEsquerda,
    pontosDireita: estado.pontosDireita,
    ralliesEsquerda: rEsq,
    ralliesDireita: rDir,
    ralliesRecebendoEsquerda: recEsq,
    ralliesRecebendoDireita: recDir,
    turnosSecosEsquerda: secEsq,
    turnosSecosDireita: secDir,
    maiorSequenciaEsquerda: maiorEsq,
    maiorSequenciaDireita: maiorDir,
    viradas,
    totalRallies: eventos.length,
  };
}

// ---------- rodizio ----------
// Copia fiel do Rodizio.kt do aplicativo Android. Nao guarda memoria propria:
// tudo sai dos jogos salvos do dia.
//   jogo:   { participantes:[ids], duplas:[[a,b]], confrontos:[[a,b]] }
//   sessao: { dia, presentes, credito, chegada, saida, ultimaPresenca }
const sessaoNova = (dia, ultimaPresenca) => ({
  dia: dia || "", presentes: [], credito: {}, chegada: {}, saida: {},
  ultimaPresenca: ultimaPresenca || [],
});
const chavePar = (a, b) => (a < b ? a + "|" + b : b + "|" + a);

const Rodizio = {
  // Com gente demais para uma quadra, exigir espera de no maximo dois jogos
  // trava os mesmos quatro sempre juntos. A folga cresce com o grupo.
  esperaMaxima: (pessoas) => Math.max(2, Math.floor((pessoas + 1) / 4)),

  jogosDe: (id, jogos) => jogos.filter((j) => j.participantes.includes(id)).length,

  esperaDe(id, jogos, sessao) {
    let ultimo = -1;
    jogos.forEach((j, i) => { if (j.participantes.includes(id)) ultimo = i; });
    return Math.max(0, jogos.length - Math.max(ultimo + 1, sessao.chegada[id] || 0));
  },

  conta: (id, jogos, sessao) => Rodizio.jogosDe(id, jogos) + (sessao.credito[id] || 0),

  vezesJuntos: (a, b, jogos) =>
    jogos.filter((j) => j.duplas.some((d) => chavePar(d[0], d[1]) === chavePar(a, b))).length,

  chegou(sessao, id, jogos) {
    if (sessao.presentes.includes(id)) return sessao;
    const saida = { ...sessao.saida };
    delete saida[id];
    const presentes = sessao.presentes.concat([id]);
    // desmarcou e marcou de novo sem jogo no meio: foi toque errado
    if (sessao.saida[id] === jogos.length && id in sessao.chegada) return { ...sessao, presentes, saida };
    // com menos de quatro marcados nao ha com quem comparar
    const menor = sessao.presentes.length < 4 ? 0
      : Math.min(...sessao.presentes.map((p) => Rodizio.conta(p, jogos, sessao)));
    const credito = Math.max(sessao.credito[id] || 0, menor - Rodizio.jogosDe(id, jogos), 0);
    return { ...sessao, presentes, saida,
      credito: { ...sessao.credito, [id]: credito },
      chegada: { ...sessao.chegada, [id]: jogos.length } };
  },

  saiu: (sessao, id, jogos) => ({ ...sessao,
    presentes: sessao.presentes.filter((x) => x !== id),
    saida: { ...sessao.saida, [id]: jogos.length } }),

  // Todas as formacoes boas para o proximo jogo, da melhor para a pior. Todas
  // respeitam quem tem direito de jogar, entao pedir outra nao tira a vez de
  // ninguem. O sorteio e fixo para o mesmo momento do dia.
  sugestoes(sessao, jogos) {
    const presentes = [...new Set(sessao.presentes)];
    if (presentes.length < 4) return [];
    let semente = 7;
    for (const c of sessao.dia + "#" + jogos.length) semente = (Math.imul(semente, 31) + c.charCodeAt(0)) | 0;
    const sorte = () => {
      semente = (semente + 0x6D2B79F5) | 0;
      let x = Math.imul(semente ^ (semente >>> 15), 1 | semente);
      x = (x + Math.imul(x ^ (x >>> 7), 61 | x)) ^ x;
      return ((x ^ (x >>> 14)) >>> 0) / 4294967296;
    };
    const sorteado = {}, contas = {}, esperas = {};
    presentes.slice().sort().forEach((id) => {
      sorteado[id] = sorte();
      contas[id] = Rodizio.conta(id, jogos, sessao);
      esperas[id] = Rodizio.esperaDe(id, jogos, sessao);
    });
    const ordem = presentes.slice().sort((a, b) =>
      contas[a] - contas[b] || esperas[b] - esperas[a] || sorteado[a] - sorteado[b]);

    const urgentes = ordem.filter((id) => esperas[id] >= Rodizio.esperaMaxima(presentes.length));
    const limite = contas[ordem[3]];
    const certos = urgentes
      .concat(ordem.filter((id) => contas[id] < limite && !urgentes.includes(id))).slice(0, 4);
    const empatados = ordem.filter((id) => !certos.includes(id) && contas[id] <= limite);

    const parceria = {}, rivalidade = {};
    jogos.forEach((j) => {
      j.duplas.forEach(([a, b]) => { const k = chavePar(a, b); parceria[k] = (parceria[k] || 0) + 1; });
      j.confrontos.forEach(([a, b]) => { const k = chavePar(a, b); rivalidade[k] = (rivalidade[k] || 0) + 1; });
    });
    const custoDaDupla = ([a, b]) => { const v = parceria[chavePar(a, b)] || 0; return 10 * v * v + 10 * v; };

    const combinacoes = (itens, n) => {
      if (n === 0) return [[]];
      if (itens.length < n) return [];
      const [primeiro, ...resto] = itens;
      return combinacoes(resto, n - 1).map((c) => [primeiro].concat(c)).concat(combinacoes(resto, n));
    };

    const avaliadas = [];
    combinacoes(empatados, 4 - certos.length).forEach((escolhidos) => {
      const q = certos.concat(escolhidos);
      const espera = q.reduce((s, id) => s + esperas[id], 0);
      [[[q[0], q[1]], [q[2], q[3]]], [[q[0], q[2]], [q[1], q[3]]], [[q[0], q[3]], [q[1], q[2]]]]
        .forEach(([esq, dir]) => {
          let rivais = 0;
          esq.forEach((x) => dir.forEach((y) => { rivais += rivalidade[chavePar(x, y)] || 0; }));
          avaliadas.push({ esq, dir, sorte: sorte(),
            custo: custoDaDupla(esq) + custoDaDupla(dir) + rivais - 3 * espera });
        });
    });
    return avaliadas.sort((a, b) => a.custo - b.custo || a.sorte - b.sorte)
      .slice(0, 12).map(({ esq, dir }) => ({ esq, dir }));
  },
};
