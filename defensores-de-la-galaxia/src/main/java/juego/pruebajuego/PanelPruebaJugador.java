package juego.pruebajuego;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import modelo.EntidadJuego;
import modelo.Jugador;
import modelo.ProyectilEnemigo;

/** Prueba del jugador y los proyectiles usando las clases del modelo. */
public class PanelPruebaJugador extends JPanel {

    private Jugador jugador;
    private List<EntidadJuego> entidades = new ArrayList<>();
    private List<ProyectilEnemigo> balasEnemigas = new ArrayList<>();
    private Random random = new Random();
    private boolean izquierda;
    private boolean derecha;
    private boolean disparando;

    public PanelPruebaJugador() {
        setPreferredSize(new Dimension(EntidadJuego.ANCHO_JUEGO, EntidadJuego.ALTO_JUEGO));
        setBackground(new Color(14, 16, 26));
        setFocusable(true);
        reiniciar();
        configurarTeclado();
        Timer timer = new Timer(16, e -> actualizar());
        timer.start();
    }

    private void reiniciar() {
        entidades.clear();
        balasEnemigas.clear();
        jugador = new Jugador(368, 510);
        entidades.add(jugador);
    }

    private void configurarTeclado() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> izquierda = true;
                    case KeyEvent.VK_RIGHT -> derecha = true;
                    case KeyEvent.VK_SPACE -> disparando = true;
                    case KeyEvent.VK_E -> jugador.activarEscudo(300);
                    case KeyEvent.VK_D -> jugador.activarDisparoDoble(400);
                    case KeyEvent.VK_R -> reiniciar();
                    default -> { }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> izquierda = false;
                    case KeyEvent.VK_RIGHT -> derecha = false;
                    case KeyEvent.VK_SPACE -> disparando = false;
                    default -> { }
                }
            }
        });
    }

    private void actualizar() {
        if (!jugador.sinVidas()) {
            if (izquierda) {
                jugador.moverIzquierda();
            }
            if (derecha) {
                jugador.moverDerecha();
            }
            if (disparando) {
                entidades.addAll(jugador.disparar());
            }
            if (random.nextInt(30) == 0) {
                ProyectilEnemigo bala = new ProyectilEnemigo(random.nextInt(EntidadJuego.ANCHO_JUEGO), 0);
                entidades.add(bala);
                balasEnemigas.add(bala);
            }
            entidades.forEach(EntidadJuego::actualizar);
            for (ProyectilEnemigo bala : balasEnemigas) {
                if (bala.isActiva() && bala.getLimites().intersects(jugador.getLimites())) {
                    bala.alColisionar(jugador);
                    jugador.alColisionar(bala);
                }
            }
            entidades.removeIf(e -> !e.isActiva());
            balasEnemigas.removeIf(b -> !b.isActiva());
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        entidades.forEach(e -> e.dibujar(g2));
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g2.drawString("Vidas: " + jugador.getVidas(), 10, 20);
        g2.drawString("Flechas: mover | Espacio: disparar | E: escudo | D: disparo doble | R: reiniciar", 10, 40);
        if (jugador.sinVidas()) {
            g2.setFont(new Font("SansSerif", Font.BOLD, 36));
            g2.drawString("GAME OVER", 300, 300);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Prueba del jugador");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new PanelPruebaJugador());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}