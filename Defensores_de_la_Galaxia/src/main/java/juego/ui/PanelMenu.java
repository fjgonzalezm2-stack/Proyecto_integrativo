/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;

public class PanelMenu extends JPanel {

    private JuegoFondo fondoMenu;

    public PanelMenu(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoMenu = new JuegoFondo();
        fondoMenu.setLayout(new BorderLayout());

        add(fondoMenu, BorderLayout.CENTER);

        // Panel del titulo
        JPanel pnlTitulo = new JPanel();
        pnlTitulo.setOpaque(false);

        JLabel lblTitulo = new JLabel(
            "DEFENSORES DE LA GALAXIA", SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 25));
        lblTitulo.setForeground(Color.GREEN);

        pnlTitulo.add(lblTitulo);
        fondoMenu.add(pnlTitulo, BorderLayout.NORTH);

        // Panel de botones
        JPanel pnlBotones = new JPanel(new GridBagLayout());
        pnlBotones.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 5, 0);

        JButton btnInicio = new JButton("Iniciar");
        JButton btnPuntuaciones = new JButton("Puntuaciones");
        JButton btnOpciones = new JButton("Opciones");
        JButton btnCreditos = new JButton("Creditos");
        JButton btnControles = new JButton("Controles");
        JButton btnCodigos = new JButton("Codigos");
        JButton btnSalir = new JButton("Salir");

        JButton[] botones = {
            btnInicio,
            btnPuntuaciones,
            btnOpciones,
            btnCreditos,
            btnControles,
            btnCodigos,
            btnSalir
        };

        for (int i = 0; i < botones.length; i++) {

            gbc.gridy = i;

            botones[i].setPreferredSize(new Dimension(150, 30));
            botones[i].setBackground(Color.BLACK);
            botones[i].setForeground(Color.GREEN);
            botones[i].setFocusPainted(false);

            pnlBotones.add(botones[i], gbc);
        }

        fondoMenu.add(pnlBotones, BorderLayout.CENTER);

        // EVENTOS
        btnInicio.addActionListener(e -> {
            ventana.mostrarPantalla("NombreJugador");
        });

        btnOpciones.addActionListener(e -> {
            ventana.mostrarPantalla("Opciones");
        });

        btnCreditos.addActionListener(e -> {
            ventana.mostrarPantalla("Creditos");
        });

        btnControles.addActionListener(e -> {
            ventana.mostrarPantalla("Controles");
        });

        btnPuntuaciones.addActionListener(e -> {
            ventana.mostrarPantalla("Puntuaciones");
        });

        btnCodigos.addActionListener(e -> {
            ventana.mostrarPantalla("Codigos");
        });

        btnSalir.addActionListener(e -> {
            ventana.salirJuego();
        });
    }

    public void iniciarAnimacion() {
        fondoMenu.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoMenu.detenerAnimacion();
    }
}