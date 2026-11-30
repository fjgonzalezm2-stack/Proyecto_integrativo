package contratos;

import logica.Partida;
import modelo.Jugador;
/**
 * Define el comportamiento de los efectos PowerUp.
 */
public interface EfectoPowerUp {
    /** Aplica el efecto correspondiente al jugador o a la partida. */
    void aplicar(Jugador jugador, Partida partida);
}