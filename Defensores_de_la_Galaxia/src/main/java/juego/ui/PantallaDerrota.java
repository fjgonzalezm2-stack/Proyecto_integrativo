/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

public class PantallaDerrota extends JPanel {

    public PantallaDerrota(VentanaPrincipal ventana) {

        setLayout(new BorderLayout(10, 20));
        setBackground(Color.BLACK);

        Border bordeRojo = BorderFactory.createLineBorder(Color.RED, 5);
        Border margenInterior = BorderFactory.createEmptyBorder(25, 25, 25, 25);
        setBorder(BorderFactory.createCompoundBorder(bordeRojo, margenInterior));

        // Titulo de derrota
        JLabel lblTitulo = new JLabel("¡HAS PERDIDO!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.RED);
        add(lblTitulo, BorderLayout.CENTER);

        // Panel para los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false);

        JButton btnReintentar = new JButton("Reintentar");
        JButton btnMenu = new JButton("Regresar al Menú");

        // Eventos de los botones
        btnReintentar.addActionListener(e -> {
            ventana.mostrarPantalla("Juego");
        });

        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        panelBotones.add(btnReintentar);
        panelBotones.add(btnMenu);
        add(panelBotones, BorderLayout.SOUTH);
    }
}