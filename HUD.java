import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o HUD (Head-Up Display) do jogo.
 * 
 * Exibe informações vitais para o jogador durante a partida de forma
 * visualmente atrativa, incluindo contadores de vidas e moedas, além
 * do status da chave. Atualiza-se continuamente para refletir o estado
 * atual do jogo com efeitos visuais elaborados.
 * 
 * O HUD utiliza coordenadas fixas para posicionamento preciso dos
 * elementos visuais, otimizando desempenho e mantendo consistência
 * visual.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class HUD extends Actor {
    /** Largura total do HUD em pixels */
    private static final int LARGURA_HUD = 220;
    
    /** Altura total do HUD em pixels */
    private static final int ALTURA_HUD = 45;
    
    /** Cor de fundo do HUD (totalmente transparente) */
    private static final Color COR_FUNDO = new Color(0, 0, 0, 0);

    /**
     * Construtor da classe HUD.
     * 
     * Inicializa o display criando a imagem inicial com base no estado
     * atual do jogo, preparando todos os elementos visuais para exibição.
     */
    public HUD() {
        atualizar();
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Garante que o HUD sempre reflita o estado mais recente do jogo,
     * atualizando-se a cada frame para mostrar mudanças em tempo real.
     */
    public void act() {
        atualizar();
    }

    /**
     * Atualiza toda a interface do HUD.
     * 
     * Redesenha completamente a interface com base nos valores atuais
     * do jogo, aplicando efeitos visuais sofisticados como sombras,
     * gradientes e realces para melhor legibilidade e apelo visual.
     * As coordenadas são otimizadas para posicionamento preciso dos
     * elementos de UI.
     */
    private void atualizar() {
        GreenfootImage img = new GreenfootImage(LARGURA_HUD, ALTURA_HUD);
        
        // Fundo totalmente transparente
        img.setColor(COR_FUNDO);
        img.fill();
        
        // === VIDAS (Esquerda) ===
        // Sombra do círculo
        img.setColor(new Color(0, 0, 0, 80));
        img.fillOval(12, 15, 26, 26);
        
        // Círculo vermelho com gradiente simulado
        img.setColor(new Color(220, 50, 50));
        img.fillOval(10, 12, 26, 26);
        img.setColor(new Color(255, 80, 80));
        img.fillOval(11, 13, 24, 24);
        
        // Borda interna brilhante
        img.setColor(new Color(255, 120, 120, 150));
        img.drawOval(12, 14, 22, 22);
        
        // Borda externa escura
        img.setColor(new Color(150, 30, 30));
        img.drawOval(10, 12, 26, 26);
        
        // Coração centralizado
        img.setColor(Color.WHITE);
        img.drawString("♥", 17, 29);
        
        // Número de vidas com sombra (ao lado)
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(String.valueOf(StatusDoJogo.getVidas()), 42, 29);
        img.setColor(Color.WHITE);
        img.drawString(String.valueOf(StatusDoJogo.getVidas()), 41, 28);
        
        // === MOEDAS (Centro) ===
        // Sombra
        img.setColor(new Color(0, 0, 0, 80));
        img.fillOval(92, 15, 26, 26);
        
        // Círculo dourado com gradiente
        img.setColor(new Color(200, 150, 0));
        img.fillOval(90, 12, 26, 26);
        img.setColor(new Color(255, 215, 0));
        img.fillOval(91, 13, 24, 24);
        
        // Brilho interno
        img.setColor(new Color(255, 240, 150, 150));
        img.drawOval(92, 14, 22, 22);
        
        // Borda externa
        img.setColor(new Color(160, 120, 0));
        img.drawOval(90, 12, 26, 26);
        
        // Símbolo $ centralizado
        img.setColor(new Color(150, 110, 0));
        img.drawString("$", 97, 29);
        
        // Número de moedas com sombra
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(String.valueOf(StatusDoJogo.getMoedas()), 122, 29);
        img.setColor(Color.WHITE);
        img.drawString(String.valueOf(StatusDoJogo.getMoedas()), 121, 28);
        
        // === CHAVE (Direita) ===
        if (StatusDoJogo.getChave()) {
            // CHAVE COLETADA - Verde brilhante
            
            // Sombra
            img.setColor(new Color(0, 0, 0, 80));
            img.fillOval(172, 15, 26, 26);
            
            // Círculo verde com gradiente
            img.setColor(new Color(60, 200, 60));
            img.fillOval(170, 12, 26, 26);
            img.setColor(new Color(100, 255, 100));
            img.fillOval(171, 13, 24, 24);
            
            // Brilho interno
            img.setColor(new Color(180, 255, 180, 150));
            img.drawOval(172, 14, 22, 22);
            
            // Borda externa
            img.setColor(new Color(40, 150, 40));
            img.drawOval(170, 12, 26, 26);
            
            // Emoji chave centralizado
            img.setColor(Color.WHITE);
            img.drawString("🔑", 175, 29);
            
        } else {
            // SEM CHAVE - Cinza apagado
            
            // Sombra
            img.setColor(new Color(0, 0, 0, 60));
            img.fillOval(172, 15, 26, 26);
            
            // Círculo cinza
            img.setColor(new Color(50, 50, 60));
            img.fillOval(170, 12, 26, 26);
            img.setColor(new Color(70, 70, 80));
            img.fillOval(171, 13, 24, 24);
            
            // Borda externa
            img.setColor(new Color(40, 40, 50));
            img.drawOval(170, 12, 26, 26);
            
            // Emoji chave apagado centralizado
            img.setColor(new Color(100, 100, 110, 180));
            img.drawString("🔑", 175, 29);
        }
        
        setImage(img);
    }
}