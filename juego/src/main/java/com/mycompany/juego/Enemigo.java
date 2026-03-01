package com.mycompany.juego;

import java.awt.*;

public class Enemigo {

    public enum TipoMovimiento {
        PERSEGUIDOR,
        LINEAL,
        SENO,
        ESPIRAL,
        CIRCULAR
    }

    private double x;
    private double y;
    private double velocidad;
    private double angulo;
    private TipoMovimiento tipo;

    private final int tamaño = 12;

    public Enemigo(double x, double y, double velocidad, TipoMovimiento tipo) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
        this.tipo = tipo;
        this.angulo = Math.random() * Math.PI * 2;
    }

    public void mover(int jugadorX, int jugadorY) {

        switch (tipo) {

            case PERSEGUIDOR:
                moverPerseguidor(jugadorX, jugadorY);
                break;

            case LINEAL:
                x += Math.cos(angulo) * velocidad;
                y += Math.sin(angulo) * velocidad;
                break;

            case SENO:
                x += velocidad;
                y += Math.sin(x * 0.05) * 4;
                break;

            case ESPIRAL:
                angulo += 0.05;
                x += Math.cos(angulo) * velocidad;
                y += Math.sin(angulo) * velocidad;
                break;

            case CIRCULAR:
                angulo += 0.03;
                x += Math.cos(angulo) * velocidad;
                y += Math.sin(angulo) * velocidad;
                break;
        }
    }

    private void moverPerseguidor(int jugadorX, int jugadorY) {

        double dx = jugadorX - x;
        double dy = jugadorY - y;
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia != 0) {
            x += velocidad * dx / distancia;
            y += velocidad * dy / distancia;
        }
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval((int) x, (int) y, tamaño, tamaño);
    }

    public Rectangle getBounds() {
        return new Rectangle((int) x, (int) y, tamaño, tamaño);
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public void setPosicion(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public int getTamaño() { return tamaño; }
}