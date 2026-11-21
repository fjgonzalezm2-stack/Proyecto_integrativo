/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    private CardLayout card;
    private JPanel pnlPrincipal;

    public VentanaPrincipal() {

        setTitle("Defensores de la Galaxia");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Creamos el CardLayout
        card = new CardLayout();
        pnlPrincipal = new JPanel(card);

        // Creamos las pantallas
        PanelMenu menu = new PanelMenu(this);
        PanelOpciones opciones = new PanelOpciones(this);

        // Pantalla provisional del juego
        JPanel pnlJuego = new JPanel(new BorderLayout());
        pnlJuego.setBackground(Color.BLACK);

        JLabel lblJuego = new JLabel(
                "PANTALLA DEL JUEGO",
                SwingConstants.CENTER
        );
        lblJuego.setForeground(Color.GREEN);
        pnlJuego.add(lblJuego, BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver al menu");
        pnlJuego.add(btnVolver, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> {
            mostrarPantalla("Menu");
        });

        // Registramos las pantallas
        pnlPrincipal.add(menu, "Menu");
        pnlPrincipal.add(opciones, "Opciones");
        pnlPrincipal.add(pnlJuego, "Juego");

        add(pnlPrincipal);

        mostrarPantalla("Menu");
    }

    // Metodo para cambiar de pantalla
    public void mostrarPantalla(String nombre) {
        card.show(pnlPrincipal, nombre);
    }
}