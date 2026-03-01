package com.mycompany.juego;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    private JTextField campoNombre;
    private JComboBox<String> dificultad;

    public MenuPrincipal() {

        setTitle("Juego del Ratón");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNombre = new JLabel("USUARIO:");
        lblNombre.setBounds(50, 50, 100, 25);
        add(lblNombre);

        campoNombre = new JTextField();
        campoNombre.setBounds(150, 50, 150, 25);
        add(campoNombre);

        JLabel lblDificultad = new JLabel("DIFICULTAD:");
        lblDificultad.setBounds(50, 100, 100, 25);
        add(lblDificultad);

        dificultad = new JComboBox<>(new String[]{"Facil", "Normal", "Dificil", "Locura"});
        dificultad.setBounds(150, 100, 150, 25);
        add(dificultad);

        JButton btnJugar = new JButton("EMPEZAR");
        btnJugar.setBounds(125, 160, 120, 40);
        add(btnJugar);

        btnJugar.addActionListener(e -> iniciarJuego());
    }

    private void iniciarJuego() {

        String nombre = campoNombre.getText();
        String dif = (String) dificultad.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre");
            return;
        }

        dispose();
        new PanelJuego(nombre, dif).setVisible(true);
    }
}