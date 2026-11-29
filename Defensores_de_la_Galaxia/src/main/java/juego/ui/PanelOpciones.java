/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.plaf.basic.BasicSliderUI;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PanelOpciones extends JPanel {

    private int volumenAnterior = 25;
    private JuegoFondo fondoOpciones;

    public PanelOpciones(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoOpciones = new JuegoFondo();
        fondoOpciones.setLayout(new GridBagLayout());
        add(fondoOpciones, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(15, 0, 15, 0);

        // Titulo
        JLabel lblOpciones = new JLabel("OPCIONES");
        lblOpciones.setFont(GestorFuentes.obtenerFuente(40f));
        lblOpciones.setForeground(Color.WHITE);

        gbc.gridy = 0;
        fondoOpciones.add(lblOpciones, gbc);

        // Porcentaje de volumen
        JLabel lblVolumen = new JLabel("VOLUMEN: 25%");
        lblVolumen.setFont(GestorFuentes.obtenerFuente(20f));
        lblVolumen.setForeground(Color.GREEN);

        gbc.gridy = 1;
        fondoOpciones.add(lblVolumen, gbc);

        // Barra de volumen
        JSlider sliderVolumen = new JSlider(0, 100, 25);
        sliderVolumen.setOpaque(false);
        sliderVolumen.setForeground(Color.GREEN);
        sliderVolumen.setFont(GestorFuentes.obtenerFuente(12f));
        sliderVolumen.setPreferredSize(new Dimension(400, 70));
        sliderVolumen.setMajorTickSpacing(25);
        sliderVolumen.setPaintTicks(true);
        sliderVolumen.setPaintLabels(true);
        sliderVolumen.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Diseño personalizado de la barra
        sliderVolumen.setUI(new BasicSliderUI(sliderVolumen) {

            @Override
            public void paintTrack(Graphics g) {

                int x = trackRect.x;
                int y = trackRect.y + trackRect.height / 2 - 4;
                int ancho = trackRect.width;
                int progreso = thumbRect.x + thumbRect.width / 2 - x;

                g.setColor(new Color(0, 45, 15));
                g.fillRect(x, y, ancho, 8);

                g.setColor(Color.GREEN);
                g.fillRect(x, y, progreso, 8);
                g.drawRect(x, y, ancho - 1, 8);
            }

            @Override
            public void paintThumb(Graphics g) {

                g.setColor(Color.GREEN);
                g.fillRect(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);

                g.setColor(Color.WHITE);
                g.drawRect(thumbRect.x, thumbRect.y, thumbRect.width - 1, thumbRect.height - 1);
            }

            @Override
            protected Dimension getThumbSize() {
                return new Dimension(14, 25);
            }

            @Override
            public void paintFocus(Graphics g) {
            }
        });

        gbc.gridy = 2;
        fondoOpciones.add(sliderVolumen, gbc);

        // Boton silenciar
        JButton btnSilenciar = crearBoton("SILENCIAR");

        gbc.gridy = 3;
        fondoOpciones.add(btnSilenciar, gbc);

        // Boton volver
        JButton btnVolver = crearBoton("VOLVER");

        gbc.gridy = 4;
        fondoOpciones.add(btnVolver, gbc);

        // Eventos
        sliderVolumen.addChangeListener(e -> {

            int valor = sliderVolumen.getValue();
            lblVolumen.setText("VOLUMEN: " + valor + "%");

            ventana.getGestorAudios().setVolumen(valor);
            ventana.getGestorAudios().setVolumenEfectos(valor);

            if (valor > 0) {
                volumenAnterior = valor;
                btnSilenciar.setText("SILENCIAR");
            } else {
                btnSilenciar.setText("ACTIVAR SONIDO");
            }
        });

        btnSilenciar.addActionListener(e -> {
            if (sliderVolumen.getValue() > 0) {
                sliderVolumen.setValue(0);
            } else {
                sliderVolumen.setValue(volumenAnterior);
            }
        });

        btnVolver.addActionListener(e -> ventana.volverDesdeOpciones());
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setBackground(new Color(0, 15, 5));
        boton.setForeground(new Color(70, 255, 110));
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(0, 15, 5));
                boton.setForeground(new Color(70, 255, 110));
                boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        return boton;
    }

    public void iniciarAnimacion() {
        fondoOpciones.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoOpciones.detenerAnimacion();
    }
}