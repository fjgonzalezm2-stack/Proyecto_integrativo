package juego.fondo;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class JuegoFondo extends JPanel {

    private int[] estrellasX = new int[100];
    private int[] estrellasY = new int[100];
    private int[] estrellasVelocidad = new int[100];

    public JuegoFondo() {
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            estrellasX[i] = rand.nextInt(800);
            estrellasY[i] = rand.nextInt(600);
            estrellasVelocidad[i] = rand.nextInt(3) + 1; 
        }
    }

    public void actualizarFondo() {
        for (int i = 0; i < 100; i++) {
            estrellasY[i] += estrellasVelocidad[i];
            
            if (estrellasY[i] > getHeight()) {
                estrellasY[i] = 0;
                int ancho = getWidth() > 0 ? getWidth() : 800;
                estrellasX[i] = new Random().nextInt(ancho);
            }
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
            g2d.fillRect(estrellasX[i], estrellasY[i], tamaño, tamaño);
        }
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Defensores de la Galaxia - Fondo");
        JuegoFondo panelFondo = new JuegoFondo();
        
        ventana.add(panelFondo);
        ventana.setSize(800, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);

        Timer timer = new Timer(16, e -> {
            panelFondo.actualizarFondo();
            panelFondo.repaint();
        });
        timer.start();
    }
}
