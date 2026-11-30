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
/**
 * Clase abstracta que define los atributos y comportamientos
 * comunes de los enemigos del videojuego.
 */
public abstract class Enemigo extends EntidadJuego implements Disparador, Puntuable {

    private int puntos;
    private int resistencia;
    private EstrategiaMovimiento estrategiaMovimiento;
    private double velocidad;
    private int direccion = 1;
    private int columna = -1;
    private int ciclos;
    private AnimacionSprite sprite;

    /**
     * Crea un enemigo con tamaño predeterminado.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param puntos puntuación del enemigo.
     * @param resistencia resistencia inicial.
     * @param velocidad velocidad de movimiento.
     * @param tipo tipo de sprite.
     */
    public Enemigo(double x, double y, int puntos, int resistencia, double velocidad, TipoSprite tipo) {
        this(x, y, 64, puntos, resistencia, velocidad, tipo);
    }

    /**
     * Inicializa un enemigo con tamaño personalizado y carga su sprite.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param tamanio tamaño del enemigo.
     * @param puntos puntuación del enemigo.
     * @param resistencia resistencia inicial.
     * @param velocidad velocidad de movimiento.
     * @param tipo tipo de sprite.
     */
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
    /**
     * Reduce la resistencia y destruye al enemigo cuando llega a cero.
     *
     * @param danio cantidad de daño recibido.
     */
    public void recibirDanio(int danio) {
        if (danio <= 0) {
            return;
        }

        // Evita que la resistencia tenga valores negativos.
        resistencia = Math.max(0, resistencia - danio);

        if (resistencia == 0) {
            destruir();
        }
    }
    /**
     * Permite cambiar la estrategia de movimiento del enemigo.
     *
     * @param estrategia nueva estrategia de movimiento.
     */
    public void setEstrategiaMovimiento(EstrategiaMovimiento estrategia) {
        if (estrategia != null) {
            this.estrategiaMovimiento = estrategia;
        }
    }
    /**
     * Ejecuta la estrategia de movimiento y actualiza la animación.
     */
    protected void moverYAnimar() {
        ciclos++;
        estrategiaMovimiento.mover(this);
        // Cambia el fotograma cada doce actualizaciones.
        if (ciclos % 12 == 0 && sprite != null) {
            sprite.nextFrame();
        }

        if (getY() > ALTO_JUEGO) {
            destruir();
        }
    }
    /**
     * Dibuja el sprite o una representación gráfica alternativa.
     *
     * @param g contexto gráfico.
     * @param colorRespaldo color alternativo si no existe el sprite.
     */
    protected void dibujarSprite(Graphics2D g, Color colorRespaldo) {
        if (sprite != null) {

            // Calcula la escala respecto al tamaño original de 32 píxeles.
            sprite.draw(g, (int) getX(), (int) getY(), getAncho() / 32);
        } else {
            g.setColor(colorRespaldo);
            g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
        }
    }
    /**
     * Modifica la velocidad si el valor es positivo.
     *
     * @param velocidad nueva velocidad.
     */
    public void setVelocidad(double velocidad) {
        if (velocidad > 0) {
            this.velocidad = velocidad;
        }
    }
    /**
     * Comprueba si el enemigo alcanza un borde horizontal según su dirección.
     *
     * @return true si alcanza un borde.
     */
    public boolean tocaBorde() {
        return (direccion > 0 && getX() + getAncho() >= getAnchoJuegoActual()) || (direccion < 0 && getX() <= 0);
    }
    /**
     * Invierte la dirección horizontal del enemigo.
     */
    public void invertirDireccion() {
        direccion = -direccion;
    }
    /**
     * Desplaza al enemigo verticalmente hacia abajo.
     *
     * @param distancia distancia de descenso.
     */
    public void bajar(double distancia) {
        setY(getY() + distancia);
    }
    /**
     * @return true por defecto, indicando que pertenece a la formación.
     */
    public boolean isEnFormacion() {
        return true;
    }
    /**
     * Aplica un punto de daño al producirse una colisión.
     *
     * @param otro entidad con la que colisiona.
     */
    @Override
    public void alColisionar(Colisionable otro) {
        recibirDanio(1);
    }
    /**
     * @return puntos otorgados al destruir al enemigo.
     */
    @Override
    public int getPuntos() {
        return puntos;
    }
    /**
     * @return resistencia restante.
     */
    public int getResistencia() {
        return resistencia;
    }
    /**
     * @return columna asignada al enemigo.
     */
    public int getColumna() {
        return columna;
    }
    /**
     * @param columna nueva columna del enemigo.
     */
    public void setColumna(int columna) {
        this.columna = columna;
    }
    /**
     * @return velocidad actual.
     */
    public double getVelocidad() {
        return velocidad;
    }
    /**
     * @return dirección actual.
     */
    public int getDireccion() {
        return direccion;
    }
    /**
     * @return cantidad de ciclos de movimiento y animación.
     */
    public int getCiclos() {
        return ciclos;
    }
}