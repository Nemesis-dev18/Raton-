package com.mycompany.juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JuegoPanelInterno extends JPanel implements ActionListener, MouseMotionListener, KeyListener {

    private String nombre;
    private GestorEnemigos gestor;
    private GestorDificultad config;
    private Timer timer;

    private int mouseX = 400;
    private int mouseY = 300;

    private boolean modoPrecision = false;

    // TIEMPO
    private long tiempoInicio;
    private int tiempoSegundos;

    public JuegoPanelInterno(String nombre, String dificultad) {

        this.nombre = nombre;
        this.config = new GestorDificultad(dificultad);
        this.gestor = new GestorEnemigos(config);

        setBackground(Color.BLACK);
        addMouseMotionListener(this);
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        tiempoInicio = System.currentTimeMillis(); 
        timer = new Timer(16, this); 
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        
        if (modoPrecision) {
            g.setColor(Color.CYAN);
            g.fillOval(mouseX - 3, mouseY - 3, 6, 6);
        } else {
            g.setColor(Color.WHITE);
            g.fillOval(mouseX - 8, mouseY - 8, 16, 16);
        }

       
        gestor.dibujar(g);

        g.setFont(new Font("Arial", Font.BOLD, 18));

      
        String enemigosTexto = "Enemigos: " + gestor.getCantidad() +
                " / " + config.getLimiteEnemigos();

        g.setColor(Color.GREEN);

        FontMetrics fm = g.getFontMetrics();
        int anchoTexto = fm.stringWidth(enemigosTexto);
        g.drawString(enemigosTexto, getWidth() - anchoTexto - 10, 20);

       
        g.setColor(Color.YELLOW);
        g.drawString("Tiempo: " + tiempoSegundos + " s", 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        gestor.actualizar(mouseX, mouseY);

       
        long tiempoActual = System.currentTimeMillis();
        tiempoSegundos = (int)((tiempoActual - tiempoInicio) / 1000);

     
        if (gestor.getCantidad() > config.getLimiteEnemigos()) {
            timer.stop();
            JOptionPane.showMessageDialog(this,
                    "GAME OVER\nTiempo sobrevivido: " + tiempoSegundos + " segundos");
            System.exit(0);
        }

        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override public void mouseDragged(MouseEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
            modoPrecision = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
            modoPrecision = false;
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
}