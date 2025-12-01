import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa um conjunto de moedas coletáveis no jogo.
 * 
 * As moedas são itens que o jogador pode coletar para aumentar seu
 * score durante a partida. Quando o jogador interage com as moedas, 
 * elas são adicionadas ao contador global e removidas do mundo. 
 * Utiliza uma imagem mínima para detecção de colisão enquanto mantém 
 * a estética do cenário limpa.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Moedas extends Actor  
{
    /** Quantidade de moedas que este objeto representa */
    private int moedas;
    
    /**
     * Construtor da classe Moedas.
     * 
     * Inicializa o objeto com uma quantidade específica de moedas
     * e configura uma área de colisão mínima para detecção pelo 
     * jogador, mantendo a interface visual limpa. Com uma hitbox
     * de 40x50.
     * 
     * @param moedas Quantidade de moedas que este objeto contém 
     */
    public Moedas(int moedas) {
        this.moedas = moedas;
        GreenfootImage img = new GreenfootImage(1, 1); 
        img.scale(40, 50); 
        setImage(img); 
    }

    /**
     * Processa a coleta das moedas pelo jogador.
     * 
     * Exibe mensagem informativa formatada com quebras de linha, 
     * reproduz efeito sonoro característico de coleta, adiciona  
     * as moedas ao contador global do jogo e remove este objeto
     * do mundo. A interação é pausada até a confirmação do jogador. 
     */
    public void investigarMoedas(Mensagem mensagem) {
        ControladorAudio.efeitosSonoros("coletar_moedas.wav"); 
        PlayerStats.getInstancia().addMoeda(moedas);
        mensagemColetarMoedas(mensagem);
        getWorld().removeObject(this);
    }
    
    /**
     * Exibe mensagem informativa sobre a coleta das moedas.
     */
    private void mensagemColetarMoedas(Mensagem mensagem) {
        if (PlayerStats.getInstancia().getMoedas() == 10) {
            mensagem.mostrar("Você encontrou todas as moedas da casa! Procure fugir imediatamente!");
        } else {
            mensagem.mostrar("Você encontrou " + moedas + " moedas!");
        }
    }
}
