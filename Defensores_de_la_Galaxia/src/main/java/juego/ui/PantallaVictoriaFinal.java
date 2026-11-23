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

public class PantallaVictoriaFinal extends JPanel {

    public PantallaVictoriaFinal(VentanaPrincipal ventana) {

        setLayout(new BorderLayout(10, 20));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel lblTitulo = new JLabel("¡FELICIDADES!, JUEGO TERMINADO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(46, 204, 113));
        add(lblTitulo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false);

        JButton btnJugarDeNuevo = new JButton("Jugar de nuevo");
        JButton btnMenu = new JButton("Regresar al Menú");

        // Eventos de los botones
        btnJugarDeNuevo.addActionListener(e -> {
            // Pendiente reiniciar el juego desde el primer nivel
            ventana.mostrarPantalla("Juego");
        });

        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        panelBotones.add(btnJugarDeNuevo);
        panelBotones.add(btnMenu);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
