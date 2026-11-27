
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
import logica.Partida;
import modelo.Jugador;
import modelo.Proyectil;
import modelo.enemigos.Enemigo;

public class PanelJuego extends JPanel {

    private JuegoFondo fondoJuego;
    private PanelHud hud;
    private Partida partida;
    private Timer timerJuego;

    private boolean izquierda;
    private boolean derecha;
    private boolean partidaIniciada;

    public PanelJuego(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        hud = new PanelHud();
        add(hud, BorderLayout.NORTH);

        // El fondo ahora funciona como ayudante de dibujo,
        // no como un panel independiente.
        fondoJuego = new JuegoFondo();

        partida = new Partida();
        partidaIniciada = false;

        configurarControles();

        // Un solo temporizador controla todo el juego.
        timerJuego = new Timer(16, e -> actualizarJuego());
    }

    public void iniciarAnimacion() {

        if (!partidaIniciada) {
            partida.iniciarPartida();
            partidaIniciada = true;
        }

        if (!timerJuego.isRunning()) {
            timerJuego.start();
        }

        requestFocusInWindow();
    }

    public void detenerAnimacion() {

        timerJuego.stop();

        izquierda = false;
        derecha = false;
    }

    private void actualizarJuego() {

        if (izquierda) {
            partida.getJugador().moverIzquierda();
        }

        if (derecha) {
            partida.getJugador().moverDerecha();
        }

        // Actualizar las estrellas.
        int altoJuego = Math.max(1, getHeight() - hud.getHeight());

        fondoJuego.actualizarFondo(getWidth(), altoJuego);

        // Actualizar la lógica de la partida.
        partida.actualizar();

        // Actualizar el HUD.
        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarNivel(partida.getNivelActual());

        repaint();
    }

    private void configurarControles() {

        int condicion = JComponent.WHEN_IN_FOCUSED_WINDOW;

        getInputMap(condicion).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0, false),
                "izquierdaPresionada"
        );

        getInputMap(condicion).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0, true),
                "izquierdaSoltada"
        );

        getInputMap(condicion).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0, false),
                "derechaPresionada"
        );

        getInputMap(condicion).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0, true),
                "derechaSoltada"
        );

        getInputMap(condicion).put(
                KeyStroke.getKeyStroke("SPACE"),
                "disparar"
        );

        getActionMap().put("izquierdaPresionada", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izquierda = true;
            }
        });

        getActionMap().put("izquierdaSoltada", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izquierda = false;
            }
        });

        getActionMap().put("derechaPresionada", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                derecha = true;
            }
        });

        getActionMap().put("derechaSoltada", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                derecha = false;
            }
        });

        getActionMap().put("disparar", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timerJuego.isRunning()) {
                    partida.dispararJugador();
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        // Reservar el espacio superior para el HUD.
        int altoHud = hud.getHeight();
        int altoJuego = Math.max(1, getHeight() - altoHud);

        g2d.translate(0, altoHud);

        // Dibujar el fondo.
        fondoJuego.dibujarFondo(g2d, getWidth(), altoJuego);

        // Dibujar al jugador.
        Jugador jugador = partida.getJugador();
        jugador.dibujar(g2d);

        // Dibujar los enemigos.
        for (Enemigo enemigo : partida.getEnemigos()) {
            if (enemigo.isActiva()) {
                enemigo.dibujar(g2d);
            }
        }

        // Dibujar los proyectiles.
        for (Proyectil proyectil : partida.getProyectiles()) {
            if (proyectil.isActiva()) {
                proyectil.dibujar(g2d);
            }
        }

        g2d.dispose();
    }
}
