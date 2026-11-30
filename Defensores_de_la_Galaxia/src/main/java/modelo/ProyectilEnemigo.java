package modelo;

import java.awt.Color;
import java.awt.Graphics2D;

import contratos.Colisionable;
/**
 * Representa un proyectil enemigo que se desplaza hacia abajo.
 */
public class ProyectilEnemigo extends Proyectil {
    /**
     * Crea un proyectil con velocidad predeterminada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public ProyectilEnemigo(double x, double y) {
        this(x, y, 5);
    }
    /**
     * Crea un proyectil enemigo con velocidad personalizada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param velocidad velocidad del proyectil.
     */
    public ProyectilEnemigo(double x, double y, double velocidad) {
        super(x, y, 6, 14, ABAJO, velocidad, 1);
    }
    /**
     * Dibuja el proyectil de color cian.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        g.setColor(Color.CYAN);
        g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
    }
    /**
     * Destruye el proyectil al producirse una colisión.
     *
     * @param otro entidad con la que colisiona.
     */
    @Override
    public void alColisionar(Colisionable otro) {
        destruir();
    }
}