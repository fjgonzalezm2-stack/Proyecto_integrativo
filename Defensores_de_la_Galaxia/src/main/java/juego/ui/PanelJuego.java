package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JPanel;

import juego.fondo.JuegoFondo;

public class PanelJuego extends JPanel {

    private JuegoFondo fondoJuego;
    private PanelHud hud;

    public PanelJuego(VentanaPrincipal ventana) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // HUD
        hud = new PanelHud();
        add(hud, BorderLayout.NORTH);

        // Fondo del juego
        fondoJuego = new JuegoFondo();
        add(fondoJuego, BorderLayout.CENTER);
    }

    public void iniciarAnimacion() {
        fondoJuego.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoJuego.detenerAnimacion();
    }
}