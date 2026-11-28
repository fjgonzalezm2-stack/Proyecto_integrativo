package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import contratos.EstrategiaMovimiento;
import juego.pruebajuego.TipoSprite;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;

/** Enemigo que dispara seguido y aguanta dos impactos. */
public class EnemigoTirador extends Enemigo {

    private int frecuenciaDisparo;
    private int contadorDisparo;

    public EnemigoTirador(double x, double y) {
        this(x, y, 240);
    }

    public EnemigoTirador(double x, double y, int frecuenciaDisparo) {
        super(x, y, 20, 2, 1, TipoSprite.EN_TIRADOR);
        this.frecuenciaDisparo = frecuenciaDisparo;
        this.contadorDisparo = (int) (Math.random() * frecuenciaDisparo);
        setEstrategiaMovimiento(EstrategiaMovimiento.zigzag());
    }

    @Override
    public void actualizar() {
        moverYAnimar();

        if (contadorDisparo > 0) {
            contadorDisparo--;
        }
    }

    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.MAGENTA);
    }

    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();
        if (contadorDisparo == 0) {
            disparos.add(new ProyectilEnemigo(getX() + getAncho() / 2 - 3, getY() + getAlto(), 6));
            contadorDisparo = frecuenciaDisparo;
        }
        return disparos;
    }
    public void setFrecuenciaDisparo(int frecuenciaDisparo) {
        this.frecuenciaDisparo = frecuenciaDisparo;

        if (contadorDisparo > frecuenciaDisparo) {
            contadorDisparo = frecuenciaDisparo;
        }
    }
}