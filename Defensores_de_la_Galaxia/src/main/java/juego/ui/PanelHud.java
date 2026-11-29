package juego.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fuentes.GestorFuentes;

public class PanelHud extends JPanel {

    private JLabel lblJugador;
    private JLabel lblVidas;
    private JLabel lblPuntaje;
    private JLabel lblNivel;
    private JLabel lblOleada;

    public PanelHud() {

        setLayout(new GridLayout(1, 4));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GREEN));

        // Indicadores del HUD
        lblJugador = crearIndicador("");
        lblVidas = crearIndicador("♥ ♥ ♥");
        lblPuntaje = crearIndicador("0");
        lblNivel = crearTitulo("NIVEL 1/3");
        lblOleada = crearIndicador("OLEADA 1/2");

        // Panel del jugador
        JPanel pnlJugador = crearPanel();
        pnlJugador.add(crearTitulo("JUGADOR"));
        pnlJugador.add(lblJugador);

        // Panel de vidas
        JPanel pnlVidas = crearPanel();
        lblVidas.setFont(new Font("Dialog", Font.BOLD, 24));
        lblVidas.setForeground(Color.RED);
        pnlVidas.add(crearTitulo("VIDAS"));
        pnlVidas.add(lblVidas);

        // Panel de puntuacion
        JPanel pnlPuntaje = crearPanel();
        pnlPuntaje.add(crearTitulo("PUNTOS"));
        pnlPuntaje.add(lblPuntaje);

        // Panel de nivel y oleada
        JPanel pnlNivel = crearPanel();
        pnlNivel.add(lblNivel);
        pnlNivel.add(lblOleada);

        add(pnlJugador);
        add(pnlVidas);
        add(pnlPuntaje);
        add(pnlNivel);

        setPreferredSize(new Dimension(800, 60));
    }

    // Crear panel para cada indicador
    private JPanel crearPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(4, 5, 4, 5));

        return panel;
    }

    // Crear titulo
    private JLabel crearTitulo(String texto) {

        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setFont(GestorFuentes.obtenerFuente(14f));
        titulo.setForeground(Color.GREEN);

        return titulo;
    }

    // Crear indicador
    private JLabel crearIndicador(String texto) {

        JLabel indicador = new JLabel(texto, SwingConstants.CENTER);
        indicador.setFont(GestorFuentes.obtenerFuente(18f));
        indicador.setForeground(Color.WHITE);

        return indicador;
    }

    public void actualizarJugador(String nombre) {
        lblJugador.setText(nombre);
    }

    public void actualizarVidas(int vidas) {

        String corazones = "♥ ".repeat(Math.max(0, vidas)).trim();

        lblVidas.setText(corazones);

        if (vidas == 1) {
            lblVidas.setForeground(Color.ORANGE);
        } else {
            lblVidas.setForeground(Color.RED);
        }
    }

    public void actualizarPuntaje(int puntaje) {
        lblPuntaje.setText(String.valueOf(puntaje));
    }

    public void actualizarNivel(int nivel) {

        if (nivel == 4) {
            lblNivel.setText("PESADILLA");
            lblNivel.setForeground(Color.RED);
        } else {
            lblNivel.setText("NIVEL " + nivel + "/3");
            lblNivel.setForeground(Color.GREEN);
        }
    }
    public void actualizarOleada(int nivel, int oleada) {
        actualizarNivel(nivel);

        if (nivel == 4) {
            lblOleada.setText("OLEADA " + oleada);
            return;
        }

        int totalOleadas = 2;

        if (nivel == 3) {
            totalOleadas = 3;
        }

        lblOleada.setText("OLEADA " + oleada + "/" + totalOleadas);
    }
}