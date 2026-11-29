
package modelo;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import contratos.Colisionable;

public abstract class EntidadJuego implements Colisionable {

    public static final int ANCHO_JUEGO = 800;
    public static final int ALTO_JUEGO = 600;
    private static int anchoJuegoActual = ANCHO_JUEGO;

        public static int getAnchoJuegoActual() {
            return anchoJuegoActual;
        }

        public static void setAnchoJuegoActual(int ancho) {
            anchoJuegoActual = Math.max(ANCHO_JUEGO, ancho);
        }

    private double x;
    private double y;
    private int ancho;
    private int alto;
    private boolean activa;

    protected EntidadJuego(double x, double y, int ancho, int alto) {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }

        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.activa = true;
    }

    public abstract void actualizar();

    public abstract void dibujar(Graphics2D g);

    @Override
    public Rectangle getLimites() {
        return new Rectangle((int) x, (int) y, ancho, alto);
    }

    public void destruir() {
        this.activa = false;
    }

    public boolean isActiva() {
        return activa;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }
}
