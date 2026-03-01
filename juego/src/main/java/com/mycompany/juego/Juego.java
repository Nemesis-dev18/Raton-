package com.mycompany.juego;

import javax.swing.SwingUtilities;

public class Juego {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });

    }
}