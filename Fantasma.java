import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa um fantasma inimigo no jogo.
 * 
 * Os fantasmas são inimigos que se movem aleatoriamente pela casa assombrada,
 * causando dano ao jogador quando colidem. Possuem sprites direcionais que
 * se atualizam conforme sua direção de movimento e mudam de direção ao
 * colidir com as paredes laterais do cenário (ele atravessa as paredes interiores).
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Fantasma extends Actor {
    /** Velocidade de movimento do fantasma em pixels por act */
    private static final double VELOCIDADE = 1.5;
    
    /** Limite direito do mundo onde o fantasma pode se mover */
    private static final int LIMITE_DIREITO = 1079;
    
    /** Limite inferior do mundo onde o fantasma pode se mover */
    private static final int LIMITE_INFERIOR = 699;
    
    /** Limite esquerdo do mundo onde o fantasma pode se mover */
    private static final int LIMITE_ESQUERDO = 0;
    
    /** Limite superior do mundo onde o fantasma pode se mover */
    private static final int LIMITE_SUPERIOR = 0;

    /** Componente horizontal do movimento (dx) */
    private int dx;
    
    /** Componente vertical do movimento (dy) */
    private int dy;
    
    /** Array contendo todas as sprites direcionais do fantasma */
    private GreenfootImage[] spritesFantasma;
    
    /** Índice da direção atual do fantasma no array de sprites */
    private int direcaoAtual;

    /**
     * Construtor da classe Fantasma.
     * 
     * Inicializa o fantasma com direção aleatória, carrega todas as sprites
     * direcionais e define a sprite inicial baseada na direção gerada.
     */
    public Fantasma() {
        gerarDirecaoAleatoria();
        carregarSpritesFantasma();
        atualizarSprite();
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla o comportamento do fantasma a cada frame: movimentação,
     * verificação de colisões com paredes e atualização da sprite visual.
     */
    public void act() {
        mover();
        verificarColisaoComParedes();
        atualizarSprite();
    }

    /**
     * Move o fantasma baseado em suas componentes de velocidade dx e dy.
     * 
     * Atualiza a posição do fantasma somando dx e dy às coordenadas atuais,
     * resultando em movimento suave na direção calculada.
     */
    private void mover() {
        setLocation(getX() + dx, getY() + dy);
    }

    /**
     * Carrega todas as sprites direcionais do fantasma.
     * 
     * Inicializa o array com 6 sprites representando diferentes direções
     * e redimensiona cada uma para 80x80 pixels para padronização visual.
     */
    private void carregarSpritesFantasma() {
        spritesFantasma = new GreenfootImage[6]; 
        
        spritesFantasma[0] = new GreenfootImage("fantasma_direita.png");   
        spritesFantasma[1] = new GreenfootImage("fantasma_cima_direita.png");
        spritesFantasma[2] = new GreenfootImage("fantasma_cima_esquerda.png");
        spritesFantasma[3] = new GreenfootImage("fantasma_esquerda.png");
        spritesFantasma[4] = new GreenfootImage("fantasma_baixo_esquerda.png");
        spritesFantasma[5] = new GreenfootImage("fantasma_baixo_direita.png");
        
        for (int i = 0; i < 6; i++) {
            if (spritesFantasma[i] != null) {
                spritesFantasma[i].scale(80, 80);
            }
        }
    }

    /**
     * Atualiza a sprite do fantasma baseado na direção atual do movimento.
     * 
     * Determina qual sprite usar baseado nas componentes dx e dy e atualiza
     * a imagem visual do fantasma para refletir sua direção atual.
     */
    private void atualizarSprite() {
        int indice = determinarIndiceSprite();
        
        if (spritesFantasma[indice] != null) {
            setImage(spritesFantasma[indice]);
            direcaoAtual = indice;
        }
    }

    /**
     * Determina qual sprite usar baseado na direção do movimento.
     * 
     * Analisa as componentes dx e dy para selecionar a sprite apropriada
     * entre as 6 direções disponíveis. Mantém a direção atual se parado.
     * 
     * @return Índice da sprite correspondente à direção do movimento
     */
    private int determinarIndiceSprite() {
        // direita e esquerda
        if (dx > 0 && dy == 0) return 0;
        if (dx < 0 && dy == 0) return 3;
        
        // diagonais
        if (dx > 0 && dy < 0) return 1;
        if (dx < 0 && dy < 0) return 2;
        if (dx < 0 && dy > 0) return 4;
        if (dx > 0 && dy > 0) return 5;
        
        return direcaoAtual;
    }

    /**
     * Verifica colisões do fantasma com todas as paredes do mundo.
     * 
     * Executa verificações separadas para colisões horizontais e verticais,
     * gerando nova direção aleatória quando qualquer colisão é detectada.
     */
    private void verificarColisaoComParedes() {
        verificarColisaoHorizontal();
        verificarColisaoVertical();
    }

    /**
     * Verifica colisões do fantasma com as paredes horizontais.
     * 
     * Detecta quando o fantasma atinge o limite esquerdo ou direito do mundo
     * e gera uma nova direção aleatória para evitar que saia dos limites.
     */
    private void verificarColisaoHorizontal() {
        if (getX() <= LIMITE_ESQUERDO || getX() >= LIMITE_DIREITO) {
            gerarDirecaoAleatoria();
        }
    }

    /**
     * Verifica colisões do fantasma com as paredes verticais.
     * 
     * Detecta quando o fantasma atinge o limite superior ou inferior do mundo
     * e gera uma nova direção aleatória para evitar que saia dos limites.
     */
    private void verificarColisaoVertical() {
        if (getY() <= LIMITE_SUPERIOR || getY() >= LIMITE_INFERIOR) {
            gerarDirecaoAleatoria();
        }
    }

    /**
     * Gera uma nova direção de movimento aleatória para o fantasma.
     * 
     * Seleciona aleatoriamente entre 8 direções principais (0° a 315°)
     * e calcula as componentes dx e dy correspondentes. Evita repetir
     * a mesma direção anterior para movimento mais orgânico.
     */
    private void gerarDirecaoAleatoria() {
        int antigoDx = dx;
        int antigoDy = dy;
        
        // 8 direções principais
        int[] angulosPossiveis = {0, 45, 90, 135, 180, 225, 270, 315};
        
        do {
            int anguloGraus = angulosPossiveis[Greenfoot.getRandomNumber(8)];
            double anguloRadianos = Math.toRadians(anguloGraus);
            dx = (int) Math.round(VELOCIDADE * Math.cos(anguloRadianos));
            dy = (int) Math.round(VELOCIDADE * Math.sin(anguloRadianos));
        } while (dx == antigoDx && dy == antigoDy); // Evita repetir a mesma direção
    }
}