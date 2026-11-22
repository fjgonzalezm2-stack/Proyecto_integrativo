package juego;

import javax.swing.SwingUtilities;

import juego.ui.PantallaCarga;

/**
 * Punto de entrada de «Defensores de la Galaxia».
 * Inicia la interfaz gráfica en el hilo de eventos de Swing.
 */
public class Main {

    /**
     * Muestra la pantalla de carga, que luego abre la ventana principal.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaCarga().mostrarCarga());
    }
}