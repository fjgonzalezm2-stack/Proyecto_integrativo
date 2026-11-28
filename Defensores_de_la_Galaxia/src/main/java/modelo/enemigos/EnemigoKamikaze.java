package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import contratos.EstrategiaMovimiento;
import juego.pruebajuego.TipoSprite;
import modelo.Jugador;
import modelo.Proyectil;

/** Enemigo que sale de la formacion y se lanza contra el jugador. */
public class EnemigoKamikaze extends Enemigo {

    private Jugador objetivo;
    private boolean atacando;
    private boolean descendiendo = false;
    private int columnaAtaque = -1;
    private double limiteDescenso;
    private double probabilidadAtaque;

    public EnemigoKamikaze(double x, double y, Jugador objetivo) {
        this(x, y, objetivo, 0.01);
    }

    public EnemigoKamikaze(double x, double y, Jugador objetivo, double probabilidadAtaque) {
        super(x, y, 30, 1, 1, TipoSprite.EN_KAMIKASE);
        this.objetivo = objetivo;
        this.probabilidadAtaque = probabilidadAtaque;
    }
    public void iniciarDescenso(double limiteDescenso) {

        this.limiteDescenso = limiteDescenso;
        descendiendo = true;
        atacando = false;

        setEstrategiaMovimiento(
            EstrategiaMovimiento.descenso()
        );
    }

    @Override
    public void actualizar() {

        if (descendiendo) {

            moverYAnimar();

            if (getY() >= limiteDescenso) {

                descendiendo = false;
                atacando = true;

                setEstrategiaMovimiento(
                    EstrategiaMovimiento.persecucion(objetivo)
                );
            }

            return;
        }

        if (!atacando) {

            if (tocaBorde()) {
                invertirDireccion();
            }

            if (objetivo != null
                    && Math.random() < probabilidadAtaque) {

                atacando = true;

                setEstrategiaMovimiento(
                    EstrategiaMovimiento.persecucion(objetivo)
                );
            }
        }

        moverYAnimar();
    }
    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.RED);
        if (atacando) {
            g.setColor(Color.RED);
            g.drawRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }

    @Override
    public List<Proyectil> disparar() {
        return new ArrayList<>();
    }

    @Override
    public boolean isEnFormacion() {
        return !atacando && !descendiendo;
    }
    public boolean isDescendiendo() {
        return descendiendo;
    }

    public void setLimiteDescenso(double limiteDescenso) {
        this.limiteDescenso = limiteDescenso;
    }
    public int getColumnaAtaque() {
        return columnaAtaque;
    }

    public void setColumnaAtaque(int columnaAtaque) {
        this.columnaAtaque = columnaAtaque;
    }
}