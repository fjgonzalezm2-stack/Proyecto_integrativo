/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package juego.ui;
import javax.swing.*;
public class MenuGalaxia {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PantallaCarga carga = new PantallaCarga();
            carga.mostrarCarga();
        });
    }
}
