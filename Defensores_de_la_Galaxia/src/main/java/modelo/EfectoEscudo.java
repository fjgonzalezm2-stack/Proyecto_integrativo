/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import contratos.EfectoPowerUp;
import logica.Partida;
/**
 * Implementa el PowerUp que protege temporalmente al jugador del daño.
 */
public class EfectoEscudo implements EfectoPowerUp {
    // Duración del efecto: 300 ticks (aproximadamente 5 segundos).
    public static final int DURACION_ESCUDO_TICKS = 300;
    /**
     * Activa el escudo durante el tiempo establecido.
     *
     * @param jugador jugador que recibe el efecto.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.activarEscudo(DURACION_ESCUDO_TICKS);
    }
}