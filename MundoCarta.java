import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o mundo de visualização das cartas/pistas do jogo.
 * 
 * Esta classe é responsável por exibir em tela cheia uma carta específica
 * que contém pistas sobre o enigma do lobisomem. O jogador pode ler a carta
 * e retornar ao mundo anterior pressionando Enter.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class MundoCarta extends World {
    /** Número identificador da carta a ser exibida (1, 2 ou 3) */
    private int numeroCarta;
    
    /** Referência ao mundo anterior para permitir retorno após leitura */
    private World mundoAnterior;
    
    /**
     * Construtor da classe MundoCarta.
     * 
     * Cria um mundo de tamanho fixo 800x600 pixels para exibir a carta
     * especificada. Armazena a referência do mundo anterior para permitir
     * que o jogador retorne após ler a pista.
     * 
     * @param numeroCarta Número da carta a ser exibida (corresponde ao arquivo carta'N'_lobisomem.png)
     * @param mundoAnterior Referência ao mundo de onde o jogador veio (Casa)
     */
    public MundoCarta(int numeroCarta, World mundoAnterior) {
        super(800, 600, 1);
        this.numeroCarta = numeroCarta;
        this.mundoAnterior = mundoAnterior;
        prepararCarta();
    }
    
    /**
     * Prepara e exibe a imagem da carta como fundo do mundo.
     * 
     * Carrega a imagem correspondente ao número da carta (carta1_lobisomem.png,
     * carta2_lobisomem.png, etc.) e redimensiona para ocupar toda a tela,
     * permitindo que o jogador leia a pista completa.
     */
    private void prepararCarta() {
        GreenfootImage imagemCarta = new GreenfootImage("carta" + numeroCarta + "_lobisomem.png");
        
        imagemCarta.scale(getWidth(), getHeight());
        setBackground(imagemCarta);
    }
    
    /**
     * Método act() executado continuamente enquanto a carta está sendo exibida.
     * 
     * Monitora o pressionamento da tecla Enter para permitir que o jogador
     * retorne ao mundo anterior após ler a carta.
     */
    public void act() {
        if (Greenfoot.isKeyDown("enter")) {
            if (mundoAnterior != null) {
                Greenfoot.setWorld(mundoAnterior);
            }
        }
    }
}