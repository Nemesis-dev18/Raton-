package com.mycompany.juego;

import java.awt.*;

public class SistemaColision {

    public static boolean hayColision(Rectangle a, Rectangle b) {
        return a.intersects(b);
    }
}