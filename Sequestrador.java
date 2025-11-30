import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Classe que representa o inimigo sequestrador no jogo.
 * 
 * Implementa um sistema completo de patrulha automática por pontos
 * pré-definidos e perseguição ao jogador quando detectado. Possui visão
 * limitada por raio e obstruída por paredes, além de diferentes velocidades
 * para patrulha e perseguição. O Sequestrador causa morte instantânea ao
 * colidir com o jogador e controla a trilha sonora durante a perseguicão.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */

// Julio, achamos necessário dividir este código em seções, percebemos que 
// fazer um ator se movimentar de maneira inteligente é extremamente trabalhoso,
// nunca mais julgo a Ubisoft e caio o queixo para a Rockstar em RDR2, pois isso
// consumiu todos os nossos neurônios. 

// Deixamos alguns comentários extras em partes dessa classe, para ajudar na
// compreensão, junto dos comentários para a documentação. 

public class Sequestrador extends Actor {
    
    // ==================== CONSTANTES ====================
    
    /** Velocidade de movimento durante o estado de patrulha (pixels por act) */
    private static final double VELOCIDADE_PATRULHA = 1.5;
    /** Velocidade de movimento durante o estado de perseguição (pixels por act) */
    private static final double VELOCIDADE_PERSEGUICAO = 2.5;
    /** Raio máximo de detecção visual do jogador (pixels) */
    private static final int RAIO_VISAO = 200;
    /** Raio no qual o sequestrador perde o alvo e retorna à patrulha (pixels) */
    private static final int RAIO_PERDA_ALVO = (int)(RAIO_VISAO * 1.5);
    /** Distância mínima considerada como "chegada" em um ponto de patrulha (pixels) */
    private static final int TOLERANCIA_CHEGADA = 15;
    /** Tempo de pausa em cada ponto de patrulha antes de prosseguir (acts) */
    private static final int TEMPO_PAUSA_PONTO = 40;

    // ==================== COMPONENTES DE MOVIMENTO ====================
    
    /** Componente horizontal da velocidade atual (permite movimento suave com double) */
    private double dx = 0;
    /** Componente vertical da velocidade atual (permite movimento suave com double) */
    private double dy = 0;

    // ==================== SISTEMA DE ALVO E PERSEGUIÇÃO ====================
    
    /** Referência ao jogador que será perseguido quando detectado */
    private Player alvo;
    /** Flag que indica se o sequestrador está atualmente perseguindo o jogador */
    private boolean perseguindo = false;

    // ==================== SISTEMA DE SPRITES ====================
    
    /** Array contendo as sprites do sequestrador para cada direção (0=direita, 1=cima, 2=esquerda, 3=baixo) */
    private GreenfootImage[] spritesSequestrador;
    /** Direção atual do sequestrador para controle de sprites (0-3) */
    private int direcaoAtual = 0;

    // ==================== SISTEMA DE PATRULHA ====================
    
    /** Lista de pontos que compõem a rota de patrulha do sequestrador */
    private List<PontoPatrulha> rotaPatrulha;
    /** Índice do ponto atual na rota de patrulha */
    private int indiceAtual = 0;
    /** Referencia ao ponto de patrulha atual */
    private PontoPatrulha pontoAtual;
    /** Contador de tempo restante de pausa no ponto atual */
    private int tempoPausa = 0;
    /** indica se a rota de patrulha já foi inicializada */
    private boolean rotaInicializada = false;
    /**
     * Construtor da classe Sequestrador.
     * 
     * Inicializa o sequestrador carregando suas sprites direcionais
     * e configurando a aparência visual inicial.
     */
    public Sequestrador() {
        carregarSpritesSequestrador();
        atualizarSprites();
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla todo o comportamento do sequestrador incluindo
     * detecção do jogador, perseguição, patrulha e atualização
     * visual. Gerencia transições entre estados de perseguição
     * e patrulha automaticamente.
     */
    public void act() {
        localizarAlvo();

        if (alvo != null) {
            detectarPlayer();
        }

        if (perseguindo && alvo != null) {
            perseguirPlayer();
        } else {
            patrulharRota();
        }

        mover();
        atualizarSprites();
    }

    // ==================== SISTEMA DE MOVIMENTO ====================

    /**
     * Move o sequestrador baseado nas velocidades calculadas.
     * Converte coordenadas double para int para posicionamento no mundo.
     */
    private void mover() {
        if (dx != 0 || dy != 0) {
            int novoX = getX() + (int)Math.round(dx);
            int novoY = getY() + (int)Math.round(dy);
            setLocation(novoX, novoY);
        }
    }

    /**
     * Calcula o movimento em direção a um ator destino.
     * 
     * @param destino Ator destino do movimento
     * @param velocidade Velocidade do movimento em pixels por act
     */
    private void calcularMovimentoPara(Actor destino, double velocidade) {
        double angulo = Math.atan2(destino.getY() - getY(), destino.getX() - getX());
        dx = Math.cos(angulo) * velocidade;
        dy = Math.sin(angulo) * velocidade;
    }

    /**
     * Para completamente o movimento do sequestrador.
     */
    private void pararMovimento() {
        dx = 0;
        dy = 0;
    }

    // ==================== SISTEMA DE SPRITES ====================

    /**
     * Carrega e prepara as sprites direcionais do sequestrador.
     * 
     * Inicializa o array com sprites para as 4 direções principais
     * e redimensiona cada uma para o tamanho padrão de 90x90 pixels.
     */
    private void carregarSpritesSequestrador() {
        spritesSequestrador = new GreenfootImage[4];

        spritesSequestrador[0] = new GreenfootImage("sequestrador_direita.png");
        spritesSequestrador[1] = new GreenfootImage("sequestrador_cima.png");
        spritesSequestrador[2] = new GreenfootImage("sequestrador_esquerda.png");
        spritesSequestrador[3] = new GreenfootImage("sequestrador_baixo.png");

        for (int i = 0; i < 4; i++) {
            if (spritesSequestrador[i] != null) {
                spritesSequestrador[i].scale(90, 90);
            }
        }
    }

    /**
     * Atualiza a sprite do sequestrador baseado na direção do movimento.
     * Mantém a última direção quando parado para evitar flickering.
     */
    private void atualizarSprites() {
        int indice = determinarDirecaoPorMovimento();

        if (spritesSequestrador[indice] != null) {
            setImage(spritesSequestrador[indice]);
            direcaoAtual = indice;
        }
    }

    /**
     * Determina a direção do sprite baseado no movimento atual.
     * Prioriza movimento horizontal sobre vertical para decisão.
     * 
     * @return Índice da sprite correspondente à direção do movimento
     */
    private int determinarDirecaoPorMovimento() {
        if (dx == 0 && dy == 0) {
            return direcaoAtual;
        }
        boolean movimentoHorizontalPredominante = Math.abs(dx) > Math.abs(dy);

        if (movimentoHorizontalPredominante) {
            if (dx > 0) {
                return 0;
            } else {
                return 2;
            }
        } else {
            if (dy > 0) {
                return 3;
            } else {
                return 1;
            }
        }
    }

    // ==================== SISTEMA DE DETECÇÃO ====================

    /**
     * Localiza o jogador no mundo se ainda não foi definido como alvo.
     * Assume que existe apenas um jogador no cenário.
     */
    private void localizarAlvo() {
        if (alvo == null) {
            List<Player> jogadores = getWorld().getObjects(Player.class);
            if (!jogadores.isEmpty()) {
                alvo = jogadores.get(0);
            }
        }
    }

    /**
     * Detecta a presença do jogador e gerencia transições de estado.
     * 
     * Verifica se o jogador está visível e dentro do raio de detecção,
     * iniciando ou finalizando a perseguição conforme necessário.
     */
    private void detectarPlayer() {
        if (!podeVerAlvo()) {
            if (perseguindo) {
                finalizarPerseguicao();
            }
            return;
        }

        int distancia = calcularDistancia(alvo);

        if (distancia < RAIO_VISAO && !perseguindo) {
            iniciarPerseguicao();
        } else if (distancia > RAIO_PERDA_ALVO && perseguindo) {
            finalizarPerseguicao();
        }
    }

    /**
     * Verifica se o jogador está visível pelo sequestrador.
     * 
     * @return true se o jogador está dentro do raio de visão e sem paredes entre, false caso contrário
     */
    private boolean podeVerAlvo() {
        int distancia = calcularDistancia(alvo);
        if (distancia > RAIO_VISAO) return false;

        return !haParedeEntre(alvo);
    }

    /**
     * Verifica se há linha de visão livre entre o sequestrador e o alvo.
     * Implementa raycasting simples para detecção de obstruções por paredes.
     * 
     * @param destino Ator alvo para verificação de visão
     * @return true se não há paredes entre os atores, false caso contrário
     */
    private boolean haParedeEntre(Actor destino) {
        int passos = calcularDistancia(destino) / 5;

        int angulo = (int) Math.toDegrees(
                Math.atan2(destino.getY() - getY(), destino.getX() - getX())
            );

        for (int i = 1; i <= passos; i++) {
            int x = getX() + (int)(i * 5 * Math.cos(Math.toRadians(angulo)));
            int y = getY() + (int)(i * 5 * Math.sin(Math.toRadians(angulo)));

            if (!dentroDoMundo(x, y)) continue;

            if (temParedeNaPosicao(x, y)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Verifica se uma posição está dentro dos limites do mundo.
     * 
     * @param x Coordenada X
     * @param y Coordenada Y
     * @return true se está dentro do mundo, false caso contrário
     */
    private boolean dentroDoMundo(int x, int y) {
        return x >= 0 && x < getWorld().getWidth() && 
        y >= 0 && y < getWorld().getHeight();
    }

    /**
     * Verifica se existe parede em uma posição específica do mundo.
     * 
     * @param x Coordenada X da posição
     * @param y Coordenada Y da posição
     * @return true se há parede na posição, false caso contrário
     */
    private boolean temParedeNaPosicao(int x, int y) {
        List<Actor> objetosNoLocal = getWorld().getObjectsAt(x, y, Actor.class);
        for (Actor obj : objetosNoLocal) {
            if (ehParede(obj)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se um objeto é considerado parede para bloqueio de visão.
     * 
     * @param obj Objeto a ser verificado
     * @return true se o objeto é uma parede, false caso contrário
     */
    private boolean ehParede(Actor obj) {
        return obj instanceof Parede;
    }

    /**
     * Calcula distância euclidiana entre o sequestrador e outro ator.
     * 
     * @param destino Ator destino para cálculo de distância
     * @return Distância em pixels entre os atores
     */
    private int calcularDistancia(Actor destino) {
        return (int) Math.hypot(getX() - destino.getX(), getY() - destino.getY());
    }

    // ==================== SISTEMA DE PERSEGUIÇÃO ====================

    /**
     * Inicia o estado de perseguição do sequestrador.
     * 
     * Ativa a flag de perseguição e altera a trilha sonora
     * para a música de perseguição.
     */
    private void iniciarPerseguicao() {
        perseguindo = true;
        ControladorAudio.tocarMusica("perseguicao.wav");
    }

    /**
     * Finaliza o estado de perseguição do sequestrador.
     * 
     * Desativa a flag de perseguição, restaura a trilha sonora
     * normal e retorna para a rota de patrulha mais próxima.
     */
    private void finalizarPerseguicao() {
        perseguindo = false;
        ControladorAudio.tocarMusica("fase1_casa.wav");
        retornarParaRotaMaisProxima();
    }

    /**
     * Executa a perseguição ao jogador.
     * 
     * Calcula movimento em direção ao jogador com velocidade
     * aumentada. Se perder a visão, finaliza a perseguição.
     */
    private void perseguirPlayer() {
        if (haParedeEntre(alvo)) {
            finalizarPerseguicao();
            pararMovimento();
            return;
        }

        calcularMovimentoPara(alvo, VELOCIDADE_PERSEGUICAO);
    }

    /**
     * Verifica se o sequestrador está atualmente perseguindo o jogador.
     * 
     * @return true se está perseguindo o jogador, false caso contrário
     */
    public boolean estaPerseguicao() {
        return perseguindo;
    }

    // ==================== SISTEMA DE PATRULHA ====================

    /**
     * Executa o comportamento de patrulha entre pontos definidos.
     * 
     * Navega sequencialmente pela rota de pontos de patrulha,
     * fazendo pausas breves em cada ponto antes de prosseguir.
     * Inicializa a rota automaticamente na primeira execução.
     */
    private void patrulharRota() {
        // Inicializa a rota apenas uma vez
        if (!rotaInicializada) {
            rotaPatrulha = getWorld().getObjects(PontoPatrulha.class);
            rotaInicializada = true;
        }

        // Se está em pausa, espera
        if (tempoPausa > 0) {
            tempoPausa--;
            pararMovimento();
            return;
        }

        // Define o ponto atual se necessário
        if (pontoAtual == null) {
            pontoAtual = rotaPatrulha.get(indiceAtual);
        }

        // Navega até o ponto atual
        calcularMovimentoPara(pontoAtual, VELOCIDADE_PATRULHA);

        // Verifica se chegou no ponto
        if (calcularDistancia(pontoAtual) < TOLERANCIA_CHEGADA) {
            avancarParaProximoPonto();
        }
    }

    /**
     * Avança para o próximo ponto na rota de patrulha.
     * 
     * Incrementa o índice atual (com loop circular) e
     * inicia o tempo de pausa no novo ponto.
     */
    private void avancarParaProximoPonto() {
        indiceAtual = (indiceAtual + 1) % rotaPatrulha.size();
        pontoAtual = rotaPatrulha.get(indiceAtual);
        tempoPausa = TEMPO_PAUSA_PONTO;
        pararMovimento();
    }

    /**
     * Retorna para a rota de patrulha no ponto mais próximo.
     * 
     * Usado quando a perseguição é finalizada para reintegrar
     * o sequestrador à rota de patrulhae.
     */
    private void retornarParaRotaMaisProxima() {
        if (rotaPatrulha == null || rotaPatrulha.isEmpty()) return;

        PontoPatrulha pontoMaisProximo = encontrarPontoMaisProximo();
        indiceAtual = rotaPatrulha.indexOf(pontoMaisProximo);
        pontoAtual = pontoMaisProximo;
    }

    /**
     * Encontra o ponto de patrulha mais próximo da posição atual.
     * 
     * @return PontoPatrulha mais próximo do sequestrador
     */
    private PontoPatrulha encontrarPontoMaisProximo() {
        PontoPatrulha maisProximo = rotaPatrulha.get(0);
        int menorDistancia = calcularDistancia(maisProximo);

        for (PontoPatrulha ponto : rotaPatrulha) {
            int distancia = calcularDistancia(ponto);
            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                maisProximo = ponto;
            }
        }

        return maisProximo;
    }
}