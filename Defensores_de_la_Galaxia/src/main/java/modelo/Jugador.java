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
/**
 * Representa la nave del jugador y gestiona su movimiento,
 * disparos, vidas y efectos PowerUp.
 */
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
    /**
     * Crea un jugador con velocidad y recarga predeterminadas.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public Jugador(double x, double y) {
        this(x, y, 5, 15);
    }
    /**
     * Inicializa al jugador con tres vidas y carga sus sprites.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param velocidad velocidad de movimiento.
     * @param recarga tiempo de recarga entre disparos.
     */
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
    /**
     * Desplaza al jugador hacia la izquierda respetando el límite de pantalla.
     */
    public void moverIzquierda() {
        double velActual = velocidadAumentada ? velocidad * 1.4 : velocidad;
        setX(Math.max(0, getX() - velActual));
    }
    /**
     * Desplaza al jugador hacia la derecha respetando el límite de pantalla.
     */
    public void moverDerecha() {
        double velActual = velocidadAumentada ? velocidad * 1.4 : velocidad;
        setX(Math.min(getAnchoJuegoActual() - getAncho(), getX() + velActual));
    }
    /**
     * Actualiza la recarga, duración de los efectos y animación del jugador.
     */
    @Override
    public void actualizar() {
        if (contadorRecarga > 0) {
            contadorRecarga--;
        }
        // Desactiva los efectos cuando finalizan sus temporizadores.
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
        // Cambia el fotograma cada ocho actualizaciones.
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
    /**
     * Dibuja al jugador según el estado de su escudo.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        if (escudoActivo && spriteEscudo != null) {
            spriteEscudo.draw(g, (int) getX(), (int) getY(), 2);
        } else if (sprite != null) {
            sprite.draw(g, (int) getX(), (int) getY(), 2);
        } else {
            // Representación alternativa si no se carga el sprite.
            g.setColor(Color.GREEN);
            g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }
    /**
     * Genera uno o dos proyectiles respetando el tiempo de recarga.
     *
     * @return lista de proyectiles generados.
     */
    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();

        if (contadorRecarga > 0) {
            return disparos;
        }
        // Calcula el centro de la nave para posicionar los proyectiles.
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
    /**
     * Reduce las vidas del jugador y lo destruye al quedarse sin ellas.
     */
    public void perderVida() {
        if (escudoActivo) {
            return; // Ignora el daño mientras el escudo esté activo.
        }

        if (vidas > 0) {
            vidas--;
        }

        if (vidas == 0) {
            destruir();
        }
    }
    /**
     * Gestiona las colisiones con enemigos y proyectiles enemigos.
     *
     * @param otro entidad con la que colisiona.
     */
    @Override
    public void alColisionar(Colisionable otro) {
        if (otro instanceof ProyectilEnemigo) {
            ((ProyectilEnemigo) otro).destruir();
            perderVida();
        } else if (otro instanceof modelo.enemigos.Enemigo) {
            perderVida();
        }
    }
    /**
     * Otorga una vida adicional hasta un máximo de cinco.
     */
    public void ganarVida() {
        if (vidas < 5) {
            vidas++;
        }
    }
    /**
     * Activa temporalmente el escudo.
     *
     * @param duracion duración del efecto en ticks.
     */
    public void activarEscudo(int duracion) {
        escudoActivo = true;
        tiempoEscudo = duracion;
    }
    /**
     * Activa temporalmente el disparo doble.
     *
     * @param duracion duración del efecto en ticks.
     */
    public void activarDisparoDoble(int duracion) {
        disparoDoble = true;
        tiempoDisparoDoble = duracion;
    }
    /**
     * Activa temporalmente el aumento de velocidad.
     *
     * @param duracion duración del efecto en ticks.
     */
    public void activarVelocidadDoble(int duracion) {
        velocidadAumentada = true;
        tiempoVelocidad = duracion;
    }
    /**
     * @return cantidad de vidas restantes.
     */
    public int getVidas() {
        return vidas;
    }
    /**
     * @return true si el jugador no tiene vidas.
     */
    public boolean sinVidas() {
        return vidas == 0;
    }
    /**
     * @return true si el escudo está activo.
     */
    public boolean isEscudoActivo() {
        return escudoActivo;
    }
    /**
     * @return true si el disparo doble está activo.
     */
    public boolean isDisparoDoble() {
        return disparoDoble;
    }
    /**
     * @return true si el aumento de velocidad está activo.
     */
    public boolean isVelocidadAumentada() {
        return velocidadAumentada;
    }
}