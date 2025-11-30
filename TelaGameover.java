import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de Game Over do jogo.
 * 
 * Esta classe é exibida quando o jogador perde todas as vidas ou é capturado
 * pelo Sequestrador. Mostra uma tela de derrota e reproduz uma música de
 * game over. O jogador pode reiniciar o jogo através do botão de restart.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class TelaGameover extends World {
    private BotaoRestart restart;
    /**
     * Construtor da classe TelaGameover.
     * 
     * Cria o mundo de Game Over com dimensões 1080x700 pixels, inicia a
     * reprodução da música de derrota e prepara a interface visual com
     * a tela de Game Over e botão de reinício.
     */
    public TelaGameover() {    
        super(1080, 700, 1); 
        ControladorAudio.tocarMusica("audio_game_over.wav");
        ControladorAudio.setVolume(65);
        preparar();
    }
    
    /**
     * Prepara a interface visual da tela de Game Over.
     * 
     * Carrega e exibe a imagem de fundo da tela de derrota e adiciona
     * o botão que permite ao jogador reiniciar o jogo.
     */
    private void preparar() {
        GreenfootImage backGameover = new GreenfootImage("tela_gameover.png");
        backGameover.scale(getWidth(), getHeight());
        setBackground(backGameover);
        
        restart = new BotaoRestart();
        addObject(restart, 925, 605);
    }
    
    public void act() {
        restart.checarClick(new TelaInstrucoes());
    }
}