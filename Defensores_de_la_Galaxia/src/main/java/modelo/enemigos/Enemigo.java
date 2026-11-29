package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;

import contratos.Colisionable;
import contratos.Disparador;
import contratos.EstrategiaMovimiento;
import contratos.Puntuable;
import juego.pruebajuego.AnimacionSprite;
import juego.pruebajuego.TipoSprite;
import modelo.EntidadJuego;

/** Base de todos los enemigos del juego. */
public abstract class Enemigo extends EntidadJuego implements Disparador, Puntuable {

    private int puntos;
    private int resistencia;
    private EstrategiaMovimiento estrategiaMovimiento;
    private double velocidad;
    private int direccion = 1;
    private int columna = -1;
    private int ciclos;
    private AnimacionSprite sprite;

    public Enemigo(double x, double y, int puntos, int resistencia, double velocidad, TipoSprite tipo) {
        this(x, y, 64, puntos, resistencia, velocidad, tipo);
    }

    public Enemigo(double x, double y, int tamanio, int puntos, int resistencia, double velocidad, TipoSprite tipo) {
        super(x, y, tamanio, tamanio);
        this.puntos = puntos;
        this.resistencia = resistencia;
        this.velocidad = velocidad;
        this.estrategiaMovimiento = EstrategiaMovimiento.horizontal();
        try {
            sprite = new AnimacionSprite(tipo, true);
        } catch (IOException e) {
            System.out.println("No se pudo cargar el sprite " + tipo);
        }
    }

    public void recibirDanio(int danio) {
        if (danio <= 0) {
            return;
        }
        resistencia = Math.max(0, resistencia - danio);
        if (resistencia == 0) {
            destruir();
        }
    }

    public void setEstrategiaMovimiento(EstrategiaMovimiento estrategia) {
        if (estrategia != null) {
            this.estrategiaMovimiento = estrategia;
        }
    }

    protected void moverYAnimar() {
        ciclos++;
        estrategiaMovimiento.mover(this);
        if (ciclos % 12 == 0 && sprite != null) {
            sprite.nextFrame();
        }
        if (getY() > ALTO_JUEGO) {
            destruir();
        }
    }

    protected void dibujarSprite(Graphics2D g, Color colorRespaldo) {
        if (sprite != null) {
            sprite.draw(g, (int) getX(), (int) getY(), getAncho() / 32);
        } else {
            g.setColor(colorRespaldo);
            g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }
    public void setVelocidad(double velocidad) {
        if (velocidad > 0) {
            this.velocidad = velocidad;
        }
    }
    public boolean tocaBorde() {
        return (direccion > 0 && getX() + getAncho() >= getAnchoJuegoActual())
            || (direccion < 0 && getX() <= 0);
    }

    public void invertirDireccion() {
        direccion = -direccion;
    }

    public void bajar(double distancia) {
        setY(getY() + distancia);
    }

    public boolean isEnFormacion() {
        return true;
    }

    @Override
    public void alColisionar(Colisionable otro) {
        recibirDanio(1);
    }

    @Override
    public int getPuntos() {
        return puntos;
    }

    public int getResistencia() {
        return resistencia;
    }
    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public int getDireccion() {
        return direccion;
    }

    public int getCiclos() {
        return ciclos;
    }
}