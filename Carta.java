import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Carta extends Actor {
    private int numeroCarta;
    private World mundoMapa;
    private boolean jogadorPerto = false;
    
    public Carta(int numeroCarta, World mundoMapa) {
        this.numeroCarta = numeroCarta;
        this.mundoMapa = mundoMapa;
        setImage(new GreenfootImage(1, 1));
    }
    
    public void act() {
        jogadorPerto = isTouching(Player.class);
        
        if (jogadorPerto && Greenfoot.isKeyDown("e")) {
            abrirCarta();
        }
    }
    
    private void abrirCarta() {
        Greenfoot.setWorld(new MundoCarta(numeroCarta, mundoMapa));
    }
    
    public boolean isJogadorPerto() {
        return jogadorPerto;
    }
    
    public void investigarCarta() {
        abrirCarta();
    }
}