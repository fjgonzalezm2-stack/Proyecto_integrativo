package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import juego.pruebajuego.TipoSprite;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;
/**
 * Representa un enemigo básico que se mueve en formación
 * y dispara según una probabilidad.
 */
public class EnemigoBasico extends Enemigo {

    private double probabilidadDisparo;
    /**
     * Crea un enemigo con probabilidad de disparo predeterminada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public EnemigoBasico(double x, double y) {
        this(x, y, 0.0008);
    }
    /**
     * Crea un enemigo con probabilidad de disparo personalizada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param probabilidadDisparo probabilidad de generar un disparo.
     */
    public EnemigoBasico(double x, double y, double probabilidadDisparo) {
        super(x, y, 10, 1, 1, TipoSprite.EN_COMUN);
        this.probabilidadDisparo = probabilidadDisparo;
    }
    /**
     * Actualiza el movimiento y la animación del enemigo.
     */
    @Override
    public void actualizar() {
        moverYAnimar();
    }
    /**
     * Dibuja el sprite del enemigo con verde como color alternativo.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.GREEN);
    }
    /**
     * Genera un proyectil según la probabilidad de disparo.
     *
     * @return lista de proyectiles generados.
     */
    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();
        // Compara un valor aleatorio con la probabilidad de disparo.
        if (Math.random() < probabilidadDisparo) {
            disparos.add(new ProyectilEnemigo(getX() + getAncho() / 2 - 3, getY() + getAlto()));
        }

        return disparos;
    }
    /**
     * Modifica la probabilidad de disparo del enemigo.
     *
     * @param probabilidadDisparo nueva probabilidad de disparo.
     */
    public void setProbabilidadDisparo(double probabilidadDisparo) {
        this.probabilidadDisparo = probabilidadDisparo;
    }
}