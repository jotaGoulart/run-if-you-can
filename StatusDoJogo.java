import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe responsável por gerenciar o estado global do jogo.
 * 
 * Implementa um sistema estático que mantém e controla os principais
 * atributos do jogador como moedas, vidas e estado da chave entre
 * diferentes cenários e mundos do jogo.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class StatusDoJogo {
    
    /** Quantidade atual de moedas coletadas pelo jogador */
    private static int moedas = 0;
    
    /** Número atual de vidas do jogador */
    private static int vidas = 3;
    
    /** Indica se o jogador possui a chave para progressão no jogo */
    private static boolean temChave = false;
    
    /**
     * Adiciona moedas ao total do jogador.
     * 
     * @param valor Quantidade de moedas a serem adicionadas (valor positivo)
     */
    public static void addMoeda(int valor) {
        moedas += valor;
    }
    
    /**
     * Retorna a quantidade atual de moedas.
     * 
     * @return Número total de moedas coletadas
     */
    public static int getMoedas() {
        return moedas;
    }
    
    /**
     * Define um valor específico para as vidas do jogador.
     * 
     * @param valor Novo número de vidas (evite negativo)
     */
    public static void setVidas(int valor) {
        vidas = valor;
    }
    
    /**
     * Retorna o número atual de vidas do jogador.
     * 
     * @return Quantidade de vidas restantes
     */
    public static int getVidas() {
        return vidas;
    }
    
    /**
     * Reduz uma vida do jogador, se houver vidas disponíveis.
     * 
     * Utilizado quando o jogador sofre dano ou é derrotado por inimigos.
     * Garante que as vidas não ficarão negativas.
     */
    public static void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }
    
    /**
     * Reinicia todos os status do jogo para os valores padrão.
     * 
     * Deve ser chamado ao iniciar uma nova partida ou quando o jogador
     * reinicia o jogo após game over.
     */
    public static void resetar() {
        moedas = 0;
        vidas = 3;
        temChave = false;
    }
    
    /**
     * Define o estado de posse da chave pelo jogador.
     * 
     * @param valor true se o jogador coletou a chave, false caso contrário
     */
    public static void chaveColetada(boolean valor) {
        temChave = valor;
    }
    
    /**
     * Verifica se o jogador possui a chave necessária para progressão.
     * 
     * @return true se o jogador tem a chave, false caso contrário
     */
    public static boolean getChave() {
        return temChave;
    }
}