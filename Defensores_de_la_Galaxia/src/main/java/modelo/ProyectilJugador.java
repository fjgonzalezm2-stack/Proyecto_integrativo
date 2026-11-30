package modelo;

import java.awt.Color;
import java.awt.Graphics2D;

import contratos.Colisionable;
/**
 * Representa un proyectil del jugador que se desplaza hacia arriba.
 */
public class ProyectilJugador extends Proyectil {
    /**
     * Crea un proyectil con daño predeterminado.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public ProyectilJugador(double x, double y) {
        this(x, y, 1);
    }
    /**
     * Crea un proyectil con daño personalizado.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param danio daño del proyectil.
     */
    public ProyectilJugador(double x, double y, int danio) {
        super(x, y, 4, 14, ARRIBA, 9, danio);
    }
    /**
     * Dibuja el proyectil de color amarillo.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        g.setColor(Color.YELLOW);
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