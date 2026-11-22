/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pantallas;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class PantallaDerrota extends JFrame {

    public PantallaDerrota() {
        
        // Configuración básica de la ventana
        setTitle("Fin del Juego - Derrota");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con diseño de bordes
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 20));
        panelPrincipal.setBackground(Color.BLACK);
        Border bordeRojo = BorderFactory.createLineBorder(Color.RED, 5);
        Border margenInterior = BorderFactory.createEmptyBorder(25, 25, 25, 25);
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(bordeRojo, margenInterior));

        // Título de Derrota
        JLabel lblTitulo = new JLabel("¡HAS PERDIDO!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.RED);
        panelPrincipal.add(lblTitulo, BorderLayout.CENTER);

        // Panel para los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false);

        JButton btnReintentar = new JButton("Reintentar");
        JButton btnMenu = new JButton("Regresar al Menú");

        // Eventos de los botones
        btnReintentar.addActionListener(e -> {
            // Repetir Nivel
            dispose();
        });

        btnMenu.addActionListener(e -> {
            // Llamar menu
            dispose();
        });

        panelBotones.add(btnReintentar);
        panelBotones.add(btnMenu);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }
}
