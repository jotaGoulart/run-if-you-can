import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe responsável por gerenciar o estado global do jogo.
 * 
 * Implementa um sistema singleton que mantém e controla os principais
 * atributos do jogador como moedas, vidas, chave e antídoto entre
 * diferentes cenários e mundos do jogo.
 * 
 * Utiliza o padrão Singleton para garantir uma única instância
 * compartilhada em todo o jogo.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public class PlayerStats {
    
    /** Instância única da classe (padrão Singleton) */
    private static PlayerStats instancia;
    
    /** Quantidade atual de moedas coletadas pelo jogador */
    private int moedas;
    
    /** Número atual de vidas do jogador */
    private int vidas;
    
    /** Indica se o jogador possui a chave para progressão no jogo */
    private boolean temChave;
    
    /** Indica se o jogador possui o antídoto para se curar */
    private boolean temAntidoto;
    
    /**
     * Construtor privado para implementar o padrão Singleton.
     * 
     * Inicializa os valores padrão do jogador:
     * - 0 moedas
     * - 3 vidas
     * - Sem chave
     * - Sem antídoto
     */
    private PlayerStats() {
        this.moedas = 0;
        this.vidas = 3;
        this.temChave = false;
        this.temAntidoto = false;
    }
    
    /**
     * Retorna a instância única de PlayerStats.
     * 
     * Se não existir uma instância, cria uma nova. Caso contrário,
     * retorna a instância existente (padrão Singleton).
     * 
     * @return Instância única de PlayerStats
     */
    public static PlayerStats getInstancia() {
        if (instancia == null) {
            instancia = new PlayerStats();
        }
        return instancia;
    }
    
    /**
     * Adiciona moedas ao total do jogador.
     * 
     * @param valor Quantidade de moedas a serem adicionadas (valor positivo)
     */
    public void addMoeda(int valor) {
        moedas += valor;
    }
    
    /**
     * Retorna a quantidade atual de moedas.
     * 
     * @return Número total de moedas coletadas
     */
    public int getMoedas() {
        return moedas;
    }
    
    /**
     * Define um valor específico para as vidas do jogador.
     * 
     * @param valor Novo número de vidas (evite negativo)
     */
    public void setVidas(int valor) {
        vidas = valor;
    }
    
    /**
     * Retorna o número atual de vidas do jogador.
     * 
     * @return Quantidade de vidas restantes
     */
    public int getVidas() {
        return vidas;
    }
    
    /**
     * Reduz uma vida do jogador, se houver vidas disponíveis.
     * 
     * Utilizado quando o jogador sofre dano ou é derrotado por inimigos.
     * Garante que as vidas não ficarão negativas.
     */
    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }
    
    /**
     * Define o estado de posse da chave pelo jogador.
     * 
     * @param valor true se o jogador coletou a chave, false caso contrário
     */
    public void chaveColetada(boolean valor) {
        temChave = valor;
    }
    
    /**
     * Verifica se o jogador possui a chave necessária para progressão.
     * 
     * @return true se o jogador tem a chave, false caso contrário
     */
    public boolean getChave() {
        return temChave;
    }
    
    /**
     * Define o estado de posse do antídoto pelo jogador.
     * 
     * Quando o jogador coleta o antídoto na Fase 2, este método
     * deve ser chamado para marcar a conclusão do objetivo.
     * 
     * @param valor true se o jogador coletou o antídoto, false caso contrário
     */
    public void antidotoColetado(boolean valor) {
        temAntidoto = valor;
    }
    
    /**
     * Verifica se o jogador possui o antídoto.
     * 
     * Útil para verificar se o jogador completou o objetivo da Fase 2
     * ou para validar condições de vitória.
     * 
     * @return true se o jogador tem o antídoto, false caso contrário
     */
    public boolean getAntidoto() {
        return temAntidoto;
    }
    
    /**
     * Reinicia todos os status do jogo para os valores padrão.
     * 
     * Deve ser chamado ao iniciar uma nova partida ou quando o jogador
     * reinicia o jogo após game over. Reseta:
     * - Moedas para 0
     * - Vidas para 3
     * - Remove a chave
     * - Remove o antídoto
     */
    public void resetar() {
        moedas = 0;
        vidas = 3;
        temChave = false;
        temAntidoto = false;
    }
}