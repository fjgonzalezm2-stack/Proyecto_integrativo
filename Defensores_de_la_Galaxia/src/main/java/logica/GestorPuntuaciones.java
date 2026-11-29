package logica;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestorPuntuaciones {

    private final List<Puntuacion> puntuaciones;
    private final List<Puntuacion> puntuacionesPesadilla;

    public GestorPuntuaciones() {
        puntuaciones = new ArrayList<>();
        puntuacionesPesadilla = new ArrayList<>();
    }

    // Registrar puntuaciones del modo normal
    public void registrarPuntuacion(String nombre, int puntos, int nivel) {

        Puntuacion puntuacion = new Puntuacion(nombre, puntos, nivel);

        puntuaciones.add(puntuacion);

        puntuaciones.sort(Comparator.comparingInt(Puntuacion::getPuntos).reversed());
    }

    // Registrar puntuaciones del modo Pesadilla
    public void registrarPuntuacionPesadilla(String nombre, int puntos, int oleadas) {

        Puntuacion puntuacion = new Puntuacion(nombre, puntos, oleadas);

        puntuacionesPesadilla.add(puntuacion);

        puntuacionesPesadilla.sort(Comparator.comparingInt(Puntuacion::getPuntos).reversed());
    }

    public List<Puntuacion> getPuntuaciones() {
        return new ArrayList<>(puntuaciones);
    }

    public List<Puntuacion> getPuntuacionesPesadilla() {
        return new ArrayList<>(puntuacionesPesadilla);
    }
}