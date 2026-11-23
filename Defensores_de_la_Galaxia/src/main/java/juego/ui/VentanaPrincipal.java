/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;
import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import juego.audio.GestorAudios;
import juego.fondo.JuegoFondo;

public class VentanaPrincipal extends JFrame {
    private CardLayout card;
    private JPanel pnlPrincipal;
    private JuegoFondo fondo;
    private PanelMenu menu;
    private PanelOpciones opciones;
    private PanelPausa pausa;
    private GestorAudios gestorAudios = new GestorAudios();

    public VentanaPrincipal() {
        setTitle("Defensores de la Galaxia");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Creamos el CardLayout
        card = new CardLayout();
        pnlPrincipal = new JPanel(card);
        // Creamos las pantallas
        menu = new PanelMenu(this);
        opciones = new PanelOpciones(this);
        pausa = new PanelPausa(this);
        PantallaDerrota derrota = new PantallaDerrota(this);
        PantallaVictoria victoria = new PantallaVictoria(this);
        PantallaVictoriaFinal victoriaFinal = new PantallaVictoriaFinal(this);
        // Pantalla del juego con fondo animado
        JPanel pnlJuego = new JPanel(new BorderLayout());
        fondo = new JuegoFondo();
        pnlJuego.add(fondo, BorderLayout.CENTER);
        JButton btnVolver = new JButton("Volver al menu");
        pnlJuego.add(btnVolver, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> {
            mostrarPantalla("Menu");
        });
        // Registramos las pantallas
        pnlPrincipal.add(menu, "Menu");
        pnlPrincipal.add(opciones, "Opciones");
        pnlPrincipal.add(pausa, "Pausa");
        pnlPrincipal.add(pnlJuego, "Juego");
        pnlPrincipal.add(derrota, "Derrota");
        pnlPrincipal.add(victoria, "Victoria");
        pnlPrincipal.add(victoriaFinal, "VictoriaFinal");
        add(pnlPrincipal);
        mostrarPantalla("Pausa");
        gestorAudios.reproducirMusica("menu.wav");
    }
    // Metodo para cambiar de pantalla
    public void mostrarPantalla(String nombre) {
    card.show(pnlPrincipal, nombre);

    if ("Juego".equals(nombre)) {
        fondo.iniciarAnimacion();
    } else {
        fondo.detenerAnimacion();
    }

    if ("Menu".equals(nombre)) {
        menu.iniciarAnimacion();
    } else {
        menu.detenerAnimacion();
    }

    if ("Opciones".equals(nombre)) {
        opciones.iniciarAnimacion();
    } else {
        opciones.detenerAnimacion();
    }
    if ("Pausa".equals(nombre)) {
        pausa.iniciarAnimacion();
    } else {
        pausa.detenerAnimacion();
    }
    }
    public GestorAudios getGestorAudios() {
    return gestorAudios;
}
}