package contratos;

import logica.Partida;
import modelo.Jugador;

public interface EfectoPowerUp {
    void aplicar(Jugador jugador, Partida partida);
}