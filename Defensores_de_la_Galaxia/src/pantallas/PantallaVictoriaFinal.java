/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pantallas;

import javax.swing.*;
import java.awt.*;

public class PantallaVictoriaFinal extends JFrame {

    public PantallaVictoriaFinal() {
        setTitle("¡Victoria!");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 20));
        panelPrincipal.setBackground(Color.BLACK);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel lblTitulo = new JLabel("¡NIVEL COMPLETADO!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(46, 204, 113));
        panelPrincipal.add(lblTitulo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false);

        JButton btnJugarDeNuevo = new JButton("Jugar de nuevo");
        JButton btnMenu = new JButton("Regresar al Menú");

        btnJugarDeNuevo.addActionListener(e -> {
            //Clase para jugar de nuevo
            dispose();
        });

        btnMenu.addActionListener(e -> {
            //clase de menu
            dispose();
        });

        panelBotones.add(btnJugarDeNuevo);
        panelBotones.add(btnMenu);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }
}
