package modelo;

import java.awt.Color;
import java.awt.Graphics2D;

import contratos.Colisionable;

/** Disparo del jugador, sube en linea recta. */
public class ProyectilJugador extends Proyectil {

    public ProyectilJugador(double x, double y) {
        this(x, y, 1);
    }

    public ProyectilJugador(double x, double y, int danio) {
        super(x, y, 4, 14, ARRIBA, 9, danio);
    }

    @Override
    public void dibujar(Graphics2D g) {
        g.setColor(Color.YELLOW);
        g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
    }

    @Override
    public void alColisionar(Colisionable otro) {
        destruir();
    }
}