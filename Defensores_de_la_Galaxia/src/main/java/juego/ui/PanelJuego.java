package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import juego.audio.GestorAudios;
import juego.fondo.JuegoFondo;
import logica.Partida;
import modelo.Barrera;
import modelo.EntidadJuego;
import modelo.PowerUp;
import modelo.Proyectil;
import modelo.enemigos.Enemigo;

public class PanelJuego extends JPanel {

    private JuegoFondo fondoJuego;
    private PanelHud hud;
    private Partida partida;
    private Timer timerJuego;
    private boolean izquierda;
    private boolean derecha;
    private boolean disparando;
    private GestorAudios gestorAudios;

    public PanelJuego(VentanaPrincipal ventana) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        gestorAudios = ventana.getGestorAudios();

        // Crear partida
        partida = new Partida(gestorAudios);
        partida.iniciarPartida();

        // HUD
        hud = new PanelHud();
        add(hud, BorderLayout.NORTH);

        // Fondo y dibujo de las entidades
        fondoJuego = new JuegoFondo() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g.create();

                // Calcular la escala según el tamaño del panel
                double escalaX = getWidth() / 800.0;
                double escalaY = getHeight() / 600.0;

                // Mantener las proporciones originales
                double escala = Math.min(escalaX, escalaY);

                // Centrar el espacio de juego
                double desplazamientoX = (getWidth() - 800 * escala) / 2;
                double desplazamientoY = (getHeight() - 600 * escala) / 2;

                g2d.translate(desplazamientoX, desplazamientoY);
                g2d.scale(escala, escala);

                // Dibujar todas las entidades
                for (EntidadJuego entidad : partida.getEntidades()) {
                    if (entidad.isActiva()) {
                        entidad.dibujar(g2d);
                    }
                }

                // Dibujar enemigos
                for (Enemigo enemigo : partida.getEnemigos()) {
                    enemigo.dibujar(g2d);
                }

                // Dibujar proyectiles
                for (Proyectil proyectil : partida.getProyectiles()) {
                    proyectil.dibujar(g2d);
                }

                // Dibujar barreras
                for (Barrera barrera : partida.getBarreras()) {
                    barrera.dibujar(g2d);
                }

                // Dibujar power-ups
                for (PowerUp powerUp : partida.getPowerUps()) {
                    powerUp.dibujar(g2d);
                }

                g2d.dispose();
            }
        };

        add(fondoJuego, BorderLayout.CENTER);
        timerJuego = new Timer(16, e -> {

        if (izquierda) {
            partida.getJugador().moverIzquierda();
        }

        if (derecha) {
            partida.getJugador().moverDerecha();
        }

        if (disparando) {
            partida.dispararJugador();
        }

        partida.actualizar();

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(
        partida.getNivelActual(),
        partida.getOleadaActual()
        );
        fondoJuego.repaint();

    // Comprobar derrota
        if (partida.getJugador().sinVidas() || partida.isDerrotaPorInvasion()) {
        detenerAnimacion();

        gestorAudios.detenerEfectos();
        gestorAudios.reproducirEfecto("NaveDestruida.wav");

        if (partida.isModoPesadilla()) {
            ventana.mostrarDerrotaPesadilla();
        } else {
            ventana.mostrarPantalla("Derrota");
        }
        // Comprobar victoria
        } else if (partida.isNivelCompletado()) {
            detenerAnimacion();
        if (partida.getNivelActual() == 3) {
            ventana.mostrarPantalla("VictoriaFinal");
        } else {
            ventana.mostrarPantalla("Victoria");
         }
        }
    });
        configurarControles();
    }
        public void reiniciarPartida() {
        detenerAnimacion();

        partida = new Partida(gestorAudios);
        partida.iniciarPartida();

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(
            partida.getNivelActual(),
            partida.getOleadaActual()
        );
        fondoJuego.repaint();
    }
    public void reiniciarPesadilla() {

        detenerAnimacion();

        partida = new Partida(gestorAudios);
        partida.iniciarPesadilla();

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());

        hud.actualizarOleada(
            partida.getNivelActual(),
            partida.getOleadaActual()
        );
        fondoJuego.repaint();
    }
    public boolean isModoPesadilla() {
        return partida.isModoPesadilla();
    }

    public int getOleadaActual() {
        return partida.getOleadaActual();
    }
    public void reiniciarPartida(int nivel) {

        detenerAnimacion();

        partida = new Partida(gestorAudios);
        partida.iniciarPartida(nivel);

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(
            partida.getNivelActual(),
            partida.getOleadaActual()
        );
        fondoJuego.repaint();
    }
        private void configurarControles() {

        registrarTecla("pressed LEFT", () -> izquierda = true);
        registrarTecla("released LEFT", () -> izquierda = false);

        registrarTecla("pressed RIGHT", () -> derecha = true);
        registrarTecla("released RIGHT", () -> derecha = false);

        registrarTecla("pressed A", () -> izquierda = true);
        registrarTecla("released A", () -> izquierda = false);

        registrarTecla("pressed D", () -> derecha = true);
        registrarTecla("released D", () -> derecha = false);

        registrarTecla("pressed SPACE", () -> disparando = true);
        registrarTecla("released SPACE", () -> disparando = false);
    }

        private void registrarTecla(String tecla, Runnable accion) {

        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(tecla), tecla);

        getActionMap().put(tecla, new AbstractAction() {

        @Override
         public void actionPerformed(ActionEvent e) {
                if (isShowing() && timerJuego.isRunning()) {
                accion.run();
                }
            }
        });
    }

        public void iniciarAnimacion() {
            fondoJuego.iniciarAnimacion();
            timerJuego.start();
        }
        public void avanzarNivel() {
            partida.siguienteNivel();

            hud.actualizarOleada(
                partida.getNivelActual(),
                partida.getOleadaActual()
            );
            fondoJuego.repaint();
        }
        public void detenerAnimacion() {
            fondoJuego.detenerAnimacion();
            timerJuego.stop();
            izquierda = false;
            derecha = false;
            disparando = false;
        }
        public int getNivelActual() {
            return partida.getNivelActual();
        }
        public int getPuntuacion() {
            return partida.getPuntuacion();
        }
        public void actualizarNombreJugador(String nombre) {
            hud.actualizarJugador(nombre);
        }
}