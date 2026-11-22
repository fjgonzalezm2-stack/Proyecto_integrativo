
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
