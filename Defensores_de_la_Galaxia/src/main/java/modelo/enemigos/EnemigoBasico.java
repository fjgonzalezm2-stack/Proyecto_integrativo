package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import juego.pruebajuego.TipoSprite;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;

/** Enemigo comun: se mueve en formacion y dispara muy poco. */
public class EnemigoBasico extends Enemigo {

    private double probabilidadDisparo;

    public EnemigoBasico(double x, double y) {
        this(x, y, 0.0008);
    }

    public EnemigoBasico(double x, double y, double probabilidadDisparo) {
        super(x, y, 10, 1, 1, TipoSprite.EN_COMUN);
        this.probabilidadDisparo = probabilidadDisparo;
    }

    @Override
    public void actualizar() {
        moverYAnimar();    
    }

    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.GREEN);
    }

    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();
        if (Math.random() < probabilidadDisparo) {
            disparos.add(new ProyectilEnemigo(getX() + getAncho() / 2 - 3, getY() + getAlto()));
        }
        return disparos;
    }
    public void setProbabilidadDisparo(double probabilidadDisparo) {
        this.probabilidadDisparo = probabilidadDisparo;
    }
}