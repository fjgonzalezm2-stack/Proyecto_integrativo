package juego.fondo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;
import java.util.Random;

import juego.pruebajuego.AnimacionSprite;
import juego.pruebajuego.TipoSprite;

public class AnimacionMenu {

    private enum Evento {NAVE, PATRULLA, PERSECUCION, FORMACION, JEFE}

    private final Random random = new Random();

    private AnimacionSprite nave;
    private AnimacionSprite enemigo;
    private AnimacionSprite tirador;
    private AnimacionSprite kamikaze;
    private AnimacionSprite jefe;

    private Evento evento;

    private double x;
    private double y;
    private int direccion;
    private int espera;
    private int contador;
    private int tiempoEvento;

    public AnimacionMenu() {

        try {
            nave = new AnimacionSprite(TipoSprite.JUGADOR, true);
            enemigo = new AnimacionSprite(TipoSprite.EN_COMUN, true);
            tirador = new AnimacionSprite(TipoSprite.EN_TIRADOR, true);
            kamikaze = new AnimacionSprite(TipoSprite.EN_KAMIKASE, true);
            jefe = new AnimacionSprite(TipoSprite.EN_JEFE, true);

        } catch (IOException e) {
            System.out.println("Error al cargar sprites del menu: " + e.getMessage());
        }

        reiniciar();
    }

    public void reiniciar() {
        evento = null;
        espera = 30;
        contador = 0;
        tiempoEvento = 0;
    }

    private void iniciarEvento(int ancho, int alto) {

        // Probabilidad de aparicion del jefe: 10%
        if (random.nextInt(100) < 10) {
            evento = Evento.JEFE;
        } else {
            Evento[] eventos = {Evento.NAVE, Evento.PATRULLA, Evento.PERSECUCION, Evento.FORMACION};
            evento = eventos[random.nextInt(eventos.length)];
        }

        direccion = random.nextBoolean() ? 1 : -1;

        // Seleccionar un costado del menu
        x = random.nextBoolean() ? ancho * 0.12 : ancho * 0.82;

        tiempoEvento = 0;

        switch (evento) {

            case NAVE:
                y = alto + 64;
                break;

            case PATRULLA:
                x = direccion == 1 ? -64 : ancho;
                y = alto * 0.15;
                break;

            case PERSECUCION:
                y = alto + 64;
                break;

            case FORMACION:
                y = -64;
                break;

            case JEFE:
                x = direccion == 1 ? ancho * 0.10 : ancho * 0.80;
                x = Math.max(0, Math.min(x, ancho - 128));
                y = -128;
                break;
        }
    }

    public void actualizar(int ancho, int alto) {

        if (ancho <= 0 || alto <= 0) {
            return;
        }

        if (evento == null) {

            espera--;

            if (espera <= 0) {
                iniciarEvento(ancho, alto);
            }

            return;
        }

        contador++;
        tiempoEvento++;

        if (contador >= 8) {

            avanzarSprite(nave);
            avanzarSprite(enemigo);
            avanzarSprite(tirador);
            avanzarSprite(kamikaze);
            avanzarSprite(jefe);

            contador = 0;
        }

        switch (evento) {

            case NAVE:

                y -= 3;

                if (y < -64) {
                    finalizarEvento();
                }

                break;

            case PATRULLA:

                x += direccion * 3;

                if (x > ancho + 64 || x < -128) {
                    finalizarEvento();
                }

                break;

            case PERSECUCION:

                y -= 4;

                if (y < -200) {
                    finalizarEvento();
                }

                break;

            case FORMACION:

                y += 2;

                if (y > alto + 214) {
                    finalizarEvento();
                }

                break;

            case JEFE:

                if (tiempoEvento < 120) {

                    // Entrada del jefe
                    y = Math.min(60, y + 2);

                } else if (tiempoEvento < 360) {

                    // Movimiento horizontal
                    x += direccion * 2;

                    if (x <= 0) {
                        x = 0;
                        direccion = 1;

                    } else if (x >= ancho - 128) {
                        x = Math.max(0, ancho - 128);
                        direccion = -1;
                    }

                } else {

                    // Retirada del jefe
                    y -= 2;

                    if (y < -128) {
                        finalizarEvento();
                    }
                }

                break;
        }
    }

    private void avanzarSprite(AnimacionSprite sprite) {

        if (sprite != null) {
            sprite.nextFrame();
        }
    }

    private void finalizarEvento() {

        evento = null;

        // Espera aleatoria entre eventos
        espera = 30 + random.nextInt(90);
    }

    public void dibujar(Graphics2D g2d, int ancho, int alto) {

        if (evento == null) {
            return;
        }

        switch (evento) {

            case NAVE:

                dibujarSprite(nave, g2d, x, y, 2);

                break;

            case PATRULLA:

                dibujarSprite(tirador, g2d, x, y, 2);
                dibujarDisparos(g2d, alto);

                break;

            case PERSECUCION:

                dibujarSprite(nave, g2d, x, y, 2);
                dibujarSprite(kamikaze, g2d, x + Math.sin(tiempoEvento * 0.05) * 25, y + 110, 2);

                break;

            case FORMACION:

                for (int i = 0; i < 3; i++) {
                    dibujarSprite(enemigo, g2d, x - 32 + Math.sin(tiempoEvento * 0.03) * 20, y - i * 75, 2);
                }

                break;

            case JEFE:

                dibujarSprite(jefe, g2d, x, y, 4);

                if (tiempoEvento >= 120 && tiempoEvento < 360) {
                    dibujarDisparosJefe(g2d, alto);
                }

                break;
        }
    }

    private void dibujarDisparosJefe(Graphics2D g2d, int alto) {

        g2d.setColor(new Color(255, 50, 50));

        for (int i = 0; i < 3; i++) {

            int edad = (tiempoEvento - 120) % 40 + i * 40;

            if (edad > tiempoEvento - 120) {
                continue;
            }

            int disparoY = (int) y + 128 + edad * 6;

            if (disparoY < alto) {
                g2d.fillRect((int) x + 24, disparoY, 6, 18);
                g2d.fillRect((int) x + 61, disparoY, 6, 18);
                g2d.fillRect((int) x + 98, disparoY, 6, 18);
            }
        }
    }

    private void dibujarSprite(AnimacionSprite sprite, Graphics2D g2d, double x, double y, int escala) {

        if (sprite != null) {
            sprite.draw(g2d, (int) x, (int) y, escala);
        }
    }

    private void dibujarDisparos(Graphics2D g2d, int alto) {

        g2d.setColor(new Color(255, 70, 70));

        for (int i = 0; i < 4; i++) {

            int edad = tiempoEvento % 35 + i * 35;

            if (edad > tiempoEvento) {
                continue;
            }

            int disparoX = (int) (x - direccion * 3 * edad) + 30;
            int disparoY = (int) y + 64 + edad * 5;

            if (disparoY < alto) {
                g2d.fillRect(disparoX, disparoY, 4, 15);
            }
        }
    }
}