package modelo.enemigos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import contratos.EstrategiaMovimiento;
import juego.pruebajuego.TipoSprite;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;
/**
 * Representa un enemigo que resiste dos impactos
 * y dispara en intervalos determinados.
 */
public class EnemigoTirador extends Enemigo {

    private int frecuenciaDisparo;
    private int contadorDisparo;
    /**
     * Crea un tirador con frecuencia de disparo predeterminada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public EnemigoTirador(double x, double y) {
        this(x, y, 240);
    }
    /**
     * Crea un tirador con frecuencia de disparo personalizada.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param frecuenciaDisparo intervalo entre disparos.
     */
    public EnemigoTirador(double x, double y, int frecuenciaDisparo) {
        super(x, y, 20, 2, 1, TipoSprite.EN_TIRADOR);
        this.frecuenciaDisparo = frecuenciaDisparo;
        // Evita que todos los tiradores disparen inicialmente al mismo tiempo.
        this.contadorDisparo = (int) (Math.random() * frecuenciaDisparo);
        setEstrategiaMovimiento(EstrategiaMovimiento.zigzag());
    }
    /**
     * Actualiza el movimiento, animación y contador de disparo.
     */
    @Override
    public void actualizar() {
        moverYAnimar();
        if (contadorDisparo > 0) {
            contadorDisparo--;
        }
    }
    /**
     * Dibuja el sprite con magenta como color alternativo.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        dibujarSprite(g, Color.MAGENTA);
    }
    /**
     * Genera un proyectil cuando finaliza el tiempo de espera.
     *
     * @return lista de proyectiles generados.
     */
    @Override
    public List<Proyectil> disparar() {
        List<Proyectil> disparos = new ArrayList<>();
        if (contadorDisparo == 0) {
            disparos.add(new ProyectilEnemigo(getX() + getAncho() / 2 - 3, getY() + getAlto(), 6));
            contadorDisparo = frecuenciaDisparo;
        }
        return disparos;
    }
    /**
     * Modifica la frecuencia de disparo y ajusta el contador.
     *
     * @param frecuenciaDisparo nuevo intervalo entre disparos.
     */
    public void setFrecuenciaDisparo(int frecuenciaDisparo) {
        this.frecuenciaDisparo = frecuenciaDisparo;
        if (contadorDisparo > frecuenciaDisparo) {
            contadorDisparo = frecuenciaDisparo;
        }
    }
}