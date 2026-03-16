package com.mycompany.condicionescoffman;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PanelVisualizacion extends JPanel {
    private int condicionActual = 0;
    private ElementoGrafico procA, procB, procC, res1, res2;
    private ArrayList<Flecha> flechas = new ArrayList<>();

    public PanelVisualizacion() {
        setBackground(new Color(245, 245, 250));
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        reiniciarEstado();
    }

    public void setCondicionActual(int c) { this.condicionActual = c; }

    public void reiniciarEstado() {
       procA = new ElementoGrafico(150, 200, 60, "Proceso A", ElementoGrafico.TIPO_PROCESO);
        procB = new ElementoGrafico(150, 400, 60, "Proceso B", ElementoGrafico.TIPO_PROCESO);
        procC = new ElementoGrafico(150, 600, 60, "Proceso C", ElementoGrafico.TIPO_PROCESO);
      res1 = new ElementoGrafico(500, 200, 50, "R1", ElementoGrafico.TIPO_RECURSO);
        res2 = new ElementoGrafico(500, 400, 50, "R2", ElementoGrafico.TIPO_RECURSO);
        flechas.clear();
    }

    public boolean actualizar(int t) {
        switch (condicionActual) {
            case 1: // Exclusión Mutua
                if (t < 40) { procA.mover(5, 0); procB.mover(5, 0); }
                if (t == 40) {
                    res1.setEstado(ElementoGrafico.ESTADO_BLOQUEADO);
                 res1.setPoseedor("A");
                    flechas.add(new Flecha(procA, res1, Color.GREEN, "Usa"));
                }
                if (t > 40 && t < 60) procB.mover(2, 0);
                if (t == 60) flechas.add(new Flecha(procB, res1, Color.RED, "Denegado"));
                return (t > 70);

            case 2: // Retención y Espera
                if (t < 30) { procA.mover(5, 0); procB.mover(5, 0); }
              if (t == 30) {
                    res1.setEstado(ElementoGrafico.ESTADO_BLOQUEADO); res1.setPoseedor("A");
                    res2.setEstado(ElementoGrafico.ESTADO_BLOQUEADO); res2.setPoseedor("B");
                    flechas.add(new Flecha(procA, res1, Color.GREEN, "Tiene"));
                    flechas.add(new Flecha(procB, res2, Color.GREEN, "Tiene"));
                }
                if (t == 50) flechas.add(new Flecha(procA, res2, Color.ORANGE, "Espera"));
                return (t > 60);

            case 3: // No Apropiación
                if (t == 1) { res1.setNombre("CPU"); procB.setPos(-500, -500); procC.setPos(-500, -500); }
              if (t < 40) procA.mover(5, 0);
                if (t == 40) {
                  res1.setEstado(ElementoGrafico.ESTADO_BLOQUEADO); res1.setPoseedor("A");
                    flechas.add(new Flecha(procA, res1, Color.GREEN, "Usa"));
                }
                if (t == 60) flechas.add(new Flecha(res1, procA, Color.RED, "¿Quitar? No"));
                return (t > 70);

         case 4: // Espera Circular
               if (t == 1) {
                    procA.setPos(450, 50); procB.setPos(650, 300); procC.setPos(250, 300);
                   res1.setPos(-100, -100); res2.setPos(-100, -100);
                  flechas.add(new Flecha(procA, procB, Color.ORANGE, "Espera a B"));
                    flechas.add(new Flecha(procB, procC, Color.ORANGE, "Espera a C"));
                   flechas.add(new Flecha(procC, procA, Color.ORANGE, "Espera a A"));
               }
                if (t == 30) for(Flecha f : flechas) f.setColor(Color.RED);
                return (t > 40);
        }
        return false;
    }

  @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
     g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (condicionActual == 0) return;
      
        res1.dibujar(g2);
        if (condicionActual == 2 || condicionActual == 4) res2.dibujar(g2);
        
        procA.dibujar(g2);
     if (condicionActual != 3) procB.dibujar(g2);
        if (condicionActual == 4) procC.dibujar(g2);
        
        for (Flecha f : flechas) f.dibujar(g2);
    }
}