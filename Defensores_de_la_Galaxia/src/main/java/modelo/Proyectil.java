package modelo;
/**
 * Clase abstracta que define el movimiento, dirección y daño
 * de los proyectiles del videojuego.
 */
public abstract class Proyectil extends EntidadJuego {
    public static final int ARRIBA = -1;
    public static final int ABAJO = 1;

    private int direccion;
    private double velocidad;
    private int danio;
    /**
     * Inicializa un proyectil y valida sus atributos.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param ancho ancho del proyectil.
     * @param alto alto del proyectil.
     * @param direccion dirección del movimiento.
     * @param velocidad velocidad del proyectil.
     * @param danio daño provocado por el impacto.
     * @throws IllegalArgumentException si los atributos no son válidos.
     */
    protected Proyectil(double x, double y, int ancho, int alto, int direccion, double velocidad, int danio) {
        super(x, y, ancho, alto);

        if (direccion != ARRIBA && direccion != ABAJO) {
            throw new IllegalArgumentException("La dirección debe ser ARRIBA (-1) o ABAJO (1).");
        }

        if (velocidad <= 0) {
            throw new IllegalArgumentException("La velocidad debe ser mayor que cero.");
        }

        if (danio <= 0) {
            throw new IllegalArgumentException("El daño debe ser mayor que cero.");
        }

        this.direccion = direccion;
        this.velocidad = velocidad;
        this.danio = danio;
    }

    /**
     * Actualiza el movimiento y destruye el proyectil al salir de la pantalla.
     */
    @Override
    public void actualizar() {

        // La dirección determina si la velocidad se suma o se resta a la posición vertical.
        setY(getY() + direccion * velocidad);

        if (getY() + getAlto() < 0 || getY() > ALTO_JUEGO) {
            destruir();
        }
    }
    /**
     * @return dirección del proyectil.
     */
    public int getDireccion() {
        return direccion;
    }
    /**
     * @return velocidad del proyectil.
     */
    public double getVelocidad() {
        return velocidad;
    }

    /**
     * @return daño del proyectil.
     */
    public int getDanio() {
        return danio;
    }
}