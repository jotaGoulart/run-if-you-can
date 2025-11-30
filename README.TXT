TRABALHO DE IPOO - PRIMEIRA ENTREGA

Nome do jogo: Run If You Can - RIYC

Integrantes do grupo:
- Juliano Vieira Goulart
- Luiz Paulo Selvati Fonseca Felizali
- Karol Guimarães Souza de Miranda

Escreva abaixo de cada Requisito se ele foi atendido no projeto ou não.

REQUISITOS DE JOGABILIDADE

J4.1 Deve existir um mundo, que podemos chamar de tela inicial, que mostra o nome do jogo e instruções de como jogar.
R.: Atendido! Adicionamos separadamente em, 'TelaStart' e 'TelaInstrucoes'.

J4.2 Deve existir um mundo que é a primeira fase do jogo.
R.: Atendido! A primeira fase é a classe 'Casa'.

J4.3 Deve ser possível terminar o jogo com vitória ou derrota e isso deve ser informado de alguma forma para o jogador.
R.: Atendido! Adicionamos uma tela de game over 'TelaGameover' e uma tela de fugir da casa (vitória temporária) 'TelaEscapou'.

J4.4 Deve existir um ator que é controlado pelo jogador.
R.: Atendido! Este ator é representado pela classe 'Player'.

J4.5 Devem existir pelo menos dois tipos de atores que representam inimigos que precisem ser atacados ou evitados.
R.: Atendido! São eles, "Jason, o Sequestrador" que é representado pela classe 'Sequestador'. 

J4.6 Deve existir pelo menos um tipo de ator que representa um item que o jogador poderá coletar no jogo.
R.: Atendido! Implementamos um sistema de moedas representado pela classe 'Moedas', que o jogador pode e deve coletar. No entanto, implementamos outro sistema de coleta de chave 
por meio de booleans recebidos por parâmetro, entre a classe 'StatusDoJogo' e 'Bau', mantendo o encapsulamento corretamente.

J4.7 Deve existir pelo menos um tipo de ator que representa um obstáculo para o jogador.
R.: Atendido! Eles são representados pelas classes: 'ParedeVertical', 'ParedeHorizontal, 'ParedeV' e 'ParedeH'. Onde, respectivamente, duas criam paredes com tamanhos preestabelecidos
e as restantes recebem largura e altura por parâmetro, foi necessário para implementarmos os obstáculos presentes no cenário.

J4. Deve existir alguma forma de pontuação e deve ser possível que o jogador vença o jogo com diferentes pontuações. A pontuação deve aparecer na tela do jogo durante toda a partida.
R.: Atendido! Bom, as pontuações são representadas pela quantidade de moedas que o jogador porta consigo e a quantidade de vidas restantes. São apresentadas pela classe 'HUD', que utiliza
'StatusDoJogo' para garantir a fidelidade das informações exibidas.

J4.9 O jogo deve ter sons de efeitos sonoros e deve usar, pelo menos, três arquivos de áudio diferentes.
R.: Atendido! Utilizamos vários arquivos de áudio '.wav'. Cada tela tem sua própria melodia de fundo, além de implementarmos efeitos sonoros para a coleta de moedas, perseguição e etc.

J4.10 O jogo deve ter som de fundo (pelo menos um).
R.: Atendido! O jogo possui sons variados de fundo, cada tela possui o seu. Eles têm tons variados, a depender da intensidade e nível de "pânico" que queríamos que o jogador 
sentisse em cada momento.
 

REQUISITOS DE IMPLEMENTAÇÃO

I4.1 O trabalho deve usar corretamente os conceitos de Classes, Objetos e Encapsulamento.
R.: Ok!

I4.2 O trabalho deve usar corretamente os conceitos de Abstração e Modularização.
R.: Ok!

I4.3 O trabalho deve usar corretamente os conceitos de atributos, variáveis locais e parâmetros.
R.: Ok!

I4.4 O trabalho deve usar corretamente os conceitos de atributos e métodos estáticos.
R.: Ok!

I4.5 O trabalho deve ser implementado com bom design de classes: baixo acoplamento, alta coesão (não ter replicação de código), com design baseado em responsabilidade e sem acoplamento implícito.
R.: Ok!

I4.6 O código deve estar legível, organizado e comentado.
R.: Ok!

I4.7 A implementação deve, necessariamente, utilizar o Greenfoot versão 3.9.0 (veja ANEXO A2).
R.: Utiliza!

I4.8 O código entregue deve estar compilando. Caso ocorram erros de compilação, o trabalho não será corrigido e a nota será zero.
R.: Ok!

I4.9 Não é permitido o uso de funções lambda e técnicas de programação funcional da linguagem Java (ex.:, operador ->, lista.forEach(...),  stream(), filter(), etc.).
R.: Ok!


COMENTÁRIOS (OPCIONAIS)

Algum comentário sobre o tema do trabalho?
R.: Sim! Escolhemos esse tema de 'Scape', primeiramente, para termos mais flexibilidade nas próximas fases, pois 
introduzimos um sequestrador para utilizar ele como 'Boss'. Achamos também que, este tema seria agradável principalmente
por variar o estilo - Apenas PvE - de alguns jogos em 2D, adicionando Puzzles (que serão melhoradas e variadas no decorrer da implementação final do jogo). 

Algum comentário sobre o Greenfoot?
R.: Sim! A IDE é muito funcional e suas classes são de muita valia para a implementação do código. No entanto, algumas classes como a
GreenfootSound, sofre de alguns problemas que podem dificultar a fluidez do código, mas são problemas que podem e foram evitados, por isso,
construímos a Classe 'ControladorAudio', para conseguirmos manipular mais facilmente os sons do jogo. Além disso,
percebemos que a IDE sofre de uma possível má otimização, pois ao ficar mais de 10 horas com o projeto em produção, 
foi possível perceber travamentos em todo o PC e um crash, por mais que seja uma máquina potente. Mesmo assim, foi muito bom 
utilizar o Greenfoot, tem uma interface genuinamente agradável, além da facilidade em acessar a documentação de suas classes. 
Ele cumpre muito bem seu papel!
