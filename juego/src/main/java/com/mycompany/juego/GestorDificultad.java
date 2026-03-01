package com.mycompany.juego;

public class GestorDificultad {

    private double velocidad;
    private int limiteEnemigos;

    public GestorDificultad(String dificultad) {

        switch (dificultad) {
            case "Facil":
                velocidad = 1.5;
                limiteEnemigos = 100;
                break;
            case "Normal":
                velocidad = 2.0;
                limiteEnemigos = 150;
                break;
            case "Dificil":
                velocidad = 3.5;
                limiteEnemigos = 200;
                break;
            default:
                velocidad = 4.0;
                limiteEnemigos = 300;
        }
    }

    public double getVelocidad() {
        return velocidad;
    }

    public int getLimiteEnemigos() {
        return limiteEnemigos;
    }
}