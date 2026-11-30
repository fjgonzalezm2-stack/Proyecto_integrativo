
package modelo;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import contratos.Colisionable;

/**
 * Clase abstracta que define los atributos y comportamientos
 * comunes de las entidades del videojuego.
 */
public abstract class EntidadJuego implements Colisionable {

    public static final int ANCHO_JUEGO = 800;
    public static final int ALTO_JUEGO = 600;
    private static int anchoJuegoActual = ANCHO_JUEGO;
    /**
     * @return ancho actual del área de juego.
     */
    public static int getAnchoJuegoActual() {
        return anchoJuegoActual;
    }
    /**
     * Actualiza el ancho del juego respetando su tamaño mínimo.
     *
     * @param ancho nuevo ancho del juego.
     */
    public static void setAnchoJuegoActual(int ancho) {
        anchoJuegoActual = Math.max(ANCHO_JUEGO, ancho);
    }
    // Atributos encapsulados que definen la posición, tamaño y estado.
    private double x;
    private double y;
    private int ancho;
    private int alto;
    private boolean activa;
    /**
     * Inicializa una entidad con su posición y dimensiones.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param ancho ancho de la entidad.
     * @param alto alto de la entidad.
     * @throws IllegalArgumentException si las dimensiones no son válidas.
     */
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
    /**
     * Actualiza el comportamiento específico de cada entidad.
     */
    public abstract void actualizar();
    /**
     * Dibuja la representación gráfica de cada entidad.
     *
     * @param g contexto gráfico.
     */
    public abstract void dibujar(Graphics2D g);

    /**
     * Define el área rectangular utilizada para detectar colisiones.
     *
     * @return límites de la entidad.
     */
    @Override
    public Rectangle getLimites() {
        return new Rectangle((int) x, (int) y, ancho, alto);
    }
    /**
     * Desactiva la entidad para su posterior eliminación.
     */
    public void destruir() {
        this.activa = false;
    }

    /**
     * @return true si la entidad está activa.
     */
    public boolean isActiva() {
        return activa;
    }
    /**
     * @return posición horizontal.
     */
    public double getX() {
        return x;
    }
    /**
     * @param x nueva posición horizontal.
     */
    public void setX(double x) {
        this.x = x;
    }
    /**
     * @return posición vertical.
     */
    public double getY() {
        return y;
    }
    /**
     * @param y nueva posición vertical.
     */
    public void setY(double y) {
        this.y = y;
    }
    /**
     * @return ancho de la entidad.
     */
    public int getAncho() {
        return ancho;
    }
    /**
     * @return alto de la entidad.
     */
    public int getAlto() {
        return alto;
    }
}
