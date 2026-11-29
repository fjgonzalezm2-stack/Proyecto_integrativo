
package juego.fondo;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;

public class JuegoFondo extends JPanel {

    private final int[] estrellasX = new int[100];
    private final int[] estrellasY = new int[100];
    private final int[] estrellasVelocidad = new int[100];
    private final Random random = new Random();
    private final Timer timer;

    public JuegoFondo() {

        for (int i = 0; i < 100; i++) {
            estrellasX[i] = random.nextInt(800);
            estrellasY[i] = random.nextInt(600);
            estrellasVelocidad[i] = random.nextInt(3) + 1;
        }

        timer = new Timer(16, e -> {
            actualizarFondo();
            repaint();
        });
        // Adaptar las estrellas al tamaño de la ventana
    addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            redistribuirEstrellas();
    }
});
    }
    private void redistribuirEstrellas() {
    int ancho = getWidth();
    int alto = getHeight();

    if (ancho <= 0 || alto <= 0) {
        return;
    }

    for (int i = 0; i < estrellasX.length; i++) {
        estrellasX[i] = random.nextInt(ancho);
        estrellasY[i] = random.nextInt(alto);
    }

    repaint();
    }

    public void iniciarAnimacion() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    public void detenerAnimacion() {
        timer.stop();
    }

   public void actualizarFondo() {
    int ancho = getWidth();
    int alto = getHeight();

    if (ancho <= 0 || alto <= 0) {
        return;
    }

    actualizarFondo(ancho, alto);
    }

    public void actualizarFondo(int ancho, int alto) {

        for (int i = 0; i < 100; i++) {
            estrellasY[i] += estrellasVelocidad[i];

            if (estrellasY[i] > alto) {
                estrellasY[i] = 0;
                estrellasX[i] = random.nextInt(ancho);
            }
        }
    }

    public void dibujarFondo(Graphics2D g2d, int ancho, int alto) {

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, ancho, alto);

        g2d.setColor(Color.WHITE);

        for (int i = 0; i < 100; i++) {
            int tamaño = estrellasVelocidad[i];

            g2d.fillRect(
                estrellasX[i],
                estrellasY[i],
                tamaño,
                tamaño
            );
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.WHITE);

        for (int i = 0; i < 100; i++) {
            int tamaño = estrellasVelocidad[i];

            g2d.fillRect(
                estrellasX[i],
                estrellasY[i],
                tamaño,
                tamaño
            );
        }
    }
}
