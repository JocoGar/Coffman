package com.mycompany.condicionescoffman;

import javax.swing.*;
import java.awt.*;

public class CondicionesCoffman extends JFrame {
    private PanelVisualizacion panelVisual;
    private JTextArea areaExplicacion;
    private Timer timerAnimacion;
    private int estadoAnimacion = 0;

    public CondicionesCoffman() {
        setTitle("Simulador de Condiciones de Coffman");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        panelVisual = new PanelVisualizacion();
        add(panelVisual, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new BorderLayout());
        areaExplicacion = new JTextArea(5, 20);
        areaExplicacion.setEditable(false);
        areaExplicacion.setBorder(BorderFactory.createTitledBorder("Explicación"));
        panelInferior.add(new JScrollPane(areaExplicacion), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btn1 = new JButton("1. Exclusión Mutua");
        JButton btn2 = new JButton("2. Retención y Espera");
        JButton btn3 = new JButton("3. No Apropiación");
        JButton btn4 = new JButton("4. Espera Circular");

        panelBotones.add(btn1); panelBotones.add(btn2); panelBotones.add(btn3); panelBotones.add(btn4);
        panelInferior.add(panelBotones, BorderLayout.SOUTH);
        add(panelInferior, BorderLayout.SOUTH);

        btn1.addActionListener(e -> iniciarSimulacion(1));
        btn2.addActionListener(e -> iniciarSimulacion(2));
        btn3.addActionListener(e -> iniciarSimulacion(3));
        btn4.addActionListener(e -> iniciarSimulacion(4));

        timerAnimacion = new Timer(50, e -> {
            estadoAnimacion++;
            boolean fin = panelVisual.actualizar(estadoAnimacion);
            panelVisual.repaint();
            if (fin) {
                timerAnimacion.stop();
                areaExplicacion.append("\n[Simulación Finalizada]");
            }
        });
    }

    private void iniciarSimulacion(int c) {
        timerAnimacion.stop();
        estadoAnimacion = 0;
        panelVisual.setCondicionActual(c);
        panelVisual.reiniciarEstado();
        String[] textos = {"", "EXCLUSIÓN MUTUA: Solo un proceso a la vez.", 
                           "RETENCIÓN Y ESPERA: A tiene R1 y espera R2.", 
                           "NO APROPIACIÓN: El sistema no puede quitar recursos.", 
                           "ESPERA CIRCULAR: Ciclo de espera detectado."};
        areaExplicacion.setText(textos[c]);
        timerAnimacion.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CondicionesCoffman().setVisible(true));
    }
}