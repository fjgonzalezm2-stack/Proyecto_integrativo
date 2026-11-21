/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.*;
import javax.swing.*;

public class PanelMenu extends JPanel {

    public PanelMenu(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Panel del titulo
        JPanel pnlTitulo = new JPanel();
        pnlTitulo.setBackground(Color.BLACK);

        JLabel lblTitulo = new JLabel(
                "DEFENSORES DE LA GALAXIA",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font("Times New Roman", Font.BOLD, 25)
        );
        lblTitulo.setForeground(Color.GREEN);

        pnlTitulo.add(lblTitulo);
        add(pnlTitulo, BorderLayout.NORTH);

        // Panel de botones
        JPanel pnlBotones = new JPanel(new GridBagLayout());
        pnlBotones.setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(30, 0, 5, 0);

        JButton btnInicio = new JButton("Iniciar");
        JButton btnRecord = new JButton("Puntuaciones");
        JButton btnOpciones = new JButton("Opciones");
        JButton btnSalir = new JButton("Salir");

        JButton[] botones = {
            btnInicio, btnRecord, btnOpciones, btnSalir
        };

        for (int i = 0; i < botones.length; i++) {

            gbc.gridy = i;

            botones[i].setPreferredSize(
                    new Dimension(150, 30)
            );
            botones[i].setBackground(Color.BLACK);
            botones[i].setForeground(Color.GREEN);
            botones[i].setFocusPainted(false);

            pnlBotones.add(botones[i], gbc);
        }

        add(pnlBotones, BorderLayout.CENTER);

        // EVENTOS

        btnInicio.addActionListener(e -> {
            ventana.mostrarPantalla("Juego");
        });

        btnOpciones.addActionListener(e -> {
            ventana.mostrarPantalla("Opciones");
        });

        btnSalir.addActionListener(e -> {
            ventana.dispose();
        });

        // Puntuaciones se implementara despues
    }
}