/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PantallaCarga {

    private JProgressBar barra;
    private JLabel lbltextoCarga;
    private JLabel lblPorcentaje;

    private int progreso = 0;

    public void mostrarCarga() {

        JWindow winCarga = new JWindow();

        winCarga.setSize(500, 500);
        winCarga.setLocationRelativeTo(null);
        winCarga.setLayout(new BorderLayout());

        // Fondo de estrellas
        JuegoFondo pnlCarga = new JuegoFondo();

        pnlCarga.setLayout(null);
        pnlCarga.setBackground(Color.BLACK);

        // Titulo principal
        JLabel titulo1 = new JLabel("DEFENSORES", SwingConstants.CENTER);
        titulo1.setFont(GestorFuentes.obtenerFuente(30f));
        titulo1.setForeground(Color.WHITE);
        titulo1.setBounds(0, 125, 500, 45);
        pnlCarga.add(titulo1);

        JLabel titulo2 = new JLabel("DE LA GALAXIA", SwingConstants.CENTER);

        titulo2.setFont(GestorFuentes.obtenerFuente(30f));
        titulo2.setForeground(Color.WHITE);
        titulo2.setBounds(0, 170, 500, 45);
        pnlCarga.add(titulo2);
        // Texto de carga
        lbltextoCarga = new JLabel("CARGANDO...", SwingConstants.CENTER);
        lbltextoCarga.setFont(GestorFuentes.obtenerFuente(15f));
        lbltextoCarga.setForeground(Color.GREEN);
        lbltextoCarga.setBounds(50, 255, 400, 30);
        pnlCarga.add(lbltextoCarga);
        // Barra de carga personalizada
        barra = new JProgressBar(0, 100) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d =
                    (Graphics2D) g.create();
                int ancho = getWidth();
                int alto = getHeight();
                // Fondo oscuro
                g2d.setColor(new Color(0, 20, 5));
                g2d.fillRect(0, 0, ancho, alto);

                // Borde verde
                g2d.setColor(Color.GREEN);
                g2d.drawRect(0, 0, ancho - 1, alto - 1);

                // Segmentos de la barra
                int segmentos = 20;

                int anchoSegmento =
                    (ancho - 8) / segmentos;

                int segmentosActivos =
                    getValue() * segmentos / 100;

                for (int i = 0; i < segmentosActivos; i++) {

                    g2d.fillRect(
                        4 + i * anchoSegmento,
                        4,
                        anchoSegmento - 3,
                        alto - 8
                    );
                }

                g2d.dispose();
            }
        };

        barra.setBounds(50, 305, 400, 22);
        barra.setValue(0);
        barra.setBorderPainted(false);
        barra.setOpaque(false);
        pnlCarga.add(barra);

        // Porcentaje de carga
        lblPorcentaje = new JLabel("0%", SwingConstants.CENTER);
        lblPorcentaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblPorcentaje.setForeground(Color.GREEN);
        lblPorcentaje.setBounds(50, 340, 400, 30);

        pnlCarga.add(lblPorcentaje);

        winCarga.add(pnlCarga);
        winCarga.setVisible(true);

        pnlCarga.iniciarAnimacion();

        progreso = 0;

        // Animacion progresiva de carga
        Timer timerCarga = new Timer(33, e -> {

            progreso++;

            barra.setValue(progreso);
            lblPorcentaje.setText(progreso + "%");

            if (progreso < 30) {

                lbltextoCarga.setText("CARGANDO...");

            } else if (progreso < 70) {

                lbltextoCarga.setText("PREPARANDO RECURSOS...");

            } else {

                lbltextoCarga.setText("INICIANDO...");
            }

            if (progreso >= 100) {

                ((Timer) e.getSource()).stop();

                Timer espera = new Timer(500, evento -> {

                    pnlCarga.detenerAnimacion();
                    winCarga.dispose();

                    VentanaPrincipal ventana =new VentanaPrincipal();

                    ventana.setVisible(true);
                });

                espera.setRepeats(false);
                espera.start();
            }
        });

        timerCarga.start();
    }
}