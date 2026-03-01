package com.mycompany.juego;

import java.awt.*;

public class Jugador {

    private int x;
    private int y;
    private int tamaño = 5;

    public void actualizarPosicion(int mouseX, int mouseY) {
        this.x = mouseX;
        this.y = mouseY;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(x - tamaño/2, y - tamaño/2, tamaño, tamaño);
    }

    public Rectangle getBounds() {
        return new Rectangle(x - tamaño/2, y - tamaño/2, tamaño, tamaño);
    }

    public int getX() { return x; }
    public int getY() { return y; }
}