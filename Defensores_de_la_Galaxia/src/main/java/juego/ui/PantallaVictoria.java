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

public class PantallaVictoria extends JPanel {

    public PantallaVictoria(VentanaPrincipal ventana) {

        setLayout(new BorderLayout(10, 20));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel lblTitulo = new JLabel("¡EXCELENTE TRABAJO!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(241, 196, 15));
        add(lblTitulo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);

        JButton btnSiguienteNivel = new JButton("Siguiente Nivel");
        JButton btnJugarDeNuevo = new JButton("Jugar de nuevo");
        JButton btnMenu = new JButton("Regresar al Menú");

        // Eventos de los botones
        btnSiguienteNivel.addActionListener(e -> {
            // Pendiente implementar siguiente nivel
            ventana.mostrarPantalla("Juego");
        });

        btnJugarDeNuevo.addActionListener(e -> {
            // Pendiente implementar reinicio del nivel
            ventana.mostrarPantalla("Juego");
        });

        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        panelBotones.add(btnSiguienteNivel);
        panelBotones.add(btnJugarDeNuevo);
        panelBotones.add(btnMenu);
        add(panelBotones, BorderLayout.SOUTH);
    }
}