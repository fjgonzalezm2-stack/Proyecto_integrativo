/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import contratos.EfectoPowerUp;
import logica.Partida;
/**
 * Implementa el PowerUp que permite al jugador realizar disparos dobles temporalmente.
 */
public class EfectoDisparoDoble implements EfectoPowerUp {
    // Duración del efecto: 180 ticks (aproximadamente 3 segundos).
    public static final int DURACION_DISPARO_DOBLE_TICKS = 180;
    /**
     * Activa el disparo doble durante el tiempo establecido.
     *
     * @param jugador jugador que recibe el efecto.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.activarDisparoDoble(DURACION_DISPARO_DOBLE_TICKS);
    }
}