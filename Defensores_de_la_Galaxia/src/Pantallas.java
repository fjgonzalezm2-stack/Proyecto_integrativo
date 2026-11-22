/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import javax.swing.SwingUtilities;
import pantallas.PantallaDerrota;

public class Pantallas {
    public static void main(String[] args) {
        // SwingUtilities asegura que la interfaz gráfica cargue sin errores de hilos
        SwingUtilities.invokeLater(() -> {
            PantallaDerrota derrota = new PantallaDerrota();
            derrota.setVisible(true);
        });
    }
}
