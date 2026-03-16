package com.mycompany.condicionescoffman;

import java.awt.*;

public class ElementoGrafico {
    public static final int TIPO_PROCESO = 1;
    public static final int TIPO_RECURSO = 2;
    public static final int ESTADO_LIBRE = 0;
    public static final int ESTADO_BLOQUEADO = 1;

    private int x, y, size, tipo, estado;
    private String nombre, poseedor;
    private boolean fondoSuave = false;

    public ElementoGrafico(int x, int y, int size, String nombre, int tipo) {
        this.x = x; this.y = y; this.size = size; this.nombre = nombre; this.tipo = tipo;
        this.estado = ESTADO_LIBRE; this.poseedor = "";
    }

    public void setPos(int x, int y) { this.x = x; this.y = y; }
    public void mover(int dx, int dy) { this.x += dx; this.y += dy; }
    public void setEstado(int e) { this.estado = e; }
    public void setPoseedor(String p) { this.poseedor = p; }
    public void setNombre(String n) { this.nombre = n; }
    public void setFondoSuave(boolean s) { this.fondoSuave = s; }
    public int getCenterX() { return x + size / 2; }
    public int getCenterY() { return y + size / 2; }

    public void dibujar(Graphics2D g2) {
        if (tipo == TIPO_PROCESO) {
            g2.setColor(new Color(100, 150, 255));
            g2.fillOval(x, y, size, size);
            g2.setColor(Color.BLACK);
            g2.drawOval(x, y, size, size);
        } else {
            if (estado == ESTADO_LIBRE) {
                g2.setColor(Color.LIGHT_GRAY);
            } else {
                g2.setColor(fondoSuave ? new Color(255, 200, 200) : new Color(255, 100, 100));
            }
            g2.fillRect(x, y, size, size);
            g2.setColor(Color.BLACK);
            g2.drawRect(x, y, size, size);

            if (estado == ESTADO_BLOQUEADO) {
                g2.setFont(new Font("Arial", Font.BOLD, 12));
                g2.drawString("Bloqueado por " + poseedor, x - 10, y + size + 15);
            }
        }
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString(nombre, x, y - 10);
    }
}