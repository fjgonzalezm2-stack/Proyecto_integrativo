package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import contratos.EstrategiaMovimiento;
import juego.pruebajuego.TipoSprite;
import modelo.Jugador;
import modelo.Proyectil;
/**
 * Representa un enemigo que abandona la formación
 * para perseguir y colisionar con el jugador.
 */
public class EnemigoKamikaze extends Enemigo {

    private Jugador objetivo;
    private boolean atacando;
    private boolean descendiendo = false;
    private int columnaAtaque = -1;
    private double limiteDescenso;
    private double probabilidadAtaque;
    /**
     * Crea un kamikaze con probabilidad de ataque predeterminada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param objetivo jugador que perseguirá.
     */
    public EnemigoKamikaze(double x, double y, Jugador objetivo) {
        this(x, y, objetivo, 0.01);
    }
    /**
     * Crea un kamikaze con probabilidad de ataque personalizada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param objetivo jugador que perseguirá.
     * @param probabilidadAtaque probabilidad de iniciar un ataque.
     */
    public EnemigoKamikaze(double x, double y, Jugador objetivo, double probabilidadAtaque) {
        super(x, y, 30, 1, 1, TipoSprite.EN_KAMIKASE);
        this.objetivo = objetivo;
        this.probabilidadAtaque = probabilidadAtaque;
    }
    /**
     * Inicia el descenso vertical antes de perseguir al jugador.
     *
     * @param limiteDescenso posición vertical donde comienza la persecución.
     */
    public void iniciarDescenso(double limiteDescenso) {

        this.limiteDescenso = limiteDescenso;
        descendiendo = true;
        atacando = false;

        setEstrategiaMovimiento(EstrategiaMovimiento.descenso());
    }
    /**
     * Actualiza el movimiento según el estado de descenso o ataque.
     */
    @Override
    public void actualizar() {

        if (descendiendo) {
            moverYAnimar();

            // Cambia a la estrategia de persecución al alcanzar el límite.
            if (getY() >= limiteDescenso) {
                descendiendo = false;
                atacando = true;

                setEstrategiaMovimiento(EstrategiaMovimiento.persecucion(objetivo));
            }
            return;
        }

        if (!atacando) {

            if (tocaBorde()) {
                invertirDireccion();
            }

            // Inicia la persecución según la probabilidad de ataque.
            if (objetivo != null && Math.random() < probabilidadAtaque) {

                atacando = true;

                setEstrategiaMovimiento(EstrategiaMovimiento.persecucion(objetivo));
            }
        }
        moverYAnimar();
    }
    /**
     * Dibuja al kamikaze y resalta su estado de ataque.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.RED);

        if (atacando) {
            g.setColor(Color.RED);
            g.drawRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }
    /**
     * El kamikaze ataca mediante contacto y no genera proyectiles.
     *
     * @return lista vacía de proyectiles.
     */
    @Override
    public List<Proyectil> disparar() {
        return new ArrayList<>();
    }
    /**
     * @return true si permanece en la formación.
     */
    @Override
    public boolean isEnFormacion() {
        return !atacando && !descendiendo;
    }
    /**
     * @return true si está descendiendo.
     */
    public boolean isDescendiendo() {
        return descendiendo;
    }
    /**
     * @param limiteDescenso nuevo límite vertical de descenso.
     */
    public void setLimiteDescenso(double limiteDescenso) {
        this.limiteDescenso = limiteDescenso;
    }
    /**
     * @return columna desde la que inicia el ataque.
     */
    public int getColumnaAtaque() {
        return columnaAtaque;
    }
    /**
     * @param columnaAtaque columna asignada para el ataque.
     */
    public void setColumnaAtaque(int columnaAtaque) {
        this.columnaAtaque = columnaAtaque;
    }
}