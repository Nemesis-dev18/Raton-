package com.mycompany.juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelJuego extends JFrame {

    public PanelJuego(String nombre, String dificultad) {

        setTitle("Juego en curso");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JuegoPanelInterno(nombre, dificultad));
    }
}