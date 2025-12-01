import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de vitória do jogo.
 * 
 * Esta classe é exibida quando o jogador consegue escapar da casa assombrada
 * com sucesso. Mostra uma tela de congratulações e reproduz uma música de
 * celebração. O jogador pode retornar ao menu principal através do botão.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class TelaEscapou extends World {
    private BotaoGetBack getback;
    private BotaoFaseDois faseDois;
    /**
     * Construtor da classe TelaEscapou.
     * 
     * Cria o mundo de vitória com dimensões 1080x700 pixels, inicia a
     * reprodução da música de celebração e prepara a interface visual
     * com a tela de sucesso e botão de retorno.
     */
    public TelaEscapou() {    
        super(1080, 700, 1); 
        
        ControladorAudio.tocarMusica("audio_escapou.wav");
        ControladorAudio.setVolume(35);
        
        preparar();
    }
    
    /**
     * Prepara a interface visual da tela de vitória.
     * 
     * Carrega e exibe a imagem de fundo da tela de sucesso e adiciona
     * o botão que permite ao jogador retornar ao menu principal.
     */
    private void preparar() {
        GreenfootImage backScape = new GreenfootImage("tela_escapou.png");
        backScape.scale(getWidth(), getHeight());
        setBackground(backScape);
        
        getback = new BotaoGetBack();
        addObject(getback, 205, 615);
        
        faseDois = new BotaoFaseDois();
        addObject(faseDois, 895, 615);
    }
    
    public void act() {
        getback.checarClick(new TelaStart());
        faseDois.checarClick(new TelaInstrucoesFaseDois());
    }
}