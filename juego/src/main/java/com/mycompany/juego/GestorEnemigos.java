package com.mycompany.juego;

import java.awt.*;
import java.util.ArrayList;

public class GestorEnemigos {

    private ArrayList<Enemigo> enemigos = new ArrayList<>();
    private GestorDificultad config;

    public GestorEnemigos(GestorDificultad config) {
        this.config = config;

        
        enemigos.add(new Enemigo(
                100,
                100,
                config.getVelocidad(),
                Enemigo.TipoMovimiento.PERSEGUIDOR
        ));
    }

    public void actualizar(int jugadorX, int jugadorY) {

        ArrayList<Enemigo> nuevos = new ArrayList<>();

        for (Enemigo e : enemigos) {

            e.mover(jugadorX, jugadorY);

            Rectangle jugador = new Rectangle(jugadorX - 5, jugadorY - 5, 10, 10);

            if (e.getBounds().intersects(jugador)) {

              
                Enemigo.TipoMovimiento tipo =
                        Enemigo.TipoMovimiento.values()[
                                (int) (Math.random()
                                * Enemigo.TipoMovimiento.values().length)
                        ];

                nuevos.add(new Enemigo(
                        Math.random() * 750,
                        Math.random() * 550,
                        config.getVelocidad(),
                        tipo
                ));
            }
        }

        enemigos.addAll(nuevos);

        separarEnemigos();
    }

  private void separarEnemigos() {

    int distanciaMinimaBase = 30; 

    for (int i = 0; i < enemigos.size(); i++) {
        Enemigo a = enemigos.get(i);

        for (int j = i + 1; j < enemigos.size(); j++) {
            Enemigo b = enemigos.get(j);

            double dx = b.getX() - a.getX();
            double dy = b.getY() - a.getY();
            double distancia = Math.sqrt(dx * dx + dy * dy);

            if (distancia < distanciaMinimaBase && distancia != 0) {

                double superposicion = distanciaMinimaBase - distancia;

                // Empuje más fuerte
                double fuerza = superposicion * 0.5;

                double offsetX = (dx / distancia) * fuerza;
                double offsetY = (dy / distancia) * fuerza;

                a.setPosicion(a.getX() - offsetX, a.getY() - offsetY);
                b.setPosicion(b.getX() + offsetX, b.getY() + offsetY);
            }
        }
    }
}
    public void dibujar(Graphics g) {
        for (Enemigo e : enemigos) {
            e.dibujar(g);
        }
    }

    public int getCantidad() {
        return enemigos.size();
    }
}