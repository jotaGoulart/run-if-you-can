import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o baú contendo a chave necessária para escapar da casa.
 * 
 * Esta classe implementa o sistema de enigma do jogo. O jogador precisa
 * descobrir a senha correta através das pistas espalhadas
 * pela casa para obter a chave que abrw a porta de fuga.
 * 
 * O baú interage com o jogador através de diálogos e valida a resposta
 * do enigma, recompensando com a chave se estiver correta.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Bau extends Actor {
    /** Indica se ainda há uma chave dentro do baú */
    private boolean cofreTemChave = true;
    
    /** Indica se o jogador está próximo ao baú para interação */
    private boolean jogadorPerto = false;
    
    /**
     * Construtor da classe Bau.
     * 
     * Inicializa o baú com uma imagem invisível de tamanho 40x50 pixels.
     * A imagem é pequena e transparente pois o baú está desenhado no
     * cenário de fundo. Apenas aumenta sua hitbox.
     */
    public Bau() {
        GreenfootImage img = new GreenfootImage(1, 1); 
        img.scale(40, 50); 
        setImage(img); 
    }
    
    /**
     * Método act() executado continuamente.
     * 
     * Verifica a cada frame se o jogador está tocando o baú para
     * permitir a interação quando a tecla 'E' for pressionada.
     */
    public void act() {
        jogadorPerto = isTouching(Player.class);
    }
    
    /**
     * Método chamado quando o jogador interage com o baú.
     * 
     * Gerencia todo o fluxo de interação com o baú:
     * 1. Verifica se a chave já foi coletada
     * 2. Solicita ao jogador que digite a senha do enigma
     * 3. Valida a resposta (senha correta: "lobisomem")
     * 4. Se correto, permite coletar a chave; se errado, exibe mensagem de erro
     */
    public void investigarBau(Mensagem mensagem) {
        if (!cofreTemChave) {
            mensagem.mostrar("Você já coletou! Procure pela saída se não quiser virar comida de porcos!");
            return;
        }
        String senha = Greenfoot.ask("Você encontrou um baú velho e empoeirado, mas precisa de uma senha para abrí-lo.\n\nDigite a senha:");
        if (senha != null && senha.equalsIgnoreCase("lobisomem")) {
            abrirBau();
        } else {
            mensagem.mostrar("Você errou! Pressione 'enter' para fechar.\n\n Tente novamente e preste muita atenção nas pistas!");
        }
    }
    
    /**
     * Abre o baú e permite ao jogador coletar a chave.
     * 
     * Exibe um diálogo perguntando se o jogador deseja pegar a chave.
     * Se confirmar (digitando "s"), a chave é adicionada ao inventário
     * do jogador através do StatusDoJogo e o baú fica vazio.
     */
    private void abrirBau() {
        String resposta = Greenfoot.ask("O baú foi aberto! Você encontrou uma chave.\n\nDeseja pegar? (s/n)");
        if (resposta != null && resposta.equalsIgnoreCase("s")) {
            PlayerStats.getInstancia().chaveColetada(true);
            cofreTemChave = false;
        }
    }
    
    /**
     * Verifica se o jogador está próximo ao baú.
     * 
     * @return true se o jogador está tocando o baú, false caso contrário
     */
    public boolean isJogadorPerto() {
        return jogadorPerto;
    }
}