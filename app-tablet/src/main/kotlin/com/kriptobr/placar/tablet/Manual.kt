package com.kriptobr.placar.tablet

/**
 * Manual dentro do aplicativo, nos dois idiomas.
 *
 * Fica aqui e nao em Textos porque e texto corrido, nao rotulo de tela.
 * Acompanha o idioma da interface.
 */
data class SecaoManual(val titulo: String, val itens: List<String>)

object Manual {

    fun secoes(idioma: String): List<SecaoManual> =
        if (idioma == Textos.PT) portugues() else ingles()

    private fun ingles(): List<SecaoManual> = listOf(
        SecaoManual(
            "In short",
            listOf(
                "The tablet shows the score and calls it out loud. The watch is the remote control.",
                "Tap the side that won the rally. Never think about the rules: the app handles serve changes, second server and side outs.",
                "Everything lives on this tablet. No account, no cloud, nothing published anywhere."
            )
        ),
        SecaoManual(
            "Starting a game",
            listOf(
                "Tap the gear at the bottom right, then New game. The next four are already filled in.",
                "To change someone, tap one person and then the other: they swap, whether they are on court or sitting out. No need to clear anything first.",
                "The top slot of each team is whoever starts on the right, and that is who serves first.",
                "Tap who serves first and the game starts. Until then the game on court is not touched.",
                "Games go to 11, win by 2, traditional doubles scoring: only the serving team scores."
            )
        ),
        SecaoManual(
            "Scoring a point",
            listOf(
                "From the watch: tap the team that won the rally. The watch buzzes once on the tap and twice when the tablet confirms.",
                "From the tablet: double tap to unlock, then tap either half. The screen relocks by itself after a few seconds.",
                "From a Bluetooth clicker, once mapped in Test mode.",
                "Undo is on the watch, on the tablet footer, and on the clicker. It rewinds the whole state, not just the number."
            )
        ),
        SecaoManual(
            "Reading the screen",
            listOf(
                "Each half of the screen is one team's side. Each player sits in the service court they are in right now.",
                "The server is the big photo with the green ring and the 1 or 2 on it. The receiver has a white ring. They are always diagonal.",
                "After each point the ball flies from the server to the receiver, then rests with the server.",
                "Amber instead of green means game point: this point ends the game.",
                "If the wrong person shows as serving, press and hold their photo: the two partners swap places and the score stays.",
                "The small three numbers at the bottom are the official call: server score, receiver score, server number."
            )
        ),
        SecaoManual(
            "Voice",
            listOf(
                "The tablet calls the score after every point, with a short delay so an undo never speaks a wrong score.",
                "Tap EN or PT in the footer to switch the voice language instantly.",
                "The name of the new server is announced whenever the serve changes hands.",
                "Undo says the score that counts again. At the end of the game the voice says who won.",
                "Tap the small call at the bottom to repeat the last announcement.",
                "Too slow or too fast? Gear, then Voice speed. Each tap moves to the next speed and speaks a sample.",
                "If a language is missing, install it in Android settings under Text to speech."
            )
        ),
        SecaoManual(
            "Players",
            listOf(
                "Gear, then Players. Full name is the only required field.",
                "Short name is what shows on the big screen during a game.",
                "Email is what puts the person on the summary sent after playing.",
                "Photo is optional, from the camera or the gallery. Without one you get a colored circle with initials."
            )
        ),
        SecaoManual(
            "Who plays next",
            listOf(
                "The first time you open the app each day it asks who is here. Tap the photos, or Same as last time. Four people are enough to start.",
                "When a game ends, the next one is already on the screen and the voice says it: who plays, against whom, and who sits out.",
                "Whoever played least today plays next. Among those tied, it picks the pairs that repeated the least.",
                "Another suggestion changes the pairs without taking anyone's turn.",
                "Someone arrived late or left? Open Who is here today and tap the photo. A late arrival joins level with whoever played least.",
                "Today's games shows how many each person played, who has not played, and how many times each two were partners.",
                "A game stopped before 8 points in total does not count as played."
            )
        ),
        SecaoManual(
            "During a game",
            listOf(
                "Substitute a player: gear, then Substitute. The score does not change and both players count as having played.",
                "Swap sides: gear, then Swap sides, or long press the score line on the watch. Use it whenever you change ends.",
                "Fix the score: gear, then Fix the score. Set both scores, the serving team, the server number and who has the ball. Undo will not go back past a manual correction."
            )
        ),
        SecaoManual(
            "After playing",
            listOf(
                "Every finished game is saved by itself. A game abandoned halfway is kept as unfinished.",
                "Gear, then Leaderboard, for standings by player, today or all time. A player needs 15 games to be ranked; below that they show as a guest, with a dot instead of a position.",
                "Gear, then Season report, for the visual report: ranking, point differential, head to head, partnerships and every game night. Share sends the file to the group.",
                "Email today's summary sends one message at the end of the night with every result and the standings.",
                "Export to CSV opens the whole history in a spreadsheet."
            )
        ),
        SecaoManual(
            "Backup",
            listOf(
                "Gear, then Backup. One file with players, photos, matches and today's list.",
                "Save it somewhere safe once you have entered everyone.",
                "Updating the app never erases data. Uninstalling does."
            )
        ),
        SecaoManual(
            "When something goes wrong",
            listOf(
                "Status dot on the watch: blue is Bluetooth, green is Wi-Fi, amber is no connection.",
                "An amber counter on the watch means points are waiting to be sent. They go through as soon as the link is back.",
                "If the connection never comes up, open Status on the tablet and check what is missing.",
                "Test mode lets you check voice, clicker keys and round trip time before leaving home. Nothing there is saved."
            )
        )
    )

    private fun portugues(): List<SecaoManual> = listOf(
        SecaoManual(
            "Em resumo",
            listOf(
                "O tablet mostra o placar e fala em voz alta. O relogio e o controle remoto.",
                "Toque na dupla que ganhou o rally. Nunca pense na regra: o aplicativo cuida de troca de sacador, segundo sacador e troca de saque.",
                "Tudo fica neste tablet. Sem conta, sem nuvem, sem nada publicado."
            )
        ),
        SecaoManual(
            "Comecar um jogo",
            listOf(
                "Toque na engrenagem no canto inferior direito e escolha Novo game. Os quatro proximos ja aparecem preenchidos.",
                "Para mudar alguem, toque em uma pessoa e depois na outra: as duas trocam, esteja ela na quadra ou de fora. Nao precisa limpar nada antes.",
                "A vaga de cima de cada dupla e quem comeca na direita, e e quem saca primeiro.",
                "Toque em quem saca primeiro e o jogo comeca. Ate la, o jogo que esta em quadra nao muda.",
                "Game ate 11, com vantagem de 2, no formato tradicional: so pontua quem saca."
            )
        ),
        SecaoManual(
            "Marcar ponto",
            listOf(
                "Pelo relogio: toque na dupla que ganhou o rally. Ele vibra uma vez no toque e duas quando o tablet confirma.",
                "Pelo tablet: toque duas vezes para destravar e depois toque na metade da tela. Ele trava sozinho depois de alguns segundos.",
                "Pelo controle Bluetooth, depois de mapear no modo de teste.",
                "O desfazer esta no relogio, no rodape do tablet e no controle. Ele reverte o estado inteiro, nao apenas o numero."
            )
        ),
        SecaoManual(
            "Ler a tela",
            listOf(
                "Cada metade da tela e o lado de uma dupla. Cada jogador aparece na quadra de saque em que esta agora.",
                "Quem saca e a foto grande com anel verde e o 1 ou 2 em cima. Quem recebe tem anel branco. Os dois sempre ficam na diagonal.",
                "A cada ponto a bola voa de quem saca ate quem recebe e depois fica com quem saca.",
                "Ambar no lugar do verde e ponto de jogo: este ponto encerra o game.",
                "Se a pessoa errada aparecer sacando, segure o dedo na foto dela: os dois parceiros trocam de lugar e o placar fica igual.",
                "Os tres numeros pequenos embaixo sao a chamada oficial: pontos de quem saca, pontos de quem recebe, numero do sacador."
            )
        ),
        SecaoManual(
            "Voz",
            listOf(
                "O tablet fala o placar depois de cada ponto, com um atraso curto para que um desfazer nunca chegue a falar placar errado.",
                "Toque em EN ou PT no rodape para trocar o idioma da voz na hora.",
                "O nome de quem assume o saque e anunciado sempre que o saque muda de dupla.",
                "O desfazer fala o placar que voltou a valer. No fim do game, a voz diz quem ganhou.",
                "Toque na chamada pequena do rodape para repetir o ultimo anuncio.",
                "Lenta ou rapida demais? Engrenagem e depois Velocidade da voz. Cada toque passa para a proxima e fala um exemplo.",
                "Se faltar algum idioma, instale nas configuracoes do Android, em conversao de texto em fala."
            )
        ),
        SecaoManual(
            "Jogadores",
            listOf(
                "Engrenagem e depois Jogadores. Nome completo e o unico campo obrigatorio.",
                "Nome curto e o que aparece na tela grande durante o jogo.",
                "E-mail e o que coloca a pessoa no resumo enviado depois de jogar.",
                "Foto e opcional, pela camera ou pela galeria. Sem foto aparece um circulo colorido com as iniciais."
            )
        ),
        SecaoManual(
            "Quem joga a seguir",
            listOf(
                "Na primeira vez que o aplicativo abre no dia, ele pergunta quem esta aqui. Toque nas fotos, ou em Os mesmos da ultima vez. Com quatro pessoas ja da para comecar.",
                "Quando um jogo acaba, o proximo ja esta na tela e a voz avisa: quem joga, contra quem, e quem fica de fora.",
                "Joga quem jogou menos hoje. Entre os empatados, entram as duplas que menos se repetiram.",
                "Outra sugestao muda as duplas sem tirar a vez de ninguem.",
                "Alguem chegou depois ou foi embora? Abra Quem esta aqui hoje e toque na foto. Quem chega tarde entra empatado com quem jogou menos.",
                "Jogos de hoje mostra quantos jogos cada um fez, quem ainda nao jogou, e quantas vezes cada dois foram dupla.",
                "Jogo interrompido antes de 8 pontos somados nao conta como jogado."
            )
        ),
        SecaoManual(
            "Durante o jogo",
            listOf(
                "Substituir jogador: engrenagem e depois Substituir. O placar nao muda e os dois contam como tendo jogado.",
                "Inverter lados: engrenagem e depois Inverter, ou toque longo na linha do placar no relogio. Use sempre que trocarem de ponta.",
                "Corrigir o placar: engrenagem e depois Corrigir. Informe os dois placares, a dupla que saca, o numero do sacador e quem esta com a bola. O desfazer nao volta alem de uma correcao manual."
            )
        ),
        SecaoManual(
            "Depois de jogar",
            listOf(
                "Toda partida encerrada e salva sozinha. Partida abandonada no meio fica marcada como incompleta.",
                "Engrenagem e depois Ranking, para a classificacao por jogador, de hoje ou de sempre. Para entrar na classificacao o jogador precisa de 15 partidas; abaixo disso aparece como visitante, com um ponto no lugar da posicao.",
                "Engrenagem e depois Relatorio da temporada, para o relatorio visual: classificacao, saldo de pontos, confrontos diretos, duplas e todas as noites. Compartilhar envia o arquivo para o grupo.",
                "Enviar o resumo de hoje manda uma mensagem so no fim da noite, com todos os resultados e o ranking.",
                "Exportar em CSV abre o historico inteiro numa planilha."
            )
        ),
        SecaoManual(
            "Backup",
            listOf(
                "Engrenagem e depois Backup. Um arquivo unico com jogadores, fotos, partidas e a lista de hoje.",
                "Guarde num lugar seguro depois de cadastrar todo mundo.",
                "Atualizar o aplicativo nunca apaga os dados. Desinstalar apaga."
            )
        ),
        SecaoManual(
            "Quando algo da errado",
            listOf(
                "Ponto de status no relogio: azul e Bluetooth, verde e Wi-Fi, ambar e sem conexao.",
                "Um contador ambar no relogio significa pontos esperando envio. Eles entram assim que a conexao voltar.",
                "Se a conexao nunca subir, abra Status no tablet e veja o que esta faltando.",
                "O modo de teste permite conferir voz, teclas do controle e tempo de resposta antes de sair de casa. Nada ali e gravado."
            )
        )
    )
}
