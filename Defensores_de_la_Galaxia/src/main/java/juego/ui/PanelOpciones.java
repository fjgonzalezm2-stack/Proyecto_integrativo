/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

import juego.fondo.JuegoFondo;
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
        lblOpciones.setFont(new Font("Arial", Font.BOLD, 30));
        lblOpciones.setForeground(Color.GREEN);
        gbc.gridy = 0;
        fondoOpciones.add(lblOpciones, gbc);
        // Porcentaje de volumen
        JLabel lblVolumen = new JLabel("Volumen: 25%");
        lblVolumen.setForeground(Color.GREEN);
        gbc.gridy = 1;
        fondoOpciones.add(lblVolumen, gbc);
        // Barra de volumen
        JSlider sliderVolumen = new JSlider(0, 100, 25);
        sliderVolumen.setOpaque(false);
        sliderVolumen.setForeground(Color.GREEN);
        sliderVolumen.setMajorTickSpacing(25);
        sliderVolumen.setPaintTicks(true);
        sliderVolumen.setPaintLabels(true);
        gbc.gridy = 2;
        fondoOpciones.add(sliderVolumen, gbc);
        // Boton silenciar
        JButton btnSilenciar = new JButton("Silenciar");
        gbc.gridy = 3;
        fondoOpciones.add(btnSilenciar, gbc);
        // Boton volver
        JButton btnVolver = new JButton("Volver al menu");
        gbc.gridy = 4;
        fondoOpciones.add(btnVolver, gbc);
        // EVENTOS
        sliderVolumen.addChangeListener(e -> {
            int valor = sliderVolumen.getValue();
            lblVolumen.setText("Volumen: " + valor + "%");

            ventana.getGestorAudios().setVolumen(valor);
            ventana.getGestorAudios().setVolumenEfectos(valor);

            if (valor > 0) {
                volumenAnterior = valor;
                btnSilenciar.setText("Silenciar");
            } else {
                btnSilenciar.setText("Activar musica");
            }
        });
        btnSilenciar.addActionListener(e -> {
            if (sliderVolumen.getValue() > 0) {
                sliderVolumen.setValue(0);
            } else {
                sliderVolumen.setValue(volumenAnterior);
            }
        });
        btnVolver.addActionListener(e -> {
            ventana.volverDesdeOpciones();
        });
    }
    public void iniciarAnimacion() {
    fondoOpciones.iniciarAnimacion();
    }
    public void detenerAnimacion() {
        fondoOpciones.detenerAnimacion();
    }
}