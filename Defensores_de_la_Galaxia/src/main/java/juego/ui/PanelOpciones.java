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
    private int volumenEfectosAnterior = 50;
    private JuegoFondo fondoOpciones;

    public PanelOpciones(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoOpciones = new JuegoFondo();
        fondoOpciones.setLayout(new GridBagLayout());
        add(fondoOpciones, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Titulo
        JLabel lblOpciones = new JLabel("OPCIONES");
        lblOpciones.setFont(GestorFuentes.obtenerFuente(40f));
        lblOpciones.setForeground(Color.WHITE);

        gbc.gridy = 0;
        fondoOpciones.add(lblOpciones, gbc);

        // Volumen de musica
        JLabel lblVolumen = new JLabel("VOLUMEN DE MUSICA: 25%");
        lblVolumen.setFont(GestorFuentes.obtenerFuente(20f));
        lblVolumen.setForeground(Color.GREEN);

        gbc.gridy = 1;
        fondoOpciones.add(lblVolumen, gbc);

        JSlider sliderVolumen = crearSlider(25);

        gbc.gridy = 2;
        fondoOpciones.add(sliderVolumen, gbc);

        // Volumen de efectos
        JLabel lblEfectos = new JLabel("VOLUMEN DE EFECTOS: 50%");
        lblEfectos.setFont(GestorFuentes.obtenerFuente(20f));
        lblEfectos.setForeground(Color.GREEN);

        gbc.gridy = 3;
        fondoOpciones.add(lblEfectos, gbc);

        JSlider sliderEfectos = crearSlider(50);

        gbc.gridy = 4;
        fondoOpciones.add(sliderEfectos, gbc);

        // Boton silenciar
        JButton btnSilenciar = crearBoton("SILENCIAR");

        gbc.gridy = 5;
        fondoOpciones.add(btnSilenciar, gbc);

        // Boton volver
        JButton btnVolver = crearBoton("VOLVER");

        gbc.gridy = 6;
        fondoOpciones.add(btnVolver, gbc);

        // Evento del volumen de musica
        sliderVolumen.addChangeListener(e -> {

            int valor = sliderVolumen.getValue();
            lblVolumen.setText("VOLUMEN DE MUSICA: " + valor + "%");

            ventana.getGestorAudios().setVolumen(valor);

            if (valor > 0) {
                volumenAnterior = valor;
            }

            actualizarBotonSilenciar(btnSilenciar, sliderVolumen, sliderEfectos);
        });

        // Evento del volumen de efectos
        sliderEfectos.addChangeListener(e -> {

            int valor = sliderEfectos.getValue();
            lblEfectos.setText("VOLUMEN DE EFECTOS: " + valor + "%");

            ventana.getGestorAudios().setVolumenEfectos(valor);

            if (valor > 0) {
                volumenEfectosAnterior = valor;
            }

            actualizarBotonSilenciar(btnSilenciar, sliderVolumen, sliderEfectos);
        });

        // Silenciar o recuperar ambos volumenes
        btnSilenciar.addActionListener(e -> {

            if (sliderVolumen.getValue() > 0 || sliderEfectos.getValue() > 0) {

                volumenAnterior = sliderVolumen.getValue();
                volumenEfectosAnterior = sliderEfectos.getValue();

                sliderVolumen.setValue(0);
                sliderEfectos.setValue(0);

            } else {

                sliderVolumen.setValue(volumenAnterior);
                sliderEfectos.setValue(volumenEfectosAnterior);
            }
        });

        btnVolver.addActionListener(e -> ventana.volverDesdeOpciones());
    }

    private void actualizarBotonSilenciar(JButton boton, JSlider musica, JSlider efectos) {

        if (musica.getValue() == 0 && efectos.getValue() == 0) {
            boton.setText("ACTIVAR SONIDO");
        } else {
            boton.setText("SILENCIAR");
        }
    }

    private JSlider crearSlider(int valorInicial) {

        JSlider slider = new JSlider(0, 100, valorInicial);
        slider.setOpaque(false);
        slider.setForeground(Color.GREEN);
        slider.setFont(GestorFuentes.obtenerFuente(12f));
        slider.setPreferredSize(new Dimension(400, 70));
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setCursor(new Cursor(Cursor.HAND_CURSOR));

        slider.setUI(new BasicSliderUI(slider) {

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

        return slider;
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