package juego.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelHud extends JPanel {
    private JLabel lblJugador;
    private JLabel lblVidas;
    private JLabel lblPuntaje;
    private JLabel lblNivel;

    public PanelHud() {
        setLayout(new GridLayout(1, 4));
        setBackground(Color.BLACK);
        // Indicadores del HUD
        lblJugador = new JLabel("Jugador: ");
        lblVidas = new JLabel("Vidas: 3");
        lblPuntaje = new JLabel("Puntos: 0");
        lblNivel = new JLabel("Nivel: 1/3");

        // Estilo de los indicadores
        JLabel[] indicadores = {lblJugador, lblVidas, lblPuntaje, lblNivel};

        for (JLabel indicador : indicadores) {
            indicador.setFont(new Font("Arial", Font.BOLD, 16));
            indicador.setForeground(Color.GREEN);
            indicador.setHorizontalAlignment(SwingConstants.CENTER);
            add(indicador);
        }

        setPreferredSize(new Dimension(800, 40));
    }
    public void actualizarJugador(String nombre) {
    lblJugador.setText("Jugador: " + nombre);
    }

    public void actualizarVidas(int vidas) {
        lblVidas.setText("Vidas: " + vidas);
    }

    public void actualizarPuntaje(int puntaje) {
        lblPuntaje.setText("Puntos: " + puntaje);
    }

    public void actualizarNivel(int nivel) {
        lblNivel.setText("Nivel: " + nivel + "/3");
    }
    public void actualizarOleada(int nivel, int oleada) {

        if (nivel == 4) {

            lblNivel.setText("PESADILLA | Oleada: " + oleada);
            lblNivel.setForeground(Color.RED);
            return;
        }

        lblNivel.setForeground(Color.GREEN);

        int totalOleadas = 2;

        if (nivel == 3) {
            totalOleadas = 1;
        }

        lblNivel.setText("Nivel: " + nivel + "/3"
            + " | Oleada: " + oleada + "/" + totalOleadas);
    }
}