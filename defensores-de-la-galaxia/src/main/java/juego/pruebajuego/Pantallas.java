/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juego.pruebajuego;

import javax.swing.SwingUtilities;

import juego.ui.VentanaPrincipal;

public class Pantallas {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.mostrarPantalla("VictoriaFinal");
            ventana.setVisible(true);
        });
    }
}