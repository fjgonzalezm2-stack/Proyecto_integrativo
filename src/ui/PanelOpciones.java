/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.*;
import javax.swing.*;

public class PanelOpciones extends JPanel {

    private int volumenAnterior = 50;

    public PanelOpciones(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(15, 0, 15, 0);

        // Titulo
        JLabel lblOpciones = new JLabel("OPCIONES");
        lblOpciones.setFont(
                new Font("Arial", Font.BOLD, 30)
        );
        lblOpciones.setForeground(Color.GREEN);

        gbc.gridy = 0;
        add(lblOpciones, gbc);

        // Porcentaje de volumen
        JLabel lblVolumen = new JLabel("Volumen: 50%");
        lblVolumen.setForeground(Color.GREEN);

        gbc.gridy = 1;
        add(lblVolumen, gbc);

        // Barra de volumen
        JSlider sliderVolumen = new JSlider(0, 100, 50);
        sliderVolumen.setBackground(Color.BLACK);
        sliderVolumen.setForeground(Color.GREEN);
        sliderVolumen.setMajorTickSpacing(25);
        sliderVolumen.setPaintTicks(true);
        sliderVolumen.setPaintLabels(true);

        gbc.gridy = 2;
        add(sliderVolumen, gbc);

        // Boton silenciar
        JButton btnSilenciar = new JButton("Silenciar");

        gbc.gridy = 3;
        add(btnSilenciar, gbc);

        // Boton volver
        JButton btnVolver = new JButton("Volver al menu");

        gbc.gridy = 4;
        add(btnVolver, gbc);

        // EVENTOS

        sliderVolumen.addChangeListener(e -> {

            int valor = sliderVolumen.getValue();

            lblVolumen.setText(
                    "Volumen: " + valor + "%"
            );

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
            ventana.mostrarPantalla("Menu");
        });
    }
}