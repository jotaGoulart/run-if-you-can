import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a porta de fuga final do jogo.
 * 
 * Atua como um ponto de interação invisível com hitbox ampliada (40x50 pixels)
 * para facilitar a interação do jogador. A porta permanece visualmente invisível
 * mas possui uma área de colisão generosa que permite ao jogador encontrá-la
 * e interagir mais facilmente no cenário.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */
public class PortaFuga extends Actor {
    /** indica se o jogador está próximo para interação */
    private boolean jogadorPerto = false;
    
    /**
     * Construtor da classe PortaFuga.
     * 
     * Cria um ator invisível com hitbox ampliada de 40x50 pixels para
     * facilitar a detecção de colisão com o jogador, mantendo a
     * invisibilidade visual mas com área de interação acessível.
     */
    public PortaFuga() {
        GreenfootImage imagemInvisivel = new GreenfootImage(1, 1);
        imagemInvisivel.scale(40, 50);
        setImage(imagemInvisivel);
    }
    
    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Atualiza o estado de proximidade do jogador para controle
     * de exibição de mensagens de interação.
     */
    public void act() {
        jogadorPerto = isTouching(Player.class);
    }
    
    /**
     * Tenta abrir a porta verificando se o jogador possui a chave.
     * 
     * Executa a lógica principal de interação com a porta, decidindo
     * entre abrir (se chave disponível) ou manter trancada.
     */
    public void tentarAbrir(Mensagem mensagem) {
        if (PlayerStats.getInstancia().getChave()) {
            abrirPorta();
        } else {
            portaTrancada(mensagem);
        }
    }
    
    /**
     * Processa a abertura da porta e confirmação de escape.
     * 
     * Solicita confirmação do jogador antes de finalizar o jogo
     * com vitória, garantindo que a decisão seja intencional.
     */
    private void abrirPorta() {
        String resposta = Greenfoot.ask("Você destrancou a porta! Deseja fugir da casa? (s/n)");
        
        if (resposta != null && resposta.equalsIgnoreCase("s")) {
            escapar();
        }
    }
    
    /**
     * Finaliza o jogo com vitória, transicionando para tela de escape.
     */
    private void escapar() {
        Greenfoot.setWorld(new TelaEscapou());
    }
    
    /**
     * Informa ao jogador que a porta está trancada e requer chave.
     */
    private void portaTrancada(Mensagem mensagem) {
        mensagem.mostrar("A porta está trancada. Você precisa da chave!");
    }
    
    /**
     * Verifica se o jogador está próximo da porta para interação.
     * 
     * @return true se o jogador está tocando na porta, false caso contrário
     */
    public boolean isJogadorPerto() {
        return jogadorPerto;
    }
}