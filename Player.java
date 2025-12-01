import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Classe que representa o personagem principal controlado pelo jogador.
 * 
 * Gerencia toda a lógica do jogador incluindo movimentação, colisões,
 * sistema de vida, interações com objetos e estados especiais como
 * invencibilidade. Implementa sprites direcionais e sistema de hitbox
 * circular para colisões mais precisas e naturais.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Player extends Actor {
    /** Velocidade de movimento do jogador em pixels por act */
    private static final int VELOCIDADE = 3;
    
    /** Duração da invencibilidade após tomar dano (em acts) */
    private static final int TEMPO_INVENCIBILIDADE = 60;
    
    /** Número inicial de vidas do jogador */
    private static final int VIDAS_INICIAIS = 3;
    
    /** Tamanho das sprites do jogador em pixels (largura e altura) */
    private static final int TAMANHO_SPRITE = 60;
    
    /** Porcentagem do tamanho do sprite usada para o raio da hitbox circular */
    private static final int PORCENTAGEM_HITBOX = 70;

    /** Sistema de mensagens para feedback ao jogador */
    private Mensagem mensagem;
    
    /** Array contendo as sprites do jogador para cada direção */
    private GreenfootImage[] sprites;
    
    /** Direção atual do jogador (0=cima, 1=direita, 2=baixo, 3=esquerda) */
    private int direcaoAtual;
    
    /** Contador de tempo restante de invencibilidade */
    private int tempoInvencivel;
    
    /** Raio da hitbox circular para detecção de colisões */
    private int raioHitbox;

    /**
     * Construtor da classe Player.
     * 
     * Inicializa o jogador com valores padrão, carrega as sprites
     * direcionais e configura o sistema de hitbox circular para
     * colisões mais naturais.
     */
    public Player() {
        PlayerStats.getInstancia().setVidas(VIDAS_INICIAIS);
        this.tempoInvencivel = 0;
        this.direcaoAtual = 2;
        this.raioHitbox = (TAMANHO_SPRITE * PORCENTAGEM_HITBOX) / 100;
        carregarSprites();
    }

    /**
     * Chamado quando o jogador é adicionado ao mundo.
     * 
     * @param world Mundo ao qual o jogador foi adicionado
     */
    protected void addedToWorld(World world) {
        this.mensagem = new Mensagem(world);
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla todo o comportamento do jogador a cada frame,
     * incluindo atualização de estados, movimentação, interações
     * e verificação de colisões.
     */
    public void act() {
        if (estaMorto()) {
            processarMorte();
            return;
        }

        atualizarEstados();
        processarMovimento();
        processarInteracoes();
        processarColisoes();
    }

    /**
     * Carrega e prepara as sprites direcionais do jogador.
     * 
     * Inicializa o array com sprites para as 4 direções principais
     * e redimensiona cada uma para o tamanho padrão definido.
     */
    private void carregarSprites() {
        sprites = new GreenfootImage[4];
        sprites[0] = new GreenfootImage("player_cima.png");
        sprites[1] = new GreenfootImage("player_direita.png");
        sprites[2] = new GreenfootImage("player_baixo.png");
        sprites[3] = new GreenfootImage("player_esquerda.png");

        for (int i = 0; i < 4; i++) {
            sprites[i].scale(TAMANHO_SPRITE, TAMANHO_SPRITE);
        }
        setImage(sprites[direcaoAtual]);
    }

    // ========== ESTADOS ==========

    /**
     * Verifica se o jogador está morto.
     * 
     * @return true se o jogador não possui mais vidas, false caso contrário
     */
    private boolean estaMorto() {
        return PlayerStats.getInstancia().getVidas() <= 0;
    }

    /**
     * Verifica se o jogador está em estado de invencibilidade.
     * 
     * A invencibilidade é um período de recuo após tomar dano de fantasmas
     * que impede dano adicional durante um curto período.
     * 
     * @return true se o jogador está invencível, false caso contrário
     */
    private boolean estaInvencivel() {
        return tempoInvencivel > 0;
    }

    /**
     * Atualiza todos os estados temporários do jogador.
     */
    private void atualizarEstados() {
        atualizarInvencibilidade();
        mensagem.atualizar();
    }

    /**
     * Atualiza o contador de invencibilidade.
     */
    private void atualizarInvencibilidade() {
        if (tempoInvencivel > 0) {
            tempoInvencivel--;
        }
    }

    // ========== MOVIMENTAÇÃO ==========

    /**
     * Processa toda a lógica de movimentação do jogador.
     */
    private void processarMovimento() {
        int dx = calcularMovimentoHorizontal();
        int dy = calcularMovimentoVertical();

        if (dx != 0 || dy != 0) {
            atualizarDirecao(dx, dy);
        }

        moverComColisao(dx, dy);
    }

    /**
     * Atualiza a direção e sprite do jogador baseado no movimento.
     * 
     * @param dx Componente horizontal do movimento
     * @param dy Componente vertical do movimento
     */
    private void atualizarDirecao(int dx, int dy) {
        if (dx > 0) direcaoAtual = 1;
        else if (dx < 0) direcaoAtual = 3;
        else if (dy > 0) direcaoAtual = 2;
        else if (dy < 0) direcaoAtual = 0;

        setImage(sprites[direcaoAtual]);
    }

    /**
     * Calcula o movimento horizontal baseado na entrada do teclado.
     * 
     * @return Velocidade horizontal (-VELOCIDADE, 0 ou +VELOCIDADE)
     */
    private int calcularMovimentoHorizontal() {
        if (Greenfoot.isKeyDown("a")) return -VELOCIDADE;
        if (Greenfoot.isKeyDown("d")) return VELOCIDADE;
        return 0;
    }

    /**
     * Calcula o movimento vertical baseado na entrada do teclado.
     * 
     * @return Velocidade vertical (-VELOCIDADE, 0 ou +VELOCIDADE)
     */
    private int calcularMovimentoVertical() {
        if (Greenfoot.isKeyDown("w")) return -VELOCIDADE;
        if (Greenfoot.isKeyDown("s")) return VELOCIDADE;
        return 0;
    }

    /**
     * Move o jogador verificando colisões em ambas as direções.
     * 
     * @param dx Componente horizontal do movimento
     * @param dy Componente vertical do movimento
     */
    private void moverComColisao(int dx, int dy) {
        if (dx != 0) {
            moverHorizontal(dx);
        }
        if (dy != 0) {
            moverVertical(dy);
        }
    }

    /**
     * Move o jogador horizontalmente com verificação de colisão.
     * 
     * @param dx Distância a ser movida horizontalmente
     */
    private void moverHorizontal(int dx) {
        setLocation(getX() + dx, getY());
        if (colidindoComParede()) {
            setLocation(getX() - dx, getY());
        }
    }

    /**
     * Move o jogador verticalmente com verificação de colisão.
     * 
     * @param dy Distância a ser movida verticalmente
     */
    private void moverVertical(int dy) {
        setLocation(getX(), getY() + dy);
        if (colidindoComParede()) {
            setLocation(getX(), getY() - dy);
        }
    }

    /**
     * Verifica se o jogador está colidindo com qualquer tipo de parede.
     * 
     * Utiliza um sistema de hitbox circular para colisões mais naturais,
     * evitando colisões excessivas com paredes e obstáculos.
     * 
     * @return true se está colidindo com alguma parede, false caso contrário
     */
    private boolean colidindoComParede() {
        int margem = (TAMANHO_SPRITE - raioHitbox * 2) / 2;
        
        return verificarColisaoComParede(margem, Parede.class);
    }

    /**
     * Verifica colisão com um tipo específico de parede nas quatro direções.
     * 
     * @param margem Margem da hitbox circular
     * @param classeParede Classe da parede a verificar
     * @return true se há colisão em qualquer direção, false caso contrário
     */
    private boolean verificarColisaoComParede(int margem, Class classeParede) {
        return getOneObjectAtOffset(margem, 0, classeParede) != null ||
               getOneObjectAtOffset(-margem, 0, classeParede) != null ||
               getOneObjectAtOffset(0, margem, classeParede) != null ||
               getOneObjectAtOffset(0, -margem, classeParede) != null;
    }

    // ========== INTERAÇÕES ==========

    /**
     * Processa todas as interações do jogador com objetos do cenário.
     */
    private void processarInteracoes() {
        verificarInteracaoMoveis();
    }

    /**
     * Verifica e processa interações com móveis e portas.
     */
    private void verificarInteracaoMoveis() {
        if (estaTocandoMovel()) {
            mensagem.mostrar("Pressione 'E' para investigar esta pista!");
            if (Greenfoot.isKeyDown("e")) {
                interagirComMovel();
            }
        } else if (estaTocandoPorta()) {
            mensagem.mostrar("Pressione 'E' para tentar abrir a porta!");
            if (Greenfoot.isKeyDown("e")) {
                interagirComMovel();
            }
        }
    }

    /**
     * Verifica se o jogador está tocando em algum móvel interagível.
     * 
     * @return true se está tocando em baú, moedas ou carta, false caso contrário
     */
    private boolean estaTocandoMovel() {
        return isTouching(Bau.class) || 
               isTouching(Moedas.class) ||
               isTouching(Antidoto.class) ||
               isTouching(Carta.class);
    }

    /**
     * Verifica se o jogador está tocando na porta de fuga.
     * 
     * @return true se está tocando na porta de fuga, false caso contrário
     */
    private boolean estaTocandoPorta() {
        return isTouching(PortaFuga.class);
    }

    /**
     * Interage com o móvel ou objeto que o jogador está tocando.
     */
    private void interagirComMovel() {
        Actor movel = getOneIntersectingObject(Actor.class);
        HUDFaseDois hud = new HUDFaseDois(0);
        
        if (movel instanceof Bau) {
            ((Bau) movel).investigarBau(mensagem);
        } 
        else if (movel instanceof Moedas) {
            ((Moedas) movel).investigarMoedas(mensagem);
        }
        else if (movel instanceof PortaFuga) { 
            ((PortaFuga) movel).tentarAbrir(mensagem);
        }
        else if (movel instanceof Carta) {
            ((Carta) movel).investigarCarta();
        } 
        else if (movel instanceof Antidoto) {
            ((Antidoto) movel).investigarAntidoto(mensagem, hud);
        }
    }

    // ========== COLISÕES ==========

    /**
     * Processa todas as colisões com inimigos.
     */
    private void processarColisoes() {
        verificarColisaoFantasma();
        verificarColisaoSequestrador();
    }

    /**
     * Verifica colisão com fantasmas usando hitbox circular.
     */
    private void verificarColisaoFantasma() {
        Fantasma fantasma = getFantasmaNoRaioCircular();
        if (fantasma != null && !estaInvencivel()) {
            receberDano(1);
            ativarInvencibilidade();
        }
    }

    /**
     * Verifica colisão com sequestrador usando hitbox circular.
     */
    private void verificarColisaoSequestrador() {
        Sequestrador sequestrador = getSequestadorNoRaioCircular();
        if (sequestrador != null) {
            morrerInstantaneamente();
        }
    }

    /**
     * Encontra fantasma dentro do raio da hitbox circular.
     * 
     * @return Fantasma colidindo ou null se não há colisão
     */
    private Fantasma getFantasmaNoRaioCircular() {
        List<Fantasma> fantasmas = getObjectsInRange(raioHitbox, Fantasma.class);
        for (Fantasma fantasma : fantasmas) {
            if (distanciaAte(fantasma) <= raioHitbox) {
                return fantasma;
            }
        }
        return null;
    }

    /**
     * Encontra sequestrador dentro do raio da hitbox circular.
     * 
     * @return Sequestrador colidindo ou null se não há colisão
     */
    private Sequestrador getSequestadorNoRaioCircular() {
        List<Sequestrador> sequestador = getObjectsInRange(raioHitbox, Sequestrador.class);
        for (Sequestrador seq : sequestador) {
            if (distanciaAte(seq) <= raioHitbox) {
                return seq;
            }
        }
        return null;
    }

    /**
     * Calcula a distância euclidiana até outro ator.
     * 
     * @param outro Ator para calcular a distância
     * @return Distância em pixels entre os dois atores
     */
    private double distanciaAte(Actor outro) {
        int dx = getX() - outro.getX();
        int dy = getY() - outro.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    // ========== VIDA ==========

    /**
     * Aplica dano ao jogador.
     * 
     * @param dano Quantidade de dano a ser aplicada
     */
    private void receberDano(int dano) {
        PlayerStats.getInstancia().perderVida();
        ControladorAudio.efeitosSonoros("sofrer_dano.wav");
    }

    /**
     * Mata o jogador instantaneamente.
     */
    private void morrerInstantaneamente() {
        PlayerStats.getInstancia().setVidas(0);
        processarMorte();
    }

    /**
     * Ativa o estado de invencibilidade do jogador.
     */
    private void ativarInvencibilidade() {
        tempoInvencivel = TEMPO_INVENCIBILIDADE;
    }

    /**
     * Processa a morte do jogador transicionando para tela de game over.
     */
    private void processarMorte() {
        Greenfoot.setWorld(new TelaGameover());
    }

    // ========== GETTERS ==========

    /**
     * Retorna o raio da hitbox circular do jogador.
     * 
     * @return Raio da hitbox em pixels
     */
    public int getRaioHitbox() {
        return raioHitbox;
    }
    
    /**
     * Retorna a instância de Mensagem do jogador.
     * 
     * @return Instância de Mensagem para exibir textos na tela
     */
    public Mensagem getMensagem() {
        return mensagem;
    }

}