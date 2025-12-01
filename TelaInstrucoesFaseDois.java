import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de instruções do jogo da fase 2.
 * 
 * Esta classe exibe as instruções e controles do jogo antes de iniciar
 * a partida. O jogador pode ler as orientações sobre como jogar e, ao
 * pressionar Enter, inicia o jogo na floresta assombrada.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class TelaInstrucoesFaseDois extends TelaInstrucoes {
    /**
     * Construtor da classe TelaInstrucoes.
     * 
     * Cria o mundo de instruções com dimensões 1080x700 pixels e passa pra superclasse, carrega
     * a imagem de fundo com as instruções de jogo da fase 2 e inicia a reprodução
     * da música ambiente da tela de instruções.
     */
    public TelaInstrucoesFaseDois() {    
        super(1080, 700, 1); 
        GreenfootImage backInstrucoesFaseDois = new GreenfootImage("instrucoes_fase2.png");
        backInstrucoesFaseDois.scale(getWidth(), getHeight());
        setBackground(backInstrucoesFaseDois);
        ControladorAudio.tocarMusica("audio_instrucoes.wav");
        ControladorAudio.setVolume(70);
    }
    
    /**
     * Método act() executado continuamente enquanto as instruções são exibidas.
     * 
     * Monitora a entrada do jogador para iniciar o jogo quando estiver pronto.
     */
    public void act() {
        inicializarJogo();
    }
    
    /**
     * Verifica se o jogador pressionou Enter para iniciar o jogo.
     * 
     * Quando a tecla Enter é pressionada, transiciona da tela de instruções
     * para o mundo da fase dois.
     */
    @Override
    protected void inicializarJogo() {
        if(Greenfoot.isKeyDown("enter")){
            //Greenfoot.setWorld(new TelaFaseDois());
        }
    }
}