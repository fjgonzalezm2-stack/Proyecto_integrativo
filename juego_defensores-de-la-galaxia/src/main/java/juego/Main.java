package juego;

import javax.swing.SwingUtilities;

import juego.ui.PantallaCarga;


public class Main {


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaCarga().mostrarCarga());
    }
}