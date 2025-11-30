import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Gerenciador especializado para construção e posicionamento de paredes no cenário.
 * 
 * Gerencia toda a lógica de criação do layout da casa, incluindo paredes externas,
 * divisórias internas e elementos decorativos. Utiliza coordenadas precisas para
 * copiar o cenario background 'Casa', com diferentes tipos de paredes para
 * estruturas principais e elementos decorativos.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */
public class GerenciadorParedes {
    /** Referência ao mundo Casa onde as paredes serão adicionadas */
    private Casa mundo;

    /**
     * Construtor do gerenciador de paredes.
     * 
     * @param mundo Mundo Casa no qual as paredes serão construídas
     */
    public GerenciadorParedes(Casa mundo) {
        this.mundo = mundo;
    }

    /**
     * Carrega todo o cenário de paredes da casa.
     * 
     * Executa a sequência completa de construção: paredes externas
     * que delimitam os limites da casa, paredes internas que criam
     * divisórias e cômodos, e elementos decorativos que compõem a
     * ambientação do cenário.
     */
    public void carregarCenario() {
        construirParedesExternas();
        construirParedesInternas();
        construirDecoracao();
    }

    /**
     * Constrói as paredes externas que definem os limites da casa.
     * 
     * Cria um perímetro completo com paredes horizontais superior
     * e inferior, e paredes verticais laterais. Utiliza coordenadas
     * ajustadas para o tamanho de 1080x700 pixels do mundo.
     */
    private void construirParedesExternas() {
        // Paredes horizontais superiores
        for (int x = 22; x <= 1058; x += 50) {  // 1080 - 22 = 1058
            criarParedeHorizontal(x, 2);
        }

        // Paredes horizontais inferiores 
        for (int x = 49; x <= 1056; x += 50) {  // 1080 - 24 = 1056
            criarParedeHorizontal(x, 696);
        }

        // Paredes verticais esquerda
        for (int y = 32; y <= 692; y += 30) {
            criarParedeVertical(2, y);
        }

        // Paredes verticais direita
        int[] alturasDireita = {19, 84, 178, 259, 323, 386, 474, 541, 622, 682};
        for (int y : alturasDireita) {
            criarParedeVertical(1076, y);
        }
    }

    /**
     * Constrói as paredes internas que dividem os cômodos da casa.
     * 
     * Adiciona paredes especiais com comprimentos e alturas
     * personalizadas para criar salas, corredores e áreas específicas
     * do layout interno da casa.
     */
    private void construirParedesInternas() {
        // PAREDES H ESPECIAIS (com comprimento)
        criarParedeHorizontal(91, 355, 150);
        criarParedeHorizontal(49, 811, 230);
        criarParedeHorizontal(350, 357, 200);
        criarParedeHorizontal(109, 503, 100);
        criarParedeHorizontal(566, 202, 50);
        criarParedeHorizontal(671, 204, 50);
        criarParedeHorizontal(935, 204, 500);
        criarParedeHorizontal(932, 384, 500);
        criarParedeHorizontal(975, 554, 200);
        criarParedeHorizontal(7, 503, 200);
        criarParedeHorizontal(736, 554, 100);
        criarParedeHorizontal(466, 357, 150);
        criarParedeHorizontal(290, 503, 150);
        criarParedeHorizontal(191, 503, 100);

        // PAREDES V ESPECIAIS (com altura)
        criarParedeVertical(539, 95, 330);
        criarParedeVertical(294, 407, 100);
        criarParedeVertical(293, 445, 70);
        criarParedeVertical(686, 244, 80);
        criarParedeVertical(685, 365, 30);
        criarParedeVertical(539, 455, 230);
        criarParedeVertical(293, 485, 25);
        criarParedeVertical(685, 417, 100);
        criarParedeVertical(685, 543, 30);
        criarParedeVertical(1076, 165, 150);
        criarParedeVertical(539, 670, 40);
        criarParedeVertical(366, 670, 40);
    }

    /**
     * Adiciona elementos decorativos e detalhes arquitetônicos à casa.
     * 
     * Inclui paredes menores que representam móveis, estantes,
     * balcões e outros elementos que compõem a ambientação sem
     * necessariamente criar divisórias completas.
     */
    private void construirDecoracao() {
        // ==== PAREDES HORIZONTAIS ====
        
        criarParedeHorizontal(376, 226, 68);
        criarParedeHorizontal(371, 101, 55);
        criarParedeHorizontal(41, 646, 20);
        criarParedeHorizontal(563, 172, 50);
        criarParedeHorizontal(603, 51, 50);
        criarParedeHorizontal(731, 74, 75);
        criarParedeHorizontal(972, 244, 80);
        criarParedeHorizontal(720, 442, 35);
        criarParedeHorizontal(973, 489, 40);
        criarParedeHorizontal(973, 455, 40);
        criarParedeHorizontal(974, 472, 50); 
        criarParedeHorizontal(31, 182, 40);
        criarParedeHorizontal(79, 58, 50);
        criarParedeHorizontal(147, 48, 60);
        criarParedeHorizontal(493, 40, 60);
        criarParedeHorizontal(512, 74, 25);
        criarParedeHorizontal(71, 255, 100);
        criarParedeHorizontal(74, 324, 100);
        criarParedeHorizontal(74, 301, 100);
        criarParedeHorizontal(74, 277, 100);
        criarParedeHorizontal(407, 399, 80);
        criarParedeHorizontal(316, 529, 60);
        criarParedeHorizontal(202, 192, 30);
        criarParedeHorizontal(206, 150, 40);
        criarParedeHorizontal(1040, 361, 40);
        criarParedeHorizontal(47, 526, 40);
        criarParedeHorizontal(160, 517, 30);
        criarParedeHorizontal(215, 677, 35);
        criarParedeHorizontal(265, 520, 30);
        criarParedeHorizontal(789, 94, 35);
        criarParedeHorizontal(764, 121, 15);
        criarParedeHorizontal(779, 109, 15);
        criarParedeHorizontal(1040, 33, 15);
        criarParedeHorizontal(802, 227, 50);

        // ==== PAREDEDES VERTICAIS ====
        criarParedeVertical(369, 535, 78);
        criarParedeVertical(222, 173, 45);
        criarParedeVertical(187, 171, 45);
        criarParedeVertical(357, 378, 45);
        criarParedeVertical(459, 378, 45);
        criarParedeVertical(313, 479, 45);
        criarParedeVertical(627, 30, 45);
        criarParedeVertical(690, 47, 60);
        criarParedeVertical(770, 41, 69);
        criarParedeVertical(925, 225, 40);
        criarParedeVertical(746, 415, 40);
        criarParedeVertical(102, 40, 34);

        // === PAREDES VERTICAIS DE SUPORTE ===
        criarParedeVertical(400, 160);
        criarParedeVertical(63, 591);
        criarParedeVertical(347, 161);
        criarParedeVertical(584, 119);
        criarParedeVertical(985, 108);
        criarParedeVertical(584, 57);
        criarParedeVertical(965, 108);
        criarParedeVertical(50, 131);
        criarParedeVertical(985, 108);
        criarParedeVertical(1005, 108);
        criarParedeVertical(1026, 107);
        criarParedeVertical(1047, 107);
        criarParedeVertical(1022, 305);
    }

    /**
     * Cria uma parede horizontal padrão na posição especificada.
     * 
     * @param x Coordenada X do centro da parede
     * @param y Coordenada Y do centro da parede
     */
    private void criarParedeHorizontal(int x, int y) {
        Parede parede = Parede.horizontal();
        mundo.addObject(parede, x, y);
    }

    /**
     * Cria uma parede vertical padrão na posição especificada.
     * 
     * @param x Coordenada X do centro da parede
     * @param y Coordenada Y do centro da parede
     */
    private void criarParedeVertical(int x, int y) {
        Parede parede = Parede.vertical();
        mundo.addObject(parede, x, y);
    }

    /**
     * Cria uma parede horizontal especial com comprimento customizado.
     * 
     * @param x Coordenada X do centro da parede
     * @param y Coordenada Y do centro da parede
     * @param comprimento Comprimento da parede em pixels
     */
    private void criarParedeHorizontal(int x, int y, int comprimento) {
        Parede parede = Parede.horizontal(comprimento);
        mundo.addObject(parede, x, y);
    }

    /**
     * Cria uma parede vertical especial com altura customizada.
     * 
     * @param x Coordenada X do centro da parede
     * @param y Coordenada Y do centro da parede
     * @param altura Altura da parede em pixels
     */
    private void criarParedeVertical(int x, int y, int altura) {
        Parede parede = Parede.vertical(altura);
        mundo.addObject(parede, x, y);
    }
}