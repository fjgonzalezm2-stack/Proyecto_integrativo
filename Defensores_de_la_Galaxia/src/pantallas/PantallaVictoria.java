/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pantallas;
import javax.swing.*;
import java.awt.*;

public class PantallaVictoria extends JFrame {

    public PantallaVictoria() {
        setTitle("¡Victoria! - Nivel Desbloqueado");
        setSize(520, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 20));
        panelPrincipal.setBackground(Color.BLACK);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel lblTitulo = new JLabel("¡EXCELENTE TRABAJO!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(241, 196, 15));
        panelPrincipal.add(lblTitulo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);

        JButton btnSiguienteNivel = new JButton("Siguiente Nivel");
        JButton btnJugarDeNuevo = new JButton("Jugar de nuevo");
        JButton btnMenu = new JButton("Regresar al Menú");

        btnSiguienteNivel.addActionListener(e -> {
            // Llamar al siguiente nivel
            dispose();
        });

        btnJugarDeNuevo.addActionListener(e -> {
            // Repetir nivel
            dispose();
        });

        btnMenu.addActionListener(e -> {
            // Llamar al menu
            dispose();
        });

        panelBotones.add(btnSiguienteNivel);
        panelBotones.add(btnJugarDeNuevo);
        panelBotones.add(btnMenu);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }
}
