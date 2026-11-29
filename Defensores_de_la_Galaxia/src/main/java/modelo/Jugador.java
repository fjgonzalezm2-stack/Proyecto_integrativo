package modelo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import contratos.Colisionable;
import contratos.Disparador;
import juego.pruebajuego.AnimacionSprite;
import juego.pruebajuego.TipoSprite;

/** Nave del jugador. */
public class Jugador extends EntidadJuego implements Disparador {

    private int vidas;
    private double velocidad;
    private int recarga;
    private int contadorRecarga;
    private boolean escudoActivo;
    private int tiempoEscudo;
    private boolean disparoDoble;
    private int tiempoDisparoDoble;
    private boolean velocidadAumentada;
    private int tiempoVelocidad;
    private AnimacionSprite sprite;
    private AnimacionSprite spriteEscudo;
    private int contadorAnimacion;

    public Jugador(double x, double y) {
        this(x, y, 5, 15);
    }

    public Jugador(double x, double y, double velocidad, int recarga) {
        super(x, y, 64, 64);
        this.vidas = 3;
        this.velocidad = velocidad;
        this.recarga = recarga;
        try {
            sprite = new AnimacionSprite(TipoSprite.JUGADOR, true);
            spriteEscudo = new AnimacionSprite(TipoSprite.JUGADOR_ESCUDO, true);
        } catch (IOException e) {
            System.out.println("No se pudo cargar el sprite del jugador");
        }
    }
    
    public void moverIzquierda() {
        double velActual = velocidadAumentada ? velocidad * 1.4 : velocidad;
        setX(Math.max(0, getX() - velActual));
    }

    public void moverDerecha() {
        double velActual = velocidadAumentada ? velocidad * 1.4 : velocidad;
        setX(Math.min(getAnchoJuegoActual() - getAncho(), getX() + velActual));
    }

    @Override
    public void actualizar() {
        if (contadorRecarga > 0) {
            contadorRecarga--;
        }
        if (escudoActivo) {
            tiempoEscudo--;
            if (tiempoEscudo <= 0) {
                escudoActivo = false;
            }
        }
        if (disparoDoble) {
            tiempoDisparoDoble--;
            if (tiempoDisparoDoble <= 0) {
                disparoDoble = false;
            }
        }
        if (velocidadAumentada) {
            tiempoVelocidad--;
            if (tiempoVelocidad <= 0) {
                velocidadAumentada = false;
            }
        }
        contadorAnimacion++;
        if (contadorAnimacion % 8 == 0) {
            if (sprite != null) {
                sprite.nextFrame();
            }
            if (spriteEscudo != null) {
                spriteEscudo.nextFrame();
            }
        }
    }

    @Override
    public void dibujar(Graphics2D g) {
        if (escudoActivo && spriteEscudo != null) {
            spriteEscudo.draw(g, (int) getX(), (int) getY(), 2);
        } else if (sprite != null) {
            sprite.draw(g, (int) getX(), (int) getY(), 2);
        } else {
            g.setColor(Color.GREEN);
            g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }

    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();
        if (contadorRecarga > 0) {
            return disparos;
        }
        double centro = getX() + getAncho() / 2;
        if (disparoDoble) {
            disparos.add(new ProyectilJugador(centro - 16, getY() - 14));
            disparos.add(new ProyectilJugador(centro + 12, getY() - 14));
        } else {
            disparos.add(new ProyectilJugador(centro - 2, getY() - 14));
        }
        contadorRecarga = recarga;
        return disparos;
    }

    public void perderVida() {
        if (escudoActivo) {
            return; // Mientras dure el tiempo del escudo, ignora el daño sin desactivarse
        }
        if (vidas > 0) {
            vidas--;
        }
        if (vidas == 0) {
            destruir();
        }
    }

    @Override
    public void alColisionar(Colisionable otro) {
        if (otro instanceof ProyectilEnemigo) {
            ((ProyectilEnemigo) otro).destruir();
            perderVida();
        } else if (otro instanceof modelo.enemigos.Enemigo) {
            perderVida();
        }
    }

    public void ganarVida() {
        if (vidas < 5) {
            vidas++;
        }
    }

    public void activarEscudo(int duracion) {
        escudoActivo = true;
        tiempoEscudo = duracion;
    }

    public void activarDisparoDoble(int duracion) {
        disparoDoble = true;
        tiempoDisparoDoble = duracion;
    }

    public void activarVelocidadDoble(int duracion) {
        velocidadAumentada = true;
        tiempoVelocidad = duracion;
    }

    public int getVidas() {
        return vidas;
    }

    public boolean sinVidas() {
        return vidas == 0;
    }

    public boolean isEscudoActivo() {
        return escudoActivo;
    }

    public boolean isDisparoDoble() {
        return disparoDoble;
    }

    public boolean isVelocidadAumentada() {
        return velocidadAumentada;
    }
}
