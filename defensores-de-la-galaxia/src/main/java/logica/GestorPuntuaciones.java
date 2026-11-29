package logica;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestorPuntuaciones {

    private final List<Puntuacion> puntuaciones;

    public GestorPuntuaciones() {
        puntuaciones = new ArrayList<>();
    }

    public void registrarPuntuacion(String nombre, int puntos, int nivel) {

        Puntuacion puntuacion = new Puntuacion(nombre, puntos, nivel);

        puntuaciones.add(puntuacion);

        puntuaciones.sort(
            Comparator.comparingInt(Puntuacion::getPuntos).reversed()
        );
    }

    public List<Puntuacion> getPuntuaciones() {
        return new ArrayList<>(puntuaciones);
    }
}