package com.mycompany.condicionescoffman;

import java.awt.*;

public class Flecha {
    private ElementoGrafico origen, destino;
    private Color color;
    private String texto;

    public Flecha(ElementoGrafico o, ElementoGrafico d, Color c, String t) {
        this.origen = o; this.destino = d; this.color = c; this.texto = t;
    }

    public void setColor(Color c) { this.color = c; }

    public void dibujar(Graphics2D g2) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(2));
        int x1 = origen.getCenterX(); int y1 = origen.getCenterY();
        int x2 = destino.getCenterX(); int y2 = destino.getCenterY();
        
        g2.drawLine(x1, y1, x2, y2);
        
        double angle = Math.atan2(y2 - y1, x2 - x1);
        int arrowSize = 10;
        g2.fillPolygon(new int[]{x2, (int)(x2 - arrowSize * Math.cos(angle - Math.PI/6)), (int)(x2 - arrowSize * Math.cos(angle + Math.PI/6))},
                       new int[]{y2, (int)(y2 - arrowSize * Math.sin(angle - Math.PI/6)), (int)(y2 - arrowSize * Math.sin(angle + Math.PI/6))}, 3);
        
        g2.setFont(new Font("Arial", Font.ITALIC, 12));
        g2.drawString(texto, (x1 + x2) / 2 + 10, (y1 + y2) / 2 - 5);
    }
}