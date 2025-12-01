import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe principal do mundo do jogo, representando a casa assombrada onde ocorre a ação.
 * 
 * Esta classe é responsável por:
 * - Inicializar o cenário do jogo com posicionamento aleatório do baú
 * - Gerenciar a música de fundo (normal e de perseguição)
 * - Carregar todos os elementos do jogo (mobs, HUD, paredes, pistas)
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class MapaFaseDois extends World {
    /** Número aleatório (0-2) que define a localização do baú no mapa */
    private int numEnigma = Greenfoot.getRandomNumber(3);

    /** Nome do arquivo de música atualmente em reprodução */
    private String musicaAtual = "";

    /** Contador usado para controlar a transição suave entre músicas após perseguição */
    private int contadorTrocaMusica = 0;

    /**
     * Construtor da classe Casa.
     * 
     * Inicializa o mundo do jogo com dimensões 1080x700 pixels e carrega todos
     * os elementos necessários: cenário, mobs, HUD, pistas e sistema de áudio.
     * A posição do baú é determinada aleatoriamente no início, com um sistema
     * de trocas de cenário.
     */
    public MapaFaseDois() {    
        super(1080, 700, 1); 
        carregarMobs();
        carregarAntidotoEMoedas();
        carregarHUD();

        ControladorAudio.tocarMusica("fase1_casa.wav");
        musicaAtual = "fase1_casa.wav";
        ControladorAudio.setVolume(20);

        GerenciadorParedes gerenciador = new GerenciadorParedes(this, "fase2");
        gerenciador.carregarCenario();
    }

    /**
     * Carrega o HUD (Head-Up Display) do jogo.
     * 
     * Reseta o estado do jogo para valores iniciais e adiciona o objeto
     * HUD na posição superior esquerda da tela para exibir vidas, moedas
     * e o cronômetro para achar o antídoto.
     */
    private void carregarHUD() {
        addObject(new HUDFaseDois(120), 340, 37);
    }

    /**
     * Carrega o as moedas e o antídoto.
     */
    private void carregarAntidotoEMoedas() {
        addObject(new Moedas(3), 755, 688);
        addObject(new Moedas(2), 227, 80);
        
        addObject(new Antidoto(), 540, 310);
    }

    /**
     * Carrega todos os mobs (personagens móveis) no jogo.
     */
    private void carregarMobs() {
        //zumbis

        addObject(new Player(), 930, 25);
    }
}