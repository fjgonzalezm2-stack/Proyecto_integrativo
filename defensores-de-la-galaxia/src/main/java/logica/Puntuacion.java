package logica;

public class Puntuacion {

    private final String nombre;
    private final int puntos;
    private final int nivel;

    public Puntuacion(String nombre, int puntos, int nivel) {
        this.nombre = nombre;
        this.puntos = puntos;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getNivel() {
        return nivel;
    }
}