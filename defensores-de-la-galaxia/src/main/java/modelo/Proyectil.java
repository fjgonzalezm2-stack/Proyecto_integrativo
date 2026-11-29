package modelo;

public abstract class Proyectil extends EntidadJuego {

    public static final int ARRIBA = -1;
    public static final int ABAJO = 1;

    private int direccion;
    private double velocidad;
    private int danio;

    protected Proyectil(double x, double y, int ancho, int alto,
                        int direccion, double velocidad, int danio) {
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

    @Override
    public void actualizar() {
        setY(getY() + direccion * velocidad);

        if (getY() + getAlto() < 0 || getY() > ALTO_JUEGO) {
            destruir();
        }
    }

    public int getDireccion() {
        return direccion;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public int getDanio() {
        return danio;
    }
}